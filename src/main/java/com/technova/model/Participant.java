package com.technova.model;

import com.technova.contract.EventCharges;
import com.technova.exception.InvalidParticipantException;
import java.util.Locale;

/**
 * Abstract base class representing a Technova Summit participant registration.
 *
 * @author Laksh Sham Davale
 * @version 1.0
 * @concept Abstract class: provides shared registration state, validation, and fee workflow with abstract charge methods.
 * @concept Encapsulation: keeps registration fields private and exposes controlled getters.
 * @concept Method overloading: provides calculateFee() and calculateFee(boolean) with different parameter lists.
 */
public abstract class Participant implements EventCharges {

    private int registrationId;
    private String participantName;
    private int days;
    private int workshops;
    private static int counter = 34001;

    /**
     * Initializes a participant registration and assigns the next sequential registration ID.
     *
     * @param participantName name of the registered participant
     * @param days number of summit days attended
     * @param workshops number of paid workshops selected
     */
    public Participant(String participantName, int days, int workshops) {
        this.registrationId = counter++;
        this.participantName = participantName;
        this.days = days;
        this.workshops = workshops;
    }

    /**
     * Returns the auto-generated registration ID.
     *
     * @return registration ID starting from 34001
     */
    public int getRegistrationId() {
        return registrationId;
    }

    /**
     * Returns the participant name.
     *
     * @return participant name
     */
    public String getParticipantName() {
        return participantName;
    }

    /**
     * Returns the number of days attended.
     *
     * @return number of days
     */
    public int getDays() {
        return days;
    }

    /**
     * Returns the number of workshops chosen.
     *
     * @return number of workshops
     */
    public int getWorkshops() {
        return workshops;
    }

    /**
     * Validates days and workshops against summit limits.
     *
     * @throws InvalidParticipantException if days is outside 1..3, workshops is negative, or workshops exceeds 4
     */
    public void validateRegistration() throws InvalidParticipantException {
        if (days < 1 || days > EVENT_DAYS) {
            throw new InvalidParticipantException("Days must be between 1 and 3");
        }
        if (workshops < 0) {
            throw new InvalidParticipantException("Workshops cannot be negative");
        }
        if (workshops > MAX_WORKSHOPS) {
            throw new InvalidParticipantException("Workshops cannot exceed 4");
        }
    }

    /**
     * Validates registration data and calculates total fee including kit fee and GST.
     *
     * @return total fee including GST
     * @throws InvalidParticipantException if registration values are invalid
     */
    @Override
    public double calculateFee() throws InvalidParticipantException {
        validateRegistration();
        double subTotal = calculatePassFee(days) + (workshops * getWorkshopFee()) + KIT_FEE;
        return subTotal + (subTotal * GST);
    }

    /**
     * Calculates registration fee with an optional early registration discount.
     *
     * @param earlyRegistration true to apply the 15% early registration discount, false for standard fee
     * @return final fee after applying early discount if requested
     * @throws InvalidParticipantException if registration values are invalid
     */
    public double calculateFee(boolean earlyRegistration) throws InvalidParticipantException {
        double fee = calculateFee();
        if (earlyRegistration) {
            return fee * (1.0 - EARLY_DISCOUNT);
        }
        return fee;
    }

    /**
     * Validates and calculates fee, then prints formatted registration details.
     *
     * @throws InvalidParticipantException if registration values are invalid before printing
     */
    public void displayRegistration() throws InvalidParticipantException {
        double totalFee = calculateFee();
        System.out.println("Registration Id: " + registrationId);
        System.out.println("Participant Name: " + participantName);
        System.out.println("Participant Type: " + getParticipantType());
        System.out.println("Days: " + days);
        System.out.println("Workshops: " + workshops);
        System.out.println("Total Fee: " + String.format(Locale.US, "%.2f", totalFee));
    }

    /**
     * Calculates the pass fee for the given day count.
     *
     * @param count number of days
     * @return pass fee amount
     */
    public abstract double calculatePassFee(int count);

    /**
     * Returns the single workshop fee for this participant type.
     *
     * @return workshop fee per workshop
     */
    public abstract double getWorkshopFee();

    /**
     * Returns the participant type label.
     *
     * @return participant type name
     */
    public abstract String getParticipantType();
}