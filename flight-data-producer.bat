@echo off
setlocal enabledelayedexpansion

:: --- Configuration ---
set "KAFKA_PATH=C:\kafka\bin\windows\kafka-console-producer.bat"
set "KAFKA_BROKER=localhost:9092"
set "TOPIC_NAME=fly-data-topic"
set "AIRCRAFT_COUNT=1000"
set "ITERATIONS=1000"
set "DELAY_MS=10"

echo Starting stream to Kafka topic: %TOPIC_NAME% with %AIRCRAFT_COUNT% aircrafts...

:: PowerShell code
set "PS_CODE=$aircrafts = 1..%AIRCRAFT_COUNT% | ForEach-Object { 'AC-' + (1000 + $_) };"
set "PS_CODE=%PS_CODE% for($i=1; $i -le %ITERATIONS%; $i++){"
set "PS_CODE=%PS_CODE%   foreach($ac in $aircrafts){"
set "PS_CODE=%PS_CODE%       $guid=[guid]::NewGuid().ToString();"
set "PS_CODE=%PS_CODE%       $o=[PSCustomObject]@{"
set "PS_CODE=%PS_CODE%           flightId=$guid;"
set "PS_CODE=%PS_CODE%           aircraftId=$ac;"
set "PS_CODE=%PS_CODE%           longitude=((Get-Random -Min -1800000 -Max 1800000)/10000).ToString('F4');"
set "PS_CODE=%PS_CODE%           latitude=((Get-Random -Min -900000 -Max 900000)/10000).ToString('F4');"
set "PS_CODE=%PS_CODE%           altitude=(Get-Random -Min 10000 -Max 45000).ToString() + ' ft';"
set "PS_CODE=%PS_CODE%           speed=(Get-Random -Min 400 -Max 600).ToString() + ' kts';"
set "PS_CODE=%PS_CODE%           type='COMMERCIAL'"
set "PS_CODE=%PS_CODE%       };"
set "PS_CODE=%PS_CODE%       $json=$o | ConvertTo-Json -Compress;"
set "PS_CODE=%PS_CODE%       Write-Output ($ac + ':' + $json);"
set "PS_CODE=%PS_CODE%   }"
set "PS_CODE=%PS_CODE%   Start-Sleep -Milliseconds %DELAY_MS%"
set "PS_CODE=%PS_CODE% }"

:: Execute and send to Kafka
powershell -NoProfile -ExecutionPolicy Bypass -Command "& { %PS_CODE% }" | "%KAFKA_PATH%" --broker-list %KAFKA_BROKER% --topic %TOPIC_NAME% --property "parse.key=true" --property "key.separator=:"

echo.
echo Generation complete.
pause