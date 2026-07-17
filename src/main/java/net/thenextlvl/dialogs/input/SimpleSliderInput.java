package net.thenextlvl.dialogs.input;

import io.papermc.paper.registry.data.dialog.input.DialogInput;
import io.papermc.paper.registry.data.dialog.input.NumberRangeDialogInput;
import io.papermc.paper.util.BoundChecker;
import net.kyori.adventure.text.Component;
import org.checkerframework.checker.index.qual.Positive;
import org.jetbrains.annotations.Range;
import org.jspecify.annotations.Nullable;

import java.util.Optional;

final class SimpleSliderInput extends SimpleInput<NumberRangeDialogInput> implements SliderInput {
    private final float min, max;
    private @Nullable Float initial;
    private @Nullable Float step;
    private String format = "options.generic_value";
    private int width = 200;

    SimpleSliderInput(final Component label, final String key, final float min, final float max) {
        super(label, key);
        this.min = min;
        this.max = max;
    }

    @Override
    public Optional<Float> initial() {
        return Optional.ofNullable(initial);
    }

    @Override
    public SliderInput initial(@Nullable final Float initial) {
        this.initial = initial;
        return this;
    }

    @Override
    public String labelFormat() {
        return format;
    }

    @Override
    public SliderInput labelFormat(final String format) {
        this.format = format;
        return this;
    }

    @Override
    public Optional<Float> step() {
        return Optional.ofNullable(step);
    }

    @Override
    public SliderInput step(@Positive @Nullable final Float step) {
        if (step != null) BoundChecker.requirePositive(step, "width");
        this.step = step;
        return this;
    }

    @Override
    public int width() {
        return width;
    }

    @Override
    public SliderInput width(@Range(from = 1, to = 1024) final int width) {
        BoundChecker.requireRange(width, "width", 1, 1024);
        this.width = width;
        return this;
    }

    @Override
    public NumberRangeDialogInput build() {
        return DialogInput.numberRange(key(), label(), min, max)
                .initial(initial)
                .labelFormat(format)
                .step(step)
                .width(width)
                .build();
    }
}
