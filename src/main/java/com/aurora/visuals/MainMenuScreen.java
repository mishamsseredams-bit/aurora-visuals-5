package com.aurora.visuals;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.multiplayer.MultiplayerScreen;
import net.minecraft.client.gui.screen.option.OptionsScreen;
import net.minecraft.client.gui.screen.world.SelectWorldScreen;

public class MainMenuScreen extends AuroraScreen {
    private static final String[] BUTTONS = {
            "Одиночная игра", "Сетевая игра", "Профили", "Конфиги", "Настройки", "Выход"};

    public MainMenuScreen() {
        super(null);
    }

    private int buttonY(int i) {
        return height / 2 - 34 + i * 26;
    }

    @Override
    public void render(DrawContext c, int mx, int my, float delta) {
        super.render(c, mx, my, delta);
        LocalTime now = LocalTime.now();
        c.getMatrices().push();
        c.getMatrices().translate(width / 2f, height / 2f - 90, 0);
        c.getMatrices().scale(3.5f, 3.5f, 1);
        Ui.center(c, now.format(DateTimeFormatter.ofPattern("HH:mm")), 0, 0, 0xFFFFFFFF);
        c.getMatrices().pop();
        Ui.center(c, LocalDate.now().format(DateTimeFormatter.ofPattern("EEEE, d MMMM", new Locale("ru"))),
                width / 2, height / 2 - 52, 0xFFB9B4D8);
        for (int i = 0; i < BUTTONS.length; i++) {
            float in = Ui.ease(opened + i * 60L, 350);
            if (in <= 0) continue;
            button(c, BUTTONS[i], width / 2 - 80, buttonY(i) + (int) ((1 - in) * 30), 160, mx, my);
        }
        Ui.text(c, "✦ Aurora Visuals   " + client.getSession().getUsername(), 8, height - 14, 0xFFB9B4D8);
    }

    @Override
    public boolean mouseClicked(double mx, double my, int mouseButton) {
        for (int i = 0; i < BUTTONS.length; i++) {
            if (!over(mx, my, width / 2 - 80, buttonY(i), 160, 22)) continue;
            switch (i) {
                case 0 -> client.setScreen(new SelectWorldScreen(this));
                case 1 -> client.setScreen(new MultiplayerScreen(this));
                case 2 -> client.setScreen(new ProfilesScreen(this));
                case 3 -> client.setScreen(new ConfigScreen(this));
                case 4 -> client.setScreen(new OptionsScreen(this, client.options));
                default -> client.scheduleStop();
            }
            return true;
        }
        return false;
    }

    @Override
    public boolean shouldCloseOnEsc() {
        return false;
    }
}
