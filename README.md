# Virtual Patient Pharmacokinetics and Dosing Simulator

A Java project for simulating drug concentration and pharmacological effects in virtual patients.

> **Project status:** This repository is an empty starter structure. The folders are created, but Java source files have not been implemented yet.

## 1. Project folder structure

```text
VirtualPatientSimulator/
│
├── src/
│   ├── app/
│   │   └── Main.java
│   ├── domain/
│   │   ├── Drug.java
│   │   └── Patient.java
│   ├── dosing/
│   │   ├── AdministrationRoute.java
│   │   └── DosingRegimen.java
│   ├── population/
│   │   └── PopulationGenerator.java
│   ├── models/
│   │   ├── pk/
│   │   │   ├── CompartmentModel.java
│   │   │   ├── OneCompartmentModel.java
│   │   │   ├── TwoCompartmentModel.java
│   │   │   └── OralTwoCompartmentModel.java
│   │   └── pd/
│   │       ├── PharmacodynamicModel.java
│   │       ├── EMaxModel.java
│   │       ├── LinearPDModel.java
│   │       └── EffectSiteModel.java
│   ├── numerical/
│   │   ├── ODESolver.java
│   │   ├── EulerSolver.java
│   │   ├── RK4Solver.java
│   │   ├── RK45Solver.java
│   │   └── SolverStepResult.java
│   ├── simulation/
│   │   ├── ODESystem.java
│   │   ├── CombinedODESystem.java
│   │   └── SimulatorEngine.java
│   ├── results/
│   │   └── SimulationResult.java
│   ├── analysis/
│   │   ├── PKAnalyzer.java
│   │   └── DoseOptimizer.java
│   ├── validation/
│   │   ├── InputValidator.java
│   │   └── ValidationResult.java
│   ├── io/
│   │   └── FileExporter.java
│   └── ui/
│       ├── SimulatorGUI.java
│       └── SimulationController.java
│
├── test/
│   ├── TestDrug.java
│   ├── TestPatient.java
│   ├── TestModels.java
│   ├── TestSolvers.java
│   └── TestSimulation.java
│
├── data/
├── output/
│   ├── graphs/
│   ├── time-series/
│   ├── patient-metrics/
│   └── reports/
│
└── README.md
```

The `.gitkeep` files are only there so Git/ZIP preserves the empty folders. Remove them as you add actual files.

## 2. UML class diagram

The diagram below is the team's proposed master class diagram. It combines the original class skeleton with the additional helper classes discussed during planning.

