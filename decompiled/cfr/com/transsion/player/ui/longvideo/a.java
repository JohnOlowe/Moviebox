/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.ui.longvideo;

import com.transsion.player.orplayer.g;
import com.transsion.player.ui.ORPlayerView;
import com.transsion.player.ui.longvideo.a$b;

public interface a
extends g {
    public void enableGesture(boolean var1);

    public g getOrPlayer();

    public void initLongVodPlayer(bo.a var1, ORPlayerView var2);

    public void setExistPlayer(bo.a var1, g var2, ORPlayerView var3);

    public void setGestureListener(a$b var1);
}

