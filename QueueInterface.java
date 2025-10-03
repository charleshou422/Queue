public interface QueueInterface <S> {

  public boolean isFull();
// determines whether the queue is full.
// Precondition:  None.
// Postcondition:  returns true if the queue is full, and false otherwise.

public boolean isEmpty();
// determines whether the queue is empty.
// Precondition:  None.
// Postcondition:  returns true if the queue is empty, and false otherwise.

public void enqueue( S newValue);
// adds a new value to the end of the queue
// Preconditions:  none.
// Postconditions:  NewValue is inserted at the end of the
//    queue

public S dequeue();
// retrieves the value at the front of the queue
// Precondition:  The queue must not be empty.
// Postconditon:  If the queue is not empty, the value at 
//    the front of the queue is removed and 
//    returned.
//_Errors:  returns null if called with an empty queue.

public S peek();
//  returns the value at the front of the queue without
//  removing it.
// Preconditions:  The queue must not be empty.
// Postconditon:  If the queue is not empty, the value at 
//    the front of the queue is returned.
//_Errors:  returns null if called with an empty queue.

public int size();
//  returns the number of elements in the queue.
// Preconditions:  NONE;
// Postconditions:  None;

public int getMaxSize();

// deletes all elements from the queue
public void clear();
}