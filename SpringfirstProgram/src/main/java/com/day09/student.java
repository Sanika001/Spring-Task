<<<<<<< HEAD
package com.day09;

public class student {

    String name;
    int id;
    String address;
    resume resume;

    public student() {
        System.out.println("Student class constructor called");
    }

    public student(String name, int id, String address, resume resume) {
        System.out.println("parameterized constructor called");

        this.name = name;
        this.id = id;
        this.address = address;
        this.resume = resume;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        System.out.println("name setter called");
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        System.out.println("Id setter called");
        this.id = id;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        System.out.println("ADDRESS SETTER called");
        this.address = address;
    }

    public resume getResume() {
        return resume;
    }

    public void setResume(resume resume) {
        System.out.println("Resume SETTER called");
        this.resume = resume;
    }

    @Override
    public String toString() {
        return "Student [name=" + name + ", id=" + id
                + ", address=" + address + ", resume=" + resume + "]";
    }
=======
package com.day09;

public class student {

    String name;
    int id;
    String address;
    resume resume;

    public student() {
        System.out.println("Student class constructor called");
    }

    public student(String name, int id, String address, resume resume) {
        System.out.println("parameterized constructor called");

        this.name = name;
        this.id = id;
        this.address = address;
        this.resume = resume;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        System.out.println("name setter called");
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        System.out.println("Id setter called");
        this.id = id;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        System.out.println("ADDRESS SETTER called");
        this.address = address;
    }

    public resume getResume() {
        return resume;
    }

    public void setResume(resume resume) {
        System.out.println("Resume SETTER called");
        this.resume = resume;
    }

    @Override
    public String toString() {
        return "Student [name=" + name + ", id=" + id
                + ", address=" + address + ", resume=" + resume + "]";
    }
>>>>>>> 337d470c5028d9f6d54c74b91395b2d75b00e70d
}