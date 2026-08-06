
public class Main {

    public static void main(String[] args) {
        String studentName = "Naveen";
        int interestCategory = 1;
        int programmingConfidence = 8;
        int logicalAbility = 8;
        int dailyStudyTime = 3;
        String careerGoal = "Backend Developer";
        String currentPrepLevel = "Intermediate";

        String selectedInterest;
        String baseLearningPath;
        switch (interestCategory) {
            case 1:
                selectedInterest = "Software Development";
                baseLearningPath = "Programming Fundamentals and Java Development";
                break;
            case 2:
                selectedInterest = "Data and Analytics";
                baseLearningPath = "Python, SQL and Data Analysis";
                break;
            case 3:
                selectedInterest = "Testing";
                baseLearningPath = "Manual and Automated Software Testing";
                break;
            case 4:
                selectedInterest = "Web Development";
                baseLearningPath = "HTML, CSS, JavaScript and Web Frameworks";
                break;
            default:
                selectedInterest = "General Software Engineering";
                baseLearningPath = "Computer Science Fundamentals";
                break;
        }

        String readinessStatus;
        boolean needsFoundation;

        if (programmingConfidence >= 7 && logicalAbility >= 7) {
            readinessStatus = "Ready to Begin";
            needsFoundation = false;
        } else if (programmingConfidence < 5 || logicalAbility < 5) {
            readinessStatus = "Needs Foundation Focus";
            needsFoundation = true;
        } else {
            readinessStatus = "Moderate Readiness";
            needsFoundation = false;
        }

        String recommendedLearningPath = baseLearningPath;
        if (needsFoundation) {
            if (programmingConfidence < 4) {
                recommendedLearningPath = baseLearningPath + " (Introductory Level)";
            } else {
                recommendedLearningPath = baseLearningPath + " (Foundation Focus)";
            }
        }

        boolean foundationRevisionRequired = needsFoundation || currentPrepLevel.equalsIgnoreCase("Beginner");
        String foundationRevisionDisplay = foundationRevisionRequired ? "Yes" : "No";

        String finalRecommendation;
        if (!foundationRevisionRequired && readinessStatus.equals("Ready to Begin")) {
            finalRecommendation = "Begin the learning path and practise consistently.";
        } else if (foundationRevisionRequired) {
            finalRecommendation = "Revise programming and logic fundamentals first.";
        } else {
            finalRecommendation = "Proceed with recommended modules and track weekly progress.";
        }

        int loopIndex = 0;
        while (loopIndex < 1) {
            System.out.println("COURSE SELECTION REPORT");
            loopIndex++;
        }
        System.out.println();

        System.out.println("Student Name: " + studentName);
        System.out.println("Selected Interest: " + selectedInterest);
        System.out.println("Career Goal: " + careerGoal);
        System.out.println();
        System.out.println("Readiness Status: " + readinessStatus);
        System.out.println("Recommended Learning Path: " + recommendedLearningPath);
        System.out.println("Suggested Daily Study Time: " + dailyStudyTime + " Hours");
        System.out.println("Foundation Revision Required: " + foundationRevisionDisplay);
        System.out.println();
        System.out.println("Final Recommendation:");
        System.out.println(finalRecommendation);
    }
}
