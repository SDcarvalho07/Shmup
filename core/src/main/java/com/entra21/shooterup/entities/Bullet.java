package com.entra21.shooterup.entities;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Body;

public class Bullet extends Entity {

    public Bullet(float x, float y) {
        super(14,12,x,y,400, false);
        sprite = SpriteFactory.criarTiro();}
    void update(float y, float velocity, double dt) {
        y -= velocity * 2 * dt;
        if (y+height<0) alive=false;
    }
}
