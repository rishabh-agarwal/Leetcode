# Leetcode

Java solutions to LeetCode problems, written while preparing for coding interviews.

Solutions are grouped by the company whose interview they were practised for. This is a learning repo, so solutions may be revisited or improved over time.

## Problems

### Capital One

| # | Problem | Solution |
|---|---------|----------|
| 1 | [Two Sum](https://leetcode.com/problems/two-sum/) | [TwoSum.java](Leetcode/src/CompanySpecific/CapitalOne/TwoSum.java) |
| 121 | [Best Time to Buy and Sell Stock](https://leetcode.com/problems/best-time-to-buy-and-sell-stock/) | [BestTimeToBuyAndSellStocks.java](Leetcode/src/CompanySpecific/CapitalOne/BestTimeToBuyAndSellStocks.java) |
| 217 | [Contains Duplicate](https://leetcode.com/problems/contains-duplicate/) | [ContainsDuplicate.java](Leetcode/src/CompanySpecific/CapitalOne/ContainsDuplicate.java) |
| 242 | [Valid Anagram](https://leetcode.com/problems/valid-anagram/) | [ValidAnagram.java](Leetcode/src/CompanySpecific/CapitalOne/ValidAnagram.java) |
| 283 | [Move Zeroes](https://leetcode.com/problems/move-zeroes/) | [MoveZeroes.java](Leetcode/src/CompanySpecific/CapitalOne/MoveZeroes.java) |

## Structure

```
Leetcode/
└── src/
    ├── Main.java                  # Entry point / scratch file
    └── CompanySpecific/
        └── CapitalOne/            # One package per company
```

Each solution lives in its company folder with a matching package declaration:

```java
package CompanySpecific.CapitalOne;

public class TwoSum { ... }
```

## Running

Open the project in IntelliJ IDEA and run any class with a `main` method, or from the command line:

```bash
cd Leetcode
javac -d out $(find src -name "*.java")
java -cp out Main
```

## Requirements

- Java 17 or later
