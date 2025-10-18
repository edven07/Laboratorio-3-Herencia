
public class Enfermero extends TrabajadorMedico {
    private String turno;
    private String nivelCertificacion; 

    public Enfermero(int idEmpleado, String nombreCompleto, String departamento,
                     int aniosExperiencia, double salarioBase,
                     String turno, String nivelCertificacion) {
        super(idEmpleado, nombreCompleto, departamento, aniosExperiencia, salarioBase);
        this.turno = turno;
        this.nivelCertificacion = nivelCertificacion;
    }

    public String getTurno() { return turno; }
    public String getNivelCertificacion() { return nivelCertificacion; }

    @Override
    public double calcularSalario() {
        double bono = 0;
        switch (nivelCertificacion != null ? nivelCertificacion.toLowerCase() : "") {
            case "alto": bono = 200; break;
            case "intermedio": bono = 100; break;
            default: bono = 50; break;
        }
        if ("noche".equalsIgnoreCase(turno)) bono += 80; 
        return salarioBase + bono;
    }

    @Override
    public String toString() {
        return "Enfermero - " + super.toString() +
               String.format(" - Turno: %s - Certificación: %s", turno, nivelCertificacion);
    }
}
