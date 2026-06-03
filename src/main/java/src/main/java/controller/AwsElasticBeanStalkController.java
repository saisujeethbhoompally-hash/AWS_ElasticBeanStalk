package src.main.java.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AwsElasticBeanStalkController {
	@GetMapping("/elasticBeanStalkLink")
public String getAwsElasticBeanStalkValue() {
	String st=" This is elastic bean stalk web application ";
	return st;
}
}
