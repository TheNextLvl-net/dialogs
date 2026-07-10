package net.thenextlvl.dialogs.input;

import io.papermc.paper.registry.data.dialog.input.BooleanDialogInput;

public interface BooleanInput extends Input<BooleanDialogInput> {
    boolean initial();

    BooleanInput initial(boolean initial);

    // todo: are those even labels, the docs don't really say what that is?
    String falseLabel();

    BooleanInput falseLabel(String label);

    String trueLabel();

    BooleanInput trueLabel(String label);
}
