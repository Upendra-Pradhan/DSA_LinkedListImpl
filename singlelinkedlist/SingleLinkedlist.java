package com.jspider.Linkedlist.singlelinkedlist;

public class SingleLinkedlist {
	int value;
	Node head;
	Node tail;
	int size;

	public Node createSingleLinkedList(int valueToAssign) {
		Node node = new Node(); // value
		node.value = valueToAssign;

		node.next = null; // head=10, tail=10, size=1
		head = node;
		tail = node;
		size = 1;
		return head;
	}

	public void insertNode(int nodeValue, int location) {
		Node node = new Node(); // nodeValue
		node.value = nodeValue;

		if (head == null) {
			createSingleLinkedList(nodeValue);
			return;
		} else if (location == 0) { // Insert at the first
			node.next = head; // 10--20--30 before the Node
			head = node; // 5--10--20--30 after the Node
			size++;

		} else if (location >= size) {
			node.next = null; // 10--20--30 before the Node
			tail.next = node; // 10--20--30--40 after the Node
			tail = node;
			size++;

		} else {
			Node tempNode = head;

			int ind = 0;
			while (ind < location - 1) {
				tempNode = tempNode.next;
				ind++;
			}
			Node nextNode = tempNode.next;
			tempNode.next = node;
			node.next = nextNode;
			size++;

		}

	}

	public void traverseSingleLinkedList() {
		try {
			Node tempNode = head;
			for (int i = 0; i < size; i++) {
				System.out.print(tempNode.value);
				if (i != size - 1)
					System.out.print("--->");
				tempNode = tempNode.next;
			}
		} catch (NullPointerException e) {
			System.out.println("LinkedList does't Exist or Empty");
		}
		System.out.println();
	}

	public void deleteSingleLinkedList(int location) {
		if (head == null) {
			System.out.println("The SLL deas't exist");
			return;

		} else if (location == 0) {
			head = head.next;
			size--;
			if (size == 0) {
				tail = null;
			}
			System.out.println();
		}

		else if (location >= size - 1) {

			Node tempNode = head;
			for (int i = 0; i < size - 1; i++) {
				tempNode = tempNode.next;
			}
			if (tempNode == head) {
				head = tail = null;
				size--;
				return;
			}
			tempNode.next = null;
			tail = tempNode;
			size--;
		} else {
			Node tempNode = head;
			for (int i = 0; i < location - 1; i++) {
				tempNode = tempNode.next;
			}
			tempNode.next = tempNode.next.next;
			size--;
		}
	}

	public void deleteSingleLinkedList() {
		head = null;
		tail = null;
		size = 0;
		System.out.println("Delete the SingleLinkedList");
	}

	public void reverse() {
		if (head == null) {
			System.out.println("The SIL does't extist");
			return;
		}
		Node prev = null;
		Node current = head;
		Node next;

		tail = head;

		while (current != null) {
			next = current.next;
			current.next = prev;
			prev = current;
			current = next;
		}
		head = prev;
		System.out.println("The SIL Successfully Reverse");
	}

	public void insertionNodeEnd(int nodeValue) {
		Node node = new Node(); // nodeValue
		node.value = nodeValue;
		node.next = null;

		if (head == null) {
			head = node;
			tail = node;
			size = 1;
			return;
		}
		tail.next = node;
		tail = node;
		size++;
	}

}
