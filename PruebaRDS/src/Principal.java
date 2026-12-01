import java.util.ArrayList;
import java.util.Scanner;

public class Principal {
	static AdRds modelo = new AdRds();
	static Scanner t = new Scanner(System.in);

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		if(modelo.getRds()==null) {
			System.err.println("error al conectar");
		}
		else {
			System.out.println("bienvenido a IES");
			int opcion;
			do {
				System.out.println("0-Salir");
				System.out.println("1-Crear Alumno");
				System.out.println("2-Mostrar Alumnos");
				System.out.println("3-Modificar Alumno");
				System.out.println("4-Borrar Alumno");
				System.out.println("Introduce una opción:");
				opcion=t.nextInt(); t.nextLine();
				switch(opcion) {
				case 1: 
					crearAlumno();
					break;
				case 2: 
					mostrarAlumnos();
					break;
				case 3: 
					break;
				case 4: 
					break;
				}
			}while(opcion!=0);
		}
	}
	private static void mostrarAlumnos() {
		// TODO Auto-generated method stub
		ArrayList<String[]> alumnos = modelo.obtenerAlumnos();
		for(String[] datosAl:alumnos) {
			System.out.println("ID:"+datosAl[0]+"\tNombre:"+datosAl[1]
					          +"\tCurso:"+datosAl[2]);
		}
	}
	private static void crearAlumno() {
		// TODO Auto-generated method stub
		System.out.println("Nombre");
		String nombre = t.nextLine();
		System.out.println("Curso");
		String curso = t.nextLine();
		if(modelo.crearAlumno(nombre, curso)) {
			System.out.println("Alumno creado");
		}
		else {
			System.out.println("Error al crear el alumno");
		}
	}

}
