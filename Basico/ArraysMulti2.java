package javaMaratona;



public class ArraysMulti2 {
public static void main(String[] args) {
	int[][] arrays = new int[3][];
	int[] array = {1 , 2 , 3};
	arrays[0] = new int[] {100 , 200};
	arrays[1] = array;
	arrays[2] = new int[] {10, 20 , 30 , 40};
	for (int[] arraysBase : arrays) {
		for (int num : arraysBase) {
			System.out.println(num + "\n------------------");
		
		}
		
	}
		
	}
}

