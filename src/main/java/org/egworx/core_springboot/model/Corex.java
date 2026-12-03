package org.egworx.core_springboot.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "corex")
public class Corex {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long ccId;
	
	@Column(nullable=true)
	private Long corexId;
	
	@Column(nullable=true)
	private Long coreId;
	
	@Column(nullable=true)
	private String name;

	public Long getDCcId() {
		return ccId;
	}

	public void setCcId(Long ccId) {
		this.ccId = ccId;
	}

	public Long getCorexId() {
		return corexId;
	}

	public void setCorexId(Long corexId) {
		this.corexId = corexId;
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
}
