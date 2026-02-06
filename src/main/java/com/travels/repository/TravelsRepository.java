package com.travels.repository;

import org.springframework.data.repository.CrudRepository;

import com.travels.entity.Travels;

public interface TravelsRepository extends CrudRepository<Travels, Integer> {

}
