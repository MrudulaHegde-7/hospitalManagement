package hospitalManagement.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import hospitalManagement.type.BloodGroupType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.*;
import java.util.*;
@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Table(name = "patient", uniqueConstraints = {
		@UniqueConstraint(name = "unique_email", columnNames = { "email" }) }, indexes = {
				@Index(name = "idx_email", columnList = "email") })
public class Patient {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@Column(nullable = false, length = 50)
	private String name;
	private LocalDate DOB;
	@Column(unique = true, nullable = false)
	private String email;
	private String gender;
	@Enumerated(EnumType.STRING)
	private BloodGroupType bloodGroup;
	@CreationTimestamp
	@Column(updatable = false)
	private LocalDateTime createdAt;
	
	@OneToOne(cascade = { CascadeType.ALL }, orphanRemoval = true)
	@JoinColumn(name = "patient_insurance_id") // owning side
	private Insurance insurance;

	 @OneToMany(mappedBy = "patient", cascade = {CascadeType.REMOVE}, orphanRemoval = true, fetch = FetchType.EAGER)
	    private List<Appointment> appointments = new ArrayList<>();
}
