package com.technova.contract;

import com.technova.exception.InvalidParticipantException;

/**
 * Defines common summit fee constants and the fee calculation contract.
 *
 * @author Laksh Sham Davale
 * @version 1.0
 * @concept Interface: declares shared constants and calculateFee contract for participant types.
 */
public interface EventCharges {

    /** Goods and Services Tax rate applied to registration subtotals. */
    double GST = 0.18;

    /** Fixed conference kit fee per registration in rupees. */
    double KIT_FEE = 200.0;

    /** Total number of days in the Technova Summit. */
    int EVENT_DAYS = 3;

    /** Maximum number of paid workshops allowed per registration. */
    int MAX_WORKSHOPS = 4;

    /** Discount rate applied for early registration in decimal form. */
    double EARLY_DISCOUNT = 0.15;

    /**
     * Calculates the total registration fee including applicable taxes.
     *
     * @return total calculated registration fee
     * @throws InvalidParticipantException if registration inputs fail validation rules
     */
    double calculateFee() throws InvalidParticipantException;
}
