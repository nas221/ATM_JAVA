# ATM_JAVA

Basic bank management app with an ATM-style UI. The current codebase includes a Swing login screen and is structured to expand into full ATM operations.

**Features**
- Swing-based desktop UI
- Login screen entry point
- ATM workflow foundation (expandable)

**Tech Stack**
- Java (Maven project)
- Swing (GUI)

**Project Structure**
- Entry point: `src/main/java/Login.java`
- Build config: `pom.xml`

**ATM Functions (Planned/Typical)**
- Authenticate with card/PIN
- Balance inquiry
- Cash withdrawal
- Deposit (cash/check)
- Transfer between accounts
- Change PIN
- Mini statement / recent transactions
- Fund transfers and bill payments
- Fast cash / quick withdrawal presets
- Receipt printing (optional)
- Session timeout and safe logout

**Current Status**
- Implemented: Swing login window (`Login`)
- Not yet implemented: full ATM transaction flow and account operations

**Requirements**
- JDK 25 (as configured in `pom.xml`)
- Maven

**Run**
```bash
mvn -q -e -DskipTests package
java -cp target/classes Login
```

**Notes**
- If your JDK version differs, update `maven.compiler.source` and `maven.compiler.target` in `pom.xml`.
