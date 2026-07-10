import static org.junit.Assert.*;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.GregorianCalendar;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.NoSuchElementException;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

public class SortedDoubleLinkedListTest_Student {

    SortedDoubleLinkedList<Group> linkedGroup;
    GroupComparator comparator;

    public Group group1 = new Group("The Beatles", "Rock", 1960);
    public Group group2 = new Group("The Rolling Stones", "Rock", 1962);
    public Group group3 = new Group("The Who", "Rock", 1964);
    public Group group4 = new Group("The Doors", "Rock", 1965);
    public Group group5 = new Group("Led Zeppelin", "Rock", 1968);

    @Before
    public void setUp() throws Exception{
        comparator = new GroupComparator();
        linkedGroup = new SortedDoubleLinkedList<Group>(comparator);
        
    }

    @After
    public void tearDown() throws Exception{
        linkedGroup = null;
        comparator = null;
    }

    @Test
    public void testAddToEnd() {
        try{
            linkedGroup.addToEnd(group2);
            assertTrue("Did not throw UnsupportedOperationException", false);
        }
        catch(UnsupportedOperationException e){
            assertTrue("Successfully threw UnsupportedOperationException", true);
        }
        catch(Exception e){
            assertTrue("Threw "+e+" when it should have thrown UnsupportedOperationException", false);
        }
    }

    @Test
    public void testAddToFront() {
        try{
            linkedGroup.addToFront(group2);
            assertTrue("Did not throw UnsupportedOperationException", false);
        }
        catch(UnsupportedOperationException e){
            assertTrue("Successfully threw UnsupportedOperationException", true);
        }
        catch(Exception e){
            assertTrue("Threw "+e+" when it should have thrown UnsupportedOperationException", false);
        }
    }

    @Test
    public void testIteratorSuccessfulNext() {
        linkedGroup.add(group1);
        linkedGroup.add(group2);
        linkedGroup.add(group3);
        linkedGroup.add(group4);
        linkedGroup.add(group5);
        ListIterator<Group> iterator = linkedGroup.iterator();
        assertEquals(true, iterator.hasNext());
        assertEquals(group5, iterator.next());
        assertEquals(group1, iterator.next());
        assertEquals(group4, iterator.next());
        assertEquals(group2, iterator.next());
        assertEquals(true, iterator.hasNext());
    }

    @Test
    public void testIteratorSuccessfulPrevious() {
        linkedGroup.add(group1);
        linkedGroup.add(group2);
        linkedGroup.add(group3);
        linkedGroup.add(group4);
        linkedGroup.add(group5);
        ListIterator<Group> iterator = linkedGroup.iterator();
        assertEquals(true, iterator.hasNext());
        assertEquals(group5, iterator.next());
        assertEquals(group1, iterator.next());
        assertEquals(group4, iterator.next());
        assertEquals(group2, iterator.next());  
        assertEquals(group3, iterator.next());      
        assertEquals(true, iterator.hasPrevious());
        assertEquals(group3, iterator.previous());
        assertEquals(group2, iterator.previous());
        assertEquals(group4, iterator.previous());
        assertEquals(group1, iterator.previous());
        assertEquals(group5, iterator.previous());
        assertEquals(false, iterator.hasPrevious());
    }

    @Test
    public void testIteratorNoSuchElementExceptionNext() {
        linkedGroup.add(group1);
        linkedGroup.add(group2);
        linkedGroup.add(group3);
        linkedGroup.add(group4);
        linkedGroup.add(group5);
        ListIterator<Group> iterator = linkedGroup.iterator();
        assertEquals(true, iterator.hasNext());
        assertEquals(group5, iterator.next());
        assertEquals(group1, iterator.next());
        assertEquals(group4, iterator.next());
        assertEquals(group2, iterator.next());
        assertEquals(true, iterator.hasNext());
        assertEquals(group3, iterator.next());
        
        
        try{
            iterator.next();
            assertTrue("Did not throw a NoSuchElementException",false);
        }
        catch (NoSuchElementException e){
            assertTrue("Successfully threw a NoSuchElementException",true);
        }
        catch (Exception e){
            assertTrue("Threw an exception other than the NoSuchElementException", false);
        }
    }

