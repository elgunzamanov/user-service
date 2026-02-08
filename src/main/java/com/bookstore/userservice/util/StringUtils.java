package com.elgunzamanov.util;

import java.util.Objects;

public class StringUtils {
	public static String slugify(String title) {
		if (Objects.isNull(title)) {
			return "";
		}
		
		String slug = title.toLowerCase().trim();
		slug = slug.replace(".", "-");
		slug = slug.replaceAll("[^a-z0-9\\s-]", "");
		slug = slug.replaceAll("\\s+", "-");
		slug = slug.replaceAll("-+", "-");
		return slug;
	}
}
