public class Alumno extends Persona {
    private String matricula;
    private Tutor tutor;
    private char[] registroSemanal;

    public Alumno(String matricula, String nombre, Tutor tutor) {
        super(nombre);
        this.matricula = matricula;
        this.tutor = tutor;
        this.registroSemanal = new char[5];

        for (int i = 0; i < 5; i++) {
            this.registroSemanal[i] = 'A';
        }
    }

    public void registrarAsistenciaDia(int dia, char estado) {
        if (dia >= 0 && dia < 5) {
            this.registroSemanal[dia] = estado;
        }
    }

    public boolean tuvoFaltasEnLaSemana() {
        for (int i = 0; i < 5; i++) {
            if (this.registroSemanal[i] == 'F') {
                return true;
            }
        }
        return false;
    }

    public String getMatricula() {
        return matricula;
    }

    public Tutor getTutor() {
        return tutor;
    }
}