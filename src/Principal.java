// Interface que define las operaciones de gestión escolar
interface GestionEscolar {
    void inscribirAlumno(String nombre);
    void contratarProfesor(String nombre);
    void generarReporteFinanciero();
}

// Clase que gestiona alumnos
class ModuloAlumnos implements GestionEscolar {

    @Override
    public void inscribirAlumno(String nombre) {
        System.out.println("Alumno inscrito: " + nombre);
    }

    @Override
    public void contratarProfesor(String nombre) {
        throw new UnsupportedOperationException("El módulo de alumnos no contrata profesores.");
    }

    @Override
    public void generarReporteFinanciero() {
        throw new UnsupportedOperationException("El módulo de alumnos no genera reportes financieros.");
    }
}

// Clase que gestiona profesores
class ModuloProfesores implements GestionEscolar {

    @Override
    public void inscribirAlumno(String nombre) {
        throw new UnsupportedOperationException("El módulo de profesores no inscribe alumnos.");
    }

    @Override
    public void contratarProfesor(String nombre) {
        System.out.println("Profesor contratado: " + nombre);
    }

    @Override
    public void generarReporteFinanciero() {
        throw new UnsupportedOperationException("El módulo de profesores no genera reportes financieros.");
    }
}

// Clase que gestiona finanzas
class ModuloFinanzas implements GestionEscolar {

    @Override
    public void inscribirAlumno(String nombre) {
        throw new UnsupportedOperationException("El módulo de finanzas no inscribe alumnos.");
    }

    @Override
    public void contratarProfesor(String nombre) {
        throw new UnsupportedOperationException("El módulo de finanzas no contrata profesores.");
    }

    @Override
    public void generarReporteFinanciero() {
        System.out.println("Generando reporte financiero del sistema escolar...");
    }
}

// Sistema principal
class SistemaEscolar {

    private GestionEscolar modulo;

    public SistemaEscolar(GestionEscolar modulo) {
        this.modulo = modulo;
    }

    public void ejecutarOperacion() {
        modulo.inscribirAlumno("Carlos");
        modulo.contratarProfesor("María");
        modulo.generarReporteFinanciero();
    }
}

// Clase principal
public class Principal {

    public static void main(String[] args) {

        GestionEscolar moduloAlumnos = new ModuloAlumnos();
        SistemaEscolar sistema1 = new SistemaEscolar(moduloAlumnos);
        sistema1.ejecutarOperacion();
    }
}