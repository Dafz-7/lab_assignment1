import java.text.DecimalFormat;

public class JavaPractice {

    // Method to calculate the sum of array elements
    public static int calculateSum(int[] numbers) {
        int sum = 0;
        for (int num : numbers) {
            sum += num;
        }
        return sum;
    }

    // Method to calculate the average
    public static double calculateAverage(int sum, int count) {
        return (double) sum / count;
    }

    public static void main(String[] args) {
        // 1. store the name and NIM
        String name = "John Doe";
        String nim = "2501234567";

        // 2. create an array of 5 integers
        int[] numbers = {10, 20 , 15, 30, 25};

        // 3. print name and NIM
        System.out.println("Name: " + name + ", NIM: " + nim);

        // 4. calculate sum using method
        int sum = calculateSum(numbers);
        System.out.println("Sum: " + sum);

        // 5. calculate average using method
        double average = calculateAverage(sum, numbers.length);

        // format average with DecimalFormat
        DecimalFormat df = new DecimalFormat("0.0");
        System.out.println("Average: " + df.format(average));
    }
}
