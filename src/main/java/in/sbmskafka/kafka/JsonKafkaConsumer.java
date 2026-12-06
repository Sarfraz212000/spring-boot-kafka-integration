package in.sbmskafka.kafka;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import in.sbmskafka.payload.User;

@Service
public class JsonKafkaConsumer {
	
	private static Logger logger= LoggerFactory.getLogger(JsonKafkaConsumer.class);
	
	@KafkaListener(topics = "${spring.kafka.json-topic.name}",groupId = "${spring.kafka.consumer.group-id}")
	public void consume(User user) {
		logger.info(String.format("json message recieved -> %s", user.toString()));
		
	}

}
