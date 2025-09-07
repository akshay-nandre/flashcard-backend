package com.example.flashcard.util;

import java.util.HashMap;
import java.util.Map;

public class SubjectClassifier {
	private static final Map<String, String> keywordSubjectMap = new HashMap<>();

	static {
		// Physics
		keywordSubjectMap.put("newton", "Physics");
		keywordSubjectMap.put("force", "Physics");
		keywordSubjectMap.put("acceleration", "Physics");
		keywordSubjectMap.put("velocity", "Physics");

		// Biology
		keywordSubjectMap.put("photosynthesis", "Biology");
		keywordSubjectMap.put("cell", "Biology");
		keywordSubjectMap.put("dna", "Biology");
		keywordSubjectMap.put("plant", "Biology");

		// Chemistry
		keywordSubjectMap.put("atom", "Chemistry");
		keywordSubjectMap.put("molecule", "Chemistry");
		keywordSubjectMap.put("reaction", "Chemistry");
		keywordSubjectMap.put("acid", "Chemistry");

		// Math
		keywordSubjectMap.put("algebra", "Mathematics");
		keywordSubjectMap.put("calculus", "Mathematics");
		keywordSubjectMap.put("integral", "Mathematics");
		keywordSubjectMap.put("derivative", "Mathematics");

		// History
		keywordSubjectMap.put("revolution", "History");
		keywordSubjectMap.put("empire", "History");
		keywordSubjectMap.put("war", "History");
		keywordSubjectMap.put("independence", "History");
	}

	public static String detectSubject(String text) {
		text = text.toLowerCase();
		for (Map.Entry<String, String> entry : keywordSubjectMap.entrySet()) {
			if (text.contains(entry.getKey())) {
				return entry.getValue();
			}
		}
		return "General"; // fallback if no keyword found
	}

}
