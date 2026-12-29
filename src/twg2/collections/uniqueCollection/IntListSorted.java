package twg2.collections.uniqueCollection;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

// Copy from JPrimitiveCollections

/** A primitive int implementation of an {@link ArrayList}.<br>
 * This differs from {@link IntArrayList} by maintaining the natural
 * sort order of the elements in this collection.  Which is why some operations like
 * {@code add(int index, int value)} are not available as they would break the sorted order of this collection.
 * Duplicate elements are allowed.<br>
 * The {@link #get(int) get()} operations are O(1).
 * The {@link #remove(int) remove()} and {@link #removeValue(int) remove(T)} operations are approximately O(n).
 * The {@link #contains(int) contains()} and {@link #add(int) add()} methods provide O(log2 n) performance.<br/> 
 * This class' purpose is to provide minor performance and memory usage improvements over an
 * {@code ArrayList<Integer>} by storing the Integers as type <code>int</code>
 * without converting them to Integer.
 *
 * <h4><a name="synchronization">Synchronization</a></h4>
 * This class is not thread safe, since its internal state is not synchronized.
 * The only synchronization consideration is the internal {@code volatile mod} counter.
 * <br><br>
 *
 * @see IntArrayList
 * @see IntBag
 *
 * @author TeamworkGuy2
 * @since 2014-4-17
 */
@javax.annotation.processing.Generated("StringTemplate")
public class IntListSorted implements RandomAccess {
	protected volatile int mod;
	protected int[] data;
	protected int size;


	/** Create a sorted group of items with a default size of 16
	 */
	public IntListSorted() {
		this(16);
	}


	/** Create an unsorted group of items with the specified size as the starting size
	 * @param capacity the initial size of the group of items
	 */
	public IntListSorted(int capacity) {
		this.data = new int[capacity];
		this.size = 0;
	}


	public IntListSorted copy() {
		IntListSorted newList = new IntListSorted(data.length);
		newList.size = size;
		System.arraycopy(data, 0, newList.data, 0, size);
		return newList;
	}


	/** Get the integer at the specified index
	 * @param index the index between zero and {@link #size()}-1 inclusive to retrieve
	 * @return the integer found at the specified index
	 * @throws ArrayIndexOutOfBoundsException if the index is outside the range [0, {@link #size()}-1]
	 */
	public int get(int index) {
		if(index < 0 || index >= size) {
			throw new ArrayIndexOutOfBoundsException(index + " of [0, " + size + ")");
		}
		return data[index];
	}


	public int getLast() {
		if(size < 1) {
			throw new ArrayIndexOutOfBoundsException((size - 1) + " of [0, " + size + ")");
		}
		return data[size - 1];
	}


	/** Check if the specified values is contained in this list of integers
	 * @param value the value to check for in this list
	 * @return true if the value was found in the list, false otherwise
	 */
	public boolean contains(int value) {
		int index = Arrays.binarySearch(data, 0, size, value);
		return (index > -1 && index < size);
	}


	/** Get the index of the specified value in this sorted list if it exists
	 * @param value the value to search for in this list
	 * @return the index of the value if it is contained in this list, else return -1
	 */
	public int indexOf(int value) {
		int idx = Arrays.binarySearch(data, 0, this.size, value);
		if(idx > -1) {
			int val = data[idx];
			while(idx > 0 && data[idx - 1] == val) { idx--; }
		}
		return idx > -1 ? idx : -1;
	}


	/** Search for the index of a value in this sorted list
	 * @param value the value to search for in this list
	 * @return the index of the search value if it is contained in this list;
	 * otherwise, <tt>(-(<i>insertion point</i>) - 1)</tt>.  The <i>insertion point</i> is defined
	 * as the point at which the key would be inserted into the array: the index of the first
	 * element in the range greater than the key, or {@link #size()} if all elements in the range
	 * are less than the specified key.
	 * Note that this guarantees that the return value will be &gt;= 0 only if the key is found.
	 * @see Arrays#binarySearch(int[], int, int, int)
	 */
	public int binarySearch(int value) {
		int idx = Arrays.binarySearch(data, 0, this.size, value);
		return idx;
	}


