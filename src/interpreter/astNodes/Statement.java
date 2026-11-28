package interpreter.astNodes;

public sealed interface Statement
        permits Statement.Let, Statement.Print {

    // Variable declaration for let x = 10;
    record Let(
            String name,
            Expression initializer
    ) implements Statement {}

    // Print statement for print(x);
    record Print(
            Expression expression
    ) implements Statement {}
}
