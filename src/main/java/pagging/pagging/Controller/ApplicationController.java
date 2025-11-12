package pagging.pagging.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.data.web.SpringDataWebProperties.Sort;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import pagging.pagging.Entity.Applicant;
import pagging.pagging.service.ApplicationService;

@RestController
@RequestMapping("/api/applicants")
public class ApplicationController {
	@Autowired
	ApplicationService appservice;

	@GetMapping
	public List<Applicant> getAllApplicants() {
		return appservice.getAllApplicants();

	}

//crud repo
	@PostMapping("/app")
	public Applicant saveApplicant(@RequestBody Applicant app) {
		return appservice.saveApplicantCrud(app);
	}

	// pagingandreposistory
	@GetMapping("/page")
	public Iterable<Applicant> getAppicantsWithpagination(@RequestParam(defaultValue = "0") int page,
			@RequestParam(defaultValue = "10") int size) {

		return appservice.getAppicantsWithpagination(page, size);

	}


	// jpa
	@PostMapping("/jpa1")
	public Applicant saveApplicantJPA(Applicant app) {
		return appservice.saveApplicantJPA(app);
	}

	@GetMapping("/findemail")
	public List<Applicant> findEmail(@RequestParam String email) {
		return appservice.getAllApplicantsByEmail(email);
	}
	
	
	@GetMapping("/getbyname")
	public List<Applicant> findname(@RequestParam String name){
		return appservice.getApplicantByPartailName(name);
	}

}
