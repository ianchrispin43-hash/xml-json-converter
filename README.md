# xml-json-converter

A small Spring Boot service with one endpoint: send it XML and you get JSON back, send JSON and you get XML.

It also recognises ISO 20022 payment messages (the XML format banks use for transfers) and keeps their structure, including the `Document` wrapper and the instructed amount.

## Usage

```bash
./gradlew bootRun
```

Then POST anything to `/api/convert` as plain text:

```bash
curl -X POST http://localhost:8080/api/convert \
  -H "Content-Type: text/plain" \
  -d '<customer><name>Ian</name></customer>'

curl -X POST http://localhost:8080/api/convert \
  -H "Content-Type: text/plain" \
  -d '{"product":"Laptop","price":999}'
```

The response has an `X-Conversion-Type` header telling you whether it was handled as `ISO-20022` or `Generic`.

There's a sample payment message in `test-iso.xml`, and `test-all-endpoints.bat` runs the example calls on Windows.

## Why

Bank payment data moves around as ISO 20022 XML, while most modern APIs speak JSON. I wanted to see what it takes to go between the two without losing information.

## Stack

Java, Spring Boot, Gradle.
