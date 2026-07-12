package test.FunctionInterface;

public class AddOperation implements Calculator{
    @Override
    public int add(int a, int b) {
        return a+b;
    }

    public static void main(String[] args)
    {
        Calculator c = new AddOperation();
        int sum = c.add(5,6);
        System.out.println(sum);
    }
}
