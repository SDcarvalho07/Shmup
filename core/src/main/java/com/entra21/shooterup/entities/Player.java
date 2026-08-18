package com.entra21.shooterup.entities;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Body;
import com.entra21.shooterup.managers.AssetManager;
import com.entra21.shooterup.physics.PhysicsWorld;

public class Player extends Entity {
    private double shotTimer = 0;
    private double shootCooldown = 0.2;
    private float safeTime = 0;
    private int score = 0;
    private float speed = 180f;
    private boolean dontTakeDmg = false;
    private int lifes = 3;
    private int lifeMax = 3;

    private final Sprite sprite;

    private Body body;
    private PhysicsWorld physicsWorld;

    public Player(float x, float y, AssetManager assets, PhysicsWorld physicsWorld) {
        super(32, 32, x, y, 180, true);
        this.physicsWorld = physicsWorld;

        Texture texture = new Texture(Gdx.files.internal("textures/player.png"));
        sprite = new Sprite(texture);
        sprite.setSize(width, height);
        sprite.setPosition(x, y);

        position.set(x, y);
        bounds.set(x, y, width, height);

        body = physicsWorld.createDinamicBody(
            x + width / 2f,
            y + height / 2f,
            width,
            height,
            "Player"
        );
    }

    public void move(float dirX, float dirY, float delta) {
        if (body == null) return;

        float velocityX = dirX * speed;
        float velocityY = dirY * speed;

        body.setLinearVelocity(velocityX, velocityY);

        Vector2 bodyPos = body.getPosition();
        position.set(
            bodyPos.x - width / 2f,
            bodyPos.y - height / 2f
        );

        sprite.setPosition(position.x, position.y);
        bounds.setPosition(position.x, position.y);

    }

    public canShot(){ return shotTimer <= 0;}
    public void resetShot(){ shotTimer = 0.09; }

    public void takeDamage(){
        if(safeTime > 0) return;
        lifes--;
        safeTime = 2.0f;
        if(lifes <= 0) alive = false;
    }

    boolean isInvencible(){return safeTime > 0;}

    @Override
    public void update(float delta) {}

    @Override
    public void render(SpriteBatch batch) {
        if (sprite != null) {
            sprite.draw(batch);
        }
    }

    public Body getBody() { return body; }
    public Vector2 getPosition() { return position; }
    public Rectangle getBounds() { return bounds; }

    public boolean isMoving() {return body != null && body.getLinearVelocity().len() > 0.4f;}

    @Override
    public void dispose() {}
    public void interact(Entity outra) { }
}
