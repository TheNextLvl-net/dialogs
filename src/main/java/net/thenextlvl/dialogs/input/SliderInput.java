package net.thenextlvl.dialogs.input;

import io.papermc.paper.registry.data.dialog.input.NumberRangeDialogInput;
import org.checkerframework.checker.index.qual.Positive;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.Range;
import org.jspecify.annotations.Nullable;

import java.util.Optional;

public interface SliderInput extends Input<NumberRangeDialogInput> {
    @Contract(pure = true)
    Optional<Float> initial();

    @Contract(value = "_ -> this", pure = true)
    SliderInput initial(@Nullable Float initial);

    @Contract(pure = true)
    String labelFormat();

    @Contract(value = "_ -> this", pure = true)
    SliderInput labelFormat(String format);

    @Positive
    @Contract(pure = true)
    Optional<Float> step();

    @Contract(value = "_ -> this", pure = true)
    SliderInput step(@Positive @Nullable Float step);

    @Contract(pure = true)
    @Range(from = 1, to = 1024)
    int width();

    @Contract(value = "_ -> this", pure = true)
    SliderInput width(@Range(from = 1, to = 1024) int width);
}
