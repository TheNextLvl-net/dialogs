package net.thenextlvl.dialogs.button;

import io.papermc.paper.registry.data.dialog.action.DialogAction;
import io.papermc.paper.registry.data.dialog.action.DialogActionCallback;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.event.ClickCallback;

import java.time.temporal.TemporalAmount;

final class SimpleCallbackButton extends SimpleButton<CallbackButton> implements CallbackButton {
    private final DialogActionCallback callback;
    private TemporalAmount lifetime = ClickCallback.DEFAULT_LIFETIME;
    private int uses = ClickCallback.UNLIMITED_USES;

    SimpleCallbackButton(final DialogActionCallback callback, final Component label) {
        super(label);
        this.callback = callback;
    }

    @Override
    protected DialogAction buildAction() {
        final var options = ClickCallback.Options.builder()
                .lifetime(lifetime)
                .uses(uses)
                .build();
        return DialogAction.customClick(callback, options);
    }

    @Override
    public TemporalAmount lifetime() {
        return lifetime;
    }

    @Override
    public CallbackButton lifetime(final TemporalAmount lifetime) {
        this.lifetime = lifetime;
        return this;
    }

    @Override
    public int uses() {
        return uses;
    }

    @Override
    public CallbackButton uses(final int uses) {
        this.uses = uses;
        return this;
    }
}
