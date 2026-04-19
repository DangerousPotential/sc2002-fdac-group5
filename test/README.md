# Tests

Unit tests for the arena project. Written in plain Java (no JUnit) so they can be run with just `javac` and `java`.

## How to run

From the project root:

### Mac / Linux
```bash
# 1. Compile all source and test files into the 'build' directory
javac -d build -sourcepath src:test $(find src -name "*.java") $(find test -name "*.java")

# Test
java -cp build arena.AllTests
```

### Windows
```powershell
# 1. Compile all source and test files into the 'build' directory
cmd.exe /c "if not exist build mkdir build & dir /s /B src\*.java test\*.java > sources.txt & javac -d build @sources.txt"

# Test
java -cp build arena.AllTests
```

You should see each test printed, then something like:

```
Summary: 75 passed, 0 failed
```

Non-zero exit code if anything fails.

## Notes

- Entry point is `arena.AllTests` (just a `main` method that calls each test class's `runAll`).
- Assertions and the runner live in `arena/support/TestRunner.java`.
- `arena/support/FakeGameUI.java` is a scripted `GameUI` we use to drive `BattleEngine` in tests without stdin.
- To add a test, make a class with a `public static void runAll(TestRunner r)` method and register it in `AllTests.main`.

## Running in Eclipse

Add `test/` as a source folder in Build Path, then right-click `AllTests.java` → Run As → Java Application.
