package models.pd;

import domain.Drug;

/* Base class for pharmacodynamic (PD) effect models (CEP Section 7) */
public abstract class PharmacodynamicModel {
    /* Calculates biological effect E(C) from concentration C and drug constants */
    public abstract double calculateEffect(double conc, Drug drug);
}