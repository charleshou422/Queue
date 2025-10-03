public class QueueTester{
  public static void main(String[] args){
   Queue2025<String> myQueue = new Queue2025<String>(10);
   String[] words = {"cat", "dog", "rat", "zebra", "elephant", "turkey", "horse", "chipmunk", "rabbit"  };
   
   for( int i=0;  i < words.length;  i++){
         myQueue.enqueue(  words[i] ); //enqueue the word at index i into the queue
   }
   
   // The queue should contains the same elements as the words array but in the same order
   System.out.println( "The number of elements in myQueue " + myQueue.size()); // should be 9
   System.out.println("myQueue contains:  " + myQueue.toString()); // print out the queue
   // should print cat dog rat zebra elephant turkey horse chipmunk rabbit
   System.out.println("The front element in the queue is : " + myQueue.getFront() );// should be 0
    System.out.println("The rear element in the queue is : " + myQueue.getRear() );  // should be 9
    
    myQueue.enqueue("hen");
    myQueue.dequeue();
    myQueue.dequeue();
    myQueue.enqueue("rooster");
    myQueue.enqueue("bee");
    System.out.println( "The number of elements in myQueue " + myQueue.size()); // should be 10
   System.out.println("myQueue contains:  " + myQueue.toString()); // print out the queue
   // should print rat zebra elephant turkey horse chipmunk rabbit hen rooster bee
   System.out.println("The front element in the queue is : " + myQueue.getFront() );// should be 2
    System.out.println("The rear element in the queue is : " + myQueue.getRear() );    //should be 2 meaning the queue is full
   
  }
}
