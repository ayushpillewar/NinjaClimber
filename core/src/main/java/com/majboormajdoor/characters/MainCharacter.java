package com.majboormajdoor.characters;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.TextureRegion;

public class MainCharacter implements ICharacter {
    private static final int FRAME_COLS = 6, FRAME_ROWS = 6;
    private Texture texture;
    public Animation<TextureRegion> climbLeft;
    public Animation<TextureRegion> climbRight;

    public boolean isClimbingLeft = true;
    public String label = "MainCharacter";

    @Override
    public void intialize(Texture texture, int nor, int noc) {

        this.texture = texture;
        TextureRegion[][] tmp = TextureRegion.split(texture,
            texture.getWidth() / FRAME_COLS,
            texture.getHeight() / FRAME_ROWS);


        TextureRegion[] climbFramesLeft = new TextureRegion[FRAME_COLS * FRAME_ROWS];
        TextureRegion[] climbFramesRight = new TextureRegion[FRAME_COLS * FRAME_ROWS];
        int index = 0;
        for(int i = 0; i < FRAME_ROWS; i++) {
            for(int j = 0; j < FRAME_COLS; j++) {
                climbFramesLeft[index] = new TextureRegion(tmp[i][j]);
                climbFramesRight[index] = new TextureRegion(tmp[i][j]);
                climbFramesRight[index].flip(true, false);
                index++;
            }
        }

        climbLeft = new Animation<TextureRegion>(0.025f, climbFramesLeft);
        climbRight = new Animation<TextureRegion>(0.025f, climbFramesRight);
    }



    @Override
    public TextureRegion render(float stateTime) {
        if(isClimbingLeft){
            return this.climbLeft.getKeyFrame(stateTime, true);
        }else{
            return this.climbRight.getKeyFrame(stateTime, true);
        }

    }
}
