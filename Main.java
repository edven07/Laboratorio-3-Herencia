import java.time.LocalDateTime;


public class Main {
    public static void main(String[] args) {
        HospitalManager manager = new HospitalManager();


        DoctorGeneral doc1 = new DoctorGeneral(1, "Dra. Ana Pérez", "Medicina General", 8, 1200.0,
                "Medicina Interna", 12, 20.0);
        Cirujano cir1 = new Cirujano(2, "Dr. Luis Gómez", "Cirugía", 12, 2000.0,
                "Trauma, Abdominal", 10, 500.0);
        Enfermero enf1 = new Enfermero(3, "María López", "Enfermería", 5, 700.0, "Noche", "Intermedio");
        Radiologo rad1 = new Radiologo(4, "Dr. Juan Ruiz", "Radiología", 7, 1100.0, "RayosX,MRI", 40.0);
        Farmaceutico far1 = new Farmaceutico(5, "Carlos Méndez", "Farmacia", 6, 900.0, 50, true);
        Terapeuta ter1 = new Terapeuta(6, "Erika Solis", "Terapia Física", 4, 800.0, "Física", 60);


        manager.agregarTrabajador(doc1);
        manager.agregarTrabajador(cir1);
        manager.agregarTrabajador(enf1);
        manager.agregarTrabajador(rad1);
        manager.agregarTrabajador(far1);
        manager.agregarTrabajador(ter1);

    
        CitaMedica c1 = new CitaMedica(1001, "Pedro Alvarado", LocalDateTime.of(2025, 10, 20, 9, 0), "Consulta");
        CitaMedica c2 = new CitaMedica(1002, "Luisa Morales", LocalDateTime.of(2025, 10, 20, 9, 0), "Cirugía");
        CitaMedica c3 = new CitaMedica(1003, "Ana Ruiz", LocalDateTime.of(2025, 10, 20, 10, 30), "Terapia");

        manager.agendarCita(c1);
        manager.agendarCita(c2);
        manager.agendarCita(c3);

        
        boolean a1 = manager.asignarTrabajadorAPorTipo(1001, "DoctorGeneral"); // debería asignar doc1
        boolean a2 = manager.asignarTrabajadorAPorTipo(1002, "Cirujano");      // debería asignar cir1
        boolean a3 = manager.asignarTrabajadorAPorTipo(1003, "Terapeuta");     // debería asignar ter1

        System.out.println("Asignaciones: c1=" + a1 + ", c2=" + a2 + ", c3=" + a3);

      
        System.out.println(manager.mostrarReporteCitas());
        System.out.println(manager.generarReporteNomina());

       
        boolean re = manager.reagendarCita(1002, LocalDateTime.of(2025, 10, 21, 8, 0));
        System.out.println("Reagendado c2: " + re);
        System.out.println(manager.mostrarReporteCitas());
    }
}
