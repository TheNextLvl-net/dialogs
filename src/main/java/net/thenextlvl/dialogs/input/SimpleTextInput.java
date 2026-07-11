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
    private TextDialogInput.@Nullable MultilineOptions options = null;
    private String initial = "";
    private boolean hideLabel = false;
    private int maxLength = Integer.MAX_VALUE;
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
        return Optional.ofNullable(options);
    }

    @Override
    public TextInput multiline(final TextDialogInput.@Nullable MultilineOptions options) {
        this.options = options;
        return this;
    }

    @Override
    public TextInput maxInputLines(@Nullable @Positive final Integer maxLines) {
        return multiline(options != null || maxLines != null
                ? TextDialogInput.MultilineOptions.create(maxLines, options != null ? options.height() : null)
                : null);
    }

    @Override
    public TextInput inputHeight(@Nullable @Range(from = 1, to = 512) final Integer height) {
        return multiline(options != null || height != null
                ? TextDialogInput.MultilineOptions.create(options != null ? options.maxLines() : null, height)
                : null);
    }

    @Override
    public TextDialogInput build() {
        return DialogInput.text(key(), label())
                .initial(initial)
                .labelVisible(!hideLabel)
                .maxLength(maxLength)
                .multiline(options)
                .width(width)
                .build();
    }
}
