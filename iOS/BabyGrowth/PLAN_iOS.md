# PLAN.md
**Project:** 小孩生長記錄 App（iOS）  
**Version:** 1.0 MVP  
**Platform:** iOS 18+  
**IDE:** Xcode 26.x（Swift 6 / SwiftUI / SwiftData）

## 🎯 專案目標
建立一款專為家長設計的 iOS 應用，安全、簡單、科學地記錄孩子的身高、體重、頭圍與成長里程碑。  
以「家長即時輸入 → 自動生成曲線 → 安全儲存 → 可匯出報告」為核心流程。

## 🧩 主要功能 (MVP)
### 0. 帳號登入（暫行）
- 啟動 App 先顯示登入頁；目前使用固定憑證 `user / 1234` 進行驗證。
- 登入後才能讀取 SwiftData 容器並操作孩童資料。
- 提供頂部工具列的「Sign Out」返回登入頁，後續可替換為正式後端。

### 1. 多孩檔案管理
- 新增／刪除／編輯孩子資料：姓名、生日、性別、早產校正。
- 支援多名孩子，卡片顯示最新紀錄與趨勢箭頭。

### 2. 成長紀錄
- 手動輸入：身高(cm)、體重(kg)、頭圍(cm)。
- 自動計算 BMI（學齡後）。
- 支援備註與拍照。

### 3. 成長曲線
- 使用 Swift Charts 顯示時間序列折線圖與散點圖。
- 根據 WHO / CDC LMS 百分位資料計算相對百分位。
- 點選圖表顯示詳細資料（日期、數值、百分位）。

### 4. 提醒與追蹤
- 自訂量測提醒頻率（例如每月一次）。
- iOS 通知整合。

### 5. 匯出與分享
- 匯出 PDF 報告（內含曲線圖與摘要文字）。
- 匯出 CSV 檔供家長自行分析。
- 可選擇日期範圍。

### 6. 隱私與同步
- 本機加密儲存（SwiftData + FileProtection）。
- iCloud / CloudKit 同步（非強制）。
- 無廣告、不追蹤個資。

## 🗺️ 開發路線 (Roadmap)
| 版本 | 期間 | 功能重點 |
|------|------|-----------|
| v1.0 | 4–6 週 | MVP 全功能、SwiftData、Charts、iCloud 同步、PDF 匯出 |
| v1.1 | +4 週 | 里程碑紀錄、照片牆、Widget 支援 |
| v1.2 | +6 週 | 更多曲線資料 (WHO / CDC)、家庭共享、診間摘要樣板 |
| v2.x | 長期 | HealthKit 整合、自動趨勢提示、家庭 AI 助理 |

## 🧠 資料架構
```swift
@MainActor
final class SessionController: ObservableObject {
  @Published private(set) var isAuthenticated = false
  func signIn(username: String, password: String)
  func signOut()
}

@Model
final class Child {
  @Attribute(.unique) var id: UUID
  var name: String
  var birthDate: Date
  var sex: Sex
  var isPreterm: Bool
  var notes: String?
  @Relationship(deleteRule: .cascade) var measurements: [Measurement]
}

@Model
final class Measurement {
  @Attribute(.unique) var id: UUID
  var childID: UUID
  var date: Date
  var heightCm: Double?
  var weightKg: Double?
  var headCircumferenceCm: Double?
  var note: String?
}
```

## 💡 介面流程 (UX Flow)
0. 登入：輸入 `user / 1234` → 驗證成功後進入主流程。
1. Onboarding：建立第一個孩子 → 啟用 iCloud → 設定提醒。
2. 主頁：孩子列表卡片 → 顯示最新量測值與趨勢。
3. 詳細頁：快速新增量測紀錄、曲線圖表、歷史紀錄可編輯刪除。
4. 匯出頁面：選擇期間 → 生成 PDF/CSV → 系統分享。

## 🧱 技術架構
```
BabyGrowth/
 ├─ App/
 ├─ Models/
 ├─ Services/
 ├─ ViewModels/
 ├─ Views/
 ├─ Resources/
 ├─ Tests/
 └─ UITests/
```


## 🛠️ 專案設定更新
- Xcode 專案與主模組改名為 `BabyGrowth`，對應目錄 `BabyGrowth/` 與 `BabyGrowth.xcodeproj`。
- 主要、單元測試、UI 測試 target 皆更新識別名稱與檔案：`BabyGrowth`, `BabyGrowthTests`, `BabyGrowthUITests`。
- Bundle Identifier 調整為 `com.xsoin.babygrowth`，測試 target 亦同步更新。
- 啟動畫面標題、測試檔案匯入、說明文件已改用新名稱。
- Build 設定加入 `ALWAYS_SEARCH_USER_PATHS = NO` 以採用新的 headermap 流程。
## 🧩 關鍵技術與套件
- SwiftUI
- SwiftData + CloudKit
- Swift Charts
- PDFKit / CSV 輸出模組
- UserNotifications
- Localization
- App Intents

## 🔒 隱私與法規考量
- 僅供成長參考，非醫療診斷。
- 不蒐集任何遠端分析數據。
- iCloud 同步採用 Apple 加密通道。
- 提供一鍵資料匯出與刪除。

## 🧪 測試重點
- LMS 計算公式準確性。
- Charts 圖表效能。
- iCloud 同步一致性。
- PDF 與 CSV 格式。
- VoiceOver／Dynamic Type 無障礙。

## 🚀 發佈與維運
- CI/CD：Fastlane or Xcode Cloud。
- TestFlight 測試。
- App Store 審核：資料安全、非醫療用途、本機儲存與加密。

## 🌍 城市與地區策略
| 地區 | 語言 | 單位 | 雲端 |
|------|------|------|------|
| 台灣 | zh-TW | 公制 | iCloud |
| 美國 | en-US | 英制 / 公制 | iCloud |
| 日本 | ja-JP | 公制 | iCloud |
| 加拿大 | en / fr | 公制 | iCloud |

## ⏱️ 預估開發時程
| 階段 | 工作內容 | 時間 |
|------|-----------|------|
| 設計期 | UI Flow、資料模型、圖表設計 | 1 週 |
| 開發期 | MVP 功能完成 | 3–4 週 |
| 測試期 | 單元／UI 測試、PDF 匯出 | 1–2 週 |
| 上架期 | App Store 提交、文案／截圖 | 1 週 |

## 📍未來擴充構想
- HealthKit 讀取 Apple Watch 資料。
- 家庭共享帳號。
- 離線 AI 趨勢分析。
- 成長日誌（照片＋文字時間軸）。
