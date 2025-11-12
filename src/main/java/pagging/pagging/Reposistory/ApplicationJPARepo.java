package pagging.pagging.Reposistory;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import pagging.pagging.Entity.Applicant;

public interface ApplicationJPARepo extends JpaRepository<Applicant,Long> {
	List<Applicant> findByEmail(String email);
	
	
	@Query("SELECT a from Applicant a where a.name LIKE %:name% ")
	List<Applicant> findByPartialEmail(@Param("name") String name);

}
