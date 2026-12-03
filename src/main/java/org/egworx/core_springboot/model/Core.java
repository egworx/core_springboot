package org.egworx.core_springboot.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "core")
public class Core {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long coreId;
	
	@Column(nullable=true)
	private String name;
	
	@Column(nullable=true)
	private String email;
	
	@Column(nullable=true)
	private Double lastAmount;
	
	@Column(nullable=true)
	private Boolean status;
	
	public Core() {}

	public Core(String name, String email, Double lastAmount, Boolean status) {
		super();
		this.name = name;
		this.email = email;
		this.lastAmount = lastAmount;
		this.status = status;
	}

	public Long getCoreId() {
		return coreId;
	}

	public void setCoreId(Long coreId) {
		this.coreId = coreId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public Double getLastAmount() {
		return lastAmount;
	}

	public void setLastAmount(Double lastAmount) {
		this.lastAmount = lastAmount;
	}
	
	public Boolean getStatus() {
		return status;
	}

	public void setStatus(Boolean status) {
		this.status = status;
	}
}
