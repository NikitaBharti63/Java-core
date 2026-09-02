package com.exp.Array2D;

public class matrixToWave {

	public static void main(String[] args) {
		int[][] arr = {{10, 20, 30, 40, 50},
	               {60, 70, 80, 90, 100},
	               {110, 120, 130, 140, 150},
	               {160, 170, 180, 190, 200}};
		
//		arr = {{10, 20, 30, 40, 50},
//	               {100, 90, 80, 70, 100},
//	               {110, 120, 130, 140, 150},
//	               {200, 190, 180, 170, 160}}; ----- here L-R --even number and R-L --odd number, we are chenging the value row wise.
		
	    int n = arr.length;
	    int m = arr.length;
	    
	    for(int i=0; i<n; i++) {
	    	if(i%2 == 0) {
	    		for(int j=0; j<m; j++) {
	    			System.out.print(arr[i][j] +" ");
	    		}
	    	}else {
	    		for(int j=m; j>=0; j--) {
	    			System.out.print(arr[i][j] +" ");	
	    		}
	    	}
	    	System.out.println();
	    }  
	    
	}

}
