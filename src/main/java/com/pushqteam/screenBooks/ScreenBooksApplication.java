package com.pushqteam.screenBooks;

import com.pushqteam.screenBooks.principal.Principal;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ScreenBooksApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(ScreenBooksApplication.class, args);

	}


	@Override
	public void run(String... args) throws Exception {
		Principal p = new Principal();
		p.muestraElMenu();
	}
}
