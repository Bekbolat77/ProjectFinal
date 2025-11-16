package Visitor;
import models.Guitar;

public interface Visitor {
    void visit(Guitar guitar);
}