/**
 * Eligibility rule that verifies whether a candidate meets the minimum
 * academic percentage required for a job.
 */
public class PercentageRule extends EligibilityRule {

    /**
     * Returns the display name of the percentage rule.
     */
    @Override
    public String getRuleName() {
        return "Percentage";
    }

    /**
     * Checks if the candidate's percentage meets or exceeds the job's minimum requirement.
     */
    @Override
    public boolean check(Candidate candidate, Job job) {
        return candidate.getPercentage() >= job.getMinimumPercentage();
    }
}