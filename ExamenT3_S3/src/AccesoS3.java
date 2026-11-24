import java.io.File;
import java.nio.file.Paths;
import java.util.ArrayList;

import software.amazon.awssdk.auth.credentials.ProfileCredentialsProvider;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.profiles.ProfileFile;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.ListObjectsV2Request;
import software.amazon.awssdk.services.s3.model.ListObjectsV2Response;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;
import software.amazon.awssdk.services.s3.model.S3Object;

public class AccesoS3 {
		private String nombreB = "rmmateosv01.dam.b01";
		
		//Objeto para acceder a S3
		private S3Client ad;

		public AccesoS3() {
			try {
				//Configurar la credenciales
				ProfileCredentialsProvider credenciales = 
						ProfileCredentialsProvider.builder()
						.profileFile(ProfileFile.builder()
										.type(ProfileFile.Type.CREDENTIALS)
										.content(Paths.get(".credenciales"))
										.build())
						.build();
				ad = S3Client.builder()
						.region(Region.US_EAST_1)
						.credentialsProvider(credenciales)
						.build();
				} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

		public S3Client getAd() {
			return ad;
		}

		public void setAd(S3Client ad) {
			this.ad = ad;
		}

		public boolean crearCliente(String dni, String nombre, String telefono) {
			// TODO Auto-generated method stub
			boolean resultado = false;
			try {
				PutObjectRequest s = PutObjectRequest.builder()
										.bucket(nombreB)
										.key(dni+"/datos.txt")
										.build();
				RequestBody rb = RequestBody.fromString(dni+"\n"+
										nombre+"\n"+
										telefono);
				ad.putObject(s, rb);
				return true;
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
			return resultado;
		}
		
		public boolean subirFichero(String dni, String fichero) {
			// TODO Auto-generated method stub
			boolean resultado = false;
			try {
				PutObjectRequest s = PutObjectRequest.builder()
										.bucket(nombreB)
										.key(dni+"/"+fichero)
										.build();
				RequestBody rb = RequestBody.fromFile(new File(fichero));
				ad.putObject(s, rb);
				return true;
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
			return resultado;
		}

		public ArrayList<String> obtenerDocumentos(String dni) {
			// TODO Auto-generated method stub
			ArrayList<String> resultado=new  ArrayList<String>();
			try {
				ListObjectsV2Request s = ListObjectsV2Request.builder()
						.bucket(nombreB)
						.prefix(dni)
						.build();
				ListObjectsV2Response tmp =  ad.listObjectsV2(s);
				
				for(S3Object o:tmp.contents()) {
					resultado.add(o.key()); 
				}
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
			return resultado;
		}

}
