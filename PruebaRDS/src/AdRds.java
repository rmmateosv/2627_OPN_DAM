import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class AdRds {
	private Connection rds;

	public AdRds() {
		try {
			//Cargar las clases de JDBC
			Class.forName("com.mysql.cj.jdbc.Driver");
			String url = "jdbc:mysql://servidorbd-2dam.cvttvujmsdnl.us-east-1.rds.amazonaws.com:3306/ies";
			rds = DriverManager.getConnection(url,"admin","Usuario1.");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public Connection getRds() {
		return rds;
	}

	public boolean crearAlumno(String nombre, String curso) {
		// TODO Auto-generated method stub
		boolean resultado=false;
		try {
			PreparedStatement consulta = rds.prepareStatement("INSERT INTO alumnos(nombre,curso) "
					+ "value (?,?)");
			consulta.setString(1, nombre);
			consulta.setString(2, curso);
			
			int numFilas = consulta.executeUpdate();
			if(numFilas==1) {
				resultado=true;
			}
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return resultado;
	}

	public ArrayList<String[]> obtenerAlumnos() {
		// TODO Auto-generated method stub
		ArrayList<String[]> resultado = new ArrayList<String[]>();
		try {
			//Consulta select a tabla alumnos
			PreparedStatement consulta = rds.prepareStatement("SELECT * from alumnos");
			ResultSet datos = consulta.executeQuery();
			while(datos.next()) {
				String [] texto = {Integer.toString(datos.getInt(1)), 
						           datos.getString(2),datos.getString(3)};
				resultado.add(texto);
			}
			
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return resultado;
	}

	
	
	
}
