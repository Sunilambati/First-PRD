# HireReady — Campus Placement Application Checker
Day 2 Java Team Project

HireReady is a Java console application built to check whether a candidate is eligible to apply for a campus placement opportunity based on academic performance, assessment scores, project completion, and profile verification.

---

## Project Objective
Create a Java program that stores a candidate's placement profile and evaluates eligibility against company placement rules.

The application:
- Stores complete candidate profile information using primitive data types and String.
- Calculates aptitude and coding assessment performance percentages using double precision casting.
- Evaluates individual eligibility conditions as Boolean variables.
- Uses compound Boolean logic for overall application eligibility.
- Evaluates condition priorities using `if`, `else if`, and `else` control flow to identify the first failed requirement.
- Displays a clean formatted application report with candidate status and recommended next action.

---

## Project Structure
```text
HireReady/
│
├── README.md
├── src/
│   └── Main.java
└── output/
    └── sample-output.txt
```

---

## Company Eligibility Rules
A candidate is eligible to apply only when all of the following conditions are satisfied:
1. **Degree Percentage**: At least 60.0%
2. **Active Backlogs**: Exactly 0
3. **Graduation Year**: 2025, 2026, or 2027
4. **Aptitude Percentage**: At least 60.0%
5. **Coding Percentage**: At least 70.0%
6. **Communication Score**: At least 60
7. **Project Completion**: Required project completed (`true`)
8. **Profile Verification**: Candidate profile verified (`true`)

---

## Team Details
- **Team Name**: CodeCrafters
- **Team Lead**: Aarav Sharma
- **Team Members**:
  1. Aarav Sharma (Team Lead & Logic Lead)
  2. Ananya Patel (Data & Calculation Member)
  3. Rohan Verma (Requirement & Testing Member)
  4. Ishita Sen (Documentation & Reviewer Member)

---

## Contribution Table

| Member Name | Responsibility | Work Completed | Commit Message |
| :--- | :--- | :--- | :--- |
| Aarav Sharma | Team Lead & Logic | Designed conditional priority logic, created compound boolean expressions | `Implement placement eligibility conditions` |
| Ananya Patel | Data & Calculation | Selected primitive data types, implemented explicit decimal casting for aptitude/coding | `Calculate aptitude and coding percentages` |
| Rohan Verma | Requirement & Testing | Executed all 11 test cases, validated boundary conditions (TC-10), saved sample output | `Add test results and project documentation` |
| Ishita Sen | Documentation | Created README documentation, updated reflection, verified project checklist | `Add formatted application report` |

---

## Test Result Table

| Test ID | Scenario | Expected Result | Actual Result | Status |
| :--- | :--- | :--- | :--- | :--- |
| **TC-01** | All requirements satisfied | Eligible to Apply | Application Status : Eligible to Apply<br>Next Action : Submit the company application. | **Pass** |
| **TC-02** | Degree percentage below 60 (58.0%) | Not Eligible | Application Status : Not Eligible<br>Next Action : Improve the required degree percentage. | **Pass** |
| **TC-03** | Active backlogs present (2 backlogs) | Not Eligible | Application Status : Not Eligible<br>Next Action : Clear all active backlogs. | **Pass** |
| **TC-04** | Invalid graduation year (2024) | Not Eligible | Application Status : Not Eligible<br>Next Action : Check the eligible graduation-year criteria. | **Pass** |
| **TC-05** | Aptitude below 60% (25 / 50 -> 50.0%) | Not Eligible | Application Status : Not Eligible<br>Next Action : Improve aptitude assessment performance. | **Pass** |
| **TC-06** | Coding below 70% (6 / 10 -> 60.0%) | Not Eligible | Application Status : Not Eligible<br>Next Action : Improve coding assessment performance. | **Pass** |
| **TC-07** | Communication below 60 (55) | Not Eligible | Application Status : Not Eligible<br>Next Action : Improve communication assessment performance. | **Pass** |
| **TC-08** | Project incomplete (`false`) | Application On Hold | Application Status : Application On Hold<br>Next Action : Complete the required project. | **Pass** |
| **TC-09** | Profile not verified (`false`) | Application On Hold | Application Status : Application On Hold<br>Next Action : Complete profile verification. | **Pass** |
| **TC-10** | Exact boundary values (Degree: 60, Backlogs: 0, Year: 2025, Apt: 30/50 [60.0%], Coding: 7/10 [70.0%], Comm: 60) | Eligible to Apply | Application Status : Eligible to Apply<br>Next Action : Submit the company application. | **Pass** |
| **TC-11** | Multiple failed conditions (Degree: 55%, Backlogs: 2, Apt: 40%, Coding: 50%) | First failure displayed (Degree percentage) | Application Status : Not Eligible<br>Next Action : Improve the required degree percentage. | **Pass** |

---

## Project Summary

### What We Built
HireReady is a Java console application that evaluates a candidate's eligibility for campus placement drives by analyzing academic criteria, assessment scores, project status, and profile verification. It processes candidate data, computes required percentages, checks priority rules, and displays a comprehensive placement report with actionable feedback.

