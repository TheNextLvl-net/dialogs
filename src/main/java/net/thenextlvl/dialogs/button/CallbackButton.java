package net.thenextlvl.dialogs.button;

import org.jetbrains.annotations.Contract;

import java.time.temporal.TemporalAmount;

public interface CallbackButton extends Button<CallbackButton> {
    @Contract(pure = true)
    TemporalAmount lifetime();

    @Contract(value = "_ -> this", mutates = "this")
    CallbackButton lifetime(TemporalAmount lifetime);

    @Contract(pure = true)
    int uses();

    @Contract(value = "_ -> this", mutates = "this")
    CallbackButton uses(int uses);
}
