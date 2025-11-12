package pagging.pagging.Reposistory;

import org.springframework.data.repository.ListCrudRepository;
import org.springframework.stereotype.Repository;

import pagging.pagging.Entity.Applicant;

@Repository
public interface ApplicationRepo extends ListCrudRepository<Applicant, Long> {
	

}
//at older version we are having CRUDReposirtory to overcome to list in service we have added ListCRUDReposistory 