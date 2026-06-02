package com.sk.HopitalErp;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.sk.HopitalErp.controllers.HomeController;

@SpringBootTest
class HopitalErpApplicationTests {
	
	@Autowired
	public HomeController homeController;

	@Test
	void contextLoads() {
		System.out.print("my test is working");
	}
	
	
	@Test
	void testHomeCotroObj() {
		assertThat(homeController).isNotNull();
	}
	
	
	

}
