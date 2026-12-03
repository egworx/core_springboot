/* A Singleton has the following features:
 * 1. A private constructor.
 * 2. A private static variable to hold the class instance.
 * 3. and a public static method to return that instance to 
 *    the outside world.
 * 
 * In this case, we're using lazy initialization, meaning that 
 * the instance is created only when the getInstance() method is
 * called. That is preferred if the class is using a lot of
 * resources.
 * 
 * If we want to create a thread safe singleton, we just make the 
 * public static global access method (getInstance()) synchronized
 * as shown below.
 */

package org.egworx.core_springboot.core.oop.creational.singleton;

public class SingletonLazyInitialization {
    private static SingletonLazyInitialization instance;

    private SingletonLazyInitialization() {

    }

    public static /*synchronized*/ SingletonLazyInitialization getInstance() {
        if (instance == null) {
            instance = new SingletonLazyInitialization();
        }

        return instance;
    }
}
