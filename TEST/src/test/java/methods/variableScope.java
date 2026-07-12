package test.java.methods;

public class variableScope {
        public static void main(String args[]) {
            int x;
            x = 5;
            {
                int y = 6;
                System.out.print(x + " " + y);
            }
        }
}
