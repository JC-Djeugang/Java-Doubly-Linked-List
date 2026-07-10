import java.util.Comparator;
import java.util.ListIterator;

public class SortedDoubleLinkedList<T> extends BasicDoubleLinkedList<T> {
	private Comparator<T> comparator;

	public SortedDoubleLinkedList(Comparator<T> comparator) {
		this.comparator = comparator;
	}

	public SortedDoubleLinkedList<T> add(T data) {
		if (size == 0) {
			super.addToFront(data);
			return this;
		}

		if (comparator.compare(firstNode.getItem(), data) > 0 || 
			comparator.compare(lastNode.getItem(), data) == 0) 
		{
			super.addToFront(data);
			return this;
		}

		if (comparator.compare(lastNode.getItem(), data) < 0 || 
			comparator.compare(lastNode.getItem(), data) == 0) 
		{
			super.addToEnd(data);
			return this;
		}

		int PreviousIndex = -1;
		int CurrentIndex;

		Node current = firstNode;
		Node newNode;

		while (true) {
			CurrentIndex = comparator.compare(current.getItem(), data);
			System.out.println(CurrentIndex);
			if (PreviousIndex < 0 && CurrentIndex > 0 || 
				CurrentIndex == 0) 
			{
				newNode = new Node(data, current.getPrev(), current);
				current.getPrev().setNext(newNode);
				current.setPrev(newNode);
				size++;
				break;
			}
			PreviousIndex = CurrentIndex;
			current = current.getNext();
		}
		return this;
	}

	@Override
	public BasicDoubleLinkedList<T> addToEnd(T data) throws UnsupportedOperationException{
		throw new UnsupportedOperationException("Invalid operation for sorted list");
	}

	@Override
	public BasicDoubleLinkedList<T> addToFront(T data) throws UnsupportedOperationException{
		throw new UnsupportedOperationException("Invalid operation for sorted list");
	}

	@Override
	public ListIterator<T> iterator() {
		return super.iterator();
	}

	@Override
	public SortedDoubleLinkedList<T> remove(T data, Comparator<T> comparator) {
		return (SortedDoubleLinkedList<T>) super.remove(data, comparator);
	}

}
