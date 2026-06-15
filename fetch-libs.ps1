$libDir = "lib"
if (-Not (Test-Path $libDir)) { New-Item -ItemType Directory -Path $libDir }

$files = @(
    @{ url = 'https://repo1.maven.org/maven2/com/formdev/flatlaf/3.2.1/flatlaf-3.2.1.jar'; name='flatlaf-3.2.1.jar' },
    @{ url = 'https://repo1.maven.org/maven2/org/jfree/jfreechart/1.5.4/jfreechart-1.5.4.jar'; name='jfreechart-1.5.4.jar' },
    @{ url = 'https://repo1.maven.org/maven2/org/jfree/jcommon/1.0.24/jcommon-1.0.24.jar'; name='jcommon-1.0.24.jar' },
    @{ url = 'https://repo1.maven.org/maven2/org/mongodb/mongodb-driver-sync/4.11.1/mongodb-driver-sync-4.11.1.jar'; name='mongodb-driver-sync-4.11.1.jar' },
    @{ url = 'https://repo1.maven.org/maven2/org/mongodb/mongodb-driver-core/4.11.1/mongodb-driver-core-4.11.1.jar'; name='mongodb-driver-core-4.11.1.jar' },
    @{ url = 'https://repo1.maven.org/maven2/org/mongodb/bson/4.11.1/bson-4.11.1.jar'; name='bson-4.11.1.jar' },
    @{ url = 'https://repo1.maven.org/maven2/org/slf4j/slf4j-api/1.7.36/slf4j-api-1.7.36.jar'; name='slf4j-api-1.7.36.jar' },
    @{ url = 'https://repo1.maven.org/maven2/org/slf4j/slf4j-simple/1.7.36/slf4j-simple-1.7.36.jar'; name='slf4j-simple-1.7.36.jar' }
)

foreach ($f in $files) {
    $out = Join-Path $libDir $f.name
    if (-Not (Test-Path $out)) {
        Write-Host "Downloading $($f.name)..."
        try {
            Invoke-WebRequest -Uri $f.url -OutFile $out -UseBasicParsing -ErrorAction Stop
            Write-Host "Saved $out"
        } catch {
            Write-Host "Failed to download $($f.url): $_"
        }
    } else {
        Write-Host "$($f.name) already exists, skipping."
    }
}

Write-Host "Done. Ensure the jars are present in $libDir and restart VS Code if needed."