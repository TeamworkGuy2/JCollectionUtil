package twg2.collections.test;

import org.junit.Assert;
import org.junit.Test;

import twg2.collections.uniqueCollection.UniqueIdArray;

public class UniqueIdArrayTest {


	@Test
	public void uniqueIdArrayTest() {
		UniqueIdArray unique = new UniqueIdArray();
		int count = 5;
		UniqueIdGeneratorTest.generateAndCheckIds(unique, count);

		Assert.assertTrue(unique.size() == count);
		for(int i = 0; i < count; i++) {
			Assert.assertTrue(unique.deleteId(i));
		}

		Assert.assertTrue(unique.size() == 0);
	}

}
