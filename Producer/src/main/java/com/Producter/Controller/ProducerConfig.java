package com.Producter.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class ProducerConfig {
@Autowired 
KafkaTemplate<String, String> kt;
@Value("search")
private String myTopic;
public void savemsg(String msg)
{
	kt.send(myTopic, msg);
}
}