	/** Get the last index of the specified value in this sorted list if it exists
	 * @param value the value to search for in this list
	 * @return the index of the value if it ins contained in this list, else return -1
	 */
	public int lastIndexOf(int value) {
		int sz = this.size;
		int idx = Arrays.binarySearch(data, 0, sz, value);
		if(idx > -1) {
			int val = data[idx];
			while(idx + 1 < sz && data[idx + 1] == val) { idx++; }
		}
		return idx > -1 ? idx : -1;
	}


	public void getSubArray(int dataOff, int[] dstAry, int dstOff, int len) {
		if(dataOff < 0 || dataOff + len > size) {
			throw new ArrayIndexOutOfBoundsException((dataOff < 0 ? dataOff : dataOff + len) + " of [0, " + size + ")");
		}
		System.arraycopy(data, dataOff, dstAry, dstOff, len);
	}


	/** Remove the int at the specified index
	 * @param index the index between {@code [0, }{@link #size()}{@code -1]} to remove
	 * @return the int found at the specified index
	 * @throws ArrayIndexOutOfBoundsException if the index is outside the range {@code [0, }{@link #size()}{@code -1]}
	 */
	public int remove(int index) {
		if(index < 0 || index >= size) {
			throw new ArrayIndexOutOfBoundsException(index + " of [0, " + size + ")");
		}
		int item = data[index];

		removeRange(index, 1);

		return item;
	}


	public void removeRange(int off, int len) {
		if(off < 0 || off + len > size) {
			throw new ArrayIndexOutOfBoundsException((off < 0 ? off : off + len) + " of [0, " + size + ")");
		}
		mod++;
		// Shift all elements above the remove element to fill the empty index
		// Copy down the remaining upper half of the array if the item removed was not the last item in the array
		if(off + len < size) {
			System.arraycopy(data, off + len, data, off, size - (off + len));
		}
		// Decrease the size because we removed items
		size -= len;
	}


	/** Remove the specified value from this group
	 * @param value the value to remove
	 * @return true if the value was found and removed successfully, false otherwise
	 */
	public boolean removeValue(int value) {
		int index = Arrays.binarySearch(data, 0, size, value);
		if(index > -1 && index < size) {
			mod++;
			System.arraycopy(data, index + 1, data, index, size - index - 1);
			size--;
			return true;
		}
		return false;
	}


	/** Add the specified item to this group of elements
	 * @param item the item to add to this group of elements
	 */
	public void add(int item) {
		if(size == data.length) {
			expandList();
		}
		mod++;
		// Add the new item
		int index = Arrays.binarySearch(data, 0, size, item);
		if(index < 0) { index = -index - 1; }
		if(index > size) { index = size; }
		System.arraycopy(data, index, data, index + 1, size - index);
		data[index] = item;
		size++;
	}


	@SafeVarargs
	public final void addAll(int... items) {
		addAll(items, 0, items.length);
	}


	public void addAll(int[] items, int off, int len) {
		mod++;
		int lenFixed = Math.min(len, items.length - off);
		// trick: copy the array's items into this collection's sorted data array above the existing item indices
		// this works because add() only expands this data array if it is too small (which we handle before hand) and never copies (and overwrites) data up by more than 1 index when inserting items
		if(size + lenFixed > data.length) {
			expandList(size + lenFixed);
		}
		for(int i = off, max = off + lenFixed; i < max; i++) {
			add(items[i]);
		}
	}


	/** Add an {@link Iterable} of {@link Integer} objects to this group of elements
	 * @param items the collection of items
	 * @return true if all the items are added successfully, false some items were not added (for example, if some of the values in the iterable where null)
	 */
	public boolean addValues(Iterable<? extends Integer> items) {
		boolean res = true;
		for(Integer item : items) {
			if(item != null) {
				add(item);
			}
			res &= (item != null);
		}
		return res;
	}


