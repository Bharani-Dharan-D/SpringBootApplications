package com.Jwt;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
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
