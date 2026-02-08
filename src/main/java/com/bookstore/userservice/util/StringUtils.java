package com.bookstore.userservice.util;

import java.util.Objects;

public final class StringUtils {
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
	
	public static String normalizeSearch(String search) {
		if (Objects.isNull(search) || search.isBlank()) {
			return null;
		}
		return slugify(search);
	}
}
