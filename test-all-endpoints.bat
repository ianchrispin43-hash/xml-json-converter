@echo off
echo ========================================
echo Testing XML/JSON Converter Service
echo ========================================
echo.

set SERVER=localhost:8081

echo [1/8] Testing Generic XML to JSON...
curl -X POST http://%SERVER%/api/generic/xml-to-json -H "Content-Type: application/xml" -d "<root><name>John</name><age>30</age></root>"
echo.
echo.

echo [2/8] Testing Generic JSON to XML...
curl -X POST http://%SERVER%/api/generic/json-to-xml -H "Content-Type: application/json" -d "{\"name\":\"John\",\"age\":30}"
echo.
echo.

echo [3/8] Testing Generic Auto-convert (XML to JSON)...
curl -X POST http://%SERVER%/api/generic/auto-convert -H "Content-Type: text/plain" -d "<person><name>Alice</name></person>"
echo.
echo.

echo [4/8] Testing Generic Auto-convert (JSON to XML)...
curl -X POST http://%SERVER%/api/generic/auto-convert -H "Content-Type: text/plain" -d "{\"city\":\"New York\"}"
echo.
echo.

echo [5/8] Testing Smart Converter (XML to JSON)...
curl -X POST http://%SERVER%/api/convert -H "Content-Type: text/plain" -d "<product><name>Laptop</name><price>999</price></product>"
echo.
echo.

echo [6/8] Testing Smart Converter (JSON to XML)...
curl -X POST http://%SERVER%/api/convert -H "Content-Type: text/plain" -d "{\"product\":\"Phone\",\"price\":599}"
echo.
echo.

echo [7/8] Testing ISO XML to JSON (will use test file)...
echo NOTE: This test requires test-iso.xml file
curl -X POST http://%SERVER%/api/iso/xml-to-json -H "Content-Type: application/xml" --data @test-iso.xml
echo.
echo.

echo [8/8] Testing Smart Converter with ISO message...
curl -X POST http://%SERVER%/api/convert -H "Content-Type: text/plain" --data @test-iso.xml
echo.
echo.

echo ========================================
echo All tests completed!
echo ========================================
pause
