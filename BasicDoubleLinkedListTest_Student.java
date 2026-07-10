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


public class BasicDoubleLinkedListTest_Student {

    BasicDoubleLinkedList<Group> linkedGroup;
    GroupComparator comparator;

    public Group group1 = new Group("The Beatles", "Rock", 1960);
    public Group group2 = new Group("The Rolling Stones", "Rock", 1962);
    public Group group3 = new Group("The Who", "Rock", 1964);
    public Group group4 = new Group("The Doors", "Rock", 1965);
    public Group group5 = new Group("Led Zeppelin", "Rock", 1968);

    @Before
    public void setUp() throws Exception{
        linkedGroup = new BasicDoubleLinkedList<Group>();
        linkedGroup.addToEnd(group1);
        linkedGroup.addToEnd(group2);
        linkedGroup.addToEnd(group3);
        comparator = new GroupComparator();
    }

    @After
    public void tearDown() throws Exception{
        linkedGroup = null;
        comparator = null;
    }

    @Test
    public void testGetSize() {
        assertEquals(3,linkedGroup.getSize());
    }

    @Test
    public void testAddToEnd() {
        assertEquals(group3,linkedGroup.getLast());
        linkedGroup.addToEnd(group4);
        assertEquals(group4,linkedGroup.getLast());
    }

    @Test
    public void testAddToFront() {
        assertEquals(group1,linkedGroup.getFirst());
        linkedGroup.addToFront(group5);
        assertEquals(group5,linkedGroup.getFirst());
    }

    @Test
    public void testGetFirst() {
        assertEquals(group1,linkedGroup.getFirst());
        linkedGroup.addToFront(group5);
        assertEquals(group5,linkedGroup.getFirst());
    }

    @Test
    public void testGetLast() {
        assertEquals(group3,linkedGroup.getLast());
        linkedGroup.addToEnd(group4);
        assertEquals(group4,linkedGroup.getLast());
    }

    @Test
    public void testToArrayList() {
        ArrayList<Group> list = linkedGroup.toArrayList();
        assertEquals(group1,list.get(0));
        assertEquals(group2,list.get(1));
        assertEquals(group3,list.get(2));
    }

    @Test
    public void testIteratorSuccessfulNext() {
        linkedGroup.addToFront(group5);
        ListIterator<Group> iterator = linkedGroup.iterator();
        assertEquals(true, iterator.hasNext());
        assertEquals(group5, iterator.next());
        assertEquals(group1, iterator.next());
        assertEquals(true, iterator.hasNext());
        assertEquals(group2, iterator.next());
        assertEquals(group3, iterator.next());
        assertEquals(false, iterator.hasNext());
    }

    @Test
    public void testIteratorSuccessfulPrevious() {
        linkedGroup.addToFront(group5);
        ListIterator<Group> iterator = linkedGroup.iterator();
        assertEquals(true, iterator.hasNext());
        assertEquals(group5, iterator.next());
        assertEquals(group1, iterator.next());
        assertEquals(group2, iterator.next());
        assertEquals(group3, iterator.next());
        assertEquals(true, iterator.hasPrevious());
        assertEquals(group3, iterator.previous());
        assertEquals(group2, iterator.previous());
        assertEquals(group1, iterator.previous());
        assertEquals(group5, iterator.previous());
        assertEquals(false, iterator.hasPrevious());
    }

    @Test
    public void testIteratorNoSuchElementExceptionNext() {
        linkedGroup.addToFront(group5);
        ListIterator<Group> iterator = linkedGroup.iterator();
        assertEquals(true, iterator.hasNext());
        assertEquals(group5, iterator.next());
        assertEquals(group1, iterator.next());
        assertEquals(group2, iterator.next());
        assertEquals(group3, iterator.next());
        assertEquals(false, iterator.hasNext());
        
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
        linkedGroup.addToFront(group5);
        ListIterator<Group> iterator = linkedGroup.iterator();
        assertEquals(true, iterator.hasNext());
        assertEquals(group5, iterator.next());
        assertEquals(group1, iterator.next());
        assertEquals(group2, iterator.next());
        assertEquals(group3, iterator.next());
        assertEquals(true, iterator.hasPrevious());
        assertEquals(group3, iterator.previous());
        assertEquals(group2, iterator.previous());
        assertEquals(group1, iterator.previous());
        assertEquals(group5, iterator.previous());
        assertEquals(false, iterator.hasPrevious());
        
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
        linkedGroup.addToFront(group5);
        ListIterator<Group> iterator = linkedGroup.iterator();
        assertEquals(true, iterator.hasNext());
        assertEquals(group5, iterator.next());
        assertEquals(group1, iterator.next());
        assertEquals(group2, iterator.next());
        assertEquals(group3, iterator.next());
        assertEquals(false, iterator.hasNext());
        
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
        assertEquals(group1,linkedGroup.getFirst());
        assertEquals(group3,linkedGroup.getLast());
        assertEquals(3,linkedGroup.getSize());
        linkedGroup.remove(group1, comparator);
        assertEquals(group2,linkedGroup.getFirst());
        assertEquals(group3,linkedGroup.getLast());
        assertEquals(2,linkedGroup.getSize());
        linkedGroup.remove(group3, comparator);
        assertEquals(group2,linkedGroup.getFirst());
        assertEquals(group2,linkedGroup.getLast());
        assertEquals(1,linkedGroup.getSize());
    }

    @Test
    public void testRetrieveFirstElement() {
        assertEquals(group1,linkedGroup.getFirst());
        assertEquals(group3,linkedGroup.getLast());
        assertEquals(3,linkedGroup.getSize());
        linkedGroup.retrieveFirstElement();
        assertEquals(group2,linkedGroup.getFirst());
        assertEquals(group3,linkedGroup.getLast());
        assertEquals(2,linkedGroup.getSize());
        linkedGroup.retrieveFirstElement();
        assertEquals(group3,linkedGroup.getFirst());
        assertEquals(group3,linkedGroup.getLast());
        assertEquals(1,linkedGroup.getSize());
    }

    @Test
    public void testRetrieveLastElement() {
        assertEquals(group1,linkedGroup.getFirst());
        assertEquals(group3,linkedGroup.getLast());
        assertEquals(3,linkedGroup.getSize());
        linkedGroup.retrieveLastElement();
        assertEquals(group1,linkedGroup.getFirst());
        assertEquals(group2,linkedGroup.getLast());
        assertEquals(2,linkedGroup.getSize());
        linkedGroup.retrieveLastElement();
        assertEquals(group1,linkedGroup.getFirst());
        assertEquals(group1,linkedGroup.getLast());
        assertEquals(1,linkedGroup.getSize());
    }


    private class GroupComparator implements Comparator<Group> {

        @Override
        public int compare(Group first, Group second) {
          return first.toString().compareTo(second.toString());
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
