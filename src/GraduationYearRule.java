/**
 * Eligibility rule that verifies whether a candidate's graduation year
 * matches the graduation year required by a job.
 */
public class GraduationYearRule extends EligibilityRule {

    /**
     * Returns the display name of the graduation year rule.
     */
    @Override
    public String getRuleName() {
        return "Graduation Year";
    }

    /**
     * Checks if the candidate's graduation year exactly matches the job's requirement.
     */
    @Override
    public boolean check(Candidate candidate, Job job) {
        return candidate.getGraduationYear() == job.getRequiredGraduationYear();
    }
}