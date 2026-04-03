package hospitalManagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import hospitalManagement.entity.Department;
@Repository
public interface DepartmentRepository extends JpaRepository<Department, Long>{

}
