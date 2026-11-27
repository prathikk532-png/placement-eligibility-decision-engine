/**
 * Evaluates a candidate against a configured set of placement eligibility rules
 * and prints the per-rule PASS/FAIL breakdown.
 */
public class EligibilityChecker {

    // Ordered list of rules applied during candidate evaluation.
    private EligibilityRule[] rules;

    /**
     * Initializes the checker with the default placement eligibility rules.
     */
    public EligibilityChecker() {
        rules = new EligibilityRule[] {
            new PercentageRule(),
            new BacklogRule(),
            new GraduationYearRule(),
            new SkillRule()
        };
    }

    /**
     * Evaluates all configured rules for the candidate against the given job,
     * printing each rule's result and returning the overall eligibility status.
     */
    public boolean evaluate(Candidate candidate, Job job) {
        boolean eligible = true;

        // Evaluate every rule so the full breakdown is printed even if an earlier rule fails.
        for (int i = 0; i < rules.length; i++) {
            boolean passed = rules[i].check(candidate, job);

            if (passed) {
                System.out.println(rules[i].getRuleName() + " : PASS");
            } else {
                System.out.println(rules[i].getRuleName() + " : FAIL");
                eligible = false;
            }
        }

        return eligible;
    }
}