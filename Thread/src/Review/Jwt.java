package Review;

public class Jwt {
	public static void main(String[] args) {
		SpringApplication.run(JwtApplication.class, args);
	}
}



@RestController
public class JwtController {
	
		@PostMapping(value="/login")
		public String getToken(@RequestParam String userName) {
			
		return JwtUtil.generateToken(userName);
		}
	@PostMapping ("/verifyToken")
	public String verifyToken(@RequestParam String token, @RequestParam String userName)
	{
		String userName1=JwtUtil.verifyToken(token);
		if(userName1.equals(userName1)) {
			return "valid";
		}
		else 
			return "Invalid : MisMatch";
	}

}

public class JwtUtil {
	private static String secreteKey="mySecretKey";
	private static long expireTime=1000*60;
	private static Algorithm algorithm=Algorithm.HMAC256(secreteKey);
	public static String generateToken(String userName) {
		return JWT.create().withSubject(userName).withIssuedAt(new Date()).withExpiresAt(new Date(System.currentTimeMillis()+expireTime)).sign(algorithm);
	}
public static String verifyToken(String token) {
	JWTVerifier verifier=JWT.require(algorithm).build();
	DecodedJWT decode=verifier.verify(token);
	return decode.getSubject();
	}

}


s