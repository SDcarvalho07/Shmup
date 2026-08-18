package com.entra21.shooterup.physics;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.*;

public class PhysicsWorld {

    public static final float GRAVITY_LUA = -1.62f;

    private World world;
    private float currentGravity = GRAVITY_LUA;

    public static final float PPK = 32f;

    public PhysicsWorld() {
        world = new World(new Vector2(0, currentGravity), true);
        world.setContactListener(new CollisionListener());
    }

    public void update(float delta) {
        world.step(delta, 6, 2);
    }

    public World getWorld() {
        return world;
    }

    public void setGravity(float gravity) {
        this.currentGravity = gravity;
        world.setGravity(new Vector2(0, gravity));
    }

    public float getCurrentGravity() {
        return currentGravity;
    }

    // ==================== Criação de corpos =======================
    public Body createDinamicBody(float x, float y, float width, float height, Object userData) {
        BodyDef bodyDef = new BodyDef();
        bodyDef.type = BodyDef.BodyType.DynamicBody;
        bodyDef.position.set(x / PPK, y / PPK);
        bodyDef.fixedRotation = true;

        Body body = world.createBody(bodyDef);

        PolygonShape shape = new PolygonShape();
        shape.setAsBox((width / 2f) / PPK, (height / 2f) / PPK);

        FixtureDef fixtureDef = new FixtureDef();
        fixtureDef.shape = shape;
        fixtureDef.density = 1.0f;
        fixtureDef.friction = 0.4f;
        fixtureDef.restitution = 0.1f;

        body.createFixture(fixtureDef);
        body.setUserData(userData);

        shape.dispose();
        return body;
    }

    public Body createStaticBody(float x, float y, float width, float height, Object userData) {
        BodyDef bodyDef = new BodyDef();
        bodyDef.type = BodyDef.BodyType.DynamicBody;
        bodyDef.position.set(x / PPK, y / PPK);

        Body body = world.createBody(bodyDef);

        PolygonShape shape = new PolygonShape();
        shape.setAsBox((width / 2f) / PPK, (height / 2f) / PPK);

        FixtureDef fixtureDef = new FixtureDef();
        fixtureDef.shape = shape;
        fixtureDef.friction = 0.6f;

        body.createFixture(fixtureDef);
        body.setUserData(userData);

        shape.dispose();
        return body;
    }

    public Body createSensorBody(float x, float y, float width, float height, Object userData) {
        BodyDef bodyDef = new BodyDef();
        bodyDef.type = BodyDef.BodyType.DynamicBody;
        bodyDef.position.set(x / PPK, y / PPK);

        Body body = world.createBody(bodyDef);

        PolygonShape shape = new PolygonShape();
        shape.setAsBox((width / 2f) / PPK, (height / 2f) / PPK);

        FixtureDef fixtureDef = new FixtureDef();
        fixtureDef.shape = shape;
        fixtureDef.isSensor = true;

        body.createFixture(fixtureDef);
        body.setUserData(userData);

        shape.dispose();
        return body;
    }

    public void destroyBody(Body body) {
        if (body != null) {
            world.destroyBody(body);
        }
    }

    public void dispose() {
        if (world != null) {
            world.dispose();
        }
    }
}
