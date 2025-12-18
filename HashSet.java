

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

public class HashSet<T> implements Cloneable{
	private BucketNode<T> buckets[];
	private int size;
	private int capacity;
	private float loadFactor;
	private int modCount;
	 
	public HashSet(){
		this(16);
	}
	public HashSet(int initialCapacity) {
		this(initialCapacity,0.75f);
	}
	@SuppressWarnings("unchecked")
	public HashSet(int initialCapacity, float loadFactor) {
		this.size = 0;
		this.capacity = capacitCheck(initialCapacity);
		this.loadFactor = (loadFactor>0)?loadFactor:0.75f;
		this.buckets = new BucketNode[capacity];
		this.modCount = 0;
	}
	
	
	
	private int getBucketIndex(Object value) {
		if(value==null) {
			return 0;
		}
		int hash = value.hashCode();
		hash ^= hash>>16;
		
		return Math.abs(hash%(capacity));
	}
	
	@SuppressWarnings("unchecked")
	private void resize() {
	    int previousCapacity = capacity;
	    capacity*= 2;
	    BucketNode<T>[] oldBuckets = buckets;
	    buckets = new BucketNode[capacity];

	    for (int i = 0; i < previousCapacity; i++) {
	        BucketNode<T> node = oldBuckets[i];
	        
	        while (node != null) {
	            BucketNode<T> nodeNext = node.next;
	            int index = getBucketIndex(node.value);
	            node.next = buckets[index];
	            buckets[index] = node;

	            node = nodeNext;
	        }
	    }
	    modCount++;
	}

	
	public boolean add(T value) {
		
		if(size>=(capacity*loadFactor)){
			resize();
		}
		int index = getBucketIndex(value);
		BucketNode<T> head = buckets[index];
		BucketNode<T> newNode = new BucketNode<T>(value);
		
		if(head==null) {
			buckets[index] = newNode;
			size++;
			modCount++;
			return true;
		} 
		
		
		BucketNode<T> cnt = head;
		while(cnt!=null) {	
			if(value==null && cnt.value==(null)) {
				return false;	
			}
			else if(value!=null&&cnt.value.equals(value)) {
				return false;
			}
			if(cnt.next==null) {
				break;
			}
			cnt = cnt.next;
		}
			
		cnt.next = newNode; 
		size++;
		modCount++;
		return true;
			
	}
	
	public boolean remove(Object value) {
		int index = getBucketIndex(value);
		BucketNode<T> head = buckets[index];
		BucketNode<T> prev =null;
		
		while(head!=null) {
			
			if(value==null && head.value ==null) {
				if(prev!=null) {
					prev.next = head.next;
				}
				else {
					buckets[index] = head.next;
				}
				size--;
				modCount++;
				return true;
			}
			
			if(value!=null && head.value.equals(value)){
				if(prev!=null) {
					prev.next = head.next;
				}
				else {
					buckets[index] = head.next;
				}
				size--;
				modCount++;
				return true;
			}
			prev = head;
			head = head.next;
			
		}
		return false;
		
	}
	
	
	public int size() {
		return size;
	}
	
	public boolean isEmpty() {
		return size==0;
	}
	
	
	public void clear() {
		if(size>0) {
			for (int i = 0; i< buckets.length; i++) {
				buckets[i]=null;
			}
			size=0;  
			modCount++;
		}
		
		
	}
	public boolean contains(Object value) {
		int index = getBucketIndex(value);
		BucketNode<T> head = buckets[index];
		
		while(head!=null) {
			if(value == null && head.value == null) {
				return true;
			}
			if(value!=null && value.equals(head.value)) {
				return true;
			}
			
			head = head.next;
		}
		
		return false;
	}
	
	
	
