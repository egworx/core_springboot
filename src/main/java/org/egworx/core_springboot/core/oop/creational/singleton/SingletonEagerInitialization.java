/* A Singleton has the following features:
 * 1. A private constructor.
 * 2. A private static variable to hold the class instance.
 * 3. and a public static method to return that instance to 
 *    the outside world.
 * 
 * In this case, we're using eager initialization, meaning that 
 * the instance is created at the time of class loading (not 
 * usually preferred). It's good when the class does not use a lot
 * of resources.
 * 
 * If we want to create a thread safe singleton, we just make the 
 * public static global access method (getInstance()) synchronized
 * as shown below.
 */

package org.egworx.core_springboot.core.oop.creational.singleton;

public class SingletonEagerInitialization {
    private static SingletonEagerInitialization instance; //= new SingletonEagerInitialization(); instantiating further down to use try-catch.

    private SingletonEagerInitialization() {

    }

    static {
        try {
            instance = new SingletonEagerInitialization();
        } catch (Exception e) {
            throw new RuntimeException("Exception creating singleton instance!");
        }
    }

    public static /*synchronized*/ SingletonEagerInitialization getInstance() {
        return instance;
    }
}
