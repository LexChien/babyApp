# ===== fix_wrapper.sh (macOS / zsh) =====

set -euo pipefail

PROJECT_ROOT="$PWD"

echo "1) 準備 JDK 17 ..."
if [ -x "/Applications/Android Studio.app/Contents/jbr/Contents/Home/bin/java" ]; then
  export JAVA_HOME="/Applications/Android Studio.app/Contents/jbr/Contents/Home"
elif /usr/libexec/java_home -V 2>/dev/null | grep -q "17\."; then
  export JAVA_HOME="$("/usr/libexec/java_home" -v 17)"
else
  echo "⚠️ 找不到 JDK 17。若同意：brew install --cask temurin@17 後重跑。"
  exit 1
fi
export PATH="$JAVA_HOME/bin:$PATH"
java -version

echo "2) 建立乾淨引導專案，生成 Gradle 8.10 wrapper ..."
BOOT="$(mktemp -d)"
cd "$BOOT"
cat > settings.gradle <<'EOF'
rootProject.name = "bootstrap"
EOF
# 極簡，不載任何外掛，以免衝到相依
cat > build.gradle <<'EOF'
tasks.register('wrapper', Wrapper)
EOF

# 用你現有的全域 gradle 9.2 在【引導專案】執行（不評估 BabyAPP）
gradle --no-daemon wrapper --gradle-version 8.10

# 確認產物存在且 wrapper.jar 正常
test -f gradlew
test -f gradle/wrapper/gradle-wrapper.jar
unzip -p gradle/wrapper/gradle-wrapper.jar META-INF/MANIFEST.MF | grep -q 'org.gradle.wrapper.GradleWrapperMain'

echo "3) 複製 wrapper 四件套回 BabyAPP ..."
cd "$PROJECT_ROOT"
mkdir -p gradle/wrapper
# 先移除壞掉的檔案
rm -f gradle/wrapper/gradle-wrapper.jar
# 覆蓋四件套
cp -f "$BOOT/gradlew" ./gradlew
cp -f "$BOOT/gradlew.bat" ./gradlew.bat 2>/dev/null || true
cp -f "$BOOT/gradle/wrapper/gradle-wrapper.jar" gradle/wrapper/gradle-wrapper.jar
cp -f "$BOOT/gradle/wrapper/gradle-wrapper.properties" gradle/wrapper/gradle-wrapper.properties

# 鎖定 8.10（保險）
sed -i '' -e 's#distributionUrl=.*#distributionUrl=https\\://services.gradle.org/distributions/gradle-8.10-bin.zip#' gradle/wrapper/gradle-wrapper.properties 2>/dev/null || true

# 乾淨 Unix 版換行 & 權限
sed -i '' -e 's/\r$//' gradlew 2>/dev/null || true
chmod +x gradlew

echo "4) 告訴 Gradle Toolchains 只用 JDK 17（避免用到系統 JDK 21） ..."
if ! grep -q 'org.gradle.java.installations.paths' gradle.properties 2>/dev/null; then
  cat >> gradle.properties <<PROP
org.gradle.java.installations.auto-detect=false
org.gradle.java.installations.auto-download=false
org.gradle.java.installations.paths=$JAVA_HOME
PROP
fi

echo "5) 驗證 wrapper & JDK ..."
./gradlew -v

echo "6) 試著編譯 App（如仍報 AGP/外掛相容性，貼堆疊我對齊版本給你） ..."
./gradlew :app:assembleDebug --warning-mode all