/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.orplayer;

import android.view.SurfaceView;
import android.view.TextureView;
import ao.e;
import com.transsion.player.enum.ScaleMode;
import com.transsion.player.orplayer.f;
import kotlin.Pair;
import mo.b;
import mo.c;
import mo.d;

public interface g {
    public boolean addDataSource(e var1);

    public void addPlayerListener(f var1);

    public void changeTrackSelection(d var1, int var2);

    public void clearScreen();

    public void clearSurfaceOnly();

    public e currentMediaSource();

    public void enableHardwareDecoder(boolean var1);

    public Pair getBitrate();

    public long getCurrentPosition();

    public c getCurrentTracks();

    public b getCurrentVideoFormat();

    public Object getDownloadBitrate();

    public long getDuration();

    public int getVideoHeight();

    public int getVideoWidth();

    public Float getVolume();

    public boolean isComplete();

    public boolean isLoading();

    public boolean isMute();

    public boolean isPlaying();

    public boolean isPrepared();

    public void pause();

    public void play();

    public void prepare();

    public void release();

    public void release(String var1);

    public boolean removeDataSource(e var1);

    public void removePlayerListener(f var1);

    public boolean requestForce();

    public void reset();

    public void seekTo(long var1);

    public void seekTo(String var1, long var2);

    public void setAutoPlay(boolean var1);

    public void setDataSource(e var1);

    public void setLooping(boolean var1);

    public void setMute(boolean var1);

    public void setPlayerConfig(bo.d var1);

    public void setPlayerListener(f var1);

    public void setScaleMode(ScaleMode var1);

    public void setSpeed(float var1);

    public void setSurfaceView(SurfaceView var1);

    public void setTextureView(TextureView var1);

    public void setVipResolution(boolean var1, int var2);

    public void setVolume(float var1);

    public void stop();
}

