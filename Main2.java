package com.jspider.Linkedlist;

public class Main2 {
	public static void main(String[] args) {
		SingleDimentionArray s=new SingleDimentionArray(5);
		
		s.add(1,100);
		s.add(2,200);
		s.add(3,300);
		s.add(4,400);
		System.out.println();
		s.travesal();
		s.get(1);
		System.out.println();

        s.search(200);
        s.search(400);
        s.search(600);
        System.out.println();
        
        s.remove(2);
        System.out.println();
        s.travesal();
        System.out.println();
        s.size();
		s.get(1);
        s.isEmpty();
        s.set(1, 900);
        s.travesal();


		


	}

}
