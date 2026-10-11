/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.api;

import com.transsion.baselib.db.audio.AudioBean;
import com.transsion.player.orplayer.f;

public interface IAudioApi {
    public boolean a(String var1);

    public void addPlayerListener(f var1);

    public boolean b(AudioBean var1);

    public boolean c();

    public void d(AudioBean var1, boolean var2);

    public long e();

    public boolean f();

    public void pause();

    public void prepare();

    public void removePlayerListener(f var1);

    public void seekTo(long var1);

    public void start();

    public void stop();
}

