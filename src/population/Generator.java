package population;
import domain.Drug;
import domain.Patient;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Generator {
	int seed;
    int count;
    double meanWeight;
    double stdWeight;
    double omegaCl;
    double omegaV;

    // Sets population settings for generating virtual patients
    public Generator(int seed, int count, double meanWeight, double stdWeight, double omegaCl, double omegaV) {
        this.seed = seed;
        this.count = count;
        this.meanWeight = meanWeight;
        this.stdWeight = stdWeight;
        this.omegaCl = omegaCl;
        this.omegaV = omegaV;
    }

    List<Patient> generatePatients(Drug d) {
    	List<Patient> list = new ArrayList<>();
        Random rng = new Random(seed); // Same seed always makes the same group of patients

        for (int i = 0; i < count; i++) {
            double wt;
            // Keep picking a weight until it is between 40 kg and 150 kg
            do {
                double z1 = rng.nextGaussian();
                wt = meanWeight + stdWeight * z1;
            } while (wt < 40.0 || wt > 150.0);

            double z2 = rng.nextGaussian();
            double z3 = rng.nextGaussian();
            double etaCl = omegaCl * z2;
            double etaV = omegaV * z3;

            Patient p = new Patient(wt);
            p.applyPopulationDeviations(d, etaCl, etaV);
            list.add(p);
        }
        return list;    }
}
