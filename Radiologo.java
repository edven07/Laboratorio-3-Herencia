
public class Radiologo extends TrabajadorMedico {
    private String equiposCertificados;
    private double tarifaEstudio;

    public Radiologo(int idEmpleado, String nombreCompleto, String departamento,
                     int aniosExperiencia, double salarioBase,
                     String equiposCertificados, double tarifaEstudio) {
        super(idEmpleado, nombreCompleto, departamento, aniosExperiencia, salarioBase);
        this.equiposCertificados = equiposCertificados;
        this.tarifaEstudio = tarifaEstudio;
    }

    public String getEquiposCertificados() { return equiposCertificados; }
    public double getTarifaEstudio() { return tarifaEstudio; }

    @Override
    public double calcularSalario() {

        return salarioBase + tarifaEstudio * 0.1;
    }

    @Override
    public String toString() {
        return "Radiologo - " + super.toString() +
               String.format(" - Equipos: %s - TarifaEstudio: %.2f", equiposCertificados, tarifaEstudio);
    }
}
