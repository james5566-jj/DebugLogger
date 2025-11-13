# Custom Java Logging System

A lightweight, annotation-based logging framework built in pure Java.

## 🚀 Features
- `@DebugLog` annotation for automatic method logging
- Console + file output (`logs/app.log`)
- JSON-structured logs
- Centralized log field control via enums
- Measures execution time & captures exceptions
- No external dependencies (works in VS Code or Eclipse)

## 🧱 How to Run
1. Clone the repo
2. Open in **VS Code** or **Eclipse**
3. Run `Main.java`
4. View logs in console or in `logs/app.log`

## 🧩 Example Output
```json
{
  "TIMESTAMP": "2025-11-12T23:42:22.001",
  "ACTION_ID": "ORDER_PROCESS",
  "CLASS_NAME": "DemoService",
  "METHOD_NAME": "processOrder",
  "EXECUTION_TIME_MS": "203",
  "STATUS": "SUCCESS",
  "MESSAGE": "Method executed successfully"
}
```

## 🧠 Author
**JD (Debug Engineer @ Zoho)**  
Project built for portfolio showcase (TSE role)