	/** Clear the group of elements
	 */
	public void clear() {
		clearFast();
	}


	public void clearFast() {
		mod++;
		size = 0;
	}


	public void clearFull() {
		mod++;
		for(int i = 0; i < size; i++) {
			data[i] = 0;
		}
		size = 0;
	}


	/** Get the current size of this group of elements
	 * @return the size of this group of elements
	 */
	public int size() {
		return size;
	}


	/** Is this group of elements empty
	 * @return true if this group of elements is empty, false otherwise
	 */
	public boolean isEmpty() {
		return size == 0;
	}


	public int[] toArray() {
		return toArray(new int[this.size], 0);
	}


	public int[] toArray(int[] dst, int dstOffset) {
		System.arraycopy(this.data, 0, dst, dstOffset, this.size);
		return dst;
	}


	/** Warning: This function is available for performance reasons, it is highly recommended to use {@link #get(int)} or {@link #iterator()}.<br>
	 * Note: the return value may change between calls and references to the return value should only be held in contexts where complete control over parent collection modification can be ensured.
	 * @return the underlying array used by this collection, current implementations store data start at index 0 through {@link #size()} - 1
	 */
	public int[] getRawArray() {
		return this.data;
	}


	public List<Integer> toList() {
		List<Integer> values = new ArrayList<>(this.size);
		addToCollection(values);
		return values;
	}


	public void addToCollection(Collection<? super Integer> dst) {
		for(int i = 0; i < this.size; i++) {
			dst.add(this.data[i]);
		}
	}


	public float average() {
		return average(this);
	}


	public int max() {
		return max(this);
	}


	public int min() {
		return min(this);
	}


	public int sum() {
		return sum(this);
	}


	private final void expandList() {
		// Expand the size by 1.5x
		int len = this.data.length;
		expandList(len + (len >>> 1));
	}


	private final void expandList(int totalSize) {
		int[] oldData = this.data;
		// Expand the size by the number of new elements + 4
		// +4 rather than +1 to prevent constantly expanding a small list
		this.data = new int[totalSize + 4];
		System.arraycopy(oldData, 0, this.data, 0, size);
	}


	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder(64);
		toString(builder);
		return builder.toString();
	}


	public void toString(Appendable dst) {
		try {
			dst.append('[');
			if(size > 0) {
				int sizeTemp = size - 1;
				for(int i = 0; i < sizeTemp; i++) {
					dst.append(Integer.toString(data[i]));
					dst.append(", ");
				}
				dst.append(Integer.toString(data[sizeTemp]));
			}
			dst.append(']');
		} catch(java.io.IOException ioe) {
			throw new java.io.UncheckedIOException(ioe);
		}
	}


	@SafeVarargs
	public static final IntListSorted of(int... values) {
		IntListSorted inst = new IntListSorted();
		inst.addAll(values);
		return inst;
	}


	public static final IntListSorted of(Collection<? extends Integer> values) {
		return of(values, values.size());
	}


	public static final IntListSorted of(Iterable<? extends Integer> values, int size) {
		IntListSorted inst = new IntListSorted(size);
		for(Integer value : values) {
			inst.add(value);
		}
		return inst;
	}


	public static final float average(IntListSorted list) {
		return list.size > 0 ? (float)sum(list) / list.size : 0;
	}


	public static final int max(IntListSorted list) {
		if(list.size > 0) {
			return list.data[list.size() - 1];
		}
		return 0;
	}


	public static final int min(IntListSorted list) {
		if(list.size > 0) {
			return list.data[0];
		}
		return 0;
	}


	public static final int sum(IntListSorted list) {
		int[] values = list.data;
		int sum = 0;
		for(int i = 0, size = list.size; i < size; i++) {
			sum += values[i];
		}
		return sum;
	}

}
