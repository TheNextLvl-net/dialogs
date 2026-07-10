package net.thenextlvl.dialogs.input;

import io.papermc.paper.registry.data.dialog.input.SingleOptionDialogInput;
import net.kyori.adventure.text.Component;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.Range;
import org.jspecify.annotations.Nullable;

import java.util.Map;
import java.util.Optional;

public interface OptionInput extends Input<SingleOptionDialogInput> {
    @Contract(value = " -> new", pure = true)
    Map<String, @Nullable Component> options();

    @Contract(value = "_, _ -> this", mutates = "this")
    OptionInput addOption(String key, @Nullable Component title);

    @Contract(value = "_, _, _ -> this", mutates = "this")
    OptionInput addOption(final String key, @Nullable final Component title, final boolean initial);

    @Contract(pure = true)
    Optional<String> initialOption();

    @Contract(value = "_ -> this", mutates = "this")
    OptionInput initialOption(String key);

    @Contract(pure = true)
    boolean hideLabel();

    @Contract(value = "_ -> this", mutates = "this")
    OptionInput hideLabel(boolean hidden);

    @Contract(pure = true)
    @Range(from = 1, to = 1024)
    int width();

    @Contract(value = "_ -> this", mutates = "this")
    OptionInput width(@Range(from = 1, to = 1024) int width);
}
