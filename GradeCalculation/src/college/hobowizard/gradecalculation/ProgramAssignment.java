// AUTHOR: Hobo Wizard

package college.hobowizard.gradecalculation;

public class ProgramAssignment extends GradedActivity {
	public static final double DOCUMENTATION_MULTIPLIER = 0.15;
	public static final double STANDARDS_MULTIPLIER = 0.15;
	public static final double CORRECTNESS_MULTIPLIER = 0.70;
	
	private int documentationScore;
	private int standardsScore;
	private int correctnessScore;
	
	/*
	 * Constructor for this class/object
	 * @param int given documentation value
	 * @param int given standards value
	 * @param int given correctness value
	 * Assigns this.variables to given values
	 * Calls setScore() from parent class, using calculateScore() as parameter input
	 */
	public ProgramAssignment(int docuScore, int standScore, int correctScore) {
		this.documentationScore = docuScore;
		this.standardsScore = standScore;
		this.correctnessScore = correctScore;
		setScore(calculateScore());
	}
	
	/*
	 * Getter for documentationScore
	 * @return value assigned to documentation
	 */
	public double getDocumentationScore() {
		return documentationScore;
	}
	
	/*
	 * Getter for standardsScore
	 * @return value assigned to standards
	 */
	public double getStandardsScore() {
		return standardsScore;
	}
	
	/*
	 * Getter for correctnessScore
	 * @return value assigned to correctness
	 */
	public double getCorrectnessScore() {
		return correctnessScore;
	}
	
	/*
	 * Called by Constructor
	 * Calculates total score using NAMED_CONSTANTS as multipliers for the weight of each value
	 * @return calculated score
	 */
	private double calculateScore() {
		double score = 0;
		score += (documentationScore * DOCUMENTATION_MULTIPLIER);
	    score += (standardsScore * STANDARDS_MULTIPLIER);
	    score += (correctnessScore * CORRECTNESS_MULTIPLIER);
	    return score;
	}
}
