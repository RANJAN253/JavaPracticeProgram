package JavaEightExample;

public class LambdaExample01 {

    public static void main(String[] args)
    {
        Message msg = new Message() {
            @Override
            public void show() {
                System.out.println("Hello Java ");
            }
        };
      // Lambda Example  java 8
       // Message msg = () -> {
          //  System.out.println("Hello World java 8");
       // };
        msg.show();

    }


}
