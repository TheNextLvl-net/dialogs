package net.thenextlvl.dialogs.input;

import io.papermc.paper.registry.data.dialog.input.BooleanDialogInput;
import io.papermc.paper.registry.data.dialog.input.DialogInput;
import net.kyori.adventure.text.Component;

final class SimpleBooleanInput extends SimpleInput<BooleanDialogInput> implements BooleanInput {
    private String falseLabel = "false";
    private String trueLabel = "true";
    private boolean initial;

    SimpleBooleanInput(final Component label, final String key) {
        super(label, key);
    }

    @Override
    public boolean initial() {
        return initial;
    }

    @Override
    public BooleanInput initial(final boolean initial) {
        this.initial = initial;
        return this;
    }

    @Override
    public String falseLabel() {
        return falseLabel;
    }

    @Override
    public BooleanInput falseLabel(final String label) {
        this.falseLabel = label;
        return this;
    }

    @Override
    public String trueLabel() {
        return trueLabel;
    }

    @Override
    public BooleanInput trueLabel(final String label) {
        this.trueLabel = label;
        return this;
    }

    @Override
    public BooleanDialogInput build() {
        return DialogInput.bool(key(), label())
                .onTrue(trueLabel)
                .onFalse(falseLabel)
                .initial(initial)
                .build();
    }
}
