package models.pd;

import domain.Drug;

/* Linear PD model: E(C) = E0 + SLOPE * C (CEP Section 7.2) */
public class LinearPDModel extends PharmacodynamicModel {
    /* Uses baseline effect E0 and proportionality constant SLOPE */
    public double calculateEffect(double conc, Drug drug) {
        if (drug == null) {
            return 0.0;
        }
        return drug.e0 + drug.slope * conc;
    }
}