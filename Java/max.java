class maximumInAnArray {
    public static void main(String[] args) {
        int[] array = {5, 9, 2, 4, 7};
        int maximumNumber = arr[0];
        for (int i = 1; i < array.length; i++) {
          if (array[i] > maximumNumber) {
            maximumNumber = array[i];
          }
        }
        System.out.println("The maximum value in the array is: " + maximumNumber);
    }
}
