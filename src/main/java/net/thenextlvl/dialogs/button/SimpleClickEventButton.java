package net.thenextlvl.dialogs.button;

import io.papermc.paper.registry.data.dialog.action.DialogAction;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.event.ClickEvent;

final class SimpleClickEventButton extends SimpleButton<ClickEventButton> implements ClickEventButton {
    private final ClickEvent<?> callback;

    SimpleClickEventButton(final ClickEvent<?> callback, final Component label) {
        super(label);
        this.callback = callback;
    }

    @Override
    protected DialogAction buildAction() {
        return DialogAction.staticAction(callback);
    }

    @Override
    public ClickEvent<?> callback() {
        return callback;
    }
}
