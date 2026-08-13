package com.entra21.shooterup.entities;

import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.BodyDef;
import com.badlogic.gdx.physics.box2d.Fixture;
import com.badlogic.gdx.physics.box2d.FixtureDef;
import com.badlogic.gdx.physics.box2d.PolygonShape;
import com.badlogic.gdx.physics.box2d.World;

import com.entra21.shooterup.systems.TipoColisor;

public class Player extends Entity {
    private double shootTimer = 0;
    private double shootCooldown = 0.2;
    private boolean safe = false;
    private int score = 0;

    private final Sprite sprite;

    private Body body;


    private Body bodyCreate(World world, float x, float y) {
        BodyDef bodyDef = new BodyDef();

        bodyDef.type = BodyDef.BodyType.KinematicBody;
        bodyDef.position.set(x, y);

        bodyDef.allowSleep = false;
        Body body = world.createBody(bodyDef);

        PolygonShape bodyShape = new PolygonShape();
        bodyShape.setAsBox(width / 2f, height / 2f);

        FixtureDef bodyFixtureDef = new FixtureDef();
        bodyFixtureDef.shape = bodyShape;
        Fixture bodyFixture = body.createFixture(bodyFixtureDef);
        bodyFixture.setUserData(TipoColisor.PLAYER_BODY);
        bodyShape.dispose();

        return body;
    }

    public boolean isMoving() {

    }
}
