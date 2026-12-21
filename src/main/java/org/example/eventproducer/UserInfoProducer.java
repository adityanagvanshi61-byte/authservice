package org.example.eventproducer;

import org.example.models.UserinfoDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class UserInfoProducer {

    private final KafkaTemplate<String, UserinfoDto> kafkaTemplate;
    private final String topicName;

    public UserInfoProducer(
            KafkaTemplate<String, UserinfoDto> kafkaTemplate,
            @Value("${spring.kafka.topic.name}") String topicName) {
        this.kafkaTemplate = kafkaTemplate;
        this.topicName = topicName;
    }

    public void publishUserInfo(UserinfoDto userInfo) {
        UserinfoDto event = new UserinfoDto(
                userInfo.getUsername(),
                null,
                userInfo.getLastname(),
                userInfo.getPhonenumber(),
                userInfo.getEmail());
        kafkaTemplate.send(topicName, userInfo.getUsername(), event);
    }
}
