package com.example.flashcard.controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.flashcard.model.Flashcard;
import com.example.flashcard.service.FlashcardService;

public class FlashcardController {

	private final FlashcardService flashcardService;

	public FlashcardController(FlashcardService flashcardService) {
		this.flashcardService = flashcardService;
	}

	// Task 1: Add Flashcard
	@PostMapping("/flashcard")
	public ResponseEntity<Map<String, String>> addFlashcard(@RequestBody Map<String, String> request) {
		String studentId = request.get("student_id");
		String question = request.get("question");
		String answer = request.get("answer");

		Flashcard flashcard = flashcardService.addFlashcard(studentId, question, answer);

		Map<String, String> response = new HashMap<>();
		response.put("message", "Flashcard added successfully");
		response.put("subject", flashcard.getSubject());

		return ResponseEntity.ok(response);
	}

	// Task 2: Get Mixed Flashcards
	@GetMapping("/get-subject")
	public ResponseEntity<List<Map<String, String>>> getFlashcards(
			@RequestParam String student_id,
			@RequestParam(defaultValue = "5") int limit) {

		List<Flashcard> flashcards = flashcardService.getMixedFlashcards(student_id, limit);

		List<Map<String, String>> response = new ArrayList<>();
		for (Flashcard f : flashcards) {
			Map<String, String> card = new HashMap<>();
			card.put("question", f.getQuestion());
			card.put("answer", f.getAnswer());
			card.put("subject", f.getSubject());
			response.add(card);
		}

		return ResponseEntity.ok(response);
	}
}
