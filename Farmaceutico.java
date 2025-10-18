
public class Farmaceutico extends TrabajadorMedico {
    private int limitePrescripciones;
    private boolean licenciaSustancias;

    public Farmaceutico(int idEmpleado, String nombreCompleto, String departamento,
                        int aniosExperiencia, double salarioBase,
                        int limitePrescripciones, boolean licenciaSustancias) {
        super(idEmpleado, nombreCompleto, departamento, aniosExperiencia, salarioBase);
        this.limitePrescripciones = limitePrescripciones;
        this.licenciaSustancias = licenciaSustancias;
    }

    public int getLimitePrescripciones() { return limitePrescripciones; }
    public boolean hasLicenciaSustancias() { return licenciaSustancias; }

    @Override
    public double calcularSalario() {
        return salarioBase + (licenciaSustancias ? 150 : 0) + limitePrescripciones * 0.5;
    }

    @Override
    public String toString() {
        return "Farmaceutico - " + super.toString() +
               String.format(" - LímitePresc: %d - Licencia: %b", limitePrescripciones, licenciaSustancias);
    }
}
