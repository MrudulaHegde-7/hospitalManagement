package hospitalManagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import hospitalManagement.entity.Insurance;

@Repository
public interface InsuranceRepository extends JpaRepository<Insurance, Long>{

}
