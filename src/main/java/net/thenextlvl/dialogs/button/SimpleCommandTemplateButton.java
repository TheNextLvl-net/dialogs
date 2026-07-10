package net.thenextlvl.dialogs.button;

import io.papermc.paper.registry.data.dialog.action.DialogAction;
import net.kyori.adventure.text.Component;

final class SimpleCommandTemplateButton extends SimpleButton<CommandTemplateButton> implements CommandTemplateButton {
    private final String template;

    SimpleCommandTemplateButton(final String template, final Component label) {
        super(label);
        this.template = template;
    }

    @Override
    protected DialogAction buildAction() {
        return DialogAction.commandTemplate(template);
    }

    @Override
    public String template() {
        return template;
    }
}
