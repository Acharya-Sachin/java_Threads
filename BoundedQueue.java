/** 
    A first-in, first-out, wrap-around, bounded queue of objects.  
*/ 
public class BoundedQueue<E>
{ 
   // Create a queue of a bounded size (hence name BoundedQueue) of
   // elements.  The type of the elements are to be declared at
   // constructor call time. 
   // Queues have a head - where_to_read, and a tail - where_to_write.  
   // elements_not_yet_read represents the current number of unread/unread elements in queue.
   private Object[] elements; 
   private int where_to_read; 
   private int where_to_write; 
   private int elements_not_yet_read;
   /** 
       Constructs an empty queue. 
       @param capacity the maximum capacity of the queue 
   */ 
   public BoundedQueue(int capacity) 
   { 
      elements = new Object[capacity]; 
      where_to_read = 0; 
      where_to_write = 0; 
      elements_not_yet_read = 0;
   } 

   /** 
       Appends an object at the tail. 
       @param newValue the object to be appended 
       @precondition !isFull();
   */ 
   public synchronized void add(E newValue) 
   { 
      // Add the new element to the tail - (where_to_write) of the queue.
      // Then update the where_to_write index and the size of the queue.

      // If where_to_write equals the length of the queue, then set where_to_write to 0

      // This may cause old data to be overwritten on the next 
      // invocation if elements are not read from queue or
      // caller does not check if queue is full.
      elements[where_to_write] = newValue; 
      where_to_write++;
      elements_not_yet_read++;
      if (where_to_write == elements.length) 
      {
            where_to_write = 0; 
      }
   } 
   /** 
       reads the object at the head. 
       @return the object that has been read from the queue
       @precondition !isEmpty()
   */ 
   public synchronized E read() 
   { 
      // reads an element from the head of the queue.
      // Then update the where_to_read index and  elements_not_yet_read.

      // If where_to_read equals the length of the queue, then set where_to_read to 0.

      // This may cause old data to be overwritten on the next 
      // invocation if elements are not read from queue or
      // caller does not check if queue is full.
      // Suppress the type cast warning (elements is an Object, E is a Generic type)
      @SuppressWarnings("unchecked")
      E r = (E) elements[where_to_read];
      where_to_read++;
      elements_not_yet_read--;
      if (where_to_read == elements.length) 
      {
         where_to_read = 0; 
      }

      return r; 
   } 

   public boolean isFull() 
   { 
      return elements_not_yet_read == elements.length;
   } 

   public boolean isEmpty() 
   { 
      return elements_not_yet_read == 0; 
   } 


}
