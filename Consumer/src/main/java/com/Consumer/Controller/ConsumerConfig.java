package com.Consumer.Controller;

import java.util.ArrayList;
import java.util.List;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class ConsumerConfig {

	List<String> brands=new ArrayList<>();
//	@Value("search")
//	private String myTopic;
	@KafkaListener(topics="search",groupId="xyz")
	public void savemsg(String brand)
	{
		brands.add(brand);
	}
	public List<String> getAll(){
		return brands;
	}
}
