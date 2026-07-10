package net.thenextlvl.dialogs;

import net.thenextlvl.dialogs.button.Button;

import java.util.Optional;

public interface NoticeDialog extends Dialog<NoticeDialog> {
    Optional<Button<?>> button();
}
