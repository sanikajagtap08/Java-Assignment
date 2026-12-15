package com.tka.array_task;

import java.util.Scanner;

public class MultiplicationOf2DArray {

	private static int arr[][] = new int[3][3];
	private static Scanner sc = new Scanner(System.in);
	
	public void acceptData(int y[][]) {
		System.out.println("Enter values in array");
		for(int i=0;i<y.length;i++) {
			for(int j=0;j<y[i].length;j++) {
				y[i][j]=sc.nextInt();
			}
		}
	}
	
	
	public void showData(int y[][]) {
		System.out.println("Values from array");
		for(int i=0;i<y.length;i++) {
			for(int j=0;j<y[i].length;j++) {
				System.out.print(y[i][j]+" ");
			}
			System.out.println();
		}
	}

	public void multiplicationOfArray(int x[][], int y[][], int z[][]) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                z[i][j] = 0;
                for (int k = 0; k < 3; k++) {
                    z[i][j] = z[i][j] + x[i][k] * y[k][j];
                }
            }
        }
    }
}
