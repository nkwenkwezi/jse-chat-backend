package za.co.jse.chat;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;



@SpringBootApplication
@Slf4j
@EnableAsync
public class ChatApplication {

	public static void main(String[] args) {
	log.info("Starting ChatApplication...");
		SpringApplication.run(ChatApplication.class, args);
	}


}
