package net.thenextlvl.dialogs.button;

import org.jetbrains.annotations.Contract;

public interface CommandTemplateButton extends Button<CommandTemplateButton> {
    @Contract(pure = true)
    String template();
}
