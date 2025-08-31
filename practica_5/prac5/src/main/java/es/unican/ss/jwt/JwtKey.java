package es.unican.ss.jwt;


public class JwtKey {
	// Llave secreta
	//private static final Key SECRET_KEY = Keys.secretKeyFor(SignatureAlgorithm.HS256); // No funciona con Key como dice la documentacion
	private static final String SECRET_KEY = "ClaveSecreta";
	
	/*
	public static Key getJwtKey() {
		System.out.println(SECRET_KEY.toString());
		return SECRET_KEY;
	}*/
	
	public static String getJwtKey() {
		return SECRET_KEY;
	}
}
