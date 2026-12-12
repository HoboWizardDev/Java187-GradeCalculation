// CREATE DATE: 11/19/2026
// PURPOSE: Accepts program grades and a final exam grade as user input. Calculates averages and displays them in a final report. 
// AUTHOR: College, Hobo Wizard

package college.hobowizard.gradecalculation;
import java.util.ArrayList;
import java.util.Scanner;

public class GradeCalculator {
	
	public static int MIN_GRADE_VALUE = 0;
	public static int MAX_GRADE_VALUE = 100;
	
	public static double PROGRAM_PERCENT = 0.75;
	public static double EXAM_PERCENT = 0.25;

	public static void main(String[] args) {
		ArrayList<ProgramAssignment> programs = new ArrayList<>();
		FinalExam exam;
		
		Scanner input = new Scanner(System.in);
		
		System.out.print("Student Name: ");
		String studentName = input.next();
		
		char moreGrades = askMorePrograms(input);
		while (moreGrades == 'Y') {
			programs.add(createProgramActivity(input));
			moreGrades = askMorePrograms(input);
		}
		
		exam = createFinalExam(input);
		displayReport(programs, exam, studentName);
	}
	
	/*
	 * @param Scanner object
	 * Ensures the user types either a 'Y' or an 'N'
	 * @return validated input
	 */
	public static char askMorePrograms(Scanner input) {
		System.out.print("Enter a program grade?[Y/N] ");
		char moreGrades = input.next().toUpperCase().charAt(0);
		while (moreGrades != 'Y' && moreGrades != 'N') {
			System.out.printf("%c is not a valid response. ", moreGrades);
			System.out.print(" Enter a program grade?[Y/N] ");
			moreGrades = input.next().toUpperCase().charAt(0);
		}
		return moreGrades;
	}

	/*
	 * @param Scanner object
	 * Prompts user for three values between two NAMED_CONSTANTS, calling getValidatedGrade to do so
	 * Creates a new ProgramAssignment object named program, using user given values as parameter input
	 * @return program
	 */
	public static ProgramAssignment createProgramActivity(Scanner input) {
		System.out.print("Enter Documentation grade: ");
		int docGrade = getValidatedGrade(input);
		
		System.out.print("Enter Standards grade: ");
		int standardsGrade = getValidatedGrade(input);
		
		System.out.print("Enter Correctness grade: ");
		int correctnessGrade = getValidatedGrade(input);
		
		ProgramAssignment program = new ProgramAssignment(docGrade, standardsGrade, correctnessGrade);
		return program;
	}
	
	/*
	 * @parem Scanner object
	 * Used by createProgramActivity() to ensure user input is between two NAMED_CONSTANTS
	 * @return validated grade
	 */
	private static int getValidatedGrade(Scanner input) {
		int grade = -99;
		while (grade < MIN_GRADE_VALUE || grade > MAX_GRADE_VALUE) {
			grade = input.nextInt();
			if (grade < MIN_GRADE_VALUE || grade > MAX_GRADE_VALUE) {
				System.out.printf("Error. %d is not a valid value. Range [%d-%d] ", grade, MIN_GRADE_VALUE, MAX_GRADE_VALUE);
			}
		}
		return grade;
	}

	/*
	 * @param Scanner object
	 * Prompts user for total exam questions. Ensured to be greater than 0 by getValidatedQuestionCount()
	 * Prompts user for questions missed. Ensured to be between 0 & total exam questions by getValidatedQuestionsMissed()
	 * Creates a new FinalExam object named exam, using user given values as parameter input
	 * @return exam
	 */
	public static FinalExam createFinalExam(Scanner input) {
		System.out.print("Enter number of questions: ");
		int totalQuestions = getValidatedQuestionCount(input);
		System.out.print("Enter number missed: ");
		int missedQuestions = getValidatedQuestionsMissed(input, totalQuestions);
		
		FinalExam examGrade = new FinalExam(totalQuestions, missedQuestions);
		return examGrade;
	}
	
