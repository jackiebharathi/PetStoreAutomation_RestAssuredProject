package api.test;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import api.endpoints.UserEndPoints;
import api.payload.User;
import io.restassured.response.Response;

public class Usertest {

	Faker f;
	User userpayload;
	
	@BeforeClass
	public void setup() {
		f=new Faker();
		userpayload =  new User();
		
		userpayload.setId(f.idNumber().hashCode());
		String fname=f.name().firstName();
		String lname=f.name().lastName();
		userpayload.setUsername(fname+lname);
		userpayload.setFirstname(fname);
		userpayload.setLastname(lname);
		userpayload.setEmail(f.internet().safeEmailAddress());
		userpayload.setPassword(f.internet().password(5,10));
		userpayload.setPhone(f.phoneNumber().cellPhone());
		
	}
	
	@Test(priority=1)
	public void testpostuser() {
		Response re= UserEndPoints.createuser(userpayload);
        re.then().log().all();
		
		Assert.assertEquals(re.getStatusCode(), 200);
	
	}
	

	
	@Test(priority=2)
	public void testgetuser() {
		Response re= UserEndPoints.readuser(this.userpayload.getUsername());
		re.then().log().all();
		
		Assert.assertEquals(re.getStatusCode(), 200);
		//Assert.assertEquals(re.jsonPath().getString("username"), userpayload.getUsername());
	}
	
	@Test(priority=3)
	public void testputuser() {
		userpayload.setFirstname(f.name().firstName());
		userpayload.setLastname(f.name().lastName());
		userpayload.setEmail(f.internet().safeEmailAddress());
		
		Response re= UserEndPoints.updateuser(this.userpayload.getUsername(), userpayload);
		re.then().log().body();
		
		Assert.assertEquals(re.getStatusCode(), 200);
		
		Response res= UserEndPoints.readuser(this.userpayload.getUsername());
		Assert.assertEquals(res.getStatusCode(), 200);
		
	}
	
	@Test(priority=4)
	public void testdeleteuser() {
		Response re= UserEndPoints.deleteuser(this.userpayload.getUsername());
		Assert.assertEquals(re.getStatusCode(), 200);
		
	}
	
}
