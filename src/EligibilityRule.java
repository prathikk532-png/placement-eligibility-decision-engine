/**
 * Abstract base class for placement eligibility rules.
 * Each concrete subclass evaluates a specific criterion against a candidate and job.
 */
public abstract class EligibilityRule {

    /**
     * Returns the display name of this eligibility rule.
     */
    public abstract String getRuleName();

    /**
     * Checks whether the candidate satisfies this rule for the given job.
     */
    public abstract boolean check(Candidate candidate, Job job);
}

