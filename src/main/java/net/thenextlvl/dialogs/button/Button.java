package net.thenextlvl.dialogs.button;

import io.papermc.paper.registry.data.dialog.ActionButton;
import io.papermc.paper.registry.data.dialog.action.DialogActionCallback;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.event.ClickEvent;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.Range;
import org.jspecify.annotations.Nullable;

import java.util.Optional;

public interface Button<T extends Button<T>> {
    @Contract(value = "_, _ -> new", pure = true)
    static ClickEventButton clickEvent(final ClickEvent<?> callback, final Component label) {
        return new SimpleClickEventButton(callback, label);
    }

    @Contract(value = "_, _ -> new", pure = true)
    static CallbackButton callback(final DialogActionCallback callback, final Component label) {
        return new SimpleCallbackButton(callback, label);
    }

    @Contract(value = "_, _ -> new", pure = true)
    static CommandTemplateButton commandTemplate(final String template, final Component label) {
        return new SimpleCommandTemplateButton(template, label);
    }

    @Contract(value = "_ -> new", pure = true)
    static DummyButton dummy(final Component label) {
        return new SimpleDummyButton(label);
    }

    @Contract(pure = true)
    Component label();

    @Contract(pure = true)
    Optional<Component> tooltip();

    @Contract(value = "_ -> this", mutates = "this")
    T tooltip(@Nullable Component tooltip);

    @Contract(pure = true)
    int width();

    @Contract(value = "_ -> this", mutates = "this")
    T width(@Range(from = 1, to = 1024) int width);

    @Contract(value = " -> new", pure = true)
    ActionButton build();
}
