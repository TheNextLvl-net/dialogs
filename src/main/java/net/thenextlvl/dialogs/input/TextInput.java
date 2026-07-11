package net.thenextlvl.dialogs.input;

import io.papermc.paper.registry.data.dialog.input.TextDialogInput;
import org.checkerframework.checker.index.qual.Positive;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.Range;
import org.jspecify.annotations.Nullable;

import java.util.Optional;

public interface TextInput extends Input<TextDialogInput> {
    @Contract(pure = true)
    String initial();

    @Contract(value = "_ -> this", mutates = "this")
    TextInput initial(String text);

    @Contract(pure = true)
    boolean hideLabel();

    @Contract(value = "_ -> this", mutates = "this")
    TextInput hideLabel(boolean hidden);

    @Contract(pure = true)
    @Range(from = 1, to = 1024)
    int width();

    @Contract(value = "_ -> this", mutates = "this")
    TextInput width(@Range(from = 1, to = 1024) int width);

    @Positive
    @Contract(pure = true)
    int maxLength();

    @Contract(value = "_ -> this", mutates = "this")
    TextInput maxLength(@Positive int maxLength);

    @Contract(pure = true)
    Optional<TextDialogInput.MultilineOptions> multiline();

    @Contract(value = "_ -> this", mutates = "this")
    TextInput multiline(TextDialogInput.@Nullable MultilineOptions options);

    @Contract(value = "_ -> this", mutates = "this")
    TextInput maxInputLines(@Nullable @Positive Integer maxLines);

    @Contract(value = "_ -> this", mutates = "this")
    TextInput inputHeight(@Nullable @Range(from = 1, to = 512) Integer height);
}
