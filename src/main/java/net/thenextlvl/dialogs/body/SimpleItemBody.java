package net.thenextlvl.dialogs.body;

import io.papermc.paper.registry.data.dialog.body.DialogBody;
import io.papermc.paper.registry.data.dialog.body.PlainMessageDialogBody;
import io.papermc.paper.util.BoundChecker;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.Range;
import org.jspecify.annotations.Nullable;

final class SimpleItemBody implements ItemBody {
    private final ItemStack item;
    private @Nullable PlainMessageDialogBody description;
    private boolean decoration, tooltip;
    private int height, width;

    SimpleItemBody(final ItemStack item) {
        this.item = item;
    }

    @Override
    public ItemBody description(@Nullable final PlainMessageDialogBody description) {
        this.description = description;
        return this;
    }

    @Override
    public @Range(from = 1, to = 256) int height() {
        return height;
    }

    @Override
    public ItemBody height(@Range(from = 1, to = 256) final int height) {
        BoundChecker.requireRange(height, "height", 1, 256);
        this.height = height;
        return this;
    }

    @Override
    public boolean showDecoration() {
        return decoration;
    }

    @Override
    public ItemBody showDecorations(final boolean decorations) {
        this.decoration = decorations;
        return this;
    }

    @Override
    public boolean tooltip() {
        return tooltip;
    }

    @Override
    public ItemBody showTooltip(final boolean tooltip) {
        this.tooltip = tooltip;
        return this;
    }

    @Override
    public @Range(from = 1, to = 256) int width() {
        return width;
    }

    @Override
    public ItemBody width(@Range(from = 1, to = 256) final int width) {
        BoundChecker.requireRange(width, "width", 1, 256);
        this.width = width;
        return this;
    }

    @Override
    public DialogBody build() {
        return DialogBody.item(item)
                .description(description)
                .height(height)
                .showDecorations(decoration)
                .showTooltip(tooltip)
                .width(width)
                .build();
    }
}
