package net.thenextlvl.dialogs.button;

import io.papermc.paper.registry.data.dialog.ActionButton;
import io.papermc.paper.registry.data.dialog.action.DialogAction;
import io.papermc.paper.util.BoundChecker;
import net.kyori.adventure.text.Component;
import org.jetbrains.annotations.Range;
import org.jspecify.annotations.Nullable;

import java.util.Optional;

abstract class SimpleButton<T extends Button<T>> implements Button<T> {
    private final Component label;
    private @Nullable Component tooltip;
    private int width = 200;

    protected SimpleButton(final Component label) {
        this.label = label;
    }

    @Override
    public Component label() {
        return label;
    }

    @Override
    public Optional<Component> tooltip() {
        return Optional.ofNullable(tooltip);
    }

    @Override
    public T tooltip(@Nullable final Component tooltip) {
        this.tooltip = tooltip;
        return self();
    }

    @Override
    public int width() {
        return width;
    }

    @Override
    public T width(@Range(from = 1, to = 1024) final int width) {
        BoundChecker.requireRange(width, "width", 1, 1024);
        this.width = width;
        return self();
    }

    protected abstract @Nullable DialogAction buildAction();

    @Override
    public ActionButton build() {
        return ActionButton.builder(label)
                .action(buildAction())
                .tooltip(tooltip)
                .width(width)
                .build();
    }

    @SuppressWarnings("unchecked")
    private T self() {
        return (T) this;
    }
}
