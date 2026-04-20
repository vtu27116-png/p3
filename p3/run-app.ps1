$ErrorActionPreference = "Stop"

Set-Location $PSScriptRoot

& "C:\Program Files\Common Files\Oracle\Java\javapath\java.exe" -jar "target\jobportal-0.0.1-SNAPSHOT.jar"
