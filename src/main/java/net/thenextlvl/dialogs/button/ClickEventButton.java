package net.thenextlvl.dialogs.button;

import net.kyori.adventure.text.event.ClickEvent;

public interface ClickEventButton extends Button<ClickEventButton> {
    ClickEvent<?> callback();
}
