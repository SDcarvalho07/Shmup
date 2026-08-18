package com.entra21.shooterup.entities;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;

public abstract class Entity {
    protected float height, width;
    protected Vector2 position;
    protected Vector2 velocity;
    protected Rectangle bounds;
    protected boolean alive;

    public Entity(int height, int width, float x, float y, float speed, boolean alive) {
        this.position = new Vector2(x, y);
        this.height = height;
        this.width = width;
        this.velocity = new Vector2();;
        this.alive = alive;
        this.bounds = new Rectangle(x, y, width, height);
    }

    public abstract void update(float delta);
    public abstract void render (SpriteBatch batch);
    public abstract void dispose();
    public Vector2 getPosition() { return position; }
    public Rectangle getBounds() { return bounds; }
}
