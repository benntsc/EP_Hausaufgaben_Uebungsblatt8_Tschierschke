package h2;

public class Node {

	Node next;
	int value;

	public Node(int value) {
		this.value = value;
		this.next = null;
	}
	
	public Node() {
		this.value = Integer.MIN_VALUE;
		this.next = null;
	}
	
	

}
