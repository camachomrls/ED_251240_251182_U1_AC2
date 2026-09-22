public class Docente extends Persona {
    private String materia;
    private Grupo[] grupos;

    public Docente(String nombre, String materia) {
        super(nombre);
        this.materia = materia;
        this.grupos = new Grupo[2];
    }

    public void asignarGrupo(Grupo grupo, int posicion) {
        if (posicion >= 0 && posicion < 2) {
            this.grupos[posicion] = grupo;
        }
    }

    public void generarReporteSemanalInasistencias() {
        System.out.println("\n==================================================");
        System.out.println("REPORTE SEMANAL DE INASISTENCIAS");
        System.out.println("Materia: " + this.materia);
        System.out.println("Docente: " + this.nombre);
        System.out.println("==================================================");

        for (int i = 0; i < grupos.length; i++) {
            if (grupos[i] != null) {
                System.out.println("\nGRUPO " + grupos[i].getIdentificador() + ":");
                Alumno[] alumnosGrupo = grupos[i].getAlumnos();
                boolean hayFaltas = false;

                for (int j = 0; j < alumnosGrupo.length; j++) {
                    Alumno al = alumnosGrupo[j];
                    if (al != null && al.tuvoFaltasEnLaSemana()) {
                        System.out.println(" - Mat: " + al.getMatricula() +
                                " | " + al.getNombre() +
                                " | Tutor: " + al.getTutor().getNombre());
                        hayFaltas = true;
                    }
                }

                if (!hayFaltas) {
                    System.out.println(" Ningun alumno presento inasistencias.");
                }
            }
        }
        System.out.println("==================================================\n");
    }
}