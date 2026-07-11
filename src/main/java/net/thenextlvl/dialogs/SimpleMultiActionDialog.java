package net.thenextlvl.dialogs;

import io.papermc.paper.registry.data.dialog.type.DialogType;
import io.papermc.paper.util.BoundChecker;
import net.thenextlvl.dialogs.button.Button;
import org.checkerframework.checker.index.qual.Positive;
import org.jetbrains.annotations.Unmodifiable;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

final class SimpleMultiActionDialog extends SimpleDialog<MultiActionDialog> implements MultiActionDialog {
    private final List<Button<?>> actions = new ArrayList<>();
    private @Nullable Button<?> exitAction;
    private int columns = 2;

    @Override
    protected DialogType buildType() {
        final var exitAction = this.exitAction != null ? this.exitAction.build() : null;
        final var actions = this.actions.stream().map(Button::build).toList();
        return DialogType.multiAction(actions, exitAction, columns);
    }

    @Override
    public MultiActionDialog exitAction(@Nullable final Button<?> button) {
        this.exitAction = button;
        return this;
    }

    @Override
    public @Unmodifiable List<Button<?>> buttons() {
        return List.copyOf(actions);
    }

    @Override
    public MultiActionDialog addButton(final Button<?> button) {
        this.actions.add(button);
        return this;
    }

    @Override
    public int columns() {
        return columns;
    }

    @Override
    public MultiActionDialog columns(@Positive final int columns) {
        BoundChecker.requirePositive(columns, "columns");
        this.columns = columns;
        return this;
    }

    @Override
    public Optional<Button<?>> exitAction() {
        return Optional.ofNullable(exitAction);
    }
}
