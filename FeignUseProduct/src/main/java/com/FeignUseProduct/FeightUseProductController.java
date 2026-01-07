package com.FeignUseProduct;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FeightUseProductController {
@Autowired
FeignProduct fp;
@Autowired
FeignGST fg;
@Autowired
FeignUseService fs;
FeightUseProductController pc;
List<PojoProduct> a=new ArrayList<>();
@RequestMapping(value="getAll")
public List<PojoProduct> getAll(){
	a= fp.getAll();	
return a;
}

}

