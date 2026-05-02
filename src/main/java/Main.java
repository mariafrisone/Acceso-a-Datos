import dao.AlumnoDAO;
import model.Alumnos;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        AlumnoDAO alumnoDAO = new AlumnoDAO();

        int opcion;

        do{
            System.out.println("\n====================================");
            System.out.println("SISTEMA ACADÉMICO");
            System.out.println("====================================");
            System.out.println("1. Insertar alumno");
            System.out.println("2. Consultar alumnos");
            System.out.println("3. Actualizar alumno");
            System.out.println("4. Eliminar alumno");
            System.out.println("5. Exportar listado a CSV");
            System.out.println("0. Salir \n");

            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {

                case 1:
                    System.out.println("Ingresa el ID del alumno");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.println("Ingresa el nombre del alumno");
                    String nombre = sc.nextLine();

                    System.out.println("Ingresa el apellido del alumno");
                    String apellido = sc.nextLine();

                    System.out.println("Ingresa el email del alumno");
                    String email = sc.nextLine();

                    System.out.println("Ingresa el teléfono del alumno");
                    String telefono = sc.nextLine();

                    alumnoDAO.insertarAlumno(new Alumnos(id, nombre, apellido, email, telefono));
                    sc.nextLine();

                    break;

                case 2:
                    List<Alumnos> alumnos = alumnoDAO.consultarAlumnos();
                    alumnos.forEach(alumno -> System.out.println(alumno));

                break;

                case 3:
                    System.out.println("Indique el ID del alumno");
                    int idAlumno = sc.nextInt();
                    sc.nextLine();

                    System.out.println("Ingresa nuevo nombre del alumno");
                    String nombreAlumno = sc.nextLine();

                    System.out.println("Ingresa nuevo apellido del alumno");
                    String apellidoAlumno = sc.nextLine();

                    System.out.println("Ingresa nuevo email del alumno");
                    String emailAlumno = sc.nextLine();

                    System.out.println("Ingresa nuevo telefono del alumno");
                    String telAlumno = sc.nextLine();

                    alumnoDAO.actualizarAlumno(idAlumno, nombreAlumno, apellidoAlumno, emailAlumno, telAlumno);

                    break;

                case 4:
                    System.out.println("Introduce el ID del alumno que quieres eliminar");
                    int eliminar = sc.nextInt();

                    alumnoDAO.eliminarAlumno(eliminar);

                    break;

                case 5:
                    System.out.println("Escribe la ruta donde guardar el archivo");
                    String ruta = sc.nextLine();
                    alumnoDAO.exportarArchivo(ruta);

                default:
                    System.out.println("Ha salido del sistema");

            }
        }while (opcion != 0);

        sc.close();
    }
}