```mermaid
classDiagram
direction TB

class Main {
    +main(String[] args) void
}

class Drug {
    -double f
    -double ka
    -double clStd
    -double vStd
    -double k12
    -double k21
    -double cLow
    -double cHigh
    -double cTarget
    -double e0
    -double eMax
    -double ec50
    -double gamma
    -double ke0
    -double slope
    +isValid() boolean
}

class Patient {
    -double weight
    -double cl
    -double v
    -double kel
    +calculateAllometric(Drug d) void
    +applyPopulationDeviations(Drug d, double etaCl, double etaV) void
}

class PopulationGenerator {
    -int seed
    -int count
    -double meanWeight
    -double stdWeight
    -double omegaCl
    -double omegaV
    +generatePatients(Drug d) List~Patient~
}

class DosingRegimen {
    -AdministrationRoute route
    -double dose
    -double tau
    -int numDoses
    -double infusionDuration
    -double loadingDose
    -double followupDuration
    +getInputRate(double t) double
    +getBolusOrOralDoseAt(double t) double
    +getEndTime() double
}

class AdministrationRoute {
    <<enumeration>>
    IV_BOLUS
    IV_INFUSION
    ORAL
}

class CompartmentModel {
    <<abstract>>
    +computeDerivatives(double t, double[] state, Patient p, Drug d, DosingRegimen reg) double[]
    +getPlasmaConcentration(double[] state, Patient p) double
}

class OneCompartmentModel {
    +computeDerivatives(double t, double[] state, Patient p, Drug d, DosingRegimen reg) double[]
    +getPlasmaConcentration(double[] state, Patient p) double
}

class TwoCompartmentModel {
    +computeDerivatives(double t, double[] state, Patient p, Drug d, DosingRegimen reg) double[]
    +getPlasmaConcentration(double[] state, Patient p) double
}

class OralTwoCompartmentModel {
    +computeDerivatives(double t, double[] state, Patient p, Drug d, DosingRegimen reg) double[]
    +getPlasmaConcentration(double[] state, Patient p) double
}

class ODESystem {
    <<interface>>
    +computeDerivatives(double t, double[] state) double[]
}

class CombinedODESystem {
    -CompartmentModel compartmentModel
    -EffectSiteModel effectSiteModel
    +computeDerivatives(double t, double[] state) double[]
}

class ODESolver {
    <<abstract>>
    +step(ODESystem system, double t, double[] state, double h) SolverStepResult
}

class EulerSolver {
    -double h
    +step(ODESystem system, double t, double[] state, double h) SolverStepResult
}

class RK4Solver {
    -double h
    +step(ODESystem system, double t, double[] state, double h) SolverStepResult
}

class RK45Solver {
    -double tol
    -double hMin
    -double hMax
    -double currentH
    +step(ODESystem system, double t, double[] state, double h) SolverStepResult
}

class SolverStepResult {
    +double[] nextState
    +double nextStepSize
    +boolean accepted
}

class PharmacodynamicModel {
    <<abstract>>
    +calculateEffect(double concentration, Drug d) double
}

class EMaxModel {
    +calculateEffect(double concentration, Drug d) double
}

class LinearPDModel {
    +calculateEffect(double concentration, Drug d) double
}

class EffectSiteModel {
    +computeDerivative(double concentration, double effectSiteConcentration, Drug d) double
}

class SimulationResult {
    +List~Double~ times
    +List~double[]~ states
    +List~Double~ concentrations
    +List~Double~ effectSiteConcentrations
    +List~Double~ effects
    +double cMax
    +double tMax
    +double auc
    +double halfLife
    +double accumulationRatio
    +double timeSubtherapeutic
    +double timeInWindow
    +double timeToxic
    +double avgSteadyStateConc
}

class SimulatorEngine {
    +runSingle(Patient p, Drug d, DosingRegimen reg, CompartmentModel model, ODESolver solver, PharmacodynamicModel pdModel, boolean delayedEffect) SimulationResult
    +runPopulation(List~Patient~ patients, Drug d, DosingRegimen reg, CompartmentModel model, ODESolver solver, PharmacodynamicModel pdModel, boolean delayedEffect) List~SimulationResult~
}

class PKAnalyzer {
    +analyze(SimulationResult res, Patient p, Drug d, DosingRegimen reg) SimulationResult
    +calculateAUC(List times, List concentrations) double
    +calculateHalfLife(List times, List concentrations, double tLast) double
    +calculateWindowTimes(SimulationResult res, Drug d) void
}

class DoseOptimizer {
    +findSuitableDose(double minDose, double maxDose, double step) double
}

class InputValidator {
    +validateAll(Drug d, Patient p, DosingRegimen reg, String modelType, ODESolver solver) ValidationResult
}

class ValidationResult {
    +boolean valid
    +List~String~ errors
}

class FileExporter {
    +saveTimeSeries(String filePath, SimulationResult res) void
    +savePatientMetrics(String filePath, List patients, List results) void
    +saveSummaryReport(String filePath, String reportText) void
}

class SimulationController {
    +validateInputs() ValidationResult
    +runSimulation() void
    +analyzeResults() void
    +exportResults() void
}

class SimulatorGUI {
    +display() void
    +plotConcentration(SimulationResult res, Drug d, DosingRegimen reg) void
    +plotEffect(SimulationResult res, boolean showEffectSite) void
    +compareSolvers() void
    +exportResults() void
}

CompartmentModel <|-- OneCompartmentModel
CompartmentModel <|-- TwoCompartmentModel
CompartmentModel <|-- OralTwoCompartmentModel

ODESolver <|-- EulerSolver
ODESolver <|-- RK4Solver
ODESolver <|-- RK45Solver

PharmacodynamicModel <|-- EMaxModel
PharmacodynamicModel <|-- LinearPDModel

ODESystem <|.. CombinedODESystem
CombinedODESystem --> CompartmentModel
CombinedODESystem --> EffectSiteModel

DosingRegimen --> AdministrationRoute
Patient --> Drug : uses
PopulationGenerator --> Patient : creates
PopulationGenerator --> Drug : uses

CompartmentModel --> Patient : uses
CompartmentModel --> Drug : uses
CompartmentModel --> DosingRegimen : uses

ODESolver --> ODESystem : solves
SimulatorEngine --> ODESolver
SimulatorEngine --> CompartmentModel
SimulatorEngine --> PharmacodynamicModel
SimulatorEngine --> SimulationResult
SimulatorEngine --> Patient
SimulatorEngine --> Drug
SimulatorEngine --> DosingRegimen

PKAnalyzer --> SimulationResult : analyzes
PKAnalyzer --> Patient
PKAnalyzer --> Drug
PKAnalyzer --> DosingRegimen

DoseOptimizer --> SimulatorEngine
DoseOptimizer --> PKAnalyzer

InputValidator --> Drug
InputValidator --> Patient
InputValidator --> DosingRegimen
InputValidator --> ValidationResult

SimulationController --> InputValidator
SimulationController --> SimulatorEngine
SimulationController --> PKAnalyzer
SimulationController --> DoseOptimizer
SimulationController --> FileExporter

SimulatorGUI --> SimulationController
Main --> SimulatorGUI
```

## 3. Work division

