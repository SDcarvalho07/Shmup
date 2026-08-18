package com.entra21.shooterup.managers;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.utils.Disposable;

public class AssetManager implements Disposable {
    public Texture starTexture;
    public Texture playerTexture;
    public Texture enemyTexture;

    public Sprite playerSprite;
    public Sprite starSprite;
    public Sprite enemySprite;

    public BitmapFont font;

    public  void load() {

        starTexture = new Texture(Gdx.files.internal("textures/astronauta.png"));
        playerTexture = new Texture(Gdx.files.internal("textures/oxigenio.png"));
        enemyTexture = new Texture(Gdx.files.internal("textures/comida.png"));

        starTexture.setFilter(Texture.TextureFilter.Linear, Texture.TextureFilter.Linear);
        playerTexture.setFilter(Texture.TextureFilter.Linear, Texture.TextureFilter.Linear);
        enemyTexture.setFilter(Texture.TextureFilter.Linear, Texture.TextureFilter.Linear);



        playerSprite = new Sprite(playerTexture);
        playerSprite.setSize(32, 48);

        enemySprite = new Sprite(enemyTexture);
        enemySprite.setSize(32, 48);

        starSprite = new Sprite(starTexture);
        starSprite.setSize(40, 40);

        font = new BitmapFont();
        font.setColor(1,1,1,1);
        font.getData().setScale(1.6f);
    }

    @Override
    public void dispose() {
        if (playerTexture != null) playerTexture.dispose();
        if (enemyTexture != null) enemyTexture.dispose();
        if (starTexture != null) starTexture.dispose();
        if (font != null) font.dispose();
    }
}
