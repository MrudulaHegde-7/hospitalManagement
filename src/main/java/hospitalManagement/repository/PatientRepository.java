package hospitalManagement.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import hospitalManagement.entity.Patient;

@Repository
public interface PatientRepository extends JpaRepository<Patient, Long> {
	@Query(value = "select * from patient", nativeQuery = true)
	Page<Patient> findAllPatients(Pageable pageable);
}
