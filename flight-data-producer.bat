@echo off
setlocal enabledelayedexpansion

:: --- Configuration ---
set "KAFKA_PATH=C:\kafka\bin\windows\kafka-console-producer.bat"
set "KAFKA_BROKER=localhost:9092"
set "TOPIC_NAME=fly-data-topic"
set "COUNT=1000"
set "DELAY_MS=10"

echo Starting stream to Kafka topic: %TOPIC_NAME% with AircraftId as Key...

:: Logic: We print "aircraftId:JSON_OBJECT" and tell Kafka to use ":" as the separator
set "PS_CODE=$guid=[guid]::NewGuid().ToString(); $ac='AC-'+(Get-Random -Min 1000 -Max 9999); for($i=1;$i -le %COUNT%;$i++){ $o=[PSCustomObject]@{ flightId=$guid; aircraftId=$ac; longitude=((Get-Random -Min -1800000 -Max 1800000)/10000).ToString('F4'); latitude=((Get-Random -Min -900000 -Max 900000)/10000).ToString('F4'); altitude=(Get-Random -Min 10000 -Max 45000).ToString()+' ft'; speed=(Get-Random -Min 400 -Max 600).ToString()+' kts'; type='COMMERCIAL' }; $json=$o | ConvertTo-Json -Compress; Write-Output ($ac + ':' + $json); Start-Sleep -m %DELAY_MS% }"

:: Execute and tell Kafka to parse the key
powershell -NoProfile -ExecutionPolicy Bypass -Command "& { %PS_CODE% }" | "%KAFKA_PATH%" --broker-list %KAFKA_BROKER% --topic %TOPIC_NAME% --property "parse.key=true" --property "key.separator=:"

echo.
echo Generation complete.
pause