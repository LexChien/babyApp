# PLAN_ANDROID.md
**Project:** BabyGrowth（Android）  
**Package:** `com.xsoin.babygrowth`  
**Platform:** Android 8.0+ (minSdk 26) / targetSdk 35  
**Stack:** Kotlin · Jetpack Compose · Room · Hilt · Kotlinx Serialization

---

## 🎯 專案願景
打造一款可靠的幼兒成長紀錄 App，讓家長能為多個孩子保存基本資料、快速紀錄身高體重頭圍，並匯出或擴充 LMS 百分位提醒等進階功能。

---

## ✅ 目前狀態
- 專案名稱、套件統一為 `BabyGrowth` / `com.xsoin.babygrowth`。  
- 孩子管理流程完成：列表、編輯、刪除；建立時可寫入最新量測。  
- 量測紀錄支援新增、修改、刪除（`MeasurementHistoryScreen`）。儀表板暫提供入口，未顯示曲線。  
- 核心模組 (`core/model`, `core/data`, `core/ui`) 與 `feature/*` 模組已設計完成，Hilt 注入與 Room Repository 皆可運作。  
- 匯出、設定、提醒、LMS 等仍保留骨架，待後續迭代。

---

## 🧩 MVP 功能
1. 多孩檔案：姓名、生日、備註。  
2. 成長紀錄：身高、體重、頭圍，歷史資料可編輯/刪除。  
3. 量測管理：Child Edit 會同步建立最新量測；歷史頁面管理所有紀錄。  
4. 匯出入口：`feature/export` 尚待串接 PDF / CSV。  
5. 提醒/LMS/備份：骨架預備中，尚未導入。

---

## 🧠 資料模型與 Repository
```kotlin
// Child.kt
@Serializable
data class Child(
    val id: String,
    val name: String,
    @Serializable(with = LocalDateIso8601Serializer::class)
    val birthDate: LocalDate,
    val sex: Sex,
    val isPreterm: Boolean = false,
    val notes: String? = null
)

// MeasurementEntity.kt（節錄）
@Entity(tableName = "measurements", ...)
data class MeasurementEntity(
    @PrimaryKey val id: String,
    val childId: String,
    val dateEpochDay: Int,
    val heightCm: Double?,
    val weightKg: Double?,
    val headCircumferenceCm: Double?,
    val note: String?
)
```

```kotlin
interface ChildrenRepository {
    fun observeChildren(): Flow<List<Child>>
    suspend fun getChild(id: String): Child?
    suspend fun upsert(child: Child)
    suspend fun delete(id: String)
}

interface MeasurementsRepository {
    fun observeMeasurements(childId: String): Flow<List<Measurement>>
    suspend fun upsert(measurement: Measurement)
    suspend fun delete(measurementId: String)
}
```

---

## 📂 專案結構（詳細）
```
BabyGrowth/
 ├─ app/
 │   ├─ build.gradle.kts
 │   └─ src/main/java/com/xsoin/babygrowth/
 │       ├─ GrowthApp.kt                     # Hilt Application entry
 │       ├─ MainActivity.kt                  # Activity hosting Compose
 │       ├─ navigation/Destinations.kt       # Route constants
 │       └─ ui/GrowthAppRoot.kt              # NavHost + Scaffold layout
 │
 ├─ core/
 │   ├─ model/src/main/java/com/xsoin/babygrowth/core/model/
 │   │   ├─ Child.kt / Measurement.kt        # Domain models + serializers
 │   │   └─ LocalDateIso8601Serializer.kt
 │   ├─ data/src/main/java/com/xsoin/babygrowth/core/data/
 │   │   ├─ db/                              # Room AppDatabase / Entities / DAO
 │   │   ├─ repo/                            # Repository interface + impl
 │   │   ├─ store/                           # SettingsDataStore scaffold
 │   │   ├─ sync/                            # Firebase / Drive placeholder
 │   │   └─ di/                              # Hilt modules（DatabaseModule…）
 │   └─ ui/src/main/java/com/xsoin/babygrowth/core/ui/
 │       ├─ component/                       # 共用 Compose 元件
 │       ├─ foundation/                      # Strings / Dimens
 │       └─ theme/                           # Material3 Theme setup
 │
 ├─ feature/
 │   ├─ child/                               # 孩子列表 & 編輯流程
 │   │   └─ src/main/java/com/xsoin/babygrowth/feature/child/
 │   │       ├─ ChildEditViewModel.kt、ChildListViewModel.kt
 │   │       └─ ui/ChildEditScreen.kt、ChildListScreen.kt
 │   ├─ measurement/                         # 量測歷史 / Dashboard
 │   │   └─ src/main/java/com/xsoin/babygrowth/feature/measurement/
 │   │       ├─ MeasurementHistoryViewModel.kt
 │   │       ├─ ui/MeasurementHistoryScreen.kt、MeasurementDashboardScreen.kt
 │   ├─ export/                              # 匯出流程 placeholder
 │   └─ settings/                            # 設定頁面 placeholder
 │
 ├─ lms/                                     # LMS 百分位服務與 assets
 ├─ test/                                    # JVM unit tests
 ├─ ui-test/                                 # Instrumented Compose UI tests
 └─ benchmark/                               # Macrobenchmark scaffold
```

---

## 🔜 待辦建議
1. 導入 LMS 百分位＋折線圖視覺化。  
2. 完成 PDF / CSV 匯出、分享與備份。  
3. WorkManager / AlarmManager 提醒流程。  
4. 強化資料驗證、加密與 i18n。  
5. 補齊單元、UI、Benchmark 測試。

> 文件請隨需求變動同步更新。