The project is divided into three main responsibilities. Each person should implement and test their assigned classes, then integrate them through the agreed method signatures.

### Saad — Mathematical models and numerical solvers

**Assigned folders/files:**
- `src/models/pk/`
- `src/numerical/`
- `src/simulation/ODESystem.java`
- `src/simulation/CombinedODESystem.java`

**Step-by-step tasks:**
1. Implement the abstract `CompartmentModel` class.
2. Implement `OneCompartmentModel`.
3. Implement `TwoCompartmentModel`.
4. Implement `OralTwoCompartmentModel`.
5. Implement the abstract `ODESolver` class.
6. Implement `EulerSolver`.
7. Implement `RK4Solver`.
8. Implement `RK45Solver`, including adaptive step-size control.
9. Implement/coordinate the ODE system interface used by the solvers.
10. Test each model and solver with known inputs and check that the results are sensible.

**Deliverables:** Working compartment equations, numerical solvers, and tests.

### Lameea — Drug, patient, dosing and pharmacodynamics

**Assigned folders/files:**
- `src/domain/`
- `src/dosing/`
- `src/population/`
- `src/models/pd/`
- `src/validation/`

**Step-by-step tasks:**
1. Implement `Drug` and its validation.
2. Implement `Patient`.
3. Implement allometric calculations for clearance, volume and elimination.
4. Implement `AdministrationRoute`.
5. Implement `DosingRegimen`.
6. Handle IV bolus, IV infusion and oral dosing schedules.
7. Implement loading-dose and follow-up timing.
8. Implement `PopulationGenerator`.
9. Ensure population generation is reproducible using the supplied random seed.
10. Implement `PharmacodynamicModel`.
11. Implement `EMaxModel` and `LinearPDModel`.
12. Implement `EffectSiteModel`.
13. Implement `InputValidator` and `ValidationResult`.
14. Test drug, patient, dosing, population and pharmacodynamic calculations.

**Deliverables:** Working drug and patient data classes, dosing schedules, population generation, pharmacodynamic models and input validation.

### Salman — Simulation, analysis, GUI and exports

**Assigned folders/files:**
- `src/simulation/SimulatorEngine.java`
- `src/results/`
- `src/analysis/`
- `src/io/`
- `src/ui/`
- `src/app/`

**Step-by-step tasks:**
1. Implement `SimulationResult`.
2. Build the `SimulatorEngine` structure.
3. Implement single-patient simulation.
4. Implement population simulation.
5. Integrate dosing events at the correct simulation times.
6. Implement `PKAnalyzer`.
7. Calculate Cmax, Tmax, AUC, half-life and accumulation ratio.
8. Calculate time below, inside and above the therapeutic window.
9. Implement `DoseOptimizer` using an agreed optimization criterion.
10. Implement `FileExporter`.
11. Build the `SimulatorGUI`.
12. Add concentration-time graphs.
13. Add effect-time graphs.
14. Implement solver comparison.
15. Add export functionality.
16. Implement `Main` and integrate the application.

**Deliverables:** Working simulation engine, analysis, dose optimization, GUI, graphs and exported results.

### Shared responsibilities

- Everyone writes tests for their own classes.
- Everyone follows the agreed method signatures and units.
- All three members review integration changes.
- The team tests the complete application together.

## 4. Recommended development order

1. **Agree on interfaces:** Confirm class names, constructors, method signatures, parameter types and units.
2. **Build foundations:** Implement Drug, Patient, DosingRegimen, CompartmentModel and SimulationResult.
3. **Build mathematical components:** Implement the three compartment models and three numerical solvers.
4. **Add pharmacodynamics and population:** Implement Emax, linear PD, effect-site delay and virtual patient generation.
5. **Connect the engine:** Run single-patient simulations first, then population simulations.
6. **Add analysis:** Calculate PK metrics, therapeutic-window times and dose-search results.
7. **Build the GUI:** Add inputs, graphs, solver comparison and result displays.
8. **Add exports:** Save time series, patient metrics and summary reports.
9. **Integration testing:** Test all routes, models, solvers and simulation modes together.

## 5. Important implementation notes

- Use consistent units throughout the application (for example, hours, mg, L and mg/L).
- IV bolus and oral doses are discrete dosing events; IV infusion is a continuous input over its infusion duration.
- RK45 must implement adaptive step-size control, not simply reuse RK4 under a different name.
- Delayed-effect simulations must include the effect-site concentration differential equation.
- Use the same random seed to reproduce population-generation results.
- Agree on the dose-optimization objective before implementing `DoseOptimizer`.
- The UML is a proposed design. Confirm the method signatures and class responsibilities as a team before implementation.

## 6. Git collaboration

Recommended workflow:

1. Keep one shared repository for the whole project.
2. Agree on interfaces before members work independently.
3. Each member works on same branch master.
5. Resolve integration issues together rather than independently changing shared interfaces.
