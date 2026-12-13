package models.pd;

import domain.Drug;

//Delayed effect-site model: dCe/dt = ke0 * (C - Ce), Ce(0) = 0 (CEP Section 7.3)
public class EffectSiteModel {
    public double ce;

    //Starts effect-site concentration Ce at 0 mg/L at t = 0 */
    public EffectSiteModel() {
        this.ce = 0.0;
    }

    //Rate of change of effect-site concentration Ce driven by plasma concentration C
    public double computeDerivative(double plasmaConc, double effectSiteConc, Drug drug) {
        if (drug == null) {
            return 0.0;
        }
        return drug.ke0 * (plasmaConc - effectSiteConc);
    }

    //Computes effect using effect-site concentration Ce instead of plasma C
    public double calculateDelayedEffect(double effectSiteConc, PharmacodynamicModel pdModel, Drug drug) {
        if (pdModel == null) {
            return 0.0;
        }
        return pdModel.calculateEffect(effectSiteConc, drug);
    }
}