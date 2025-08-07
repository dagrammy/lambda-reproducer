## Issue Reproduction Steps

### Step 1: Checkout the project
```bash
git clone <repository-url>
cd lambda-reproducer
```

### Step 2: Run tests with current version (fails)
```bash
./gradlew clean build --info
```

**Result:** The tests will fail.

The current `gradle.properties` has:
```
quarkusPlatformVersion=3.25.1
```

### Step 3: Change quarkusPlatformVersion to 3.24.4
Edit `gradle.properties` and change:
```
quarkusPlatformVersion=3.24.4
```

### Step 4: Run tests again (succeeds)
```bash
./gradlew clean build --info
```

**Expected Result:** The tests will be successful.

