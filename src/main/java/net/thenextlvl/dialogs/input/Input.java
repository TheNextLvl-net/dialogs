package net.thenextlvl.dialogs.input;

import io.papermc.paper.registry.data.dialog.input.DialogInput;
import io.papermc.paper.registry.data.dialog.input.TextDialogInput;
import net.kyori.adventure.text.Component;
import org.jetbrains.annotations.Contract;

public interface Input<T extends DialogInput> {
    @Contract(value = "_, _ -> new", pure = true)
    static BooleanInput bool(final String key, final Component label) {
        return new SimpleBooleanInput(label, key);
    }

    @Contract(value = "_, _ -> new", pure = true)
    static OptionInput option(final String key, final Component label) {
        return new SimpleOptionInput(label, key);
    }

    @Contract(value = "_, _ -> new", pure = true)
    static TextInput text(final String key, final Component label) {
        return new SimpleTextInput(label, key);
    }

    @Contract(value = "_, _ -> new", pure = true)
    static TextInput multiLineText(final String key, final Component label) {
        return text(key, label).multiline(TextDialogInput.MultilineOptions.create(null, null));
    }

    @Contract(value = "_, _, _, _ -> new", pure = true)
    static SliderInput slider(final String key, final Component label, final float min, final float max) {
        return new SimpleSliderInput(label, key, min, max);
    }

    @Contract(pure = true)
    Component label();

    @Contract(pure = true)
    String key();

    @Contract(value = " -> new", pure = true)
    T build();
}
