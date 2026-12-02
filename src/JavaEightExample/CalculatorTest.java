package JavaEightExample;

public class CalculatorTest {

    public static void main(String[] args) {

        CalculatorInterface cal = new CalculatorInterface() {
            @Override
            public int add(int a, int b) {
                return a + b;
            }
        };

        System.out.println(cal.add(10, 20));

    }
}
