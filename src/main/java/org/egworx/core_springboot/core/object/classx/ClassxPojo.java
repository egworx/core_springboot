package org.egworx.core_springboot.core.object.classx;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Objects;

import org.egworx.core_springboot.core.common.TestObject;

/* 
 * The Proper POJO:
 * 
 * 1. The class should be public and ideally implement Serializable for data transfer
 * 2. All fields should be private.
 * 3. Always provide a public no-argument constructor (required by frameworks like 
 *    Spring/Hibernate).
 * 4. Provide a parameterized constructor for convenience.
 * 5. Provide standard getters and setters.
 * 6. Override hashCode() and equals() for proper object comparison in HashSet or 
 *    HashMap.
 * 7. Override toString() for clean console logs and debugging.
 * 8. It should not extend external framework classes, implement framework interfaces, 
 *    or contain business logic.
 */

public class ClassxPojo implements Serializable {
	/* 
	 * serialVersionUID should explicitly be declared in virtually every class that 
	 * implements the Serializable interface.
	 * 
	 * The @Serial annotation ensures the compiler checks syntax accuracy 
	 * (available in Java 14+).
	 */
    @Serial 
    private static final long serialVersionUID = 1L;
	/*
	 * Use primitives as standard choice due to performance and safety benefits 
	 * (eliminates NullPointerException risks, reduces memory and CPU overhead).
	 * 
	 * Use wrappers instead of primitives if working with DTOs, JSON, generics, 
	 * collections, database and ORM mappings (JPA/Hibernate), or when 0 or 
	 * false carries a real meaning that differs from "not provided".
	 */
	private int classxId;
	private String name;
	private String name_extended;	// Optional
	
	private List<TestObject> testObjectList;
	private List<String> stringList;	// Optional
	
	private Map<String, List<TestObject>> testObjectMap;
	private Map<Integer, Date> dateMap;	// Optional
	
	private int intVar;	// Optional
	
	private double doubleVar1;
	private double doubleVar2;	// Optional
	
	public ClassxPojo() {
		
	}
	
	/* 
	 * Copy constructor to create shallow or deep copies of objects inside a 
	 * stream (for example, to safely mutate items without affecting the original 
	 * collection). A copy constructor lets you write clean method references 
	 * like .map(User::new)
	 */
	public ClassxPojo(ClassxPojo classx) {
		super();
		this.classxId = classx.getClassxId();
		this.name = classx.getName();
		this.name_extended = classx.getName_extended();
		this.testObjectList = classx.getTestObjectList();
		this.stringList = classx.getStringList();
		this.testObjectMap = classx.getTestObjectMap();
		this.dateMap = classx.getDateMap();
		this.intVar = classx.getIntVar();
		this.doubleVar1 = classx.getDoubleVar1();
		this.doubleVar2 = classx.getDoubleVar2();
	}

	public ClassxPojo(int classxId, String name, String name_extended, List<TestObject> testObjectList,
			List<String> stringList, Map<String, List<TestObject>> testObjectMap, Map<Integer, Date> dateMap,
			int intVar, double doubleVar1, double doubleVar2) {
		super();
		this.classxId = classxId;
		this.name = name;
		this.name_extended = name_extended;
		this.testObjectList = testObjectList;
		this.stringList = stringList;
		this.testObjectMap = testObjectMap;
		this.dateMap = dateMap;
		this.intVar = intVar;
		this.doubleVar1 = doubleVar1;
		this.doubleVar2 = doubleVar2;
	}
	
	public int getClassxId() {
		return classxId;
	}

