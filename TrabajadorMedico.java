import java.util.Objects;


public abstract class TrabajadorMedico {
    private int idEmpleado;
    private String nombreCompleto;
    private String departamento;
    private int aniosExperiencia;
    protected double salarioBase;

    public TrabajadorMedico(int idEmpleado, String nombreCompleto, String departamento,
                            int aniosExperiencia, double salarioBase) {
        this.idEmpleado = idEmpleado;
        this.nombreCompleto = nombreCompleto;
        this.departamento = departamento;
        this.aniosExperiencia = aniosExperiencia;
        this.salarioBase = salarioBase;
    }


    public int getIdEmpleado() { return idEmpleado; }
    public String getNombreCompleto() { return nombreCompleto; }
    public String getDepartamento() { return departamento; }
    public int getAniosExperiencia() { return aniosExperiencia; }
    public double getSalarioBase() { return salarioBase; }

    public void setNombreCompleto(String nombreCompleto) { this.nombreCompleto = nombreCompleto; }
    public void setDepartamento(String departamento) { this.departamento = departamento; }
    public void setAniosExperiencia(int aniosExperiencia) { this.aniosExperiencia = aniosExperiencia; }
    public void setSalarioBase(double salarioBase) { this.salarioBase = salarioBase; }

  
    public abstract double calcularSalario();

    @Override
    public String toString() {
        return String.format("[%d] %s (%s) - Exp: %d años - SalarioBase: %.2f",
                idEmpleado, nombreCompleto, departamento, aniosExperiencia, salarioBase);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof TrabajadorMedico)) return false;
        TrabajadorMedico that = (TrabajadorMedico) o;
        return idEmpleado == that.idEmpleado;
    }

    @Override
    public int hashCode() {
        return Objects.hash(idEmpleado);
    }
}
