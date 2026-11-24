import java.util.ArrayList;
import java.util.Scanner;

public class Principal {
	static AccesoS3 s3 = new AccesoS3();
	static Scanner t = new Scanner(System.in);
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		if(s3.getAd()!=null) {
			int opcion;
			do {
				System.out.println("Introduce opción:");
				System.out.println("0-Salir");
				System.out.println("1-Crear Cliente");
				System.out.println("2-Subir fichero de cliente");
				System.out.println("3-Mostrar documentos de un cliente");
				opcion = t.nextInt(); t.nextLine();	
				
				switch (opcion) {
				case 1:
					crearCliente();
					break;
				case 2:
					subirFichero();
					break;
				case 3:
					mostrarDocumentos();
					break;
				}
			}while(opcion!=0);
		}
		else {
			System.out.println("error de conexión");
		}
	}

	private static void mostrarDocumentos() {
		// TODO Auto-generated method stub
		String dni;
		System.out.println("Introduce el dni");
		dni=t.nextLine();
		ArrayList<String> documentos = s3.obtenerDocumentos(dni);
		for(String s: documentos) {
			System.out.println(s);
		}
	}

	private static void subirFichero() {
		// TODO Auto-generated method stub
		String dni, fichero;
		System.out.println("Introduce el dni");
		dni = t.nextLine();
		System.out.println("Introduce el fichero a cargar");
		fichero = t.nextLine();
		if(s3.subirFichero(dni, fichero)) {
			System.out.println("Documento cargado");
		}
		else {
			System.err.println("Error al cargar el documento");
		}
	}

	private static void crearCliente() {
		// TODO Auto-generated method stub
		String dni, nombre, telefono;
		System.out.println("Introduce el dni");
		dni = t.nextLine();
		System.out.println("Introduce el nombre");
		nombre = t.nextLine();
		System.out.println("Introduce el telefono");
		telefono = t.nextLine();
		if(s3.crearCliente(dni, nombre, telefono)) {
			System.out.println("Cliente creado");
		}
		else {
			System.err.println("Error al crear el cliente");
		}
	}

}
