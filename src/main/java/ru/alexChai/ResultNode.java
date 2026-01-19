package ru.alexChai;

import java.util.Scanner;

public class ResultNode extends DecisionNode {

    private final String result;

    public ResultNode(String result) {
        this.result = result;
    }

    @Override
    public void execute(Scanner scanner) {
        System.out.println("\nДиагностическое заключение:");
        System.out.println(result);
    }
}
