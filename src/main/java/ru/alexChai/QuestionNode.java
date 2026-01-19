package ru.alexChai;

import java.util.Scanner;

public class QuestionNode extends DecisionNode {

    private final String question;
    private final DecisionNode yesNode;
    private final DecisionNode noNode;

    public QuestionNode(String question, DecisionNode yesNode, DecisionNode noNode) {
        this.question = question;
        this.yesNode = yesNode;
        this.noNode = noNode;
    }

    @Override
    public void execute(Scanner scanner) {
        System.out.println(question + " (да/нет)");
        String answer = scanner.nextLine().trim().toLowerCase();

        if (answer.equals("да")||answer.equals("yes")||answer.equals("+")) {
            yesNode.execute(scanner);
        } else {
            noNode.execute(scanner);
        }
    }
}