	@SuppressWarnings("unchecked")
	public Object clone(){
		try {
			HashSet<T> cloned = (HashSet<T>) super.clone();
			 
			 cloned.buckets = new BucketNode[capacity];
			 
			 for(int i=0;i<capacity;i++) {
				 
				 BucketNode<T> node = buckets[i];
				 BucketNode<T> prev = null;
				 
				 while(node!=null) {
					BucketNode<T> newNode = new BucketNode<>(node.value);
					 if(prev==null) {
						 cloned.buckets[i] = newNode;
					 }
					 else {
						 prev.next = newNode;
					 }
					 
					 prev= newNode;
					 node = node.next;
					 
				 }
			 }
			 cloned.size = size;
			 cloned.modCount= modCount;
			 return cloned;
		}catch(CloneNotSupportedException e) {
			throw new InternalError();
		}
		 
	}
	
	
	public boolean equals(Object o) {
		if(this==o) {
			return true;
		}
		if(!(o instanceof HashSet<?>)) {
			return false;
		}
		
		HashSet<?> obj = (HashSet<?>) o;
		if(size == obj.size()) {
			for(int i=0;i<capacity;i++) {
				
				BucketNode<T> cntNode = buckets[i];
				while(cntNode!=null) {
					
					if(!(obj.contains(cntNode.value))) {
						return false;
					}
					cntNode = cntNode.next;
				}
			}
			return true;
		}
		else {
			return false;
		}
		
	}
	
	public int hashCode() {
		int h = 0;

	    for (int i = 0; i < capacity; i++) {
	        BucketNode<T> node = buckets[i];
	        while (node != null) {
	            if (node.value != null) {
	                h += node.value.hashCode();
	            }
	            node = node.next;
	        }
	    }

	    return h;	
	}
	
	public Object[] toArray() {
		Object array[] = new Object[size];
		int index =0;
		
		for(int i=0;i<capacity;i++) {
			BucketNode<T> node = buckets[i];
			while(node!=null) {
				array[index++] = node.value;
				node = node.next;
			}
		}
		return array;
	}
	
	
	public String toString() {
		if(size()==0) {
			return "[]";
		}
		StringBuilder values = new StringBuilder();
		values.append("[");
		for(int i=0;i<capacity;i++) {
			BucketNode<T> bucketValues = buckets[i];
			
			while(bucketValues!=null) {
				values.append(bucketValues.value+", ");
				 bucketValues = bucketValues.next; 
			}
		}
		values.setLength(values.length()-2); 
		values.append("]");
		return values.toString();
	}
	
	
	private class HashIterator implements Iterator<T>{
		private int cursor;
		private BucketNode<T> lastNode;
		private BucketNode<T> currentNode;
		private  int expectedModCount = modCount; 
		
		private HashIterator(){
			nxtBucket();
		}
		
		private void nxtBucket() {		
			while(cursor<capacity && currentNode==null) {
				currentNode = buckets[cursor];
				cursor++;
				
			}
		}
		public boolean hasNext() {
			return currentNode != null;
		}
		
		public T next() {
			checkForComodification();
			if(!hasNext()) {
				throw new NoSuchElementException();
			}
		    lastNode = currentNode; 
			T val = currentNode.value;
			if(currentNode.next!=null) {
				currentNode =currentNode.next; 
			}
			else {
				cursor++;
				currentNode = null;
				
				nxtBucket();
			}
			return val;
		}
		
		
		 public void remove() {
			 checkForComodification();
	         if (lastNode ==null) {
	        	 throw new IllegalStateException();
	         }
	                
	         HashSet.this.remove(lastNode.value);
             
             lastNode = null;
             expectedModCount = modCount;

	      
	    }
		
		final void checkForComodification() {
            if (modCount != expectedModCount)
                throw new ConcurrentModificationException();
        }
		
	}
	
	public Iterator<T> iterator(){
		return new HashIterator();
	}
	
	private int capacitCheck(int capacity) {
		int initialCapacity=16;
		
		while(capacity>initialCapacity) {
			initialCapacity*=2;
		}
		return initialCapacity;
	}
}
