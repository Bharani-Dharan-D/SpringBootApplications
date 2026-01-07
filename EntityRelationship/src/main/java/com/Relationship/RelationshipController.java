package com.Relationship;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RelationshipController {
@Autowired
OrderRepo or;
@PostMapping("/order")
public String getOrder(@RequestBody OrderEntity oe) {
or.save(oe);
return "Saved Successfully";
}
}