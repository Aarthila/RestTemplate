package com.RestTemplate.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
public class RestTemplateController {
	@Autowired
	RestTemplate rt;
	@GetMapping("/gethello")
	public String getHello()
	{
		String url="http://localhost:8080/get";
		ResponseEntity<String> x=rt.exchange(url,HttpMethod.GET,null,String.class);
		String b=x.getBody();
		return b;
	}
	@GetMapping("/geturl")
	public Integer getUrl()
	{
		String url="http://localhost:8080/get8?a=7&b=5";
		ResponseEntity<Integer> x=rt.exchange(url, HttpMethod.GET,null,Integer.class);
		Integer b=x.getBody();
		return b;
	}
	@GetMapping("/getuser")
	public String getUser()
	{
		String url="http://localhost:8080/get4/Onesoft/Onesoft@994030";
		ResponseEntity<String> x=rt.exchange(url, HttpMethod.GET,null,String.class);
		String b=x.getBody();
		return b;
	}
	@GetMapping("/getAllvalue")
	public List<PojoMobile> getpojo()
	{ 
		String url="http://localhost:8082/mob/api/getvalue";
		ResponseEntity<List<PojoMobile>> x=rt.exchange(url, HttpMethod.GET,null,new ParameterizedTypeReference<List<PojoMobile>>(){});
		List<PojoMobile> b=x.getBody();
		return b;
	}

}
