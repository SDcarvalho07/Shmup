package com.entra21.shooterup.screens;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.entra21.shooterup.entities.Player;
import com.entra21.shooterup.managers.AssetManager;

public class Hud {

    private final BitmapFont font;
    private final ShapeRenderer shapeRenderer;

    public Hud(AssetManager assets) {
        this.font = assets.font;
        this.shapeRenderer = new ShapeRenderer();
    }

    public void render(SpriteBatch batch, Player player, float cameraX, float cameraY) {
        shapeRenderer.setProjectionMatrix(batch.getProjectionMatrix());
        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);

        float barX = cameraX - 300;
        float barY = cameraY + 220;
        float barWidth = 220;
        float barHeight = 18;

        shapeRenderer.setColor(0.2f,0.2f,0.2f,1f);
        shapeRenderer.rect(barX, barY, barWidth, barHeight);

        float wavePercent = Math.max(0, player.getWave() / 100f);
        if (wavePercent > 0.5f) shapeRenderer.setColor(0.2f, 0.8f, 1f, 1f);
        else if (wavePercent > 0.3f) shapeRenderer.setColor(1f, 0.8f, 0.2f, 1f);
        else shapeRenderer.setColor(1f, 0.2f, 0.2f, 1f);
        shapeRenderer.rect(barX,barY,barWidth * wavePercent,barHeight);

        shapeRenderer.setColor(0.2f,0.2f,0.2f,1f);
        shapeRenderer.rect(barX,barY - 35,barWidth,barHeight);

        shapeRenderer.end();

        batch.begin();

        float hudX = cameraX - 300;
        float hudY = cameraY + 280;

        font.draw(batch, "Shmup", hudX, hudY + 50);

        font.getData().setScale(1.1f);
        font.draw(batch, "02: " + (int) player.getWave() + "%", hudX + 230, barY + 15);

        batch.end();
    }

    public void dispose() {if (shapeRenderer != null) shapeRenderer.dispose();}
}
