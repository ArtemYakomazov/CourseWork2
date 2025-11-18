package org.skypro.exam.exeption;

public class QuestionNotFoundException extends RuntimeException {

    public QuestionNotFoundException() {
        super("Сообщение для пользователя");
    }
}
