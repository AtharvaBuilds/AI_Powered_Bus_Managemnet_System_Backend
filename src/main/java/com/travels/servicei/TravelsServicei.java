package com.travels.servicei;

import java.util.List;

import com.travels.entity.Travels;

public interface TravelsServicei {
	public void saveData(Travels t);
	public List<Travels> getAllData();
	public void deleteData(int busno);
	

}
