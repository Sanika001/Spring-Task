<<<<<<< HEAD
package Task1;

public class employee {

    private int id;
    private String name;

    static {
        System.out.println("Employee class loaded!");
    }

    // No Argument Constructor
    public employee() {

    }

    // Parameterized Constructor
    public employee(int id, String name) {

        System.out.println("Constructor executed");

        this.id = id;
        this.name = name;
    }

    // Getter and Setter

    public int getId() {
        return id;
    }

    public void setId(int id) {

        System.out.println("ID SETTER executed");

        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {

        System.out.println("Name SETTER executed");

        this.name = name;
    }

    @Override
    public String toString() {

        return "Employee [id=" + id + ", name=" + name + "]";
    }
=======
package Task1;

public class employee {

    private int id;
    private String name;

    static {
        System.out.println("Employee class loaded!");
    }

    // No Argument Constructor
    public employee() {

    }

    // Parameterized Constructor
    public employee(int id, String name) {

        System.out.println("Constructor executed");

        this.id = id;
        this.name = name;
    }

    // Getter and Setter

    public int getId() {
        return id;
    }

    public void setId(int id) {

        System.out.println("ID SETTER executed");

        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {

        System.out.println("Name SETTER executed");

        this.name = name;
    }

    @Override
    public String toString() {

        return "Employee [id=" + id + ", name=" + name + "]";
    }
>>>>>>> 337d470c5028d9f6d54c74b91395b2d75b00e70d
}