package com.SpringBoot.RestApi.BootRestMobile.Services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.SpringBoot.RestApi.BootRestMobile.Dao.MobileRepository;
import com.SpringBoot.RestApi.BootRestMobile.Entity.Mobile;

@Service
public class MobileService {
	
	@Autowired
	private MobileRepository mobileRepository;
	
	//Get All Mobile
	public List<Mobile> getAllMobiles()
	{
		List<Mobile> list=(List<Mobile>)this.mobileRepository.findAll();
		return list;
	}
	
	//Get Single Mobile By Id
	public Mobile getMobileById(int id)
	{
		Mobile mobile=null;
		try {
			mobile=this.mobileRepository.findById(id);
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return mobile;
	}
	
	//Adding Mobile
	
	public Mobile addMobile(Mobile m)
	{
		Mobile result=mobileRepository.save(m);
		return result;
	}
	
	//Delete Mobile
	public void deleteMobile(int mid)
	{
		mobileRepository.deleteById(mid);
	}
	
	//Update Mobile
	public void updateMobile(Mobile mobile ,int mobileId)
	{
		mobile.setId(mobileId);
		mobileRepository.save(mobile);
	}

}






