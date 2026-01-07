package com.Jwt;

import java.util.Date;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.interfaces.DecodedJWT;
import com.auth0.jwt.interfaces.JWTVerifier;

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
