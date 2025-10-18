// 1. Define a class
public class WeatherChecker {

    // 2. Define the main method - this is where your program starts
    public static void main(String[] args) {
        for (int i = 0; i < 5; i++) {
            System.out.println("Hello " + i);
        }
// Output:
// Hello 0
// Hello 1
// Hello 2
// Hello 3
// Hello 4

        // Your code snippet goes here
        int temperature = 25;

        if (temperature > 30) {
            System.out.println("It's a hot day!");
        } else if (temperature > 20) {
            System.out.println("It's a pleasant day.");
        } else {
            System.out.println("It's a bit chilly.");
        }
    }
}