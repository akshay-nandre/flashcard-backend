package com.example.flashcard.service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

import com.example.flashcard.model.Flashcard;
import com.example.flashcard.util.SubjectClassifier;

public class FlashcardService {
	private final Map<String, List<Flashcard>> flashcardDB = new ConcurrentHashMap<>();

    public Flashcard addFlashcard(String studentId, String question, String answer) {
        String subject = SubjectClassifier.detectSubject(question + " " + answer);

        Flashcard flashcard = new Flashcard(studentId, question, answer, subject);

        flashcardDB.computeIfAbsent(studentId, k -> new ArrayList<>()).add(flashcard);

        return flashcard;
    }

    public List<Flashcard> getMixedFlashcards(String studentId, int limit) {
        List<Flashcard> flashcards = flashcardDB.getOrDefault(studentId, new ArrayList<>());

        
        Map<String, List<Flashcard>> grouped = flashcards.stream()
                .collect(Collectors.groupingBy(Flashcard::getSubject));

        
        List<Flashcard> mixed = new ArrayList<>();
        boolean added = true;
        while (mixed.size() < limit && added) {
            added = false;
            for (List<Flashcard> subjectCards : grouped.values()) {
                if (!subjectCards.isEmpty() && mixed.size() < limit) {
                    mixed.add(subjectCards.remove(0));
                    added = true;
                }
            }
        }

        // Shuffle to mix subjects
        Collections.shuffle(mixed);

        return mixed;
    }

}
