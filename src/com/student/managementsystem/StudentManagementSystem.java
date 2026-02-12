package com.student.managementsystem;

import java.util.Scanner;

public class StudentManagementSystem {
	public static String[] studentName = new String[100];
	public static int[] studentAge = new int[100];
	public static double[] marksObtainedInEnglish = new double[100];
	public static double[] marksObtainedInScience = new double[100];
	public static double[] marksObtainedInMaths = new double[100];
	public static String[] studentGrade = new String[100];
	public static int[] studentRollNumber = new int[100];
	public static int index = 0;
	public static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		while (true) {
			int options;

			System.out.println(" 1. Enter the student details");
			System.out.println("2. print student details");
			System.out.println("3. print  all student details");
			System.out.println("4. exit from the system");
			System.out.println("select an option [1-4]");
			options = sc.nextInt();
			switch (options) {
			case 1:
				addStudentDetails();
				break;
			case 2:
				printStudentDetails();
				break;
			case 3:
				printAllStudentDetails();
				break;
			case 4:
				exitApplication();
				break;
			default:
				System.out.println("Invalid option!");
			}

		}
	}

	private static void exitApplication() {
		System.out.println("exit app..............");
		System.exit(0);
	}

	private static void printAllStudentDetails() {
		System.out.println("print all student");
		for (int i = 0; i <index; i++) {
			System.out.println(" ======================");
			System.out.println(" student name : " + studentName[i]);
			System.out.println("student age :" + studentAge[i]);

			System.out.println("marks obtained ");
			System.out.println("marks in english:" + marksObtainedInEnglish[i]);
			System.out.println("marks in maths:" + marksObtainedInMaths[i]);
			System.out.println("marks in science: " + marksObtainedInScience[i]);
			System.out.println("student roll number: " + studentRollNumber[i]);
			System.out.println("student grade: " + studentGrade[i]);
			System.out.println(" ======================");
		}

	}

	private static void printStudentDetails() {
		System.out.println("printstudentdetails");
		System.out.println(" Enter the index");
		int userIndex = sc.nextInt();
		System.out.println(" student name : " + studentName[userIndex]);
		System.out.println("student age :" + studentAge[userIndex]);
		System.out.println("marks in english:" + marksObtainedInEnglish[userIndex]);
		System.out.println("marks in maths:" + marksObtainedInMaths[userIndex]);
		System.out.println("marks in science: " + marksObtainedInScience[userIndex]);
		System.out.println("student roll number: " + studentRollNumber[userIndex]);
		System.out.println("student grade: " + studentGrade[userIndex]);

	}

	private static void addStudentDetails() {
		// Enter the student details
		System.out.println("Student Management system");

		System.out.println("Enter the student name: ");
		studentName[index] = sc.nextLine();

		System.out.println("Enter the student Age: ");
		studentAge[index] = sc.nextInt();

		System.out.println("marksobtained in english: ");
		marksObtainedInEnglish[index] = sc.nextDouble();

		System.out.println("marksobtained in Maths: ");
		marksObtainedInMaths[index] = sc.nextDouble();

		System.out.println("marksobtained in science: ");
		marksObtainedInScience[index] = sc.nextDouble();

		System.out.println("Enter the student rollnumber: ");
		studentRollNumber[index] = sc.nextInt();
		double totalMarksObtained = marksObtainedInEnglish[index] + marksObtainedInMaths[index]
				+ marksObtainedInScience[index];
		double percntage = totalMarksObtained / 3;
		if (percntage >= 95) {
			studentGrade[index] = "A+";
		} else if (percntage >= 90) {
			studentGrade[index] = "A";
		} else if (percntage >= 80) {
			studentGrade[index] = "B";
		} else if (percntage >= 70) {
			studentGrade[index] = "C";
		} else if (percntage >= 60) {
			studentGrade[index] = "D";
		} else {
			studentGrade[index] = "F";
		}
		index = index + 1;

		System.out.println("Student information saved successfully");

	}

}
