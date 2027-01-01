package fr.chsn.hostpingchecker.utils;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.io.Serializable;
import java.util.HashMap;

import static org.junit.jupiter.api.Assertions.*;

public class PreferenceManagerTest {

	public static PreferencesManager preferencesManager;

	public static final String PARAM_NAME = "param_test";

	@BeforeAll
	static void init() {
		preferencesManager = new PreferencesManager();
		preferencesManager.setNode("tests");
	}

	@Test
	void testPrefManagerReturnChainedCall() {
		assertEquals(
				PreferencesManager.class,
				preferencesManager.setBool(String.join(PARAM_NAME, "_bool"), false).getClass()
		);

		assertEquals(
				PreferencesManager.class,
				preferencesManager.setInt(String.join(PARAM_NAME, "_int"), 0).getClass()
		);

		assertEquals(
				PreferencesManager.class,
				preferencesManager.setString(String.join(PARAM_NAME, "_string"), "").getClass()
		);
	}

	@Test
	void testIntBehaviour() {
		String key = String.join(PARAM_NAME, "_int");

		assertEquals(0, preferencesManager.getInt(key, 0));

		preferencesManager.setInt(key, 42);

		assertEquals(
				42,
				preferencesManager.getInt(key, 0)
		);

		preferencesManager.removeKey(key);
	}

	@Test
	void testBoolBehaviour() {
		String key = String.join(PARAM_NAME, "_bool");

		assertFalse(preferencesManager.getBool(key, false));

		preferencesManager.setBool(key, true);

		assertTrue(preferencesManager.getBool(key, false));

		preferencesManager.removeKey(key);
	}

	@Test
	void testStringBehaviour() {
		String key = String.join(PARAM_NAME, "_string");
		String expected = "bla";

		assertEquals(
				preferencesManager.getString(key, ""),
				""
		);

		preferencesManager.setString(key, expected);

		assertEquals(
				expected,
				preferencesManager.getString(key, "")
		);

		preferencesManager.removeKey(key);
	}

	@Test
	void testSetMultipleParametersWithObjectMap() {
		String boolKey = PARAM_NAME + "_map_bool";
		String intKey = PARAM_NAME + "_map_int";
		String stringKey = PARAM_NAME + "_map_string";
		try {
			HashMap<String, Object> parameters = new HashMap<>();
			parameters.put(boolKey, true);
			parameters.put(intKey, 587);
			parameters.put(stringKey, "smtp.example.com");

			preferencesManager.set(parameters);

			assertTrue(preferencesManager.getBool(boolKey, false));
			assertEquals(587, preferencesManager.getInt(intKey, 0));
			assertEquals("smtp.example.com", preferencesManager.getString(stringKey, ""));
		} finally {
			preferencesManager.removeKey(boolKey);
			preferencesManager.removeKey(intKey);
			preferencesManager.removeKey(stringKey);
		}
	}

	@Test
	void testSetMultipleParametersWithSerializableMap() {
		String boolKey = PARAM_NAME + "_ser_bool";
		String intKey = PARAM_NAME + "_ser_int";
		String stringKey = PARAM_NAME + "_ser_string";
		String ignoredKey = PARAM_NAME + "_ser_ignored";
		try {
			HashMap<String, Serializable> parameters = new HashMap<>();
			parameters.put(boolKey, true);
			parameters.put(intKey, 2525);
			parameters.put(stringKey, "value");
			parameters.put(ignoredKey, 3.14d);

			preferencesManager.set(parameters);

			assertTrue(preferencesManager.getBool(boolKey, false));
			assertEquals(2525, preferencesManager.getInt(intKey, 0));
			assertEquals("value", preferencesManager.getString(stringKey, ""));
			assertEquals("default", preferencesManager.getString(ignoredKey, "default"));
		} finally {
			preferencesManager.removeKey(boolKey);
			preferencesManager.removeKey(intKey);
			preferencesManager.removeKey(stringKey);
			preferencesManager.removeKey(ignoredKey);
		}
	}

}
