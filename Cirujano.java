
public class Cirujano extends TrabajadorMedico {
    private String tiposOperacion;
    private int horasCirugia;
    private double bonoRiesgo;

    public Cirujano(int idEmpleado, String nombreCompleto, String departamento,
                    int aniosExperiencia, double salarioBase,
                    String tiposOperacion, int horasCirugia, double bonoRiesgo) {
        super(idEmpleado, nombreCompleto, departamento, aniosExperiencia, salarioBase);
        this.tiposOperacion = tiposOperacion;
        this.horasCirugia = horasCirugia;
        this.bonoRiesgo = bonoRiesgo;
    }

    public String getTiposOperacion() { return tiposOperacion; }
    public int getHorasCirugia() { return horasCirugia; }
    public double getBonoRiesgo() { return bonoRiesgo; }

    @Override
    public double calcularSalario() {
       
        return salarioBase + horasCirugia * 50.0 + bonoRiesgo;
    }

    @Override
    public String toString() {
        return "Cirujano - " + super.toString() +
               String.format(" - Oper: %s - HorasCirugía: %d - Bono: %.2f",
                       tiposOperacion, horasCirugia, bonoRiesgo);
    }
}
