package models.pd;

import domain.Drug;

/* Emax (Hill) model: E(C) = E0 + (Emax * C^gamma) / (EC50^gamma + C^gamma) (CEP Section 7.1) */
public class EMaxModel extends PharmacodynamicModel {
    /* Uses baseline E0, max additional effect Emax, EC50, and Hill slope gamma */
    public double calculateEffect(double conc, Drug drug) {
        if (drug == null) {
            return 0.0;
        }
        if (conc <= 0.0) {
            return drug.e0;
        }
        double cGamma = Math.pow(conc, drug.gamma);
        double ecGamma = Math.pow(drug.ec50, drug.gamma);
        return drug.e0 + (drug.eMax * cGamma) / (ecGamma + cGamma);
    }
}