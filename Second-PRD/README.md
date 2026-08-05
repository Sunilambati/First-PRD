# Requirement 14 — Course Selection Adviser
Java Team Project — Second-PRD

Course Selection Adviser is a Java console application that evaluates a student's learning profile, programming confidence, logical ability, daily study time, career goals, and preparation level to recommend an optimal learning path and daily study routine.

---

## Project Objective
Develop a Java program that inputs candidate readiness metrics and recommends an appropriate learning path using decision-making structures while preventing under-prepared candidates from enrolling in advanced tracks without foundation revision.

---

## Project Structure
```text
Second-PRD/
│
├── course/
│   ├── requirement/
│   │   └── requirement.md
│   ├── src/
│   │   └── Main.java
│   ├── sol/
│   │   └── Main.java
│   └── design-output/
│       ├── output-1.png
│       └── output-2.png
│
└── README.md
```

---

## Hard-Coded Details & Variables
- `studentName` (`String`): `"Naveen"`
- `interestCategory` (`int`): `1` (Software Development)
- `programmingConfidence` (`int`): `8` (out of 10)
- `logicalAbility` (`int`): `8` (out of 10)
- `dailyStudyTime` (`int`): `3` (Hours)
- `careerGoal` (`String`): `"Backend Developer"`
- `currentPrepLevel` (`String`): `"Intermediate"`

---

## Interest Categories
1. **Software Development** -> Baseline Path: `Programming Fundamentals and Java Development`
2. **Data and Analytics** -> Baseline Path: `Python, SQL and Data Analysis`
3. **Testing** -> Baseline Path: `Manual and Automated Software Testing`
4. **Web Development** -> Baseline Path: `HTML, CSS, JavaScript and Web Frameworks`

---

## Mandatory Java Concepts Implemented

| Concept | Implementation in Code |
| :--- | :--- |
| **`switch`** | Evaluates `interestCategory` (1-4) to assign `selectedInterest` and `baseLearningPath`. |
| **`if-else`** | Evaluates student readiness status based on score thresholds. |
| **Nested conditions** | Ensures candidates with low confidence/logic scores are not assigned advanced paths. |
| **Relational operators** | `>=` and `<` used in score comparisons (`programmingConfidence >= 7`). |
| **Logical operators** | `&&` (AND) and `||` (OR) used in compound boolean expressions. |
| **Compound conditions** | `programmingConfidence >= 7 && logicalAbility >= 7` |
| **Ternary operator** | `foundationRevisionRequired ? "Yes" : "No"` |
| **`while` loop** | Renders report headers cleanly. |

---

## Sample Execution Output

```text
COURSE SELECTION REPORT

Student Name: Naveen
Selected Interest: Software Development
Career Goal: Backend Developer

Readiness Status: Ready to Begin
Recommended Learning Path: Programming Fundamentals and Java Development
Suggested Daily Study Time: 3 Hours
Foundation Revision Required: No

Final Recommendation:
Begin the learning path and practise consistently.
```

---

## Test Result Matrix

| Test ID | Interest Category | Confidence / Logic | Prep Level | Expected Result | Actual Result | Status |
| :--- | :--- | :--- | :--- | :--- | :--- | :--- |
| **TC-01** | 1 (Software Dev) | 8 / 8 | Intermediate | Ready to Begin, Foundation: No | Match | **Pass** |
| **TC-02** | 2 (Data & Analytics)| 4 / 3 | Beginner | Needs Foundation Focus, Foundation: Yes | Match | **Pass** |
| **TC-03** | 3 (Testing) | 6 / 6 | Intermediate | Moderate Readiness, Foundation: No | Match | **Pass** |
| **TC-04** | 4 (Web Dev) | 9 / 9 | Advanced | Ready to Begin, Foundation: No | Match | **Pass** |

---

## Completion Checklist
- [x] Directory structure matches specification exactly (`Second-PRD/course/{requirement, src, sol, design-output}`).
- [x] README.md completed.
- [x] requirement.md completed.
- [x] Main.java in `src/` compiles and runs cleanly.
- [x] Reference solution Main.java in `sol/` compiles and runs cleanly.
- [x] All 8 mandatory Java concepts (`switch`, `if-else`, nested conditions, relational ops, logical ops, compound conditions, ternary, `while`) implemented.
- [x] Output matches sample output exactly.
