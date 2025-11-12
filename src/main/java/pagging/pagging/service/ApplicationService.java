package pagging.pagging.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import pagging.pagging.Entity.Applicant;
import pagging.pagging.Reposistory.ApplicationJPARepo;
import pagging.pagging.Reposistory.ApplicationRepo;
import pagging.pagging.Reposistory.ApplicationpagingandSortingRepo;

@Service
public class ApplicationService {

	@Autowired
	ApplicationRepo applicationRepo;

	@Autowired
	ApplicationpagingandSortingRepo applicationpagingandSortingRepo;

	@Autowired
	ApplicationJPARepo applicationJPARepo;

	public List<Applicant> getAllApplicants() {
		return applicationRepo.findAll();
	}

	public Applicant saveApplicantCrud(Applicant app) {
		return applicationRepo.save(app);
	}

	public Iterable<Applicant> getAppicantsWithpagination(int page, int size) {
		return applicationpagingandSortingRepo.findAll(PageRequest.of(page, size));
 
	}

	public Applicant saveApplicantJPA(Applicant app) {
		return applicationJPARepo.save(app);
	}

	public List<Applicant> getAllApplicantsByEmail(String email) {
		return (List<Applicant>) applicationJPARepo.findByEmail(email);
	}

	public List<Applicant> getApplicantByPartailName(String name) {
		return applicationJPARepo.findByPartialEmail(name);
	}

}
