package app.product.ex01;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Date;
import java.util.concurrent.TimeUnit;

@SpringBootApplication
public class Ex01Application {

	public static void main(String[] args) {
		SpringApplication.run(Ex01Application.class, args);
		String secretKey = "superSecretKey";

		Date now = new Date();

		long expirationMs =
				TimeUnit.MINUTES.toMillis(15);

		Date expirationDate =
				new Date(now.getTime() + expirationMs);

		System.out.println("Current Time : " + now);
		System.out.println("Expire Time  : " + expirationDate);

		long diff =
				expirationDate.getTime() - now.getTime();

		System.out.println("Difference(ms): " + diff);

		System.out.println(
				"Difference(minutes): "
						+ TimeUnit.MILLISECONDS.toMinutes(diff)
		);
	}

}
