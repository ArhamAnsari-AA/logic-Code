public class DivideString{

    public static void main(String[] args) {

        String input = "abcdefghijkl";
        int n = 5;

        int partSize = input.length() / n;
        int index = 0;


        for (int i = 0; i < n; i++) {
            for (int j = 0; j < partSize; j++) {
                System.out.print(input.charAt(index++));
            }
            System.out.println();
        }
    }
}
