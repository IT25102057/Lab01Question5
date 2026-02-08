public class Calculator {

    public int add(int a, int b) {
        return a + b;
    }

    public int multiply(int a, int b) {
        return a * b;
    }

    public int square(int n) {
        return multiply(n, n); 
    }

    public static void main(String[] args) {

        Calculator cal = new Calculator();

        // 1) (3 * 4 + 5 * 7)^2
        int part1 = cal.multiply(3, 4);         
        int part2 = cal.multiply(5, 7);         
        int sum1  = cal.add(part1, part2);      
        int result1 = cal.square(sum1);         

        // 2) (4 + 7)^2 + (8 + 3)^2
        int sumA = cal.add(4, 7);               
        int sumB = cal.add(8, 3);    
        int squareA = cal.square(sumA);
        int squareB = cal.square(sumB); 
        int result2 = cal.add(squareA, squareB);

        System.out.println("Expression 1 result = " + result1);
        System.out.println("Expression 2 result = " + result2);
    }
}
