//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        int[] array = {1, 2, 3, 4, 5, 6};
        int rotate = 2;
        int temp;
        for (int i = 0; i < rotate; i++) {
            temp = array[array.length - 1];
            for (int j = array.length - 1; j > 0; j--) {
                array[j] = array[j - 1];
            }
            array[0] = temp;
        }

        for (int Array : array) {
            System.out.print(Array + " ");
        }

    }
}