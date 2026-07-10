package net.thenextlvl.dialogs;

import io.papermc.paper.registry.data.dialog.ActionButton;
import io.papermc.paper.registry.data.dialog.DialogBase;
import io.papermc.paper.registry.data.dialog.action.DialogAction;
import io.papermc.paper.registry.data.dialog.body.DialogBody;
import io.papermc.paper.registry.data.dialog.input.DialogInput;
import io.papermc.paper.registry.data.dialog.input.SingleOptionDialogInput;
import io.papermc.paper.registry.data.dialog.input.TextDialogInput;
import io.papermc.paper.registry.data.dialog.type.DialogType;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.event.ClickCallback;
import net.kyori.adventure.text.event.ClickEvent;
import net.thenextlvl.dialogs.body.Body;
import net.thenextlvl.dialogs.button.Button;
import net.thenextlvl.dialogs.input.Input;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.Unmodifiable;
import org.jspecify.annotations.Nullable;

import java.time.Duration;
import java.util.List;
import java.util.Optional;

public interface Dialog<S extends Dialog<S>> {
    @Contract(value = "_ -> new", pure = true)
    static NoticeDialog notice(final Button<?> button) {
        return new SimpleNoticeDialog(button);
    }

    @Contract(value = " -> new", pure = true)
    static NoticeDialog notice() {
        return new SimpleNoticeDialog(null);
    }

    @Contract(value = "_, _ -> new", pure = true)
    static ConfirmationDialog confirmation(final Button<?> confirm, final Button<?> deny) {
        return new SimpleConfirmationDialog(confirm, deny);
    }

    @Contract(value = " -> new", pure = true)
    static MultiActionDialog multiAction() {
        return new SimpleMultiActionDialog();
    }

    static void idk2() {
        io.papermc.paper.dialog.Dialog.create(builder -> builder.empty()
                .base(DialogBase.builder(Component.text("title"))
                        .canCloseWithEscape(true)
                        .afterAction(DialogBase.DialogAfterAction.NONE)
                        .body(List.of(
                                DialogBody.plainMessage(Component.text("idk"), 10),
                                DialogBody.item(ItemStack.of(Material.STONE))
                                        .description(DialogBody.plainMessage(Component.text("idk")))
                                        .height(5)
                                        .showDecorations(true)
                                        .showTooltip(false)
                                        .width(22)
                                        .build()
                        ))
                        .externalTitle(Component.text("This button opens SOMETHING"))
                        .inputs(List.of(
                                DialogInput.bool("test", Component.text("Test"))
                                        .initial(true)
                                        .onFalse("False")
                                        .onTrue("True")
                                        .build(),
                                DialogInput.singleOption("option", Component.text("Option"), List.of(
                                        SingleOptionDialogInput.OptionEntry.create("idk", Component.text("Idk"), true),
                                        SingleOptionDialogInput.OptionEntry.create("idk2", Component.text("Idk2"), false)
                                )).labelVisible(true).width(100).build(),
                                DialogInput.text("idk", Component.text("idk"))
                                        .initial("whut")
                                        .labelVisible(true)
                                        .width(100)
                                        .maxLength(100)
                                        .multiline(TextDialogInput.MultilineOptions.create(2, 5))
                                        .build(),
                                DialogInput.numberRange("number", Component.text("number"), 100, 200)
                                        .initial(123f)
                                        .labelFormat("%s: %s")
                                        .step(2f)
                                        .width(2)
                                        .build()
                        ))
                        .build())
                .type(DialogType.confirmation(null, null))
                .type(DialogType.multiAction(List.of())
                        .exitAction(null)
                        .columns(5)
                        .build())
                .type(DialogType.notice(ActionButton.builder(Component.text("button"))

                        .action(DialogAction.staticAction(ClickEvent.callback(audience -> {
                        })))

                        .action(DialogAction.customClick((response, audience) -> {
                        }, ClickCallback.Options.builder()
                                .lifetime(ClickCallback.DEFAULT_LIFETIME)
                                .uses(ClickCallback.UNLIMITED_USES)
                                .build()))

                        .action(DialogAction.commandTemplate("hello"))

                        .tooltip(Component.text("tooltip"))
                        .width(200)
                        .build())));
    }

    static Dialog<?> idk() {
        Button.clickEvent(ClickEvent.callback(audience -> {
                }), Component.text("button"))
                .tooltip(Component.text("tooltip"))
                .width(200);
        Button.callback((response, audience) -> {
                }, Component.text("button"))
                .lifetime(Duration.ofSeconds(22))
                .uses(1)
                .tooltip(Component.text("tooltip"));
        Button.commandTemplate("say $(input)", Component.text("template"))
                .width(22);
        Button.dummy(Component.text("This button does nothing :)"));

        Dialog.confirmation(null, null);
        Dialog.multiAction()
                .exitAction(null)
                .addButton(null)
                .columns(5);

        return Dialog.notice()
                .title(Component.text("title"))
                .externalTitle(Component.text("This button opens SOMETHING"))
                .closeWithEscape(true)
                .closeAction(DialogBase.DialogAfterAction.NONE)
                .addBody(Body.text(Component.text("idk"), 10))
                .addBody(Body.item(Material.STONE)
                        .description(Component.text("idk"))
                        .height(5)
                        .showDecorations(true)
                        .showTooltip(false)
                        .width(22))
                .addInput(Input.bool("test", Component.text("Test"))
                        .initial(true)
                        .falseLabel("False")
                        .trueLabel("True"))
                .addInput(Input.option("option", Component.text("Option"))
                        .addOption("idk", Component.text("Idk"))
                        .addOption("idk2", Component.text("Idk2"))
                        .initialOption("idk2")
                        .hideLabel(false)
                        .width(100))
                .addInput(Input.text("idk", Component.text("idk"))
                        .initial("whut")
                        .hideLabel(false)
                        .width(100)
                        .maxLength(100)
                        .maxInputLines(2)
                        .inputHeight(5))
                .addInput(Input.slider("number", Component.text("number"), 100, 200)
                        .initial(123f)
                        .labelFormat("%s: %s")
                        .step(2f)
                        .width(2));
    }

    @Contract(pure = true)
    Component title();

    @Contract(value = "_ -> this", mutates = "this")
    S title(Component title);

    @Contract(pure = true)
    boolean closeWithEscape();

    @Contract(value = "_ -> this", mutates = "this")
    S closeWithEscape(boolean close);

    @Contract(pure = true)
    DialogBase.DialogAfterAction closeAction();

    @Contract(value = "_ -> this", mutates = "this")
    S closeAction(DialogBase.DialogAfterAction afterAction);

    @Contract(pure = true)
    Optional<Component> externalTitle();

    @Contract(value = "_ -> this", mutates = "this")
    S externalTitle(@Nullable Component externalTitle);

    @Unmodifiable
    @Contract(pure = true)
    List<DialogBody> bodies();

    @Contract(value = "_ -> this", mutates = "this")
    default S addBody(final Body body) {
        return addBody(body.build());
    }

    @Contract(value = "_ -> this", mutates = "this")
    S addBody(DialogBody body);

    @Unmodifiable
    @Contract(pure = true)
    List<DialogInput> inputs();

    @Contract(value = "_ -> this", mutates = "this")
    default S addInput(final Input<?> input) {
        return addInput(input.build());
    }

    @Contract(value = "_ -> this", mutates = "this")
    S addInput(DialogInput input);

    @Contract(value = " -> new", pure = true)
    io.papermc.paper.dialog.Dialog build();
}
