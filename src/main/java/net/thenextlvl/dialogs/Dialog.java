package net.thenextlvl.dialogs;

import io.papermc.paper.registry.data.dialog.DialogBase;
import io.papermc.paper.registry.data.dialog.body.DialogBody;
import io.papermc.paper.registry.data.dialog.input.DialogInput;
import net.kyori.adventure.text.Component;
import net.thenextlvl.dialogs.body.Body;
import net.thenextlvl.dialogs.button.Button;
import net.thenextlvl.dialogs.input.Input;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.Unmodifiable;
import org.jspecify.annotations.Nullable;

import java.util.List;
import java.util.Optional;

public interface Dialog<S extends Dialog<S>> {
    @Contract(value = "_ -> new", pure = true)
    static NoticeDialog notice(final Button<?> button) {
        return new SimpleNoticeDialog(button);
    }

    @Contract(value = " -> new", pure = true)
    static NoticeDialog notice() {
        return new SimpleNoticeDialog(null);
    }

    @Contract(value = "_, _ -> new", pure = true)
    static ConfirmationDialog confirmation(final Button<?> confirm, final Button<?> deny) {
        return new SimpleConfirmationDialog(confirm, deny);
    }

    @Contract(value = " -> new", pure = true)
    static MultiActionDialog multiAction() {
        return new SimpleMultiActionDialog();
    }

    @Contract(pure = true)
    Component title();

    @Contract(value = "_ -> this", mutates = "this")
    S title(Component title);

    @Contract(pure = true)
    boolean closeWithEscape();

    @Contract(value = "_ -> this", mutates = "this")
    S closeWithEscape(boolean close);

    @Contract(pure = true)
    DialogBase.DialogAfterAction closeAction();

    @Contract(value = "_ -> this", mutates = "this")
    S closeAction(DialogBase.DialogAfterAction afterAction);

    @Contract(pure = true)
    Optional<Component> externalTitle();

    @Contract(value = "_ -> this", mutates = "this")
    S externalTitle(@Nullable Component externalTitle);

    @Unmodifiable
    @Contract(pure = true)
    List<DialogBody> bodies();

    @Contract(value = "_ -> this", mutates = "this")
    default S addBody(final Body body) {
        return addBody(body.build());
    }

    @Contract(value = "_ -> this", mutates = "this")
    S addBody(DialogBody body);

    @Unmodifiable
    @Contract(pure = true)
    List<DialogInput> inputs();

    @Contract(value = "_ -> this", mutates = "this")
    default S addInput(final Input<?> input) {
        return addInput(input.build());
    }

    @Contract(value = "_ -> this", mutates = "this")
    S addInput(DialogInput input);

    @Contract(value = " -> new", pure = true)
    io.papermc.paper.dialog.Dialog build();
}
