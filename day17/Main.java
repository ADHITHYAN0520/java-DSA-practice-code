class arraydemo {

    int findMax(int[] arr) {

        int max = arr[0];

        for (int i = 1; i < arr.length; i++) {

            if (arr[i] > max) {
                max = arr[i];
            }
        }

        return max;
    }
}

public class Main {

    public static void main(String[] args) {

        int arr[] = {10, 45, 7, 99, 23};

        arraydemo d = new arraydemo();

        int result = d.findMax(arr);

        System.out.println("Maximum element = " + result);
    }
}