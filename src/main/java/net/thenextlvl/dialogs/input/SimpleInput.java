package net.thenextlvl.dialogs.input;

import io.papermc.paper.registry.data.dialog.input.DialogInput;
import net.kyori.adventure.text.Component;

abstract class SimpleInput<T extends DialogInput> implements Input<T> {
    private final Component label;
    private final String key;

    protected SimpleInput(final Component label, final String key) {
        this.label = label;
        this.key = key;
    }

    @Override
    public String key() {
        return key;
    }

    @Override
    public Component label() {
        return label;
    }
}
