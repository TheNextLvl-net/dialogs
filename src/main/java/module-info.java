import org.jspecify.annotations.NullMarked;

@NullMarked
module net.thenextlvl.dialogs {
    exports net.thenextlvl.dialogs.body;
    exports net.thenextlvl.dialogs.button;
    exports net.thenextlvl.dialogs.input;
    exports net.thenextlvl.dialogs;

    requires com.google.common;
    requires net.kyori.adventure.api;
    requires org.bukkit;
    requires org.checkerframework.checker.qual;

    requires static org.jetbrains.annotations;
    requires static org.jspecify;
}