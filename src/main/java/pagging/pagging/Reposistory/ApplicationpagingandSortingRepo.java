package pagging.pagging.Reposistory;

import org.springframework.data.repository.ListPagingAndSortingRepository;

import pagging.pagging.Entity.Applicant;

public interface ApplicationpagingandSortingRepo extends ListPagingAndSortingRepository<Applicant, Long> {

}
