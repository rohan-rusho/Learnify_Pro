package com.learnmore.withlearnifypro.model;

public class QuizQuestion {
    private String question;
    private String[] options;
    private String answer;
    private String category;

    public QuizQuestion(String question, String[] options, String answer, String category) {
        this.question = question;
        this.options = options;
        this.answer = answer;
        this.category = category;
    }

    public String getQuestion() {
        return question;
    }

    public String[] getOptions() {
        return options;
    }

    public String getAnswer() {
        return answer;
    }

    public String getCategory() {
        return category;
    }
}
