/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.mediasession;

import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.MediaControllerCompat$a;
import android.support.v4.media.session.PlaybackStateCompat;
import kotlin.jvm.internal.Intrinsics;

public final class MediaBrowserCompatHelper$c
extends MediaControllerCompat$a {
    MediaBrowserCompatHelper$c() {
    }

    public void d(MediaMetadataCompat mediaMetadataCompat) {
        Intrinsics.h(mediaMetadataCompat, "metadata");
        super.d(mediaMetadataCompat);
    }

    public void e(PlaybackStateCompat playbackStateCompat) {
        super.e(playbackStateCompat);
    }
}

