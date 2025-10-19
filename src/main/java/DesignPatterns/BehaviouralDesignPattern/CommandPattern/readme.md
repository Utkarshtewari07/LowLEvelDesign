<h1>Command Pattern</h1>

1. It helps you encapsulate requests as objects.

```aiignore
The Command Pattern introduces an extra layer:

1. Command Interface – declares a method like execute().

2. ConcreteCommand – wraps a receiver (like Light) and implements execute() by calling the receiver’s methods.

3. Receiver – the actual object that performs the action (like Light with on() and off()).

4. Invoker – asks the command to execute (like RemoteControl).

5. Client – configures the commands (wires button to action).
```

```aiignore
Why Command Pattern Instead of Inheritance?

Suppose we didn’t use the Command Pattern…

We might try to solve this by inheritance:

Create a base Button class.

Then subclass it → SaveButton, OpenButton, ExitButton, etc.

Each subclass overrides onClick().

👉 Problems with this inheritance approach:

Class Explosion: Every new action requires a new subclass (PrintButton, ExportButton, etc.).

Rigid: If the same action needs to be triggered by multiple UI elements (menu, shortcut, toolbar), you either duplicate code or tightly couple components.

No Undo Support: Inheritance alone doesn’t keep track of actions performed.

Closed to Runtime Changes: You can’t easily swap behavior at runtime (e.g., reprogram a button dynamically).
```


Command Pattern is better because:

You encapsulate actions as objects (instead of spreading them across subclasses).

Open-Closed Principle: Adding new commands doesn’t require modifying the button class.

You can compose commands (macro commands).

You can queue, log, undo/redo commands easily.

It decouples UI (Invoker) from Business Logic (Receiver).



Why Not Just Inheritance?

Inheritance binds behavior at compile time, Command binds at runtime.

Inheritance leads to class explosion (SaveButton, DeleteButton, PrintButton).

Commands can store state → support undo/redo/history.

Commands can be swapped dynamically → reprogram a button on the fly.
