package org.egworx.core_springboot.dto.request;

import java.util.List;
import java.util.Map;

import org.egworx.core_springboot.core.common.TestObject;
import org.egworx.core_springboot.dto.CoreDto;
import org.egworx.core_springboot.validation.OnCreate;
import org.egworx.core_springboot.validation.OnUpdate;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class CoreRequestDto {
	Long coreId;
	
	@NotBlank(message = "Name cannot be empty or whitespace")
	String name;
	
	@Email(message = "Invalid email format", groups = {OnCreate.class, OnUpdate.class})
    @NotBlank(message = "Email is required", groups = {OnCreate.class, OnUpdate.class})
	String email;
	
	@NotNull(message = "Last amount cannot be null", groups = OnCreate.class)
    @Positive(message = "Last amount must be positive", groups = {OnCreate.class, OnUpdate.class})
	Double lastAmount;
	
	Boolean status;
	
	@NotNull(message = "Shipping address cannot be null")
    @Valid
	TestObject testObject;
	
	@NotEmpty(message = "The TestObject list cannot be empty")
	List<@Valid TestObject> testObjectList;
	
	@NotEmpty(message = "The preferences map cannot be empty")
	Map<@NotBlank(message = "Preferences key cannot be blank") String, @Valid CoreDto> preferences;
	
	public CoreRequestDto() {
		
	}

	public CoreRequestDto(Long coreId, String name, String email, Double lastAmount, Boolean status) {
		super();
		this.coreId = coreId;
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

	public TestObject getTestObject() {
		return testObject;
	}

	public void setTestObject(TestObject testObject) {
		this.testObject = testObject;
	}

	public List<TestObject> getTestObjectList() {
		return testObjectList;
	}

	public void setTestObjectList(List<TestObject> testObjectList) {
		this.testObjectList = testObjectList;
	}

	public Map<String, CoreDto> getPreferences() {
		return preferences;
	}

	public void setPreferences(Map<String, CoreDto> preferences) {
		this.preferences = preferences;
	}
}
