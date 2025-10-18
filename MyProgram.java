public class MyProgram {
    public static void main(String[] args) {
        greetUser("Alice"); // Calling the function
        greetUser("Bob");   // Calling it again
    }

    // This is a function (method)
    public static void greetUser(String name) {
        System.out.println("Hello, " + name + "!");
    }
}