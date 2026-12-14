package org.egworx.core_springboot.core.object.classx;

import java.util.Objects;

/*
 * The Proper Util Class:
 * 
 * A. Core Implementation Rules:
 * 1. Make the Class final: This prevents other classes from subclassing your 
 *    utility class. Since utility methods are static, extending them serves no 
 *    functional purpose and violates clean OOP principles.
 * 2. Enforce a Private Constructor: Always declare a private no-args constructor. 
 *    This stops developers from using the new keyword to instantiate an object of 
 *    your utility class. For extra safety, throw an UnsupportedOperationException 
 *    inside it to prevent accidental initialization via Java Reflection.
 * 3. Make constants public, static, and final.
 * 4. Methods must be public, static, stateless, and thread-safe.
 * 5. Never use abstract as a shortcut: While making a class abstract stops 
 *    instantiation, it actually signals to developers that the class should be 
 *    inherited or extended, creating architectural confusion. Stick to 
 *    final + private constructor.

 * B. Functional & Architectural Best Practices:
 * 1. Ensure Strict Statelessness: Utility methods must be pure functions. They 
 *    should take inputs, return an output, and depend only on the arguments passed 
 *    into them. Never hold a mutable state (non-final static fields) inside the 
 *    class, as this introduces critical thread-safety bugs in multi-threaded 
 *    applications (like Web/Spring apps).
 * 2. Narrow the Scope and Naming: Avoid creating a single CommonUtil or 
 *    GeneralUtils class where unrelated methods go to die. As emphasized by the 
 *    software engineering community on Stack Overflow, you should steer clear of 
 *    vague terms like util, misc, or shared, and instead name classes strictly by 
 *    function (e.g., StringUtils, DateConversionUtils, MathUtils). If a utility 
 *    class gets too big, split it.
 * 3. Handle Nulls Defensively: Utility methods are shared globally across a 
 *    codebase. Always assume inputs could be null, and use native tools like 
 *    Objects.requireNonNull() or safe fallback logic to avoid throwing unhandled 
 *    NullPointerExceptions downstream.
 * 4. Don't Reinvent the Wheel: Before creating a custom utility method, check if it 
 *    already exists in the Java standard library (like java.util.Objects or java.time) 
 *    or widely adopted open-source libraries like Apache Commons (StringUtils), Guava, 
 *    or Jackson (for JSON parsing).
 */

// 1. Make class final so it cannot be subclassed
public final class ClassxUtil {
	// 2. Make constructor private to prevent instantiation. Raise an error if reflection tries to break it
    private ClassxUtil() {
        //throw new AssertionError("This is a utility class and cannot be instantiated.");
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated.");
    }
    
    // 3. Make constants public, static, and final
    public static final int MAX_USERNAME_LENGTH = 50;
    
    // 4. Methods must be public, static, stateless, and thread-safe

    /**
     * Repeats a string a specified number of times with a delimiter.
     *
     * @param input     the string to repeat (must not be null)
     * @param delimiter the separator between repetitions (must not be null)
     * @param count     the number of repetitions (must be >= 0)
     * @return the joined string
     * @throws NullPointerException     if input or delimiter is null
     * @throws IllegalArgumentException if count is negative
     */
    public static String repeatWithDelimiter(String input, String delimiter, int count) {
        // 2. Fail-fast null validation with clear messages
        Objects.requireNonNull(input, "input must not be null");
        Objects.requireNonNull(delimiter, "delimiter must not be null");

        if (count < 0) {
            throw new IllegalArgumentException("count must not be negative: " + count);
        }
        if (count == 0) {
            return "";
        }

        return String.join(delimiter, java.util.Collections.nCopies(count, input));
    }

    /**
     * Example using a Supplier for expensive error message formatting.
     */
    public static String formatUserTag(String username, String role) {
        Objects.requireNonNull(username, "username must not be null");
        // 3. Lazy evaluation avoids string concatenation unless an error actually occurs
        Objects.requireNonNull(role, () -> "role must not be null for user: " + username);

        return username.trim() + " [" + role.toUpperCase() + "]";
    }
}