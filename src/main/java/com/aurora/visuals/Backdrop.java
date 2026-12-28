package com.aurora.visuals;

import net.minecraft.client.gui.DrawContext;

/** Анимированный фон: ночной градиент, северное сияние и огоньки. */
public class Backdrop {
    static void render(DrawContext c, int width, int height) {
        double t = System.currentTimeMillis() / 1000.0;
        c.fillGradient(0, 0, width, height, 0xFF0B0A1A, 0xFF1B1238);
        int[] colors = {0x4DE8C4, 0x7C5CFF, 0xFF6BC1};
        for (int band = 0; band < 3; band++) {
            for (int x = 0; x < width; x += 3) {
                double wave = Math.sin(x * 0.011 + t * 0.45 + band * 2) + Math.sin(x * 0.023 - t * 0.3 + band);
                int y = (int) (height * (0.22 + band * 0.11) + wave * height * 0.06);
                int len = (int) (height * (0.13 + 0.05 * Math.sin(x * 0.04 + t + band)));
                c.fillGradient(x, y - len, x + 3, y, colors[band], 0x50000000 | colors[band]);
                c.fillGradient(x, y, x + 3, y + 14, 0x50000000 | colors[band], colors[band]);
            }
        }
        for (int i = 0; i < 90; i++) {
            double px = (i * 97.13 + t * (3 + i % 5)) % width;
            double py = height - (i * 53.7 + t * (5 + i % 7)) % height;
            int a = (int) (90 + 80 * Math.sin(t * 2 + i));
            c.fill((int) px, (int) py, (int) px + 1, (int) py + 1, Module.alpha(0xFFFFFF, a));
        }
    }
}
