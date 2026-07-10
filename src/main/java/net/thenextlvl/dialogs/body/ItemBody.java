package net.thenextlvl.dialogs.body;

import io.papermc.paper.registry.data.dialog.body.PlainMessageDialogBody;
import net.kyori.adventure.text.Component;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.Range;
import org.jspecify.annotations.Nullable;

public interface ItemBody extends Body {
    @Contract(value = "_ -> this", mutates = "this")
    ItemBody description(@Nullable PlainMessageDialogBody description);

    @Contract(value = "_ -> this", mutates = "this")
    default ItemBody description(final Component text) {
        return description(Body.text(text));
    }

    @Contract(value = "_, _ -> this", mutates = "this")
    default ItemBody description(final Component text, @Range(from = 1, to = 1024) final int width) {
        return description(Body.text(text, width));
    }

    @Contract(pure = true)
    @Range(from = 1, to = 256)
    int height();

    @Contract(value = "_ -> this", mutates = "this")
    ItemBody height(@Range(from = 1, to = 256) int height);

    @Contract(pure = true)
    boolean showDecoration();

    @Contract(value = "_ -> this", mutates = "this")
    ItemBody showDecorations(boolean decorations);

    @Contract(pure = true)
    boolean tooltip();

    @Contract(value = "_ -> this", mutates = "this")
    ItemBody showTooltip(boolean tooltip);

    @Contract(pure = true)
    @Range(from = 1, to = 256)
    int width();

    @Contract(value = "_ -> this", mutates = "this")
    ItemBody width(@Range(from = 1, to = 256) int width);
}
