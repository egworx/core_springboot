package org.egworx.core_springboot.core.object.classx;

import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

import org.egworx.core_springboot.core.common.TestObject;

/*
 * A proper DTO class:
 * 
 * 1. Prevent subclassing. Declare the class final (or use a Java record, which is 
 *    implicitly final) so subclasses cannot override methods to expose mutable state.
 * 2. Lock down fields. Make all fields private and final.
 * 3. Do not provide setter methods.
 * 4. Provide an all-argument constructor.
 * 5. When to skip deep copying mutable fields like collections and maps (most common):
 *    1. REST/GraphQL APIs: Frameworks like Jackson serialize the DTO to JSON immediately 
 *       and discard it. Deep copying adds unnecessary CPU and memory overhead.
 *    2. Short-Lived Transfers: Moving data from a service layer to a controller in a 
 *       single-threaded request lifecycle rarely risks accidental mutation.
 *    3. Performance-Critical Paths: Creating deep copies of large lists or nested maps 
 *       during high-throughput operations degrades performance.
 * 6. When to deep copy mutable fields like collections and maps:
 *    1. Shared State & Caching: If the DTO is stored in a cache (like Caffeine or Redis) 
 *       or held in memory by multiple components, one caller modifying a list will corrupt 
 *       the data for everyone else.
 *    2. Multithreading: Passing a DTO with mutable collections between threads invites 
 *       ConcurrentModificationException or subtle race conditions.
 *    3. Strict Immutability Contracts: If you are modeling the DTO as a true Value Object 
 *       or using Java records to guarantee immutability, shallow references break that 
 *       contract.
 * 7. Override hashCoe(), equals(), and toString().
 */

public class ClassxDto {
	private int classxId;
	private final String name;
    private final List<Date> timestamps; // List containing mutable Date objects
    private final Map<String, List<TestObject>> groupedTags; // Map containing mutable Lists

    public ClassxDto(String name, List<Date> timestamps, Map<String, List<TestObject>> groupedTags) {
        this.name = Objects.requireNonNull(name, "name cannot be null");
        Objects.requireNonNull(timestamps, "timestamps cannot be null");
        Objects.requireNonNull(groupedTags, "groupedTags cannot be null");

        // 1. Deep copy the List of mutable Date objects (loop)
        /*List<Date> copiedDates = new ArrayList<>(timestamps.size());
        for (Date date : timestamps) {
            copiedDates.add(date == null ? null : new Date(date.getTime()));
        }
        this.timestamps = Collections.unmodifiableList(copiedDates);*/
        
        // 1. Deep copy the List of mutable Date objects (stream)
        this.timestamps = timestamps.stream()
        		.map(ts -> new Date())
        		.collect(Collectors.toUnmodifiableList());

        // 2. Deep copy the Map and its nested mutable Lists (loop)
        /*Map<String, List<TestObject>> copiedMap = new HashMap<>(groupedTags.size());
        for (Map.Entry<String, List<TestObject>> entry : groupedTags.entrySet()) {
            String key = entry.getKey(); // String is already immutable
            List<TestObject> valueList = entry.getValue();
            // List.copyOf creates an unmodifiable copy (rejects nulls)
            copiedMap.put(key, valueList == null ? null : List.copyOf(valueList));
        }
        this.groupedTags = Collections.unmodifiableMap(copiedMap);*/
        
        // 2. Deep copy the Map and its nested mutable Lists (stream)
        this.groupedTags = groupedTags.entrySet().stream()
                .collect(Collectors.toUnmodifiableMap(
                        Map.Entry::getKey, // Strings are immutable; safe to reuse
                        entry -> entry.getValue().stream()
                                .map(TestObject::new) // Deep copy each TestObject
                                .collect(Collectors.toUnmodifiableList())
                ));
    }
    
    public int getClassxId() {
		return classxId;
	}

    public String getName() {
        return name; // Safe: String is immutable
    }

    public List<Date> getTimestamps() {
        // Must return a fresh deep copy because Date is mutable (loop)
        /*List<Date> defensiveCopy = new ArrayList<>(timestamps.size());
        for (Date date : timestamps) {
            defensiveCopy.add(date == null ? null : new Date(date.getTime()));
        }
        return Collections.unmodifiableList(defensiveCopy);*/
    	
    	// Must return a fresh deep copy because Date is mutable (stream)
    	return timestamps.stream()
        		.map(ts -> new Date())
        		.collect(Collectors.toUnmodifiableList());
    }

    public Map<String, List<TestObject>> getGroupedTags() {
        return groupedTags.entrySet().stream()
                .collect(Collectors.toUnmodifiableMap(
                        Map.Entry::getKey, // Strings are immutable; safe to reuse
                        entry -> entry.getValue().stream()
                                .map(TestObject::new) // Deep copy each TestObject
                                .collect(Collectors.toUnmodifiableList())
                ));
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
	    result = 31 * result + (timestamps != null ? timestamps.hashCode() : 0);
	    result = 31 * result + (groupedTags != null ? groupedTags.hashCode() : 0);
	    
	    return result;
	}*/

    /*
	 * Generated by the Eclipse IDE.
	 */
    @Override
	public int hashCode() {
		return Objects.hash(
					Integer.valueOf(classxId), 
					groupedTags, 
					name, 
					timestamps);
	}

    /*
	 * Generated by the Eclipse IDE.
	 */
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (!(obj instanceof ClassxDto))
			return false;
		ClassxDto other = (ClassxDto) obj;
		return classxId == other.classxId && Objects.equals(groupedTags, other.groupedTags)
				&& Objects.equals(name, other.name) && Objects.equals(timestamps, other.timestamps);
	}

	/*
	 * Generated by the Eclipse IDE.
	 */
	@Override
	public String toString() {
		return "ClassxImmutable [name=" + name + ", timestamps=" + timestamps + ", groupedTags=" + groupedTags + "]";
	}
}
