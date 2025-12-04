package com.SpringBoot.RestApi.BootRestMobile.Dao;

import org.springframework.data.repository.CrudRepository;

import com.SpringBoot.RestApi.BootRestMobile.Entity.Mobile;

public interface MobileRepository extends CrudRepository<Mobile,Integer>{
	
	public Mobile findById(int id);

}
