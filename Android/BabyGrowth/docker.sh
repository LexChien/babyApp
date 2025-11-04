# 1) 安裝 JDK 17（arm64）
brew install --cask temurin@17

# 2) 驗證這支 java 存在（一定要有這個檔）
/Library/Java/JavaVirtualMachines/temurin-17.jdk/Contents/Home/bin/java -version

# 3) 告訴 Gradle 只用這顆 17（專案根的 gradle.properties）
cat > gradle.properties <<'PROP'
org.gradle.java.installations.auto-detect=false
org.gradle.java.installations.auto-download=false
org.gradle.java.installations.paths=/Library/Java/JavaVirtualMachines/temurin-17.jdk/Contents/Home
PROP

# 4) 驗證 toolchains 有看到 17，然後編譯
./gradlew -q javaToolchains
./gradlew :app:assembleDebug --warning-mode all