import java.time.LocalDateTime;


public class CitaMedica {
    private int idCita;
    private String nombrePaciente;
    private TrabajadorMedico trabajadorAsignado;
    private LocalDateTime fechaHora;
    private String tipoCita; 
    private String estado; 

    public CitaMedica(int idCita, String nombrePaciente, LocalDateTime fechaHora, String tipoCita) {
        this.idCita = idCita;
        this.nombrePaciente = nombrePaciente;
        this.fechaHora = fechaHora;
        this.tipoCita = tipoCita;
        this.estado = "Agendada";
    }

    public int getIdCita() { return idCita; }
    public String getNombrePaciente() { return nombrePaciente; }
    public TrabajadorMedico getTrabajadorAsignado() { return trabajadorAsignado; }
    public LocalDateTime getFechaHora() { return fechaHora; }
    public String getTipoCita() { return tipoCita; }
    public String getEstado() { return estado; }

    public void setTrabajadorAsignado(TrabajadorMedico trabajadorAsignado) {
        this.trabajadorAsignado = trabajadorAsignado;
    }

    public void setFechaHora(LocalDateTime fechaHora) { this.fechaHora = fechaHora; }
    public void setEstado(String estado) { this.estado = estado; }

    @Override
    public String toString() {
        return String.format("Cita[%d] Paciente: %s - Fecha: %s - Tipo: %s - Estado: %s - Trabajador: %s",
                idCita, nombrePaciente, fechaHora, tipoCita, estado,
                trabajadorAsignado != null ? trabajadorAsignado.getNombreCompleto() : "Sin asignar");
    }
}
