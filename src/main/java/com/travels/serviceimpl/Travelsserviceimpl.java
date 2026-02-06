package com.travels.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.travels.entity.Travels;
import com.travels.repository.TravelsRepository;
import com.travels.servicei.TravelsServicei;

@Service
public class Travelsserviceimpl implements TravelsServicei {

	@Autowired
	TravelsRepository travelsRepository;
	
	@Override
	public void saveData(Travels t) {
		travelsRepository.save(t);
		
	}

	@Override
	public List<Travels> getAllData() {
		List<Travels> tlist= (List<Travels>) travelsRepository.findAll();
		return tlist;
	}


	@Override
	public void deleteData(int busno) {
		travelsRepository.deleteById(busno);
		
	}

}
