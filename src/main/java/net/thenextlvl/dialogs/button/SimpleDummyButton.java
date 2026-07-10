package net.thenextlvl.dialogs.button;

import io.papermc.paper.registry.data.dialog.action.DialogAction;
import net.kyori.adventure.text.Component;
import org.jspecify.annotations.Nullable;

final class SimpleDummyButton extends SimpleButton<DummyButton> implements DummyButton {
    SimpleDummyButton(final Component label) {
        super(label);
    }

    @Override
    protected @Nullable DialogAction buildAction() {
        return null;
    }
}
