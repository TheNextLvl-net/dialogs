package net.thenextlvl.dialogs.input;

import io.papermc.paper.registry.data.dialog.input.DialogInput;
import io.papermc.paper.registry.data.dialog.input.TextDialogInput;
import io.papermc.paper.util.BoundChecker;
import net.kyori.adventure.text.Component;
import org.checkerframework.checker.index.qual.Positive;
import org.jetbrains.annotations.Range;
import org.jspecify.annotations.Nullable;

import java.util.Optional;

final class SimpleTextInput extends SimpleInput<TextDialogInput> implements TextInput {
    private @Nullable Integer height = null;
    private @Nullable Integer maxLines = null;
    private String initial = "";
    private boolean hideLabel = false;
    private int maxLength = 1000;
    private int width = 200;

    SimpleTextInput(final Component label, final String key) {
        super(label, key);
    }

    @Override
    public String initial() {
        return initial;
    }

    @Override
    public TextInput initial(final String text) {
        this.initial = text;
        return this;
    }

    @Override
    public boolean hideLabel() {
        return hideLabel;
    }

    @Override
    public TextInput hideLabel(final boolean hidden) {
        this.hideLabel = hidden;
        return this;
    }

    @Override
    public @Range(from = 1, to = 1024) int width() {
        return width;
    }

    @Override
    public TextInput width(@Range(from = 1, to = 1024) final int width) {
        BoundChecker.requireRange(width, "width", 1, 1024);
        this.width = width;
        return this;
    }

    @Override
    public @Positive int maxLength() {
        return maxLength;
    }

    @Override
    public TextInput maxLength(@Positive final int maxLength) {
        BoundChecker.requirePositive(maxLength, "maxLength");
        this.maxLength = maxLength;
        return this;
    }

    @Override
    public Optional<TextDialogInput.MultilineOptions> multiline() {
        return height != null || maxLines != null
                ? Optional.of(TextDialogInput.MultilineOptions.create(height, maxLines))
                : Optional.empty();
    }

    @Override
    public TextInput multiline(final TextDialogInput.MultilineOptions options) {
        this.maxLines = options.maxLines();
        this.height = options.height();
        return this;
    }

    @Override
    public TextInput maxInputLines(@Nullable @Positive final Integer maxLines) {
        if (maxLines != null) BoundChecker.requirePositive(maxLines, "maxLines");
        this.maxLines = maxLines;
        return this;
    }

    @Override
    public TextInput inputHeight(@Nullable @Range(from = 1, to = 512) final Integer height) {
        if (height != null) BoundChecker.requireRange(height, "height", 1, 512);
        this.height = height;
        return this;
    }

    @Override
    public TextDialogInput build() {
        return DialogInput.text(key(), label())
                .initial(initial)
                .labelVisible(!hideLabel)
                .maxLength(maxLength)
                .multiline(multiline().orElse(null))
                .width(width)
                .build();
    }
}
