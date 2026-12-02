package JavaEightExample;

public class CalculatorLambdaExample {

    public static void main(String[] args) {

        CalculatorInterface cal = (a,b) -> a+b;
        System.out.println(cal.add(30, 20));
    }
}

// calculatorInferface = interface
// cal  = Obejct/reference variable
//(a, b) = two input parameters
// ->   = Lambda Operator
// a + b  = implementation  of add  method
