package domain;

public class Patient {
	double weight;
    double cl;
    double v;
    double kel;
    
    public Patient(double weight) {
        this.weight = weight;
    }

    public void calculateAllometric(Drug d) {
    	cl = d.clStd * Math.pow((weight/70), 0.75);
    	v = d.vStd*(weight/70);
    	kel=cl/v;
    }
    public void applyPopulationDeviations(Drug d, double etaCl, double etaV) {
    	this.cl = d.clStd * Math.pow(this.weight / 70.0, 0.75) * Math.exp(etaCl);
        this.v = d.vStd * (this.weight / 70.0) * Math.exp(etaV);
        this.kel = this.cl / this.v;
    }
}
