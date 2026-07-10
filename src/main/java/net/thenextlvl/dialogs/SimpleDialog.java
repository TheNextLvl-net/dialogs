package net.thenextlvl.dialogs;

import io.papermc.paper.registry.data.dialog.DialogBase;
import io.papermc.paper.registry.data.dialog.body.DialogBody;
import io.papermc.paper.registry.data.dialog.input.DialogInput;
import io.papermc.paper.registry.data.dialog.type.DialogType;
import net.kyori.adventure.text.Component;
import org.jetbrains.annotations.Unmodifiable;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

abstract class SimpleDialog<S extends Dialog<S>> implements Dialog<S> {
    private final List<DialogBody> bodyElements = new ArrayList<>();
    private final List<DialogInput> inputElements = new ArrayList<>();
    private @Nullable Component externalTitle = null;
    private Component title = Component.empty();
    private DialogBase.DialogAfterAction closeAction = DialogBase.DialogAfterAction.CLOSE;
    private boolean closeWithEscape = true;

    @Override
    public Component title() {
        return title;
    }

    @Override
    public S title(final Component title) {
        this.title = title;
        return self();
    }

    @Override
    public boolean closeWithEscape() {
        return closeWithEscape;
    }

    @Override
    public S closeWithEscape(final boolean close) {
        this.closeWithEscape = close;
        return self();
    }

    @Override
    public DialogBase.DialogAfterAction closeAction() {
        return closeAction;
    }

    @Override
    public S closeAction(final DialogBase.DialogAfterAction afterAction) {
        this.closeAction = afterAction;
        return self();
    }

    @Override
    public Optional<Component> externalTitle() {
        return Optional.ofNullable(externalTitle);
    }

    @Override
    public S externalTitle(@Nullable final Component externalTitle) {
        this.externalTitle = externalTitle;
        return self();
    }

    @Override
    public @Unmodifiable List<DialogBody> bodies() {
        return List.copyOf(bodyElements);
    }

    @Override
    public S addBody(final DialogBody body) {
        this.bodyElements.add(body);
        return self();
    }

    @Override
    public @Unmodifiable List<DialogInput> inputs() {
        return List.copyOf(inputElements);
    }

    @Override
    public S addInput(final DialogInput input) {
        this.inputElements.add(input);
        return self();
    }

    protected abstract DialogType buildType();

    @Override
    public io.papermc.paper.dialog.Dialog build() {
        return io.papermc.paper.dialog.Dialog.create(factory -> {
            final var base = DialogBase.builder(title)
                    .afterAction(closeAction)
                    .body(bodyElements)
                    .canCloseWithEscape(closeWithEscape)
                    .externalTitle(externalTitle)
                    .inputs(inputElements)
                    .build();
            factory.empty()
                    .base(base)
                    .type(buildType());
        });
    }

    @SuppressWarnings("unchecked")
    private S self() {
        return (S) this;
    }
}
