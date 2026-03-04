# AlphaSoft Payment Adapter Assignment

This workspace contains a series of Java examples demonstrating the Adapter design pattern. The structure follows the given assignment instructions, with a `base` scenario and five additional exercises.

## Directory Layout
```
/base
  /client
  /core
  /external
  /integration
/exercise1
/exercise2
/exercise3
/exercise4
/exercise5
```
Each folder mirrors the base scenario with its own `core`, `external`, `integration`, and `client` packages.

## How to Compile & Run
Open a PowerShell terminal and `cd` to the workspace root (`E:\UNI\SEM6\SE`). Use the commands listed below for each scenario.

### Base Scenario
```powershell
javac base\core\PaymentService.java `
      base\external\LegacyPayService.java `
      base\integration\LegacyPayIntegration.java `
      base\client\PaymentClient.java `
      base\client\Main.java

java base.client.Main
```

### Exercise 1 (CentPay)
```powershell
javac exercise1\core\PaymentService.java `
      exercise1\external\CentPayService.java `
      exercise1\integration\CentPayIntegration.java `
      exercise1\client\PaymentClient.java `
      exercise1\client\Main.java

java exercise1.client.Main
```

### Exercise 2 (GlobalPay)
```powershell
javac exercise2\core\PaymentService.java `
      exercise2\external\GlobalPayService.java `
      exercise2\integration\GlobalPayIntegration.java `
      exercise2\client\PaymentClient.java `
      exercise2\client\Main.java

java exercise2.client.Main
```

### Exercise 3 (Confirmation Logging)
```powershell
javac exercise3\core\PaymentService.java `
      exercise3\external\ConfirmPayService.java `
      exercise3\integration\ConfirmPayIntegration.java `
      exercise3\client\PaymentClient.java `
      exercise3\client\Main.java

java exercise3.client.Main
```

### Exercise 4 (Runtime Switching)
```powershell
javac exercise4\core\PaymentService.java `
      exercise4\external\LegacyPayService.java `
      exercise4\external\GlobalPayService.java `
      exercise4\integration\LegacyPayIntegration.java `
      exercise4\integration\GlobalPayIntegration.java `
      exercise4\client\PaymentClient.java `
      exercise4\client\Main.java

java exercise4.client.Main
```

### Exercise 5 (Mock Service)
```powershell
javac exercise5\core\PaymentService.java `
      exercise5\external\MockPayService.java `
      exercise5\integration\MockPayIntegration.java `
      exercise5\client\PaymentClient.java `
      exercise5\client\Main.java

java exercise5.client.Main
```

\* You may re-run `javac` with only modified files if you edit code again. Remove generated `.class` files with `Get-ChildItem -Recurse -Filter *.class | Remove-Item` when needed.
