package dosing;

// Stores dosing schedule, loading dose, infusion time, and follow-up settings
public class DosingRegimen {
    public AdministrationRoute route;
    public double dose;
    public double tau;
    public int numDoses;
    public double infusionDuration;
    public double loadingDose;
    public double followupDuration;
    public double targetConcentration;

    // Default constructor
    public DosingRegimen() {
        this.route = AdministrationRoute.IV_BOLUS;
        this.dose = 0.0;
        this.tau = 0.0;
        this.numDoses = 1;
        this.infusionDuration = 0.0;
        this.loadingDose = 0.0;
        this.followupDuration = 0.0;
        this.targetConcentration = 0.0;
    }

    // Parameterized constructor
    public DosingRegimen(AdministrationRoute route, double dose, double tau, int numDoses,
                         double infusionDuration, double loadingDose, double followupDuration,
                         double targetConcentration) {
        this.route = route;
        this.dose = dose;
        this.tau = tau;
        this.numDoses = numDoses;
        this.infusionDuration = infusionDuration;
        this.loadingDose = loadingDose;
        this.followupDuration = followupDuration;
        this.targetConcentration = targetConcentration;
    }

    // Computes loading dose when requested (uses V1 and F when oral)
    public void computeLoadingDose(double v1, double bioavailability) {
        if (targetConcentration <= 0.0 || v1 <= 0.0) {
            return;
        }
        if (route == AdministrationRoute.ORAL) {
            if (bioavailability > 0.0) {
                this.loadingDose = (targetConcentration * v1) / bioavailability;
            }
        } else {
            this.loadingDose = targetConcentration * v1;
        }
    }

    // Returns time of dose k (1-based: k = 1, 2, ..., numDoses)
    public double getDoseTime(int k) {
        return (k - 1) * tau;
    }

    // Returns dose amount at dose index k (1-based); first dose uses loadingDose if > 0
    public double getDoseAmount(int k) {
        if (k == 1 && loadingDose > 0.0) {
            return loadingDose;
        }
        return dose;
    }

    // Returns continuous infusion input rate R_in(t) in mg/h at time t
    public double getInputRate(double t) {
        if (route != AdministrationRoute.IV_INFUSION || infusionDuration <= 0.0) {
            return 0.0;
        }
        double rate = 0.0;
        for (int k = 1; k <= numDoses; k++) {
            double tk = getDoseTime(k);
            if (t >= tk && t < tk + infusionDuration) {
                rate += getDoseAmount(k) / infusionDuration;
            }
        }
        return rate;
    }

    // Returns instantaneous bolus/oral dose added at time t (0.0 if none)
    public double getInstantDoseAt(double t, double eps) {
        if (route == AdministrationRoute.IV_INFUSION) {
            return 0.0;
        }
        double added = 0.0;
        for (int k = 1; k <= numDoses; k++) {
            double tk = getDoseTime(k);
            if (Math.abs(t - tk) <= eps) {
                added += getDoseAmount(k);
            }
        }
        return added;
    }

    // Returns end time t_end of simulation in hours
    public double getEndTime() {
        double lastStart = getDoseTime(numDoses);
        if (route == AdministrationRoute.IV_INFUSION) {
            return lastStart + infusionDuration + followupDuration;
        }
        return lastStart + followupDuration;
    }

    // Returns time of last completed drug input t_last in hours
    public double getLastDoseEndTime() {
        double lastStart = getDoseTime(numDoses);
        if (route == AdministrationRoute.IV_INFUSION) {
            return lastStart + infusionDuration;
        }
        return lastStart;
    }
}