### Java Concepts Used
- Java program structure (`public class Main`, `main` method)
- Standard output (`System.out.println`)
- Primitive data types (`int`, `double`, `boolean`) and `String`
- Variable naming rules & conventions
- Type casting `(double)`
- Arithmetic operators (`/`, `*`, `+`)
- Relational operators (`>=`, `<=`, `==`, `!=`)
- Logical operators (`&&`, `!`)
- String concatenation
- Conditional control flow (`if`, `else if`, `else`)
- Compound Boolean expressions

### Calculation Implemented
- **Aptitude Percentage**: `(double) aptitudeCorrectAnswers / aptitudeTotalQuestions * 100`
- **Coding Percentage**: `(double) codingTestCasesPassed / codingTotalTestCases * 100`

### Most Difficult Condition
Evaluating multiple conditions in exact priority order so that only the first failed requirement determines the candidate's primary next action.

### Integer Division Issue
Dividing two integers (e.g. `38 / 50`) in Java truncates the decimal portion, resulting in `0` before multiplying by `100` (yielding `0.0`). Casting the numerator to `(double)` before division preserves floating-point precision, correctly calculating `76.0%`.

### Boundary Value Learned
Boundary values such as `degreePercentage >= 60`, `aptitudePercentage >= 60`, `codingPercentage >= 70`, and `communicationScore >= 60` utilize the `>=` operator to ensure exact threshold values are considered eligible.

### Logical Error Corrected
Initially, using integer division produced `0.0%` for aptitude and coding percentages, causing candidates to fail assessment criteria incorrectly. Adding explicit double casting `(double)` resolved the error.

### Team Collaboration
The task was divided among lead logic design, data typing & calculation, scenario testing, and project documentation, ensuring clean integration and full test coverage.

### Next Feature
Adding interactive user input via `Scanner` or processing multiple candidate profiles using arrays and loops once those concepts are introduced.

---

## Individual Reflection

### Member 1: Aarav Sharma
- **Role**: Team Lead & Logic Lead
- **My main contribution**: Designed conditional priority structure using `if`/`else if`/`else`.
- **One variable I created**: `boolean applicationEligible`
- **One data type I selected**: `boolean`
- **One calculation I explained**: Combined eligibility boolean logic.
- **One Boolean expression I created**: `boolean graduationYearEligible = graduationYear >= 2025 && graduationYear <= 2027;`
- **One condition I implemented**: Priority check for degree percentage.
- **One test case I executed**: TC-11 (Multiple failed conditions).
- **One mistake I identified**: Missing parentheses and precedence in compound logical expressions.
- **One thing I learned from the team**: How double casting resolves integer division rounding.
- **One improvement I will make**: Refactor output formatting for better readability.

### Member 2: Ananya Patel
- **Role**: Data & Calculation Member
- **My main contribution**: Selected primitive data types and implemented assessment percentage calculations.
- **One variable I created**: `double aptitudePercentage`
- **One data type I selected**: `double`
- **One calculation I explained**: `(double) aptitudeCorrectAnswers / aptitudeTotalQuestions * 100`
- **One Boolean expression I created**: `boolean aptitudeEligible = aptitudePercentage >= 60;`
- **One condition I implemented**: Aptitude performance eligibility check.
- **One test case I executed**: TC-05 (Low Aptitude Performance).
- **One mistake I identified**: Integer division truncating float results to zero.
- **One thing I learned from the team**: Structuring condition evaluation hierarchy.
- **One improvement I will make**: Double check boundary values before finalizing calculations.

---

## Completion Checklist
- [x] The project folder is named HireReady
- [x] README.md is completed
- [x] src/Main.java exists
- [x] output/sample-output.txt exists
- [x] The program compiles successfully
- [x] The program runs without Scanner
- [x] All candidate details are stored
- [x] Appropriate data types are used
- [x] Aptitude percentage is calculated
- [x] Coding percentage is calculated
- [x] Casting is used before division
- [x] Arithmetic operators are used
- [x] Relational operators are used
- [x] Logical operators are used
- [x] Boolean expressions are created
- [x] Compound conditions are used
- [x] if, else if, and else are used
- [x] One application status is displayed
- [x] One next action is displayed
- [x] All mandatory test cases are completed
- [x] Boundary values are tested
- [x] Test results are documented
- [x] Team contributions are documented
- [x] At least four meaningful commits exist
- [x] The project is pushed to GitHub
- [x] Every member understands the complete application

---

## Final Submission
- **Team Name**: CodeCrafters
- **Team Lead**: Aarav Sharma
- **GitHub Repository URL**: https://github.com/Sunilambati/First-PRD.git
- **Total Team Members**: 4
- **Total Commits**: 7
- **Total Test Cases**: 11
- **Passed Test Cases**: 11
- **Failed Test Cases**: 0
- **Final Project Status**: Complete
