package com.avro170.customizejoinleave.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import dev.isxander.yacl3.api.*;
import dev.isxander.yacl3.api.controller.StringControllerBuilder;
import dev.isxander.yacl3.api.controller.TickBoxControllerBuilder;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.MutableText;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.text.TextColor;
import net.minecraft.util.Formatting;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class ModConfig {

    public String joinBracketLeft = "[";
    public String joinSymbol = "+";
    public String joinBracketRight = "]";
    public String joinBracketLeftColor = "#FFFFFF";
    public String joinSymbolColor = "#55FF55";
    public String joinBracketRightColor = "#FFFFFF";
    public String joinPlayerNameColor = "#FFFF55";
    public boolean joinBold = false;
    public boolean joinItalic = false;

    public String leaveBracketLeft = "[";
    public String leaveSymbol = "-";
    public String leaveBracketRight = "]";
    public String leaveBracketLeftColor = "#FFFFFF";
    public String leaveSymbolColor = "#FF5555";
    public String leaveBracketRightColor = "#FFFFFF";
    public String leavePlayerNameColor = "#FFFF55";
    public boolean leaveBold = false;
    public boolean leaveItalic = false;

    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final File CONFIG_FILE = new File(
            FabricLoader.getInstance().getConfigDir().toFile(),
            "customizejoinleave.json"
    );

    public static ModConfig load() {
        if (CONFIG_FILE.exists()) {
            try (FileReader reader = new FileReader(CONFIG_FILE)) {
                return GSON.fromJson(reader, ModConfig.class);
            } catch (IOException e) {
                System.err.println("Failed to load config: " + e.getMessage());
            }
        }
        ModConfig config = new ModConfig();
        config.save();
        return config;
    }

    public void save() {
        try {
            CONFIG_FILE.getParentFile().mkdirs();
            try (FileWriter writer = new FileWriter(CONFIG_FILE)) {
                GSON.toJson(this, writer);
            }
        } catch (IOException e) {
            System.err.println("Failed to save config: " + e.getMessage());
        }
    }

    public Text buildJoinMessage(String playerName) {
        MutableText message = Text.empty();

        Style bracketLeftStyle = Style.EMPTY.withColor(parseColor(joinBracketLeftColor));
        if (joinBold) bracketLeftStyle = bracketLeftStyle.withBold(true);
        if (joinItalic) bracketLeftStyle = bracketLeftStyle.withItalic(true);
        message.append(Text.literal(joinBracketLeft).setStyle(bracketLeftStyle));

        Style symbolStyle = Style.EMPTY.withColor(parseColor(joinSymbolColor));
        if (joinBold) symbolStyle = symbolStyle.withBold(true);
        if (joinItalic) symbolStyle = symbolStyle.withItalic(true);
        message.append(Text.literal(joinSymbol).setStyle(symbolStyle));

        Style bracketRightStyle = Style.EMPTY.withColor(parseColor(joinBracketRightColor));
        if (joinBold) bracketRightStyle = bracketRightStyle.withBold(true);
        if (joinItalic) bracketRightStyle = bracketRightStyle.withItalic(true);
        message.append(Text.literal(joinBracketRight).setStyle(bracketRightStyle));

        message.append(Text.literal(" "));

        Style nameStyle = Style.EMPTY.withColor(parseColor(joinPlayerNameColor));
        if (joinBold) nameStyle = nameStyle.withBold(true);
        if (joinItalic) nameStyle = nameStyle.withItalic(true);
        message.append(Text.literal(playerName).setStyle(nameStyle));

        return message;
    }

    public Text buildLeaveMessage(String playerName) {
        MutableText message = Text.empty();

        Style bracketLeftStyle = Style.EMPTY.withColor(parseColor(leaveBracketLeftColor));
        if (leaveBold) bracketLeftStyle = bracketLeftStyle.withBold(true);
        if (leaveItalic) bracketLeftStyle = bracketLeftStyle.withItalic(true);
        message.append(Text.literal(leaveBracketLeft).setStyle(bracketLeftStyle));

        Style symbolStyle = Style.EMPTY.withColor(parseColor(leaveSymbolColor));
        if (leaveBold) symbolStyle = symbolStyle.withBold(true);
        if (leaveItalic) symbolStyle = symbolStyle.withItalic(true);
        message.append(Text.literal(leaveSymbol).setStyle(symbolStyle));

        Style bracketRightStyle = Style.EMPTY.withColor(parseColor(leaveBracketRightColor));
        if (leaveBold) bracketRightStyle = bracketRightStyle.withBold(true);
        if (leaveItalic) bracketRightStyle = bracketRightStyle.withItalic(true);
        message.append(Text.literal(leaveBracketRight).setStyle(bracketRightStyle));

        message.append(Text.literal(" "));

        Style nameStyle = Style.EMPTY.withColor(parseColor(leavePlayerNameColor));
        if (leaveBold) nameStyle = nameStyle.withBold(true);
        if (leaveItalic) nameStyle = nameStyle.withItalic(true);
        message.append(Text.literal(playerName).setStyle(nameStyle));

        return message;
    }

    private TextColor parseColor(String colorString) {
        if (colorString.startsWith("#")) {
            try {
                return TextColor.parse(colorString).result().orElse(TextColor.fromFormatting(Formatting.WHITE));
            } catch (Exception e) {
                return TextColor.fromFormatting(Formatting.WHITE);
            }
        }
        Formatting formatting = Formatting.byName(colorString.toLowerCase());
        return formatting != null ? TextColor.fromFormatting(formatting) : TextColor.fromFormatting(Formatting.WHITE);
    }

    public Screen createGui(Screen parent) {
        return YetAnotherConfigLib.createBuilder()
                .title(Text.translatable("customizejoinleave.title"))

                .category(ConfigCategory.createBuilder()
                        .name(Text.translatable("category.customizejoinleave.join_messages"))
                        .tooltip(Text.translatable("category.customizejoinleave.join_messages.tooltip"))

                        .group(OptionGroup.createBuilder()
                                .name(Text.translatable("group.customizejoinleave.format"))

                                .option(Option.<String>createBuilder()
                                        .name(Text.translatable("option.customizejoinleave.join_bracket_left"))
                                        .description(OptionDescription.of(Text.literal("[")))
                                        .binding("[", () -> joinBracketLeft, val -> joinBracketLeft = val)
                                        .controller(StringControllerBuilder::create)
                                        .build())

                                .option(Option.<String>createBuilder()
                                        .name(Text.translatable("option.customizejoinleave.join_symbol"))
                                        .description(OptionDescription.of(Text.literal("+")))
                                        .binding("+", () -> joinSymbol, val -> joinSymbol = val)
                                        .controller(StringControllerBuilder::create)
                                        .build())

                                .option(Option.<String>createBuilder()
                                        .name(Text.translatable("option.customizejoinleave.join_bracket_right"))
                                        .description(OptionDescription.of(Text.literal("]")))
                                        .binding("]", () -> joinBracketRight, val -> joinBracketRight = val)
                                        .controller(StringControllerBuilder::create)
                                        .build())

                                .build())

                        .group(OptionGroup.createBuilder()
                                .name(Text.translatable("group.customizejoinleave.colors"))

                                .option(Option.<String>createBuilder()
                                        .name(Text.translatable("option.customizejoinleave.join_bracket_left_color"))
                                        .description(OptionDescription.of(Text.literal("#FFFFFF")))
                                        .binding("#FFFFFF", () -> joinBracketLeftColor, val -> joinBracketLeftColor = val)
                                        .controller(StringControllerBuilder::create)
                                        .build())

                                .option(Option.<String>createBuilder()
                                        .name(Text.translatable("option.customizejoinleave.join_symbol_color"))
                                        .description(OptionDescription.of(Text.literal("#55FF55")))
                                        .binding("#55FF55", () -> joinSymbolColor, val -> joinSymbolColor = val)
                                        .controller(StringControllerBuilder::create)
                                        .build())

                                .option(Option.<String>createBuilder()
                                        .name(Text.translatable("option.customizejoinleave.join_bracket_right_color"))
                                        .description(OptionDescription.of(Text.literal("#FFFFFF")))
                                        .binding("#FFFFFF", () -> joinBracketRightColor, val -> joinBracketRightColor = val)
                                        .controller(StringControllerBuilder::create)
                                        .build())

                                .option(Option.<String>createBuilder()
                                        .name(Text.translatable("option.customizejoinleave.join_player_name_color"))
                                        .description(OptionDescription.of(Text.literal("#FFFF55")))
                                        .binding("#FFFF55", () -> joinPlayerNameColor, val -> joinPlayerNameColor = val)
                                        .controller(StringControllerBuilder::create)
                                        .build())

                                .build())

                        .group(OptionGroup.createBuilder()
                                .name(Text.translatable("group.customizejoinleave.formatting"))

                                .option(Option.<Boolean>createBuilder()
                                        .name(Text.translatable("option.customizejoinleave.join_bold"))
                                        .description(OptionDescription.of(Text.literal("false")))
                                        .binding(false, () -> joinBold, val -> joinBold = val)
                                        .controller(TickBoxControllerBuilder::create)
                                        .build())

                                .option(Option.<Boolean>createBuilder()
                                        .name(Text.translatable("option.customizejoinleave.join_italic"))
                                        .description(OptionDescription.of(Text.literal("false")))
                                        .binding(false, () -> joinItalic, val -> joinItalic = val)
                                        .controller(TickBoxControllerBuilder::create)
                                        .build())

                                .build())

                        .build())

                .category(ConfigCategory.createBuilder()
                        .name(Text.translatable("category.customizejoinleave.leave_messages"))
                        .tooltip(Text.translatable("category.customizejoinleave.leave_messages.tooltip"))

                        .group(OptionGroup.createBuilder()
                                .name(Text.translatable("group.customizejoinleave.format"))

                                .option(Option.<String>createBuilder()
                                        .name(Text.translatable("option.customizejoinleave.leave_bracket_left"))
                                        .description(OptionDescription.of(Text.literal("[")))
                                        .binding("[", () -> leaveBracketLeft, val -> leaveBracketLeft = val)
                                        .controller(StringControllerBuilder::create)
                                        .build())

                                .option(Option.<String>createBuilder()
                                        .name(Text.translatable("option.customizejoinleave.leave_symbol"))
                                        .description(OptionDescription.of(Text.literal("-")))
                                        .binding("-", () -> leaveSymbol, val -> leaveSymbol = val)
                                        .controller(StringControllerBuilder::create)
                                        .build())

                                .option(Option.<String>createBuilder()
                                        .name(Text.translatable("option.customizejoinleave.leave_bracket_right"))
                                        .description(OptionDescription.of(Text.literal("]")))
                                        .binding("]", () -> leaveBracketRight, val -> leaveBracketRight = val)
                                        .controller(StringControllerBuilder::create)
                                        .build())

                                .build())

                        .group(OptionGroup.createBuilder()
                                .name(Text.translatable("group.customizejoinleave.colors"))

                                .option(Option.<String>createBuilder()
                                        .name(Text.translatable("option.customizejoinleave.leave_bracket_left_color"))
                                        .description(OptionDescription.of(Text.literal("#FFFFFF")))
                                        .binding("#FFFFFF", () -> leaveBracketLeftColor, val -> leaveBracketLeftColor = val)
                                        .controller(StringControllerBuilder::create)
                                        .build())

                                .option(Option.<String>createBuilder()
                                        .name(Text.translatable("option.customizejoinleave.leave_symbol_color"))
                                        .description(OptionDescription.of(Text.literal("#FF5555")))
                                        .binding("#FF5555", () -> leaveSymbolColor, val -> leaveSymbolColor = val)
                                        .controller(StringControllerBuilder::create)
                                        .build())

                                .option(Option.<String>createBuilder()
                                        .name(Text.translatable("option.customizejoinleave.leave_bracket_right_color"))
                                        .description(OptionDescription.of(Text.literal("#FFFFFF")))
                                        .binding("#FFFFFF", () -> leaveBracketRightColor, val -> leaveBracketRightColor = val)
                                        .controller(StringControllerBuilder::create)
                                        .build())

                                .option(Option.<String>createBuilder()
                                        .name(Text.translatable("option.customizejoinleave.leave_player_name_color"))
                                        .description(OptionDescription.of(Text.literal("#AAAAAA")))
                                        .binding("#AAAAAA", () -> leavePlayerNameColor, val -> leavePlayerNameColor = val)
                                        .controller(StringControllerBuilder::create)
                                        .build())

                                .build())

                        .group(OptionGroup.createBuilder()
                                .name(Text.translatable("group.customizejoinleave.formatting"))

                                .option(Option.<Boolean>createBuilder()
                                        .name(Text.translatable("option.customizejoinleave.leave_bold"))
                                        .description(OptionDescription.of(Text.literal("false")))
                                        .binding(false, () -> leaveBold, val -> leaveBold = val)
                                        .controller(TickBoxControllerBuilder::create)
                                        .build())

                                .option(Option.<Boolean>createBuilder()
                                        .name(Text.translatable("option.customizejoinleave.leave_italic"))
                                        .description(OptionDescription.of(Text.literal("false")))
                                        .binding(false, () -> leaveItalic, val -> leaveItalic = val)
                                        .controller(TickBoxControllerBuilder::create)
                                        .build())

                                .build())

                        .build())

                .save(this::save)
                .build()
                .generateScreen(parent);
    }
}