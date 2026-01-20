import java.util.Arrays;

public class Main {

    public static void main(String[] args) {


        int[] inputArray1 = {23000, 17000, 11000, 25000, 33000};

        int sum = 0;
        int max = inputArray1[0];
        int min = inputArray1[0];

        for (int value : inputArray1) {
            sum += value;

            if (value > max) {
                max = value;
            }

            if (value < min) {
                min = value;
            }
        }

        float avg = (float) sum / inputArray1.length;

        float[] outputArray1 = {sum, max, min, avg};

        System.out.println("Задача 1");
        System.out.println("inputArray1 = " + Arrays.toString(inputArray1));
        System.out.println("outputArray1 = " + Arrays.toString(outputArray1));


        int[] inputArray2 = {33000, 37000, 29000, 28000, 57000};
        float[] outputArray2 = new float[inputArray2.length];

        int i2 = 0;
        for (int salary : inputArray2) {
            outputArray2[i2] = salary * 0.13f;
            i2++;
        }

        System.out.println("\nЗадача 2");
        System.out.println("inputArray2 = " + Arrays.toString(inputArray2));
        System.out.println("outputArray2 = " + Arrays.toString(outputArray2));


        int[] inputArray3 = {3000, 7000, 6000, 9000, 8000};
        boolean[] outputArray3 = new boolean[inputArray3.length];

        int i3 = 0;
        for (int bonus : inputArray3) {
            outputArray3[i3] = bonus > 5000;
            i3++;
        }

        System.out.println("\nЗадача 3");
        System.out.println("inputArray3 = " + Arrays.toString(inputArray3));
        System.out.println("outputArray3 = " + Arrays.toString(outputArray3));


        int[] inputArray4 = {5000, 3200, 1500, -200, 4000};

        boolean noDebt = true;

        for (int balance : inputArray4) {
            if (balance < 0) {
                noDebt = false;
                break;
            }
        }

        boolean[] outputArray4 = {noDebt};

        System.out.println("\nЗадача 4");
        System.out.println("inputArray4 = " + Arrays.toString(inputArray4));
        System.out.println("outputArray4 = " + Arrays.toString(outputArray4));


        int[] inputArray5 = {10000, 30000, 7000, 0, 12000};

        int profitableMonths = 0;

        for (int profit : inputArray5) {
            if (profit > 0) {
                profitableMonths++;
            }
        }

        int[] outputArray5 = {profitableMonths};

        System.out.println("\nЗадача 5");
        System.out.println("inputArray5 = " + Arrays.toString(inputArray5));
        System.out.println("outputArray5 = " + Arrays.toString(outputArray5));
    }
}