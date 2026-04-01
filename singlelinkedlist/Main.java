package com.jspider.Linkedlist.singlelinkedlist;

public class Main {
	public static void main(String[] args) {
		
	
	SingleLinkedlist s = new SingleLinkedlist();
	

    s.createSingleLinkedList(10);
	
	s.insertNode(100,1);
	s.insertNode(200,2);
    s.insertNode(300,0);   
    s.insertNode(400,3);
    s.insertNode(500,4);
    s.traverseSingleLinkedList();
    
    s.insertNode(600,5);
    s.traverseSingleLinkedList();

    s.reverse();
    s.traverseSingleLinkedList();
    
    
    s.deleteSingleLinkedList(0);
    s.traverseSingleLinkedList();
     

}
}
