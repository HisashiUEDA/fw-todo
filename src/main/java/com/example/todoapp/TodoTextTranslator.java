package com.example.todoapp;

import java.util.Locale;
import java.util.Map;

import org.springframework.context.MessageSource;
import org.springframework.stereotype.Component;

@Component("todoTextTranslator")
public class TodoTextTranslator {

    private static final Map<String, String> MESSAGE_KEYS = Map.ofEntries(
            Map.entry("ポートフォリオのワイヤーを描く", "todo.title.portfolioWireframe"),
            Map.entry("競合サイトを3つ調べる", "todo.title.competitorSites"),
            Map.entry("FW演習の課題を仕上げる", "todo.title.fwAssignment"),
            Map.entry("ITパスポートの過去問を解く", "todo.title.itPassport"),
            Map.entry("職務経歴書を書き直す", "todo.title.resume"),
            Map.entry("エントリーする", "todo.title.apply"),
            Map.entry("Webデザインの構成", "todo.title.webDesignLayout"),
            Map.entry("演舞", "todo.title.dancePerformance"),
            Map.entry("todo-06", "todo.title.todo06"),
            Map.entry("todo-07", "todo.title.todo07"),
            Map.entry("todo-08", "todo.title.todo08"),
            Map.entry("todo-09", "todo.title.todo09"),
            Map.entry("todo-10", "todo.title.todo10"),
            Map.entry("todo-11", "todo.title.todo11"),
            Map.entry("todo-12", "todo.title.todo12"),
            Map.entry("todo-13", "todo.title.todo13"),
            Map.entry("todo-14", "todo.title.todo14"),
            Map.entry("todo-15", "todo.title.todo15"));

    private final MessageSource messageSource;

    public TodoTextTranslator(MessageSource messageSource) {
        this.messageSource = messageSource;
    }

    public String translate(String originalText, Locale locale) {
        if (originalText == null || originalText.isBlank()) {
            return originalText;
        }
        String messageKey = MESSAGE_KEYS.get(originalText);
        if (messageKey == null) {
            return originalText;
        }
        return messageSource.getMessage(messageKey, null, originalText, locale);
    }
}
