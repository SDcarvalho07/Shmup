package com.entra21.shooterup.physics;


import com.badlogic.gdx.physics.box2d.*;
import com.badlogic.gdx.physics.box2d.ContactListener;
import com.entra21.shooterup.events.EventBus;
import com.entra21.shooterup.events.EventType;

public class CollisionListener implements ContactListener {

    @Override
    public void beginContact(Contact contact) {
        Fixture fixtureA = contact.getFixtureA();
        Fixture fixtureB = contact.getFixtureB();

        Object dataA = fixtureA.getBody().getUserData();
        Object dataB = fixtureB.getBody().getUserData();

        if (isPlayer(dataA) && isEnemy(dataB) || isPlayer(dataB) && isEnemy(dataA)) {
            EventBus.getInstance().publish(EventType.PLAYER_COLLIDED_ENEMY);
        }

        if (isBullet(dataA) && isEnemy(dataB) || isBullet(dataB) && isEnemy(dataA)) {
            EventBus.getInstance().publish(EventType.BULLET_HIT);
        }
    }

    @Override
    public void endContact(Contact contact) {}

    @Override
    public void preSolve(Contact contact, Manifold oldManifold) {
        // antes da resolusão da colisão
    }

    @Override
    public void postSolve(Contact contact, ContactImpulse impulse) {
        // depois da resolusão da colisão
    }
    // =================== Helpers =========================

    private boolean isPlayer(Object data) {
        return data != null && data.toString().equalsIgnoreCase("PLAYRT");
    }

    private boolean isEnemy(Object data) {
        return data != null && data.toString().equalsIgnoreCase("ENEMY");
    }

    private boolean isBullet(Object data) {
        return data != null && data.toString().equalsIgnoreCase("BULLET");
    }
}
