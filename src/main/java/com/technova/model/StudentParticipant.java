package com.technova.model;

/**
 * Represents a student participant in Technova Summit.
 *
 * @author Laksh Sham Davale
 * @version 1.0
 * @concept Inheritance: extends Participant to reuse common registration and billing logic.
 */
public class StudentParticipant extends Participant {

    /**
     * Creates a student participant registration.
     *
     * @param participantName student name
     * @param days number of summit days
     * @param workshops number of paid workshops
     */
    public StudentParticipant(String participantName, int days, int workshops) {
        super(participantName, days, workshops);
    }

    /**
     * Calculates student pass fee at 400.00 per day.
     *
     * @param count number of days
     * @return student pass fee
     * @concept Method overriding: provides student-specific pass fee calculation.
     */
    @Override
    public double calculatePassFee(int count) {
        return count * 400.00;
    }

    /**
     * Returns student workshop fee of 250.0 per workshop.
     *
     * @return workshop fee for students
     * @concept Method overriding: supplies student workshop rate.
     */
    @Override
    public double getWorkshopFee() {
        return 250.0;
    }

    /**
     * Returns the participant type as Student.
     *
     * @return "Student"
     * @concept Method overriding: returns student type label.
     */
    @Override
    public String getParticipantType() {
        return "Student";
    }
}
