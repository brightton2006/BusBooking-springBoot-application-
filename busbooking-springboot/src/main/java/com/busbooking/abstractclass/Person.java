package com.busbooking.abstractclass;

/**
 * Abstract base class for Person - preserved from original project.
 */
public abstract class Person {

    protected String username;

    public Person(String username) {
        this.username = username;
    }

    public abstract void displayRole();
}