    @Test
    public void testIteratorNoSuchElementExceptionPrevious() {
        linkedGroup.add(group1);
        linkedGroup.add(group2);
        linkedGroup.add(group3);
        linkedGroup.add(group4);
        linkedGroup.add(group5);
        ListIterator<Group> iterator = linkedGroup.iterator();
        assertEquals(true, iterator.hasNext());
        assertEquals(group5, iterator.next());
        assertEquals(group1, iterator.next());
        assertEquals(group4, iterator.next());
        assertEquals(group2, iterator.next());
        assertEquals(true, iterator.hasNext());
        assertEquals(group3, iterator.next());
        assertEquals(true, iterator.hasPrevious());
        assertEquals(group3, iterator.previous());
        assertEquals(group2, iterator.previous());
        assertEquals(group4, iterator.previous());
        assertEquals(group1, iterator.previous());
        assertEquals(group5, iterator.previous());
        
        try{
            iterator.previous();
            assertTrue("Did not throw a NoSuchElementException",false);
        }
        catch (NoSuchElementException e){
            assertTrue("Successfully threw a NoSuchElementException",true);
        }
        catch (Exception e){
            assertTrue("Threw an exception other than the NoSuchElementException", false);
        }
    }

    @Test
    public void testIteratorUnsupportedOperationException() {
        linkedGroup.add(group1);
        linkedGroup.add(group2);
        linkedGroup.add(group3);
        linkedGroup.add(group4);
        linkedGroup.add(group5);
        ListIterator<Group> iterator = linkedGroup.iterator();
        assertEquals(true, iterator.hasNext());
        assertEquals(group5, iterator.next());
        assertEquals(group1, iterator.next());
        assertEquals(group4, iterator.next());
        assertEquals(group2, iterator.next());
        assertEquals(true, iterator.hasNext());
        assertEquals(group3, iterator.next());
        assertEquals(true, iterator.hasPrevious());
        assertEquals(group3, iterator.previous());
        assertEquals(group2, iterator.previous());
        assertEquals(group4, iterator.previous());
        assertEquals(group1, iterator.previous());
        assertEquals(group5, iterator.previous());
        
        try{
            iterator.remove();
            assertTrue("Did not throw a UnsupportedOperationException",false);
        }
        catch (UnsupportedOperationException e){
            assertTrue("Successfully threw a UnsupportedOperationException",true);
        }
        catch (Exception e){
            assertTrue("Threw an exception other than the UnsupportedOperationException", false);
        }
    }

    @Test
    public void testRemove() {
        linkedGroup.add(group1);
        linkedGroup.add(group2);
        linkedGroup.add(group3);
        linkedGroup.add(group4);
        linkedGroup.add(group5);
        assertEquals(5, linkedGroup.getSize());
        linkedGroup.remove(group1, comparator);
        assertEquals(4, linkedGroup.getSize());
        linkedGroup.remove(group5, comparator);
        assertEquals(3, linkedGroup.getSize());
        linkedGroup.remove(group3, comparator);
        assertEquals(2, linkedGroup.getSize());
        linkedGroup.remove(group2, comparator);
        assertEquals(1, linkedGroup.getSize());
        linkedGroup.remove(group4, comparator);
        assertEquals(0, linkedGroup.getSize());
    }

    @Test
    public void testRetrieveFirstElement() {
        linkedGroup.add(group1);
        linkedGroup.add(group4);
        linkedGroup.add(group5);
        linkedGroup.add(group2);
        linkedGroup.add(group3);
        assertEquals(group5, linkedGroup.getFirst());
    }

    @Test
    public void testRetrieveLastElement() {
        linkedGroup.add(group1);
        linkedGroup.add(group4);
        linkedGroup.add(group5);
        linkedGroup.add(group2);
        linkedGroup.add(group3);
        assertEquals(group3, linkedGroup.getLast());
    }

    @Test
    public void testAddGroup(){
        linkedGroup.add(group1);
        linkedGroup.add(group2);
        linkedGroup.add(group3);
        linkedGroup.add(group4);
        linkedGroup.add(group5);
        assertEquals(group5, linkedGroup.getFirst());
        assertEquals(group3, linkedGroup.getLast());
        assertEquals(5, linkedGroup.getSize());

    }



    private class GroupComparator implements Comparator<Group> {

        @Override
        public int compare(Group first, Group second) {
          return first.getName().compareTo(second.getName());
        }
      }  


    private class Group{
		String name;
		String music;
		int year;
		
		public Group(String name, String music, int year){
			this.name = name;
            this.music = music;
            this.year = year;
        }
		
		public String getName(){
			return name;
		}
		public String getMusic(){
			return music;
		}
		public int getYear(){
			return year;
		}
		
		public String toString() {
			return (getName()+" "+getMusic()+" "+getYear());
		}
	}
    
}
