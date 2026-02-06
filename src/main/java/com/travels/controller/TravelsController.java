package com.travels.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.travels.entity.Travels;
import com.travels.servicei.TravelsServicei;

@CrossOrigin("*")
@RestController
public class TravelsController {
	@Autowired
	TravelsServicei servicei;
	
	@GetMapping("/getData")
	public List<Travels> getAllData() {
		List<Travels> tlist= servicei.getAllData();
		return tlist;
		
	}
	
	@PostMapping("/addData")
	public Travels addData(@RequestBody Travels t) {
		servicei.saveData(t);
		return t;
	}
	
	@DeleteMapping("/delete/{busno}")
	public void delete(@PathVariable int busno) {
		servicei.deleteData(busno);
	}
	

}
