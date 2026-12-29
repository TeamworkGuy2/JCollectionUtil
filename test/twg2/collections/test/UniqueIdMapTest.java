package twg2.collections.test;

import org.junit.Assert;
import org.junit.Test;

import twg2.collections.uniqueCollection.UniqueIdMap;

/**
 * @author TeamworkGuy2
 * @since 2014-12-17
 */
public final class UniqueIdMapTest {


	@Test
	public void uniqueIdMapTest() {
		UniqueIdMap<String> unique = new UniqueIdMap<>();
		String[] values = { "thum", "val", "are", "cal", "wev" };
		int[] ids = addAndValidateIdValues(unique, values);
		int count = ids.length;

		Assert.assertTrue(unique.size() == count);
		for(int i = 0; i < count; i++) {
			Assert.assertTrue(unique.deleteId(ids[i]).equals(values[i]));
		}
		Assert.assertTrue(unique.size() == 0);

		String[] values2 = { "a", "b" };
		ids = addAndValidateIdValues(unique, values2);

		Assert.assertTrue(unique.size() == values2.length);
	}


	public static <T1> int[] addAndValidateIdValues(UniqueIdMap<T1> uniqueMap, T1[] values) {
		int[] ids = new int[values.length];
		for(int i = 0, size = values.length; i < size; i++) {
			int id = uniqueMap.createId(values[i]);
			Assert.assertTrue("contains newly added ID", id > -1);
			Assert.assertEquals("contains newly added value '" + values[i] + "'", values[i], uniqueMap.get(id));
			ids[i] = id;
		}
		return ids;
	}

}
