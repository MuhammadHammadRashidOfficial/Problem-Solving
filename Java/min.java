class minimumNumberInArray {
    public static void main(String[] args) {
        int[] array = {5, 9, 2, 4, 7};
        int minimumNumber = array[0];
        for (int i = 1; i < array.length; i++) {
          if (array[i] < minimumNumber) {
            minimumNumber = array[i];
          }
        }
        System.out.println("The minimum value in the array is: " + minimumNumber);
    }
}
