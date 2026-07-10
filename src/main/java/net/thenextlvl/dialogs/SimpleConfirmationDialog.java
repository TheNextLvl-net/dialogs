package net.thenextlvl.dialogs;

import io.papermc.paper.registry.data.dialog.type.DialogType;
import net.thenextlvl.dialogs.button.Button;

final class SimpleConfirmationDialog extends SimpleDialog<ConfirmationDialog> implements ConfirmationDialog {
    private final Button<?> denyButton;
    private final Button<?> confirmButton;

    SimpleConfirmationDialog(final Button<?> denyButton, final Button<?> confirmButton) {
        this.denyButton = denyButton;
        this.confirmButton = confirmButton;
    }

    @Override
    protected DialogType buildType() {
        return DialogType.confirmation(confirmButton.build(), denyButton.build());
    }

    @Override
    public Button<?> confirmButton() {
        return confirmButton;
    }

    @Override
    public Button<?> denyButton() {
        return denyButton;
    }
}
