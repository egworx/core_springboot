package org.egworx.core_springboot.core.object.classx;

import org.egworx.core_springboot.util.PrintJsonUtil;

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