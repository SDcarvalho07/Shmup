package com.entra21.shooterup;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.entra21.shooterup.managers.AssetManager;
import com.entra21.shooterup.screens.MenuScreen;

public class ShooterUp extends Game {

    private SpriteBatch batch;
    private AssetManager assets;

    @Override
    public void create() {
        batch = new SpriteBatch();
        assets = new AssetManager();
        assets.load();

        // Começa no menu
        setScreen(new MenuScreen(this, batch, assets));
    }

    @Override
    public void dispose() {
        if (batch != null) batch.dispose();
        if (assets != null) assets.dispose();
        super.dispose();
    }

    public SpriteBatch getBatch(){
        return batch;
    }

    public  AssetManager getAssets() {
        return assets;
    }
}
