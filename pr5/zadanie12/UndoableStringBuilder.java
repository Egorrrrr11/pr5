package ru.mirea.egor.pr5.zadanie12;
import java.util.*;

interface Command {
    void execute();
    void undo();
}

public class UndoableStringBuilder {
    private StringBuilder sb = new StringBuilder();
    private Stack<Command> history = new Stack<>();

    public UndoableStringBuilder append(String str) {
        Command cmd = new Command() {
            final String added = str;
            @Override
            public void execute() {
                sb.append(added);
            }
            @Override
            public void undo() {
                sb.setLength(sb.length() - added.length());
            }
        };
        cmd.execute();
        history.push(cmd);
        return this;
    }

    public UndoableStringBuilder delete(int start, int end) {
        String deleted = sb.substring(start, end);
        Command cmd = new Command() {
            @Override
            public void execute() {
                sb.delete(start, end);
            }
            @Override
            public void undo() {
                sb.insert(start, deleted);
            }
        };
        cmd.execute();
        history.push(cmd);
        return this;
    }

    public void undo() {
        if (!history.isEmpty()) {
            history.pop().undo();
        }
    }

    @Override
    public String toString() {
        return sb.toString();
    }
}
