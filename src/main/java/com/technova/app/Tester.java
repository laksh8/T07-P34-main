package com.technova.app;

import com.technova.exception.InvalidParticipantException;
import com.technova.model.Participant;
import com.technova.model.ProfessionalParticipant;
import com.technova.model.StudentParticipant;
import java.util.Locale;

/**
 * Demonstrates polymorphic participant registrations, fee calculations, and exception handling.
 *
 * @author Laksh Sham Davale
 * @version 1.0
 * @concept Runtime polymorphism: invokes overridden pass fee, workshop fee, and type methods through Participant references at runtime.
 * @concept Exception handling: catches checked InvalidParticipantException and unchecked IllegalArgumentException.
 */
public class Tester {

    /**
     * Runs sample registration scenarios and prints outputs or error messages.
     *
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        Participant firstStudent = null;
        try {
            firstStudent = new StudentParticipant("Harsha Vardhan", 2, 1);
            firstStudent.displayRegistration();
        } catch (InvalidParticipantException e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println("----------");

        try {
            Participant professional = new ProfessionalParticipant("Nalini Rao", 3, 2, 4);
            professional.displayRegistration();
        } catch (InvalidParticipantException e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println("----------");

        try {
            Participant invalidParticipant = new StudentParticipant("Rohan Joshi", 5, 1);
            invalidParticipant.calculateFee();
        } catch (InvalidParticipantException e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println("----------");

        try {
            Participant secondStudent = new StudentParticipant("Fathima Begum", 1, 3);
            secondStudent.displayRegistration();
        } catch (InvalidParticipantException e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println("----------");

        if (firstStudent != null) {
            try {
                double earlyFee = firstStudent.calculateFee(true);
                System.out.println("Early Registration Fee (Registration " + firstStudent.getRegistrationId() + "): " + String.format(Locale.US, "%.2f", earlyFee));
            } catch (InvalidParticipantException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}