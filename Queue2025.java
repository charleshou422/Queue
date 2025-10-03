import java.util.Arrays;

public class Queue2025<T> implements QueueInterface<T>{

// data members go here
static final int DEFAULTSIZE = 10;
   private T[] elements;
   private int currentSize;
   private int maxSize;
   private int front;
   private int rear;

 public Queue2025(){
   this(DEFAULTSIZE);
 }
 
 public  Queue2025(int max){
    
   if (max <=0)
     throw new QueueException("Queue size must be >0");   
   
   this.maxSize =max;
   this.currentSize =0;
   this.front = rear = 0;
   this.elements = (T[])new Object[maxSize];
 

 } // end non-default constructor
 
 public String toString(){
   StringBuilder result = new StringBuilder("front->[ ");
   if (!isEmpty()) {
	   int i = front;
	   int count = 0;
	   while (count < currentSize) {
		   result.append(elements[i]).append(" ");
		   i = (i + 1) % maxSize;
		   count++;
	   }
   }
// In a circular queue, it is possible for rear to point to an element
// whose index # is less than the index # of the front element

// i %= maxSize, wrapps the counter back to element zero if the 
// end of the array

/*FINISH THE CODE TO PRINT OUT THE CONTENTS OF THE QUEUE */
   
    result.append(" ] <- Rear");
    return result.toString();
 }
 
 public boolean isFull(){
// determines whether the queue is full.
// Precondition:  None.
// Postcondition:  returns true if the queue is full, and false otherwise.
  return this.currentSize == this.maxSize;
 }
 
 public boolean isEmpty(){
// determines whether the queue is empty.
// Precondition:  None.
// Postcondition:  returns true if the queue is empty, and false otherwise.
  return this.currentSize == 0;
 }
 
 public void enqueue( T newValue){
// adds a new value to the end of the queue
// Preconditions:  this.isFull() == false
// Postconditions:  NewValue is inserted at the end of the
//    queue
// Exception: throws QueueException if the queue is full

//test if the queue is full???
if ( this.isFull())
   throw new QueueException("Cant enqueue into a full queue");

if( rear == maxSize) rear = 0;

this.elements[this.rear] = newValue;
this.rear++;
this.currentSize++;   

 }// end enqueue
 
 public T dequeue(){
// retrieves the value at the front of the queue
// Precondition:  this.isEmpty() == false
// Postconditon:  If the queue is not empty, the value at 
//    the front of the queue is removed and 
//    returned.
// Exception: throws QueueException if the queue is empty
T temp = null;
if (this.isEmpty())
   throw new QueueException("q is empty");
   
temp = this.elements[ this.front];
this.currentSize--;
this.front++;

if( this.front == this.maxSize) this.front=0;
     
return temp;      
 }
 
 public T peek(){
//  returns the value at the front of the queue without
//  removing it.
// Preconditions:  this.isEmpty() == false
// Postconditon:  If the queue is not empty, the value at 
//    the front of the queue is returned.
//_Errors:  returns null if called with an empty queue.

T temp = null;
if (this.isEmpty())
   throw new QueueException("q is empty");
   
temp = this.elements[ this.front];
     return temp;
 }
   
public int size(){
//  returns the number of elements in the queue.
// Preconditions:  NONE;
// Postconditions:  None;
return this.currentSize;
}

public int getMaxSize(){
return this.maxSize;
}

// deletes all elements from the queue
public void clear(){
  Arrays.fill(this.elements,null);
  this.currentSize = 0;

}


public boolean contains( T value){
  /* YOU WILL IMPLEMENT THIS METHOD */
  
return false; 
}

public int getFront(){
   return this.front;
}

public int getRear(){
   return this.rear;
}


}// end queue2025