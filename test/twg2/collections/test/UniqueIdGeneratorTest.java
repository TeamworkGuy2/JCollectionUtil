package twg2.collections.test;

import org.junit.Assert;
import org.junit.Test;

import twg2.collections.uniqueCollection.UniqueIdGenerator;
import twg2.collections.uniqueCollection.UniqueIds;

public class UniqueIdGeneratorTest {


	@Test
	public void uniqueIdGeneratorTest() {
		UniqueIdGenerator unique = new UniqueIdGenerator();
		int count = 5;
		int[] ids = generateAndCheckIds(unique, count);

		Assert.assertTrue(unique.size() == count);

		deleteIds(unique, count);
		Assert.assertTrue(unique.size() == 0);

		ids = generateAndCheckIds(unique, 3);
		deleteIds(unique, ids);
		Assert.assertTrue(unique.size() == 0);
	}


	public static int[] generateAndCheckIds(UniqueIds uniqueGen, int count) {
		int[] ids = new int[count];
		for(int i = 0; i < count; i++) {
			int id = uniqueGen.createId();
			Assert.assertTrue("contains newly added ID", uniqueGen.containsId(id));
			Assert.assertTrue(id > -1);
			ids[i] = id;
		}
		return ids;
	}


	public static void deleteIds(UniqueIds uniqueSet, int count) {
		for(int i = 0; i < count; i++) {
			Assert.assertTrue(uniqueSet.deleteId(i));
		}
	}


	public static void deleteIds(UniqueIds uniqueSet, int[] ids) {
		for(int i = 0, size = ids.length; i < size; i++) {
			int id = ids[i];
			Assert.assertTrue(uniqueSet.deleteId(id));
		}
	}

}
