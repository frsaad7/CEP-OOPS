package domain;

public class Drug {
	double f;
    double ka;
    double clStd;
    double vStd;
    double k12;
    double k21;
    double cLow;
    double cHigh;
    double cTarget;
    public double e0;
    public double eMax;
    public double ec50;
    public double gamma;
    public double ke0;
    public double slope;
   public Drug() {
	   f=0;
	   ka=0;
	   clStd=0;
	   vStd=0;
	   k12=0;
	   k21=0;
	   cLow=0;
	   cHigh=0;
	   cTarget=0;
	   e0=0;
	   eMax=0;
	   ec50=0;
	   gamma=0;
	   ke0=0;
	   slope=0;
   }
   public Drug(double f, double ka, double clStd, double vStd, double k12, double k21, double cLow, double cHigh, double cTarget, double e0, double eMax, double ec50, double gamma, double ke0, double slope) {
   this.f = f;
   this.ka = ka;
   this.clStd = clStd;
   this.vStd = vStd;
   this.k12 = k12;
   this.k21 = k21;
   this.cLow = cLow;
   this.cHigh = cHigh;
   this.cTarget = cTarget;
   this.e0 = e0;
   this.eMax = eMax;
   this.ec50 = ec50;
   this.gamma = gamma;
   this.ke0 = ke0;
   this.slope = slope;
}
boolean isValid() {
    if (f < 0 || f > 1) {
        System.out.println("Invalid f: must be between 0 and 1.");
        return false;
    }
    if (ka <= 0 || clStd <= 0 || vStd <= 0 || k12 < 0 || k21 < 0 || ec50 <= 0) {
        System.out.println("Invalid rate/clearance/volume/EC50 constant.");
        return false;
    }
    if (cLow < 0 || cLow >= cHigh) {
        System.out.println("Invalid therapeutic window: need 0 <= cLow < cHigh.");
        return false;
    }
    return true;
}

}
