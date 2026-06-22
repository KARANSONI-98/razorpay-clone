package com.razorpay_clone.razorpay;

import com.razorpay_clone.razorpay.entities.User;
import com.razorpay_clone.razorpay.services.JwtService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.HashSet;

@SpringBootTest
class RazorpayApplicationTests {

	@Autowired
	private JwtService jwtService;

	@Test
	void testJwtToken()
	{
		User user = User.builder().
				Id("123KK45")
				.email("myemail@gmail.com")
				.pass("1234567890")
				.roles(new HashSet<>(){{add("USER"); add("ADMIN");}})
				.build();

		String token = jwtService.generateToken(user);

		System.out.println("Generated Token:" + token);

		String userId = jwtService.getUserIdFromToken(token);

		System.out.println("User ID from Token:" + userId);

	}

	@Test
	void contextLoads() {
	}

}
