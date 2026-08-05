# Requirement 14 — Course Selection Adviser

## Problem Statement
Create a Java console application that recommends a personalized learning path and study schedule based on a student’s interest category, programming confidence, logical ability, daily available study time, career goal, and current preparation level.

The system evaluates student readiness, determines whether foundation revision is necessary, adjusts study targets, and issues a final actionable recommendation.

---

## Hard-Coded Input Details
The program declares and initializes the following hard-coded variables:

| Variable Name | Data Type | Description | Sample Value |
| :--- | :--- | :--- | :--- |
| `studentName` | `String` | Full name of the candidate | `"Naveen"` |
| `interestCategory` | `int` | Category selection number (1 to 4) | `1` |
| `programmingConfidence` | `int` | Confidence score (1 to 10) | `8` |
| `logicalAbility` | `int` | Logical reasoning score (1 to 10) | `8` |
| `dailyStudyTime` | `int` | Available hours per day | `3` |
| `careerGoal` | `String` | Target career role | `"Backend Developer"` |
| `currentPrepLevel` | `String` | Current readiness classification (`"Beginner"`, `"Intermediate"`, `"Advanced"`) | `"Intermediate"` |

---

## Interest Categories

```text
1. Software Development
2. Data and Analytics
3. Testing
4. Web Development
```

---

## Evaluation & Decision Logic

1. **Category Selection (`switch`)**:
   - `1`: Software Development -> Baseline Path: `"Programming Fundamentals and Java Development"`
   - `2`: Data and Analytics -> Baseline Path: `"Python, SQL and Data Analysis"`
   - `3`: Testing -> Baseline Path: `"Manual and Automated Software Testing"`
   - `4`: Web Development -> Baseline Path: `"HTML, CSS, JavaScript and Web Frameworks"`
   - `Default`: `"General Software Engineering Readiness"`

2. **Readiness Evaluation (`if-else` & Compound Logic)**:
   - **Ready to Begin**: `programmingConfidence >= 7 && logicalAbility >= 7`
   - **Needs Foundation**: `programmingConfidence < 5 || logicalAbility < 5`
   - **Moderate Preparation**: Otherwise

3. **Foundation Revision Determination (`Ternary Operator`)**:
   - If readiness status is `"Needs Foundation"`, then `foundationRevisionRequired` = `"Yes"`.
   - Otherwise, `foundationRevisionRequired` = `"No"`.

4. **Safety Constraint**:
   - Advanced paths must NOT be recommended if scores are low (`programmingConfidence < 5` or `logicalAbility < 5`). If scores are low, path is modified to append `"(Foundation Revision First)"`.

---

## Mandatory Java Concepts Required

- `switch` statement
- `if-else` statements
- Nested conditions
- Relational operators (`>=`, `<`, `==`, `!=`)
- Logical operators (`&&`, `||`, `!`)
- Compound conditions
- Ternary operator (`? :`)
- Loop (`while` or `do-while`)

---

## Expected Output Format

```text
================================================
            COURSE SELECTION REPORT
================================================

Student Name: Naveen
Selected Interest: Software Development
Career Goal: Backend Developer

Readiness Status: Ready to Begin
Recommended Learning Path: Programming Fundamentals and Java Development
Suggested Daily Study Time: 3 Hours
Foundation Revision Required: No

Final Recommendation:
Begin the learning path and practise consistently.
================================================
```
