public class Grupo {
    private char identificador;
    private Alumno[] alumnos;
    private int contadorAlumnos;

    public Grupo(char identificador) {
        this.identificador = identificador;
        this.alumnos = new Alumno[7];
        this.contadorAlumnos = 0;
    }

    public void agregarAlumno(Alumno alumno) {
        if (contadorAlumnos < 7) {
            this.alumnos[contadorAlumnos] = alumno;
            contadorAlumnos++;
        }
    }

    public Alumno[] getAlumnos() {
        return alumnos;
    }

    public char getIdentificador() {
        return identificador;
    }
}