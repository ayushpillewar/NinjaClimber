package com.majboormajdoor.characters;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.TextureRegion;

public interface ICharacter{

    public void intialize(Texture texture,int nor, int noc);
    public TextureRegion render(float stateTime);
}
