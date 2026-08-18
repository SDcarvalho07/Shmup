package com.entra21.shooterup.screens;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import com.entra21.shooterup.entities.Bullet;
import com.entra21.shooterup.entities.Player;
import com.entra21.shooterup.entities.Enemy;
import com.entra21.shooterup.events.EventBus;
import com.entra21.shooterup.events.EventType;
import com.entra21.shooterup.events.GameEvent;
import com.entra21.shooterup.input.GameInputProcessor;
import com.entra21.shooterup.managers.AssetManager;
import com.entra21.shooterup.physics.PhysicsWorld;
import com.entra21.shooterup.ShooterUp;

public class GameScreen implements Screen, EventBus.EventListener {

    private static final float WIDTH = 16f;
    private static final float HEIGHT = 9f;

    private final ShooterUp game;
    private final SpriteBatch batch;
    private final AssetManager assets;

    private OrthographicCamera camera;
    private Viewport viewport;

    private PhysicsWorld physicsWorld;
    private GameInputProcessor inputProcessor;
    private EventBus eventBus;

    private Player player;
    private Array<Star> stars;
    private Array<Bullet> bullets;
    private Array<Enemy> enemies;

    private Hud hud;

    private boolean paused = false;

    public GameScreen(ShooterUp game, SpriteBatch batch, AssetManager assets) {
        this.game = game;
        this.batch = batch;
        this.assets = assets;
    }

    for (int i = 0; i < starsX.length; i++) {
        starsX[i] = Math.random() * WIDTH;
        starsY[i] = Math.random() * HEIGHT;
        starsVel[i] = 20 + Math.random() * 80;
    }

    @Override
    public void show() {
        physicsWorld = new PhysicsWorld();

        inputProcessor = new GameInputProcessor();
        Gdx.input.setInputProcessor(inputProcessor);

        eventBus = EventBus.getInstance();
        eventBus.subscribe(EventType.PLAYER_COLLIDED_ENEMY, this);
        eventBus.subscribe(EventType.BULLET_HIT, this);
        eventBus.subscribe(EventType.PLAYER_DIED, this);

        camera = new OrthographicCamera();
        viewport = new FitViewport(1280, 720, camera);

        player = new Player(200, 200, assets, physicsWorld);
    }

    @Override
    public void render(float delta) {
        if (inputProcessor.isPauseJustPressed()) {
            paused = !paused;
        }

        // ===== Tela de Pausa ====
        if (paused) {
            Gdx.gl.glClearColor(0.08f, 0.08f, 0.12f, 1f);
            Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

            // Projeção fixa
            batch.getProjectionMatrix().setToOrtho2D(0, 0, 1080, 720);

            batch.begin();
            assets.font.getData().setScale(2.2f);
            assets.font.setColor(1f, 1f, 0.7f, 1f);
            assets.font.draw(batch, "PAUSADO", 560, 400);

            assets.font.getData().setScale(1.2f);
            assets.font.setColor(0.9f, 0.9f, 0.9f, 1f);
            assets.font.draw(batch, "Pressione ESC para continuar", 480, 350);
            assets.font.draw(batch, "Pressione M para voltar ao menu", 480, 230);
            batch.end();

            if (Gdx.input.isKeyJustPressed(Input.Keys.M)) {
                game.setScreen(new MenuScreen(game, batch, assets));
            }

            return;
        }

        // Atualizações
        physicsWorld.update(delta);
        Vector2 dir = inputProcessor.getDirection();
        player.move(dir.x, dir.y, delta);
        player.update(delta);

        // Camera
        camera.position.x += (player.getPosition().x - camera.position.x) * 0.12f;
        camera.position.y += (player.getPosition().y - camera.position.y) * 0.12f;
        camera.update();

        // Fundo
        Gdx.gl.glClearColor(0.0f, 0.0f, 0.0f, 1f);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        batch.setProjectionMatrix(camera.combined);
        batch.begin();

        player.render(batch);

        hud.render(batch, player, camera.position.x, camera.position.y);
    }
}
