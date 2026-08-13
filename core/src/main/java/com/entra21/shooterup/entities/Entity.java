package com.entra21.shooterup.entities;

import java.awt.*;

public abstract class Entity {
    public int height, width;
    public float x, y;
    public float speed;
    public int heart;

    public Entity(int height, int width, float x, float y, float speed, int heart) {
        this.height = height;
        this.width = width;
        this.x = x;
        this.y = y;
        this.speed = speed;
        this.heart = heart;
    }

    public void update(float delta) {}
    public Rectangle getBounds() {
        return new Rectangle((int) x, (int) y, height, width);
    }
}
