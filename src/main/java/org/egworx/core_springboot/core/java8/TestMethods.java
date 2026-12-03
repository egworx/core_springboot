package org.egworx.core_springboot.core.java8;

public class TestMethods {
	public static void main(String[] args) {
		testComputeIfAbsentAndOthers();
		
		testObjectIdentityHashCodeStatic();
		
		TestMethods testMethods = new TestMethods();
		testMethods.testObjectIdentityHashCodeNonStatic();
	}
	
	public static void testComputeIfAbsentAndOthers() {
		
	}
	
	// From a static context
	public static void testObjectIdentityHashCodeStatic() {
		Class<TestMethods> currentClass = TestMethods.class;
		String identityHashCode = currentClass.getName() + '@' + Integer.toHexString(currentClass.hashCode());
		
		System.out.println("identityHashCode (static): " + identityHashCode);
	}
	
	// From a non-static context
	public void testObjectIdentityHashCodeNonStatic() {
		Class<?> currentClass = this.getClass();
		String identityHashCode = currentClass.getName() + '@' + Integer.toHexString(currentClass.hashCode());
		
		System.out.println("identityHashCode (non-static): " + identityHashCode);
	}
}