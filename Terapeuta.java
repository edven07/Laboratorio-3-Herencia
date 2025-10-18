
public class Terapeuta extends TrabajadorMedico {
    private String tipoTerapia;
    private int duracionSesion; 

    public Terapeuta(int idEmpleado, String nombreCompleto, String departamento,
                     int aniosExperiencia, double salarioBase,
                     String tipoTerapia, int duracionSesion) {
        super(idEmpleado, nombreCompleto, departamento, aniosExperiencia, salarioBase);
        this.tipoTerapia = tipoTerapia;
        this.duracionSesion = duracionSesion;
    }

    public String getTipoTerapia() { return tipoTerapia; }
    public int getDuracionSesion() { return duracionSesion; }

    @Override
    public double calcularSalario() {
        return salarioBase + duracionSesion * 0.2;
    }

    @Override
    public String toString() {
        return "Terapeuta - " + super.toString() +
               String.format(" - Terapia: %s - Duración: %d min", tipoTerapia, duracionSesion);
    }
}
