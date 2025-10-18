public class test {

    public static void main(String[] args) {
        int[] numbers = {11, 32, 13, 44, 55, 31, 42, 53, 66, 75};
        int minElement = findMinimum(numbers);
        System.out.println("Минимальный элемент в массиве: " + minElement);
    }
    public static int findMinimum(int[] arr) {
        if (arr == null || arr.length == 0) {
            throw new IllegalArgumentException("Массив не должен быть пустым.");
        }
        int min = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < min) {
                min = arr[i];
            }
        }

        return min;
    }
}
