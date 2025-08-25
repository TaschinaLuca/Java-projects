# ===========================
# EasyGame Packaging Script
# ===========================

# 1️⃣ Set paths
$JavaFXLib = "D:/Kit/javafx-sdk-17.0.16/lib"
$JDKMods = "C:/Program Files/Eclipse Adoptium/jdk-17.0.15.6-hotspot/jmods"
$JarFile = "app/EasyGame.jar"
$ImagesFolder = "app/Images"
$OutputRuntime = "jre-easygame"
$InstallerDest = "Installer"
$AppName = "EasyGame"

# 2️⃣ Create custom runtime with jlink
Write-Host "Creating custom runtime..."
jlink `
  --module-path "$JavaFXLib;$JDKMods" `
  --add-modules javafx.controls,javafx.fxml,javafx.graphics,java.base `
  --output "$OutputRuntime" `
  --compress 2 `
  --no-header-files `
  --no-man-pages

# 3️⃣ Prepare temporary packaging folder
$TempPackage = "temp-package"
if (Test-Path $TempPackage) { Remove-Item $TempPackage -Recurse -Force }
New-Item -ItemType Directory -Path $TempPackage | Out-Null

# Copy JAR and Images
Copy-Item $JarFile -Destination "$TempPackage" -Force
Copy-Item $ImagesFolder -Destination "$TempPackage" -Recurse -Force

# 4️⃣ Build installer with jpackage
Write-Host "Building installer..."
jpackage `
  --name $AppName `
  --input $TempPackage `
  --main-jar "EasyGame.jar" `
  --main-class App `
  --type exe `
  --dest $InstallerDest `
  --app-version 1.0.10 `
  --runtime-image $OutputRuntime `
  --java-options "-Dprism.order=sw" `
  --win-console

Write-Host "Installer created in '$InstallerDest' folder!"