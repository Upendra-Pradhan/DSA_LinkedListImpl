package com.jspider.Linkedlist;

import java.util.Arrays;


public class SingleDimentionArray {
	
	int a[]=null;
	int size;
	
	public SingleDimentionArray(int SingleArray) {
		a=new int[SingleArray];
		size=0;
		for(int i=0; i<a.length;i++) {  //o[1]
			a[i]=Integer.MAX_VALUE;  //o[n]
			
		}
		System.out.println(Arrays.toString(a));
		
	}  //TC o[1]  SC=o[n]
	public void add(int location,int elementToInsert) {
		try {
			if(a[location]==Integer.MAX_VALUE) {   //o[1]
				a[location]=elementToInsert;       //o[n]
				size++;
				System.out.println(" location is already occupaid: "+elementToInsert);
			}
		}
		catch( Exception e) {
			System.out.println(e.getMessage());
			
		}
	}
	
	public void travesal() {
		try {
			for(int i=0; i<a.length;i++) {   //o[1]
				System.out.println(a[i]+" ");
			}
		}catch(Exception e) {
			System.out.println(e.getMessage()); 
			
		}
		System.out.println();
	}
	
	
	public void search(int elementForsearch) {
		for(int i=0; i<a.length;i++) {
			if(a[i]== elementForsearch) {
				System.out.println("Element is Found ar Particular Index Value is: "+i);
				return;
			}
		}
		System.out.println("Element is no Found: "+elementForsearch);
	}
	
	
	public void remove(int indexToRemove) {
		try {
			a[indexToRemove]=Integer.MAX_VALUE;
			System.out.println("Element is Removed Successfully");
			size--;
		}
		catch(Exception e) {
			System.out.println("Invalid ");
			
		}
		
	}
	
	public void size() {
		System.out.println("Size of The Given Array is :"+size);
//		return size;   // Optional 
		
	}
	
	public void get(int index) {
		System.out.println(a[index]);
		
	}
	public void set(int indexvalue, int element) {
		a[indexvalue]=element;
	}
	
	public void isEmpty() {
		System.out.println(size==0);
//		 return size==0;  //Optional
	}
	
	

}
