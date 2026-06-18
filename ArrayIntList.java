//CS 143
//HW: successfully implemented methods: add(index,value), remove(index)

public class ArrayIntList implements IntList
{
   private int[] data; // array of integers
   private int size;   // current number of elements in the list

   public static final int CAPACITY = 20;
   
   //for the HW
   @Override
   public boolean equals(Object o)
   {
      if (this == o) return true;
      if (o == null) return false;
      if (getClass() != o.getClass()) return false;
      ArrayIntList list = (ArrayIntList) o;
      if (size != list.size()) return false;
      
      for (int x = 0; x < size; x++)
         {
            if (data[x] != list.get(x)) return false;
         }
      return true;
   }

   //constructors
   ArrayIntList()
   {
      data = new int[CAPACITY]; size = 0;
   }

   //mutators
   //pre: size+1 adjusts array size for new value; post: value added to list
   public void add(int val)
   {
      checkCapacity(size+1);
      data[size] = val; size++;
   }
   
   public void add(int index, int value)
   {
      if (index < 0 || index > size)
      {
         throw new IndexOutOfBoundsException(index + "is not a valid index for this list size");
      }
      for (int i = size-1; i >= index; i--)
      {
         data[i+1] = data[i];
      }
      data[index] = value;
      size++;
   }
//precondition: index input must be an integer within valid range; post: all values are shifted to the left @ index, effectively removing data[i]   
   public void remove(int index)
   {
      if (index < 0 || index >= size) throw new IndexOutOfBoundsException(index+" is not valid, please try a different index");
      for (int i = index; i < size-1; i++)
      {
         data[i] = data[i+1];
      }
      size--;
   }
   
   //assessors
   public int size()
   {
      return size;
   }
   
   // pre: index < list.size ; post: value @ index is returned
   public int get(int index)
   {
      checkIndex(index);
      return data[index];
   }
   
   //returns index of given value in the list; returns -1 if not found
   public int indexOf(int value)
   { 
      for (int x = 0; x < size; x++)
      {
         if (data[x] == value) return x;
      } 
      return -1;
   } 

//returns values in the list between brackets & separated by commas 
   public String toString()
   {
      if (size==0)
      {
         return "[]";
      }
      else
      {
         String ret = "[" + data[0];
         for (int x =1; x < size; x++)
         {
            ret = ret+", "+data[x];
         }
         ret = ret + "]"; return ret;
       }
    }

   // post: throws an IndexOutOfBoundsException if the given index is
   //       not a legal index of the current list
   private void checkIndex(int index) {
      if (index < 0 || index >= size) {
         throw new IndexOutOfBoundsException("index: " + index);
      }
   }

   // post: checks that the underlying array has the given capacity,
   //       throwing an IllegalStateException if it does not
   private void checkCapacity(int capacity) {
      if (capacity > data.length) {
         throw new IllegalStateException("would exceed list capacity");
      }
   }
}