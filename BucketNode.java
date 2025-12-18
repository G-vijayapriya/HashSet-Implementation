
public class BucketNode<T>{
	T value;
	BucketNode<T> next;
	
	BucketNode(T value){
		this.value = value;
		this.next = null;
	}
}
