
package arrayList;

	public class ArrayList<E> implements ResizableArray<E>   {
		int initialCap=ResizableArray.initialCap;
		int count=0;
		Object []ar;

		public ArrayList()
		{
			ar=new Object[initialCap];
		}
		public ArrayList(int initialCap)
		{
			this.initialCap=initialCap;
			ar=new Object [initialCap];
		}
		  public boolean add(E o)
		{
			if(count<ar.length*ResizableArray.limit)
			{
				ar[count]=o;
				count++;
			}
			else
			{
				Object temp[]=new Object[ar.length*2];
				for(int i=0;i<count;i++)
				{
					temp[i]=ar[i];
				}
				
				temp[count]=o;
				ar=temp;
				count++;
			}
			return true;
		}
		  
		  public boolean add(int index,E o)
		  {
			if(index<=count)
			{
			  if(count<ar.length*ResizableArray.limit)	
			  {
				  rightShift(index);
				  ar[index]=o;
				  count++;
				  return true;
			  }
			  else
			  {
				  Object temp[]=new Object[ar.length*2];
					for(int i = 0; i <count; i++) 
					{
						if(i<index)
						{
							temp[i]=ar[i];
						}
						else if(i==index)
						{
							temp[i]=o;
							
						}
						else
						{
							temp[i]=ar[i-1];
						}
						
					}
					
					ar=temp; 
					count++;
					return true;
			     }
			  
			  }
			throw new ArrayIndexOutOfBoundsException("index is not between the range");
		  }
		  
		  public boolean addAll(ResizableArray<E>  ref)
		  {
			  ArrayList<E> a1=(ArrayList<E>) ref;
			  for(int i=0;i<a1.size();i++)
			  {
				  add((E)a1.get(i));
			  }
			  return true;
		  }
		  
		  public boolean addAll(int index,ResizableArray<E> ar)
		  {
			  if(index>=0 &&index<=count &&ar!=null && ((ArrayList<E>)ar).count!=0) {
				  
				  ArrayList<E> list =(ArrayList<E>) ar;
				  for(int i=0;i<list.size();i++)
				  {
					  this.add(index,list.get(i));
					  index++;
					  
				  }
				  return true;
			  }
			  return false;
		  }
		  
		  
		  public boolean remove(E o)
		  {
			  int index=indexOff(o);
			  if(index!=-1)
			  {
				  leftShift(index);
				  count--;
				  return true;
			  }
			  return false;
		  }
		 public boolean remove(int index)
		 {
			 if(index<count)
			 {
				leftShift(index);
				 count--;
				 return true;
			 }
			 throw new ArrayIndexOutOfBoundsException("index is not between the range");
		 }
		 
		 public boolean equals(Object o)
		 {
			 if(o==null)
			 {
				 return false;
			 }
			 else if(o.getClass()!=this.getClass())
			 {
				 return false;
			 }
			 else if(this==o)
			 {
				 return true;
			 }
			 else
			 {
				 ArrayList<E> a=(ArrayList<E>) o;
				 if(this.count==a.size())
				 {
					 for(int i=0;i<count;i++)
					 {
						 if(!this.ar[i].equals(a.ar[i]))
						 {
							 return false;
						 }
					 }
					 return true;
				 }
				 return false; 
			 }
		 }
		 
		 
		 public boolean isEmpty()
		 {
			 return count==0;
		 }
		 
		 public void clear()
		 {
			for(int i=0;i<=count;i++)
			{
				ar[i]=null;
			}
		 }
		 
		 public int size()
		 {
			 return count;
		 }
		 
		 
		 public E get(int index)
		 {
			 if( index>=0 && index<count)
			 {
				 return (E) ar[index];
			 }
			 
			 throw new ArrayIndexOutOfBoundsException("index is not between the range");
		 }
		  
		 public Object [] toArray()
		 {
			 Object []ans=new Object [count];
			 for(int i=0;i<ans.length;i++)
			 {
				ans[i]=ar[i]; 
			 }
			 return ans;
		 }
		  
		  public int indexOff(E o)
		  {
			  for(int i=0;i<count;i++)
			  {
				  if(ar[i].equals(o))
				  {
					  return i;
				  }
			  }
			  return -1;
		  }
		 
		  private void rightShift(int index)
		  {
			 for(int i=count;i>index;i--)
			 {
				 ar[i]=ar[i-1];
			 }
			 
		  }
		  
		 private void leftShift(int index)
		 {
			 for(int i=index;i<=count;i++)
			 {
				 ar[i]=ar[i+1];
			 }
		 }
		  
		  
		  
		  public String toString()
		  {
			  String op="[";
			  for(int i=0;i<count;i++)
			  {
				  op=op+ar[i]+", ";
			  }
			  op=op+"]";
			  return op;
		  }
		  
		  
		  
		 
		  public boolean removeAll(ResizableArray<E> ar) {
			ArrayList<E> list =(ArrayList<E>) ar;
			if(list.size()==0)
			{
				return false;
			}
			else
			{
				for(int i=0;i<list.size();i++)
				{
					remove(list.get(i));
				}
				
				
				return true;
			}
		  }
		  

		  @Override
		  public boolean retainAll(ResizableArray<E> ar) {
			if(ar!=null || ((ArrayList<E>)ar).count!=0)
			{
				ArrayList<E> list=(ArrayList<E>)ar;
				ArrayList<E> a =new ArrayList<E>();
				for(int i=0;i<list.size();i++)
				{
					if(this.contains(list.get(i)))
					{
						a.add(list.get(i));
					}
				}
				
				this.ar=a.ar;
				this.count=a.count;
				return true;
			}
			return false;
		  }
		  
		  
		  @Override
		  public boolean contains(Object o) {
			    
			for(int i=0;i<count;i++)
			{
				if(ar[i].equals(o))
				{
					return true;
				}
			}
			 return false; 
		  }
		  
		  
		  @Override
		  public boolean containsAll(ResizableArray<E> ar) {
			if(ar!=null && ((ArrayList<E>)ar).count!=0)
		       {
			      ArrayList<E> list=(ArrayList<E>) ar;
			      for(int i=0;i<list.size();i++)
			      {
			    	  if(!this.contains(list.get(i)))
			    	  {
			    		  return false;
			    	  }
			      }
			      return true;
		       }
			return false;
		  }
	}

}