	public void setClassxId(int classxId) {
		this.classxId = classxId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getName_extended() {
		return name_extended;
	}

	public void setName_extended(String name_extended) {
		this.name_extended = name_extended;
	}

	public List<TestObject> getTestObjectList() {
		return testObjectList;
	}

	public void setTestObjectList(List<TestObject> testObjectList) {
		this.testObjectList = testObjectList;
	}

	public List<String> getStringList() {
		return stringList;
	}

	public void setStringList(List<String> stringList) {
		this.stringList = stringList;
	}

	public Map<String, List<TestObject>> getTestObjectMap() {
		return testObjectMap;
	}

	public void setTestObjectMap(Map<String, List<TestObject>> testObjectMap) {
		this.testObjectMap = testObjectMap;
	}

	public Map<Integer, Date> getDateMap() {
		return dateMap;
	}

	public void setDateMap(Map<Integer, Date> dateMap) {
		this.dateMap = dateMap;
	}

	public int getIntVar() {
		return intVar;
	}

	public void setIntVar(int intVar) {
		this.intVar = intVar;
	}

	public double getDoubleVar1() {
		return doubleVar1;
	}

	public void setDoubleVar1(double doubleVar1) {
		this.doubleVar1 = doubleVar1;
	}

	public double getDoubleVar2() {
		return doubleVar2;
	}

	public void setDoubleVar2(double doubleVar2) {
		this.doubleVar2 = doubleVar2;
	}
	
	/*
	 * The traditional way (high performance). Has issues with mutable collections.
	 */
	/*@Override
	public int hashCode() {
	    // Start with a non-zero prime number
	    int result = 17; 
	    
	    // Multiply by a small prime (traditionally 31) and add field hashes
	    result = 31 * result + classxId;
	    result = 31 * result + (name != null ? name.hashCode() : 0);
	    result = 31 * result + (name_extended != null ? name_extended.hashCode() : 0);
	    result = 31 * result + (testObjectList != null ? testObjectList.hashCode() : 0);
	    result = 31 * result + (stringList != null ? stringList.hashCode() : 0);
	    result = 31 * result + (testObjectMap != null ? testObjectMap.hashCode() : 0);
	    result = 31 * result + (dateMap != null ? dateMap.hashCode() : 0);
	    result = 31 * result + Integer.hashCode(intVar);
	    result = 31 * result + Double.hashCode(doubleVar1);
	    result = 31 * result + Double.hashCode(doubleVar2);
	    
	    return result;
	}*/

	/*
	 * Generated by the Eclipse IDE.
	 */
	@Override
	public int hashCode() {
		return Objects.hash(
					Integer.valueOf(classxId), 
					dateMap, 
					Double.valueOf(doubleVar1), 
					Double.valueOf(doubleVar2),
					Integer.valueOf(intVar), 
					name, 
					name_extended, 
					stringList, 
					testObjectList, 
					testObjectMap);
	}
	
	/*
	 * Generated by the Eclipse IDE.
	 */
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		ClassxPojo other = (ClassxPojo) obj;
		return classxId == other.classxId && Objects.equals(dateMap, other.dateMap)
				&& Double.doubleToLongBits(doubleVar1) == Double.doubleToLongBits(other.doubleVar1)
				&& Double.doubleToLongBits(doubleVar2) == Double.doubleToLongBits(other.doubleVar2)
				&& intVar == other.intVar && Objects.equals(name, other.name)
				&& Objects.equals(name_extended, other.name_extended) && Objects.equals(stringList, other.stringList)
				&& Objects.equals(testObjectList, other.testObjectList)
				&& Objects.equals(testObjectMap, other.testObjectMap);
	}
	
	/*
	 * Generated by the Eclipse IDE (with instanceof).
	 */
	/*@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (!(obj instanceof Classx))
			return false;
		Classx other = (Classx) obj;
		return classxId == other.classxId && Objects.equals(dateMap, other.dateMap)
				&& Double.doubleToLongBits(doubleVar1) == Double.doubleToLongBits(other.doubleVar1)
				&& Double.doubleToLongBits(doubleVar2) == Double.doubleToLongBits(other.doubleVar2)
				&& intVar == other.intVar && Objects.equals(name, other.name)
				&& Objects.equals(name_extended, other.name_extended) && Objects.equals(stringList, other.stringList)
				&& Objects.equals(testObjectList, other.testObjectList)
				&& Objects.equals(testObjectMap, other.testObjectMap);
	}*/
	
	/*
	 * Generated by the Eclipse IDE.
	 */
	@Override
	public String toString() {
		return "Classx [classxId=" + classxId + ", name=" + name + ", name_extended=" + name_extended
				+ ", testObjectList=" + testObjectList + ", stringList=" + stringList + ", testObjectMap="
				+ testObjectMap + ", dateMap=" + dateMap + ", intVar=" + intVar + ", doubleVar1=" + doubleVar1
				+ ", doubleVar2=" + doubleVar2 + "]";
	}
}