	/*
	 * @param Scanner object
	 * Used by createFinalExam() to get a user inputed value greater than 0
	 * @return validated number of questions
	 */
	private static int getValidatedQuestionCount(Scanner input) {
		int questions = -99;
		while (questions < 1) {
			questions = input.nextInt();
			if (questions < 1) {
				System.out.printf("Error. %d is not a valid value. Value must be higher than 0. ", questions);
			}
		}
		return questions;
	}
	
	/*
	 * @param Scanner object
	 * @param int number of total questions
	 * Used by createFinalExam() to get a user inputed value between 0 and total questions
	 * @return validated number of questions missed
	 */
	private static int getValidatedQuestionsMissed(Scanner input, int questions) {
		int missed = -99;
		while (missed < 0 || missed > questions) {
			missed = input.nextInt();
			if (missed < 0 || missed > questions) {
				System.out.printf("Error. %d is not a valid value. Range [0-%d] ", missed, questions);
			}
		}
		return missed;
	}

	/*
	 * @param ArrayList<ProgramAssignment> all inputed programs
	 * @param FinalExam exam
	 * @param String student name
	 * Displays student name in a report header
	 * Calls displayProgramGrades(), using program list as parameter input
	 * Calls displayExamInformation(), using final exam as parameter input
	 * Calls displayFinalGrade(), using the result of calculateProgramAverage() & exam as paramter input
	 */
	private static void displayReport(ArrayList<ProgramAssignment> programs, FinalExam exam, String name) {
		System.out.println("");	
		System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");	
		System.out.printf("Here are the grades for %s\n", name);
		displayProgramGrades(programs);
		displayExamInformation(exam);
		displayFinalGrade(calculateProgramAverage(programs), exam);
	}
	
	/*
	 * @param ArrayList<ProgramAssignment> all inputed programs
	 * Displays column headers
	 * Loops through given program list and displays details and grade of the program
	 * Displays average grade for all programs given
	 */
	private static void displayProgramGrades(ArrayList<ProgramAssignment> programs) {
		System.out.println("Program Assignments:");
		System.out.printf("%-16s%-8s%8s\n", "Program", "Score", "Grade");
		
		for (int i = 0; i < programs.size(); i++) {
			int index = i + 1;
			double grade = programs.get(i).getScore();
			char letter = programs.get(i).getGrade();	
			System.out.printf("%-16d%-8.1f%8s\n", index, grade, letter);
		}
		
		double averageGrade = calculateProgramAverage(programs);
		char averageLetter = programs.get(0).getGrade(averageGrade);
		System.out.printf("%-16s%-8.1f%8s\n", "Average", averageGrade, averageLetter);
		System.out.println("");
	}

	/*
	 * @param FinalExam exam
	 * Displays column header
	 * Displays grade for final exam
	 */
	private static void displayExamInformation(FinalExam exam) {
		String missed = exam.getNumMissed() + "/" + exam.getNumQuestions();
		double score = exam.getScore();
		char letter = exam.getGrade();
		
		System.out.println("Final Exam Results:");
		System.out.printf("%-16s%-8s%8s\n", "Missed", "Score", "Grade");
		System.out.printf("%-16s%-8.1f%8s\n", missed, score, letter);
		System.out.println("");
	}
	
	/*
	 * @param double overall average for all programs
	 * @param FinalExam exam
	 * Calculates class average using given program average and final exam score
	 * Displays final grade for the entire class
	 */
	private static void displayFinalGrade(double progAvg, FinalExam exam) {
		double grade = (progAvg * PROGRAM_PERCENT) + (exam.getScore() * EXAM_PERCENT);
		
		System.out.println("Overall Course Grade:");
		System.out.printf("%-16.1f%-8s\n", grade, exam.getGrade(grade));
		System.out.println("");
	}
	
	/*
	 * @param ArrayList<ProgramAssignment> all inputed programs
	 * Loops through programs and calculates the average grade for all programs
	 * @return average program grade
	 */
	private static double calculateProgramAverage(ArrayList<ProgramAssignment> programs) {
		double grade = 0;
		for (int i = 0; i < programs.size(); i++) {
			grade += programs.get(i).getScore();
		}
		grade /= programs.size();
		return grade;
	}
}
