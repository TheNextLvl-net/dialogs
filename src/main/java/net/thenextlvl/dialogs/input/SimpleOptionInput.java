package net.thenextlvl.dialogs.input;

import com.google.common.base.Preconditions;
import io.papermc.paper.registry.data.dialog.input.DialogInput;
import io.papermc.paper.registry.data.dialog.input.SingleOptionDialogInput;
import io.papermc.paper.util.BoundChecker;
import net.kyori.adventure.text.Component;
import org.jetbrains.annotations.Range;
import org.jspecify.annotations.Nullable;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;

final class SimpleOptionInput extends SimpleInput<SingleOptionDialogInput> implements OptionInput {
    private final Map<String, @Nullable Component> options = new LinkedHashMap<>();
    private @Nullable String initialOption;
    private boolean hideLabel = false;
    private int width = 200;

    SimpleOptionInput(final Component label, final String key) {
        super(label, key);
    }

    @Override
    public Map<String, @Nullable Component> options() {
        return new LinkedHashMap<>(options);
    }

    @Override
    public OptionInput addOption(final String key, @Nullable final Component title) {
        options.put(key, title);
        return this;
    }

    @Override
    public OptionInput addOption(final String key, @Nullable final Component title, final boolean initial) {
        addOption(key, title);
        if (initial) initialOption(key);
        return this;
    }

    @Override
    public Optional<String> initialOption() {
        return Optional.ofNullable(initialOption);
    }

    @Override
    public OptionInput initialOption(final String key) {
        Preconditions.checkArgument(options.containsKey(key), "No option found for key: " + key);
        this.initialOption = key;
        return this;
    }

    @Override
    public boolean hideLabel() {
        return hideLabel;
    }

    @Override
    public OptionInput hideLabel(final boolean hidden) {
        this.hideLabel = hidden;
        return this;
    }

    @Override
    public int width() {
        return width;
    }

    @Override
    public OptionInput width(@Range(from = 1, to = 1024) final int width) {
        BoundChecker.requireRange(width, "width", 1, 1024);
        this.width = width;
        return this;
    }

    @Override
    public SingleOptionDialogInput build() {
        Preconditions.checkArgument(!options.isEmpty(), "Must specify at least one option");
        final var initial = initialOption != null ? initialOption : options.entrySet().iterator().next().getKey();
        final var entries = options.entrySet().stream()
                .map(e -> SingleOptionDialogInput.OptionEntry.create(e.getKey(), e.getValue(), e.getKey().equals(initial)))
                .toList();
        return DialogInput.singleOption(key(), label(), entries)
                .labelVisible(!hideLabel)
                .width(width)
                .build();
    }
}
