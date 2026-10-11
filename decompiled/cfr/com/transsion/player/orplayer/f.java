/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.orplayer;

import ao.e;
import com.transsion.player.orplayer.PlayError;
import mo.c;
import mo.d;

public interface f {
    public void canNonSubscriberPlay(boolean var1, int var2, int var3, d var4);

    public void initPlayer();

    public void onAliyunDecodeErrorChangeSoftwareDecoder(e var1);

    public void onBufferedPosition(long var1, e var3);

    public void onCompletion(e var1);

    public void onFocusChange(boolean var1);

    public void onIsPlayingChanged(boolean var1);

    public void onLoadingBegin(e var1);

    public void onLoadingEnd(e var1);

    public void onLoadingProgress(int var1, float var2, e var3);

    public void onLoopingStart();

    public void onMediaItemTransition(String var1);

    public void onPlayError(PlayError var1, e var2);

    public void onPlayerRelease(e var1);

    public void onPlayerReset();

    public void onPrepare(e var1);

    public void onProgress(long var1, e var3);

    public void onRenderFirstFrame();

    public void onSetDataSource();

    public void onTracksAudioBitrateChange(int var1);

    public void onTracksChange(c var1);

    public void onTracksVideoBitrateChange(int var1);

    public void onVideoPause(e var1);

    public void onVideoSizeChanged(int var1, int var2);

    public void onVideoStart(e var1);

    public void setOnSeekCompleteListener();
}

