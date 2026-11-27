/**
 * Eligibility rule that verifies whether a candidate's active backlogs
 * are within the maximum limit allowed by a job.
 */
public class BacklogRule extends EligibilityRule {

    /**
     * Returns the display name of the backlog rule.
     */
    @Override
    public String getRuleName() {
        return "Backlogs";
    }

    /**
     * Checks if the candidate has at most the maximum number of allowed backlogs.
     */
    @Override
    public boolean check(Candidate candidate, Job job) {
        return candidate.getBacklogs() <= job.getMaximumBacklogs();
    }
}