package net.thenextlvl.dialogs;

import io.papermc.paper.registry.data.dialog.type.DialogType;
import net.thenextlvl.dialogs.button.Button;
import org.jspecify.annotations.Nullable;

import java.util.Optional;

final class SimpleNoticeDialog extends SimpleDialog<NoticeDialog> implements NoticeDialog {
    private final @Nullable Button<?> button;

    SimpleNoticeDialog(@Nullable final Button<?> button) {
        this.button = button;
    }

    @Override
    protected DialogType buildType() {
        if (button == null) return DialogType.notice();
        return DialogType.notice(button.build());
    }

    @Override
    public Optional<Button<?>> button() {
        return Optional.ofNullable(button);
    }
}