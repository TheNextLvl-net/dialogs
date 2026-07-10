package net.thenextlvl.dialogs;

import net.thenextlvl.dialogs.button.Button;
import org.checkerframework.checker.index.qual.Positive;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.Unmodifiable;
import org.jspecify.annotations.Nullable;

import java.util.List;
import java.util.Optional;

public interface MultiActionDialog extends Dialog<MultiActionDialog> {
    @Unmodifiable
    @Contract(pure = true)
    List<Button<?>> buttons();

    @Contract(value = "_ -> this", mutates = "this")
    MultiActionDialog addButton(Button<?> button);

    @Contract
    @Positive
    int columns();

    @Contract(value = "_ -> this", mutates = "this")
    MultiActionDialog columns(@Positive int columns);

    @Contract(pure = true)
    Optional<Button<?>> exitAction();

    @Contract(value = "_ -> this", mutates = "this")
    MultiActionDialog exitAction(@Nullable Button<?> button);
}
