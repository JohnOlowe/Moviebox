/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.orplayer;

import android.media.AudioFocusRequest;

public abstract class a {
    public static /* bridge */ /* synthetic */ AudioFocusRequest.Builder a(AudioFocusRequest.Builder builder, boolean bl) {
        return builder.setAcceptsDelayedFocusGain(bl);
    }
}

