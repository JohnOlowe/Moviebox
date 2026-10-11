/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.mediasession;

import android.os.Bundle;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.MediaMetadataCompat$b;
import android.support.v4.media.session.MediaSessionCompat;
import android.support.v4.media.session.MediaSessionCompat$b;
import android.support.v4.media.session.PlaybackStateCompat;
import android.support.v4.media.session.PlaybackStateCompat$d;
import com.transsion.player.mediasession.MediaItem;
import com.transsion.player.mediasession.MediaService;
import com.transsion.player.mediasession.f$a;
import com.transsion.player.mediasession.h;
import com.transsion.player.mediasession.i;
import ko.l0;
import kotlin.jvm.internal.Intrinsics;

public final class f
extends MediaSessionCompat$b {
    public static final f$a i;
    private final MediaSessionCompat f;
    private final MediaService g;
    private MediaItem h;

    static {
        f$a f$a;
        i = f$a = new f$a(null);
    }

    public f(MediaSessionCompat mediaSessionCompat, MediaService mediaService) {
        Intrinsics.h(mediaService, "mediaService");
        this.f = mediaSessionCompat;
        this.g = mediaService;
    }

    private final void E(PlaybackStateCompat object) {
        if (object != null) {
            h h9 = com.transsion.player.mediasession.h.a;
            MediaService mediaService = this.g;
            MediaItem mediaItem = this.h;
            int n8 = ((PlaybackStateCompat)object).getState();
            object = n8;
            MediaSessionCompat mediaSessionCompat = this.f;
            h9.o(mediaService, mediaItem, (Integer)object, mediaSessionCompat);
        }
    }

    private final String F() {
        String string2 = f.class.getSimpleName();
        Intrinsics.g(string2, "getSimpleName(...)");
        return string2;
    }

    private final PlaybackStateCompat G(int n8) {
        Object object = this.h;
        long l8 = object != null && (object = ((MediaItem)object).getPosition()) != null ? (Long)object : 0L;
        PlaybackStateCompat$d playbackStateCompat$d = new PlaybackStateCompat$d();
        long l9 = 775L;
        playbackStateCompat$d = playbackStateCompat$d.b(l9);
        float f9 = 1.0f;
        PlaybackStateCompat playbackStateCompat = playbackStateCompat$d.c(n8, l8, f9).a();
        object = this.f;
        if (object != null) {
            ((MediaSessionCompat)object).i(playbackStateCompat);
        }
        Intrinsics.e(playbackStateCompat);
        return playbackStateCompat;
    }

    public void A() {
        super.A();
        i i8 = com.transsion.player.mediasession.i.a;
        String string2 = this.F();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> mediaSessionCallback --> onSkipToPrevious() -- \u6682\u4e0d\u5904\u7406\u8be5\u4e8b\u4ef6");
        string2 = stringBuilder.toString();
        i8.a(string2);
    }

    public void C() {
        super.C();
        Object object = com.transsion.player.mediasession.i.a;
        String string2 = this.F();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> mediaSessionCallback --> onStop()");
        string2 = stringBuilder.toString();
        ((i)object).a(string2);
        int n8 = 1;
        this.G(n8);
        object = l0.a.h();
        if (object != null) {
            object.release();
        }
    }

    public void e(String object, Bundle object2) {
        boolean bl;
        Object object3;
        super.e((String)object, (Bundle)object2);
        Object object4 = null;
        if (object2 != null) {
            object3 = "MediaItem";
            object2 = (MediaItem)((Bundle)object2).getParcelable((String)object3);
        } else {
            bl = false;
            object2 = null;
        }
        this.h = object2;
        object2 = "transsion_play";
        bl = Intrinsics.c(object, object2);
        if (bl) {
            object = this.f;
            if (object != null) {
                object2 = new MediaMetadataCompat$b();
                object3 = this.h;
                if (object3 != null) {
                    object4 = ((MediaItem)object3).getMediaId();
                }
                object3 = "android.media.metadata.MEDIA_ID";
                object2 = ((MediaMetadataCompat$b)object2).c((String)object3, (String)object4);
                object4 = this.h;
                long l8 = object4 != null && (object4 = ((MediaItem)object4).getDuration()) != null ? (Long)object4 : 0L;
                String string2 = "android.media.metadata.DURATION";
                object2 = ((MediaMetadataCompat$b)object2).b(string2, l8).a();
                ((MediaSessionCompat)object).h((MediaMetadataCompat)object2);
            }
            int n8 = 3;
            object4 = this.G(n8);
        } else {
            object2 = "transsion_pause";
            int n9 = Intrinsics.c(object, object2);
            if (n9 != 0) {
                n9 = 2;
                object4 = this.G(n9);
            }
        }
        this.E((PlaybackStateCompat)object4);
    }

    public void h() {
        super.h();
        Object object = com.transsion.player.mediasession.i.a;
        String string2 = this.F();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> mediaSessionCallback --> onPause()");
        string2 = stringBuilder.toString();
        ((i)object).a(string2);
        int n8 = 2;
        object = this.G(n8);
        this.E((PlaybackStateCompat)object);
        object = l0.a.h();
        if (object != null) {
            object.pause();
        }
    }

    public void i() {
        super.i();
        Object object = com.transsion.player.mediasession.i.a;
        String string2 = this.F();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> mediaSessionCallback --> onPlay()");
        string2 = stringBuilder.toString();
        ((i)object).a(string2);
        int n8 = 3;
        object = this.G(n8);
        this.E((PlaybackStateCompat)object);
        object = l0.a.h();
        if (object != null) {
            object.play();
        }
    }

    public void s(long l8) {
        Object object;
        super.s(l8);
        Object object2 = this.h;
        if (object2 != null) {
            object = l8;
            ((MediaItem)object2).setPosition((Long)object);
        }
        object2 = com.transsion.player.mediasession.i.a;
        object = this.F();
        MediaItem mediaItem = this.h;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object);
        stringBuilder.append(" --> mediaSessionCallback --> onSeekTo() --> mediaItem = ");
        stringBuilder.append(mediaItem);
        object = stringBuilder.toString();
        ((i)object2).a((String)object);
        object2 = l0.a.h();
        if (object2 != null) {
            object2.seekTo(l8);
        }
    }

    public void z() {
        super.z();
        i i8 = com.transsion.player.mediasession.i.a;
        String string2 = this.F();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> mediaSessionCallback --> onSkipToNext() -- \u6682\u4e0d\u5904\u7406\u8be5\u4e8b\u4ef6");
        string2 = stringBuilder.toString();
        i8.a(string2);
    }
}

