package com.example.flashcard.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Flashcard {
	private String studentId;
	private String question;
	private String answer;
	private String subject;

}
