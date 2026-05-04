package com.mati.pesos.util;

import net.minecraft.util.text.*;
import net.minecraft.util.text.event.ClickEvent;

public class ChatUtils {

    public static ITextComponent button(String text, String command) {
        TextComponentString comp = new TextComponentString(text);
        comp.setStyle(new Style().setClickEvent(
                new ClickEvent(ClickEvent.Action.RUN_COMMAND, command)
        ));
        return comp;
    }
}