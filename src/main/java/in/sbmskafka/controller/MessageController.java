package in.sbmskafka.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import in.sbmskafka.kafka.kafkaProducer;

@RestController
@RequestMapping("api/v1/kafka")
public class MessageController {

	private kafkaProducer kafkaProducer;
	
	public MessageController(kafkaProducer kafkaProducer) {
		this.kafkaProducer=kafkaProducer;
	}
	@GetMapping("/publish")
	public ResponseEntity<String>publish(@RequestParam("message") String message){
		kafkaProducer.sendMessage(message);
		return ResponseEntity.ok("message sent to the topic");
		
	}
}
