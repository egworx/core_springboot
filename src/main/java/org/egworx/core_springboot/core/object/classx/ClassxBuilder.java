package org.egworx.core_springboot.core.object.classx;

import org.egworx.core_springboot.util.PrintJsonUtil;

/* The Proper Builder Class:
 * 
 * The Builder design pattern in Java is a creational pattern that separates the construction 
 * of a complex object from its representation, allowing you to construct objects step-by-step. 
 * It is most commonly implemented in Java using a static nested builder class and fluent 
 * method chaining to avoid messy, multi-parameter constructors.
 * 
 * Why Use the Builder Pattern?
 * 1. Eliminates telescoping constructors. Instead of writing dozens of overloaded constructors 
 *    for different combinations of optional fields, you provide a single, readable chain of 
 *    methods.
 * 2. Supports object immutability. Unlike standard JavaBeans (which rely on public setters), a 
 *    builder lets you validate and set all values before instantiating an immutable target object.
 * 3. Improves code readability. Named methods like .setEmail(...) make it obvious what each 
 *    argument represents, preventing bugs caused by swapping parameters of the same type.
 *    
 * Where You Will See This in the Java Ecosystem? The Builder pattern is built directly into 
 * standard Java libraries and popular frameworks:
 * 1. Java 11+ HttpRequest.newBuilder(). The native Java HTTP client uses this exact approach to 
 *    configure URIs, headers, and timeouts.
 * 2. StringBuilder and StringBuffer. Both classes use .append() method chaining to construct 
 *    strings efficiently in memory without creating intermediate objects.
 * 3. Lombok's @Builder Annotation. Users on Reddit widely note that developers rarely write this 
 *    boilerplate manually anymore. Adding @Builder from Project Lombok automatically generates the 
 *    inner builder class at compile time.
 * 4. SQL Query Builders and Schedulers. Frameworks like Hibernate (CriteriaBuilder) and Quartz 
 *    Scheduler (JobBuilder and TriggerBuilder) rely on builders to assemble database queries and 
 *    background tasks step-by-step.
 */

public class ClassxBuilder {
	// Final fields ensure the constructed object is immutable
	private final String firstName; // required
    private final String lastName;  // required
    private final int age;          // optional
    private final String email;     // optional
    
    // Private constructor forces instantiation through the Builder
    private ClassxBuilder(Builder builder) {
        this.firstName = builder.firstName;
        this.lastName = builder.lastName;
        this.age = builder.age;
        this.email = builder.email;
    }
    
    // Getters (no setters to preserve immutability)
	public String getFirstName() {
		return firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public int getAge() {
		return age;
	}

	public String getEmail() {
		return email;
	}
	
	// Static nested Builder class
    public static class Builder {
        // Required parameters
        private final String firstName;
        private final String lastName;

        // Optional parameters initialized to default values
        private int age = 0;
        private String email = "";

        // Builder constructor enforces required fields
        public Builder(String firstName, String lastName) {
            this.firstName = firstName;
            this.lastName = lastName;
        }

        // Fluent setter methods return 'this' for method chaining
        public Builder age(int age) {
            this.age = age;
            
            return this;
        }

        public Builder email(String email) {
            this.email = email;
            
            return this;
        }

        // Final method to construct and return the User object
        public ClassxBuilder build() {
            // Optional: add field validation logic here before returning
            return new ClassxBuilder(this);
        }
    }

	public static void main(String[] args) {
		PrintJsonUtil pju = new PrintJsonUtil();
		
		// Creating a user with all fields
		ClassxBuilder fullUser = new ClassxBuilder.Builder("Jane", "Doe")
                .age(28)
                .email("jane.doe@example.com")
                .build();
		System.out.println("ClassxBuilder (full): " + pju.printJson(fullUser, "pretty"));

        // Creating a user with only required fields
		ClassxBuilder minimalUser = new ClassxBuilder.Builder("John", "Smith")
                .build();
		System.out.println("ClassxBuilder (full): " + pju.printJson(minimalUser, "pretty"));
	}
}