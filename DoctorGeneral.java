
public class DoctorGeneral extends TrabajadorMedico {
    private String especializacion;
    private int pacientesPorDia;
    private double tarifaConsulta;

    public DoctorGeneral(int idEmpleado, String nombreCompleto, String departamento,
                         int aniosExperiencia, double salarioBase,
                         String especializacion, int pacientesPorDia, double tarifaConsulta) {
        super(idEmpleado, nombreCompleto, departamento, aniosExperiencia, salarioBase);
        this.especializacion = especializacion;
        this.pacientesPorDia = pacientesPorDia;
        this.tarifaConsulta = tarifaConsulta;
    }

    public String getEspecializacion() { return especializacion; }
    public int getPacientesPorDia() { return pacientesPorDia; }
    public double getTarifaConsulta() { return tarifaConsulta; }

    public void setPacientesPorDia(int pacientesPorDia) { this.pacientesPorDia = pacientesPorDia; }

    @Override
    public double calcularSalario() {
  
        return salarioBase + pacientesPorDia * tarifaConsulta * 0.05;
    }

    @Override
    public String toString() {
        return "DoctorGeneral - " + super.toString() +
               String.format(" - Esp: %s - Pacientes/día: %d - Tarifa: %.2f",
                       especializacion, pacientesPorDia, tarifaConsulta);
    }
}
