package org.egworx.core_springboot.core.common;

import java.util.Objects;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public class TestObject {
	@Min(value = 1, message = "Id must be greater than 1")
	private Integer testId;
	
	@NotBlank(message = "Name cannot be empty or whitespace")
	private String name;
	
	@NotBlank(message = "Age cannot be empty or whitespace")
	@Min(value = 18, message = "Age must be at least 18")
    @Max(value = 100, message = "Age cannot be greater than 100")
	private int age;
	
	@NotBlank(message = "SSN cannot be empty or whitespace")
	private int ssn;
	
	@NotBlank(message = "Birthplace cannot be empty or whitespace")
	private String birthPlace;
	
	@Min(value = 4, message = "Height must be at least 4 feet")
    @Max(value = 8, message = "Height cannot be greater than 8 feet")
    private double height;
    
	@Min(value = 40, message = "Weight must be at least 18 lbs")
    @Max(value = 400, message = "Weight cannot be greater than 400 lbs")
    private double weight;
    
    private long bankAccount;
    
    public TestObject(TestObject testObject) {
    	super();
		this.testId = testObject.getTestId();
		this.name = testObject.getName();
		this.age = testObject.getAge();
		this.ssn = testObject.getSsn();
		this.birthPlace = testObject.getBirthPlace();
        this.height = testObject.getHeight();
        this.weight = testObject.getWeight();
        this.bankAccount = testObject.getBankAccount();
    }
	
	public TestObject(Integer testId, String name, int age, int ssn, String birthPlace, double height, double weight, long bankAccount) {
		super();
		this.testId = testId;
		this.name = name;
		this.age = age;
		this.ssn = ssn;
		this.birthPlace = birthPlace;
        this.height = height;
        this.weight = weight;
        this.bankAccount = bankAccount;
	}
	
	public Integer getTestId() {
		return testId;
	}

	public void setTestId(Integer testId) {
		this.testId = testId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public int getSsn() {
		return ssn;
	}

	public void setSsn(int ssn) {
		this.ssn = ssn;
	}

	public String getBirthPlace() {
		return birthPlace;
	}

	public void setBirthPlace(String birthPlace) {
		this.birthPlace = birthPlace;
	}

	public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public long getBankAccount() {
		return bankAccount;
	}

	public void setBankAccount(long bankAccount) {
		this.bankAccount = bankAccount;
	}

	@Override
	public int hashCode() {
		return Objects.hash(Integer.valueOf(age), Long.valueOf(bankAccount), birthPlace, Double.valueOf(height), name,
				Integer.valueOf(ssn), Double.valueOf(weight));
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		TestObject other = (TestObject) obj;
		return age == other.age && bankAccount == other.bankAccount && Objects.equals(birthPlace, other.birthPlace)
				&& Double.doubleToLongBits(height) == Double.doubleToLongBits(other.height)
				&& Objects.equals(name, other.name) && ssn == other.ssn
				&& Double.doubleToLongBits(weight) == Double.doubleToLongBits(other.weight);
	}

	@Override
	public String toString() {
		return "TestObject [name=" + name + ", age=" + age + ", ssn=" + ssn + ", birthPlace=" + birthPlace + ", height="
				+ height + ", weight=" + weight + ", bankAccount=" + bankAccount + "]";
	}
}
