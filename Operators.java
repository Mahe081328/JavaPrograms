public class Operators {
    public static void main(String[] args) {
        int a = 10;
        int b = 5;
        boolean flag = true;

        // Arithmetic Operators
        System.out.println("Addition: " + (a + b)); 
        System.out.println("Subtraction: " + (a - b)); 
        System.out.println("Multiplication: " + (a * b)); 
        System.out.println("Division: " + (a / b)); 
        System.out.println("Modulus: " + (a % b)); 

        // Assignment Operators
        int c = 10;
        c += a; // add and assign
        System.out.println("Add AND assignment: " + c);
        c -= a; // subtract and assign
        System.out.println("Subtract AND assignment: " + c);
        c *= a; // multiply and assign
        System.out.println("Multiply AND assignment: " + c);
        c /= a; // divide and assign
        System.out.println("Divide AND assignment: " + c);
        c %= a; // modulus divide and assign
        System.out.println("Modulus AND assignment: " + c);

        // Logical Operators
        System.out.println("Logical AND: " + (flag && true));
        System.out.println("Logical OR: " + (flag || false));
        System.out.println("Logical NOT: " + (!flag)); 

        // Relational Operators
        System.out.println("Equal to: " + (a == b)); // checks if the values are equal
        System.out.println("Not equal to: " + (a != b)); // checks if the values are not equal
        System.out.println("Greater than: " + (a > b)); // checks if the first value os greater than the second value
        System.out.println("Less than: " + (a < b)); // checks if the first value is lesser than the second value
        System.out.println("Greater than or equal to: " + (a >= b)); // Greater than or equal to
        System.out.println("Less than or equal to: " + (a <= b)); // Less than or equal to
    }
}