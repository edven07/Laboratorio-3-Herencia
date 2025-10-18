import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;


public class HospitalManager {
    private List<TrabajadorMedico> trabajadores = new ArrayList<>();
    private List<CitaMedica> citas = new ArrayList<>();


    public void agregarTrabajador(TrabajadorMedico t) {
        trabajadores.add(t);
    }

    public List<TrabajadorMedico> getTrabajadores() { return trabajadores; }
    public List<CitaMedica> getCitas() { return citas; }


    public void agendarCita(CitaMedica cita) {
        citas.add(cita);
    }


    public boolean asignarTrabajadorAPorTipo(int idCita, String tipoDeseado) {
        Optional<CitaMedica> oc = citas.stream().filter(c -> c.getIdCita() == idCita).findFirst();
        if (!oc.isPresent()) return false;
        CitaMedica cita = oc.get();

        for (TrabajadorMedico t : trabajadores) {

            boolean ocupado = citas.stream()
                    .anyMatch(c -> c.getTrabajadorAsignado() != null
                            && c.getTrabajadorAsignado().equals(t)
                            && c.getFechaHora().equals(cita.getFechaHora())
                            && c.getIdCita() != cita.getIdCita());
            if (ocupado) continue;

            if (t.getClass().getSimpleName().equalsIgnoreCase(tipoDeseado)
                || (t.getDepartamento() != null && t.getDepartamento().toLowerCase().contains(tipoDeseado.toLowerCase()))) {
                cita.setTrabajadorAsignado(t);
                return true;
            }
        }
        return false;
    }


    public boolean reagendarCita(int idCita, LocalDateTime nuevaFecha) {
        Optional<CitaMedica> oc = citas.stream().filter(c -> c.getIdCita() == idCita).findFirst();
        if (!oc.isPresent()) return false;
        CitaMedica cita = oc.get();
      
        if (cita.getTrabajadorAsignado() != null) {
            boolean ocupado = citas.stream()
                    .anyMatch(c -> c.getTrabajadorAsignado() != null
                            && c.getTrabajadorAsignado().equals(cita.getTrabajadorAsignado())
                            && c.getFechaHora().equals(nuevaFecha)
                            && c.getIdCita() != cita.getIdCita());
            if (ocupado) return false;
        }
        cita.setFechaHora(nuevaFecha);
        return true;
    }


    public String generarReporteNomina() {
        StringBuilder sb = new StringBuilder();
        sb.append("=== Reporte de Nómina ===\n");
        for (TrabajadorMedico t : trabajadores) {
            sb.append(String.format("%s - Salario calculado: %.2f\n", t.toString(), t.calcularSalario()));
        }
        sb.append("=========================\n");
        return sb.toString();
    }


    public String mostrarReporteCitas() {
        StringBuilder sb = new StringBuilder();
        sb.append("=== Reporte de Citas ===\n");
        for (CitaMedica c : citas) {
            sb.append(c.toString()).append("\n");
        }
        sb.append("========================\n");
        return sb.toString();
    }


    public TrabajadorMedico buscarTrabajadorPorId(int id) {
        return trabajadores.stream().filter(t -> t.getIdEmpleado() == id).findFirst().orElse(null);
    }

    public CitaMedica buscarCitaPorId(int id) {
        return citas.stream().filter(c -> c.getIdCita() == id).findFirst().orElse(null);
    }
}
