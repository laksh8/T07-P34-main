package com.technova.model;

/**
 * Represents a professional group registration covering company delegates.
 *
 * @author Laksh Sham Davale
 * @version 1.0
 * @concept Inheritance: extends Participant to inherit registration tracking and fee calculation flow.
 */
public class ProfessionalParticipant extends Participant {

    private int companyDelegates;

    /**
     * Creates a professional participant registration after validating delegate count.
     *
     * @param participantName lead participant or contact name
     * @param days number of summit days
     * @param workshops number of paid workshops
     * @param companyDelegates number of company delegates covered (1 to 10 inclusive)
     * @throws IllegalArgumentException if companyDelegates is less than 1 or greater than 10
     * @concept Unchecked exception: throws IllegalArgumentException when delegate count is out of range.
     */
    public ProfessionalParticipant(String participantName, int days, int workshops, int companyDelegates) {
        super(participantName, days, workshops);
        if (companyDelegates < 1 || companyDelegates > 10) {
            throw new IllegalArgumentException("Company delegates must be between 1 and 10");
        }
        this.companyDelegates = companyDelegates;
    }

    /**
     * Returns the number of company delegates covered by this registration.
     *
     * @return number of company delegates
     */
    public int getCompanyDelegates() {
        return companyDelegates;
    }

    /**
     * Calculates professional pass fee across all company delegates.
     *
     * @param count number of summit days
     * @return total pass fee for all delegates
     * @concept Method overriding: applies tiered day pricing multiplied by companyDelegates.
     */
    @Override
    public double calculatePassFee(int count) {
        return (1500.00 + ((count - 1) * 1000.00)) * companyDelegates;
    }

    /**
     * Returns professional workshop fee of 600.0 per workshop.
     *
     * @return workshop fee for professionals
     * @concept Method overriding: supplies professional workshop rate.
     */
    @Override
    public double getWorkshopFee() {
        return 600.0;
    }

    /**
     * Returns the participant type as Professional.
     *
     * @return "Professional"
     * @concept Method overriding: returns professional type label.
     */
    @Override
    public String getParticipantType() {
        return "Professional";
    }
}
