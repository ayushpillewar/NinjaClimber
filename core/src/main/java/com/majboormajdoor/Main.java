package com.majboormajdoor;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.utils.ScreenUtils;
import com.majboormajdoor.characters.MainCharacter;

/** {@link com.badlogic.gdx.ApplicationListener} implementation shared by all platforms. */
public class Main extends ApplicationAdapter {


    private SpriteBatch batch;
    private Texture walkSheet;
    MainCharacter mainCharacter;
    float stateTime;
    private boolean spacePressed = false;

    @Override
    public void create() {
        batch = new SpriteBatch();

        walkSheet = new Texture("climb_girl.png");
        this.mainCharacter = new MainCharacter();
        mainCharacter.intialize(walkSheet,6,6);
        stateTime = 0f;
    }

    @Override
    public void render() {
        handleInput();

        ScreenUtils.clear(0.15f, 0.15f, 0.2f, 1f);
        stateTime += Gdx.graphics.getDeltaTime(); // Accumulate elapsed animation time
        batch.begin();
        batch.draw(this.mainCharacter.render(stateTime), 50, 50);
        batch.end();
    }

    private void handleInput() {
        // Handle input
        if (Gdx.input.isKeyPressed(Input.Keys.SPACE)) {
            if (!spacePressed) {
                // Toggle direction when space is first pressed
                mainCharacter.isClimbingLeft = !mainCharacter.isClimbingLeft;
                spacePressed = true;
            }
        } else {
            spacePressed = false;
        }
    }

    @Override
    public void dispose() {
        batch.dispose();
        walkSheet.dispose();
    }
}
