package net.thenextlvl.dialogs;

import net.thenextlvl.dialogs.button.Button;

public interface ConfirmationDialog extends Dialog<ConfirmationDialog> {
    Button<?> confirmButton();

    Button<?> denyButton();
}
