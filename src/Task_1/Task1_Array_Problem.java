void main() {
    Scanner sc = new Scanner(System.in);

    IO.print("Enter the size of array : ");
    int size = sc.nextInt();

    int[] arr = new int[size];
    if (arr.length == 0) {
        System.out.println("Array is empty.");
        return;
    }

    for (int i = 0; i < size ; i++) {
        IO.print("Enter the "+(i+1)+" element : ");
        int num = sc.nextInt();
        arr[i]=num;
    }
    System.out.println();
   System.out.printf("%-15s %s%n","Calculation","Result");
    System.out.println("----------------------------");
    System.out.printf("%-15s %d%n","Sum",sum(arr));
    System.out.printf("%-15s %.2f%n","Average",Average(arr));
    System.out.printf("%-15s %d%n","Largest",Largest(arr));
    System.out.printf("%-15s %d%n","Smallest",Smallest(arr));
    Sorting(arr);
    System.out.printf("%-15s", "Sorted");
    for(int i=0;i<arr.length;i++){
        System.out.printf(" %d ",arr[i]);
    }





}
int sum(int[] arr){
    int sum =0;
    for (int i = 0; i < arr.length; i++) {
        sum = sum+arr[i];
    }
    return sum;
}
double Average(int[] arr){

    return (double) sum(arr)/arr.length;
}
int Largest(int[] arr){
    int large = arr[0];
    for (int i = 0; i < arr.length; i++) {
        if(arr[i]>large){
            large = arr[i];
        }
    }

    return large;
}
int Smallest(int[] arr){
    int small = arr[0];
    for (int i = 0; i < arr.length; i++) {
        if(arr[i]<small){
            small = arr[i];
        }
    }

    return small;
}
int[] Sorting(int[] arr) {
    for (int i = 0; i < arr.length - 1; i++) {
        for (int j = i+ 1; j < arr.length; j++) {
            if (arr[i] > arr[j]) {
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
    }
    return arr;
}


