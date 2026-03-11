import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        //Task 1.1 --- Manual Boxing
        // 1. Create an int variable.
        // 2. Convert it to an Integer using Integer.valueOf().
        // 3. Print both values.
            int num = 3;
            Integer Boxedvalue = Integer.valueOf(num);
            System.out.println("num int value: "+ num );
            System.out.println("boxedvalue Integer value: "+ Boxedvalue);

        //Task 1.2 --- Auto Boxing and Unboxing
        // 1. Assign an int directly to an Integer.
        // 2. Assign an Integer back to an int.
        // 3. Print both values.
            Integer autoboxed = num;
            int unboxed = autoboxed;
            System.out.println("Auto_boxed Integer value: "+ autoboxed);
            System.out.println("unboxed int value: "+ unboxed);

        //Task 2.1 --- Convert String to Integer
        //Create a string "123".
        //Convert it using Integer.parseInt().
        //Add 10 and print result.

        String numberStr = "123";
        int parsedInt = Integer.parseInt(numberStr);
        int sum = parsedInt + 10;
        System.out.println("parsed value + 10 = "+ sum);

        // Task 2.2 --- Print Limits
        //Print: - Integer.MAX_VALUE - Integer.MIN_VALUE
        System.out.println("Integer.MAX_VALUE = " + Integer.MAX_VALUE);
        System.out.println("Integer.MIN_VALUE = " + Integer.MIN_VALUE);

        //Part 3 --- Wrapper Classes with ArrayList
        //1.Create an ArrayList<Integer>.
        //2.Add at least 3 numbers.
        //3.Compute and print their sum.

        ArrayList<Integer> numbers = new ArrayList<>();

        numbers.add(10);
        numbers.add(20);
        numbers.add(30);

        int Sum = 0;

        for (Integer Num : numbers) {
            Sum += Num;   // auto-unboxing happens here
        }

        System.out.println("Sum of numbers: " + sum);

        //Part 4 --- Character Wrapper
        //1.Declare a character.
        //Use:
        //Character.isUpperCase()
        //Character.isDigit()
        //Character.isLetter()
        //3.Print results.

        char ch = 'A';   // You can change this to test different characters

        System.out.println("Character: " + ch);
        System.out.println("Is Upper Case? " + Character.isUpperCase(ch));
        System.out.println("Is Digit? " + Character.isDigit(ch));
        System.out.println("Is Letter? " + Character.isLetter(ch));
        }
    }
