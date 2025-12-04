package com.SpringBoot.RestApi.BootRestMobile.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.SpringBoot.RestApi.BootRestMobile.Entity.Mobile;
import com.SpringBoot.RestApi.BootRestMobile.Services.MobileService;

@RestController
public class MobileController {
	@Autowired
	private MobileService mobileservice;
	
	
	//get all mobile handler
	@GetMapping("/mobiles")
	public List<Mobile> getMobiles()
	{
		return this.mobileservice.getAllMobiles();
	}
	//get single book handler
		@GetMapping("/mobiles/{id}")
		public Mobile getMobile(@PathVariable("id") int id)
		{
			return mobileservice.getMobileById(id);
		}
		
		//new book handler
		@PostMapping(value="/mobiles")
		public Mobile addMobile(@RequestBody Mobile mobile)
		{
			Mobile m=this.mobileservice.addMobile(mobile);
			System.out.println(mobile);
			return m;
		}
		//Delete book handler
		@DeleteMapping("/mobiles/{mobileId}")
		public void deleteBook(@PathVariable("mobileId")int mobileId)
		{
			this.mobileservice.deleteMobile(mobileId);
		}
		
		//Update book handler
		@PutMapping("/mobiles/{mobileId}")
		public Mobile updateMobile(@RequestBody Mobile mobile, @PathVariable("mobileId") int mobileId)
		{
			this.mobileservice.updateMobile(mobile,mobileId);
			return mobile;
		}

}
