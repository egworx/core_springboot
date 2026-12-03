package org.egworx.core_springboot.core.object.classx;

import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

import org.egworx.core_springboot.core.common.TestObject;

/* 
 * The Proper Immutable Class:
 * 
 * A. Core Rules for True Immutability:
 * 1. Prevent subclassing. Declare the class final (or use a Java record, which is 
 *    implicitly final) so subclasses cannot override methods to expose mutable state.
 * 2. Lock down fields. Make all fields private and final.
 * 3. Do not provide setter methods.
 * 4. Deep-copy on the way in. In the constructor, never assign incoming collections 
 *    directly. Create a brand-new collection and clone every mutable element inside it.
 * 5. Return unmodifiable views or deep copies on the way out. If the elements inside your 
 *    collection are already immutable (e.g., String, Integer), returning List.copyOf() or 
 *    Map.copyOf() in getters is safe and fast. If the elements themselves are mutable 
 *    (e.g., Date, custom mutable POJOs, or nested Lists), your getter must return a fresh 
 *    deep copy every time it is called.
 * 6. Do not leak this during construction. Avoid passing this to external threads or event 
 *    listeners inside the constructor before initialization finishes.
 * 7. Override hashCoe(), equals(), and toString().
 * 
 * B. Key Rules to Keep in Mind:
 * 1. Immutable elements don't need .map() copying. If your collection holds immutable types 
 *    like String, Integer, LocalDate, or Java records, a shallow copy using List.copyOf() 
 *    or Map.copyOf() is completely safe and faster.
 * 2. Protect both the constructor and the getters. Making the List or Map unmodifiable stops 
 *    callers from adding or removing entries, but if the elements inside are mutable, callers 
 *    can still modify them via getTasks().get(0).setName(...) unless your getters also return 
 *    deep copies.
 * 3. Watch out for null values. Both Collectors.toUnmodifiableList() and 
 *    Collectors.toUnmodifiableMap() throw a NullPointerException if any key, value, or element 
 *    is null. If you need to allow nulls, collect into a standard ArrayList or HashMap and 
 *    wrap it with Collections.unmodifiableList() / Collections.unmodifiableMap().
 * 4. Consider Java Records for cleaner syntax. In modern Java, you can use a record with a 
 *    compact constructor to handle the defensive deep copy without writing boilerplate fields 
 *    and equals/hashCode methods.
 * 
 * C. Common Pitfalls to Avoid:
 *    Trap                             | Why It Breaks Immutability                         | The Fix
 *    =======================================================================================================================================
 *    Collections.unmodifiableMap(map) | Creates a read-only view backed by the original    | Copy into a new map (new HashMap<>(map))
 *                                     | map. Mutating the original map updates your class. | before wrapping, or use Map.copyOf(map).
 *    Map.copyOf(mutableValuesMap)     | Map.copyOf makes the map structure unmodifiable,   | Deep-copy every mutable key and value before 
 *                                     | not the objects stored inside it.                  | inserting them into the new map.
 *    Using Java record blindly        | A record makes its fields final, which only        | Override the compact constructor and getter 
 *                                     | protects the reference to a collection, not its    | methods in the record to perform deep 
 *                                     | contents.                                          | defensive copies.
 *    Third-party libraries            | Libraries like Google Guava (ImmutableMap,         | Always pair Guava/Vavr collections with 
 *                                     | ImmutableList) still allow mutable elements inside | immutable element types (like java.time.Instant 
 *                                     | their collections.                                 | instead of java.util.Date).
 */

public final class ClassxImmutable {
	private int classxId;
	private final String name;
    private final List<Date> timestamps; // List containing mutable Date objects
    private final Map<String, List<TestObject>> groupedTags; // Map containing mutable Lists

    public ClassxImmutable(String name, List<Date> timestamps, Map<String, List<TestObject>> groupedTags) {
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
		if (!(obj instanceof ClassxImmutable))
			return false;
		ClassxImmutable other = (ClassxImmutable) obj;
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
