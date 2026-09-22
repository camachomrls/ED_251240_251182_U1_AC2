import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Desarrollador: Daniel Camacho Morales");
        System.out.println("-------------------------------------");

        System.out.print("Ingrese el nombre del docente: ");
        String nombreDocente = scanner.nextLine();

        Docente docente = new Docente(nombreDocente, "Estructura de Datos");

        Tutor tutorJosue = new Tutor("Josue Renan");
        Tutor tutorAlejandro = new Tutor("Alejandro Dominguez");
        Tutor tutorHoracio = new Tutor("Horacio Solis");

        Tutor[] tutoresGrupoA = {tutorJosue, tutorAlejandro, tutorHoracio};
        Tutor[] tutoresGrupoB = {tutorJosue, tutorAlejandro};

        Grupo grupoA = new Grupo('A');
        Grupo grupoB = new Grupo('B');

        // Arreglo estático con los nombres específicos de los alumnos
        String[] nombresAlumnos = {
                "Ernesto Montes",
                "Daniel Camacho",
                "Aldo Cruz",
                "Yuan Sen",
                "Christian Rincon",
                "Henri Nuricumbo",
                "Christian Ramos"
        };

        // Instanciación de los 7 alumnos para el Grupo A
        for (int i = 0; i < 7; i++) {
            String matricula = String.format("2026A-%02d", (i + 1));
            grupoA.agregarAlumno(new Alumno(matricula, nombresAlumnos[i], tutoresGrupoA[i % 3]));
        }

        // Instanciación de los 7 alumnos para el Grupo B
        for (int i = 0; i < 7; i++) {
            String matricula = String.format("2026B-%02d", (i + 1));
            grupoB.agregarAlumno(new Alumno(matricula, nombresAlumnos[i], tutoresGrupoB[i % 2]));
        }

        docente.asignarGrupo(grupoA, 0);
        docente.asignarGrupo(grupoB, 1);

        int opcion = 0;

        while (opcion != 3) {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Pasar lista a un grupo");
            System.out.println("2. Generar reporte de inasistencias");
            System.out.println("3. Salir");
            System.out.print("Seleccione una opcion: ");
            opcion = scanner.nextInt();

            if (opcion == 1) {
                System.out.print("Ingrese el grupo a pasar lista (A / B): ");
                char idGrupo = scanner.next().toUpperCase().charAt(0);

                System.out.print("Ingrese el dia (0=Lun, 1=Mar, 2=Mie, 3=Jue, 4=Vie): ");
                int dia = scanner.nextInt();

                Grupo grupoSeleccionado = null;
                if (idGrupo == 'A') {
                    grupoSeleccionado = grupoA;
                } else if (idGrupo == 'B') {
                    grupoSeleccionado = grupoB;
                }

                if (grupoSeleccionado != null && dia >= 0 && dia < 5) {
                    System.out.println("\nPasando lista para el GRUPO " + idGrupo + " (A=Asistio, F=Falto, P=Permiso)");
                    Alumno[] lista = grupoSeleccionado.getAlumnos();

                    for (int i = 0; i < lista.length; i++) {
                        if (lista[i] != null) {
                            System.out.print("Matricula: " + lista[i].getMatricula() + " | " + lista[i].getNombre() + " : ");
                            char estado = scanner.next().toUpperCase().charAt(0);
                            lista[i].registrarAsistenciaDia(dia, estado);
                        }
                    }
                    System.out.println("Lista guardada exitosamente.");
                } else {
                    System.out.println("Grupo o dia invalido.");
                }
            } else if (opcion == 2) {
                docente.generarReporteSemanalInasistencias();
            }
        }

        scanner.close();
        System.out.println("Programa finalizado.");
    }
}