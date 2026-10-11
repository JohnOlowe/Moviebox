/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.mediasession;

import android.app.PendingIntent;
import android.content.Intent;
import android.os.Bundle;
import android.support.v4.media.session.MediaSessionCompat;
import android.support.v4.media.session.MediaSessionCompat$Token;
import android.support.v4.media.session.MediaSessionCompat$b;
import android.support.v4.media.session.PlaybackStateCompat;
import android.support.v4.media.session.PlaybackStateCompat$d;
import androidx.media.MediaBrowserServiceCompat;
import androidx.media.MediaBrowserServiceCompat$e;
import androidx.media.MediaBrowserServiceCompat$k;
import com.transsion.player.mediasession.MediaService$a;
import com.transsion.player.mediasession.MusicIntentReceiver;
import com.transsion.player.mediasession.f;
import com.transsion.player.mediasession.h;
import com.transsion.player.mediasession.i;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

public final class MediaService
extends MediaBrowserServiceCompat {
    public static final MediaService$a j;

    static {
        MediaService$a mediaService$a;
        j = mediaService$a = new MediaService$a(null);
    }

    private final String s() {
        String string2 = MediaService.class.getSimpleName();
        Intrinsics.g(string2, "getSimpleName(...)");
        return string2;
    }

    private final void t() {
        Object object = Result.Companion;
        Object object2 = "media_service_id";
        object = new MediaSessionCompat(this, (String)object2);
        int n8 = 1;
        ((MediaSessionCompat)object).d(n8 != 0);
        Object object3 = new PlaybackStateCompat$d();
        long l8 = 775L;
        object3 = ((PlaybackStateCompat$d)object3).b(l8);
        object3 = ((PlaybackStateCompat$d)object3).a();
        ((MediaSessionCompat)object).i((PlaybackStateCompat)object3);
        object3 = new f((MediaSessionCompat)object, this);
        ((MediaSessionCompat)object).e((MediaSessionCompat$b)object3);
        object3 = ((MediaSessionCompat)object).b();
        this.r((MediaSessionCompat$Token)object3);
        Object object4 = MusicIntentReceiver.class;
        object3 = new Intent(this, (Class<?>)object4);
        object4 = h.a;
        int n9 = ((h)object4).j();
        object2 = PendingIntent.getBroadcast(this, n8, (Intent)object3, n9);
        ((MediaSessionCompat)object).g((PendingIntent)object2);
        object = Unit.a;
        try {
            object = Result.constructor-impl(object);
        }
        catch (Throwable throwable) {
            object2 = Result.Companion;
            object = Result.constructor-impl(ResultKt.a(throwable));
        }
        object = Result.exceptionOrNull-impl(object);
        if (object != null) {
            object2 = i.a;
            object3 = this.s();
            object4 = new StringBuilder();
            ((StringBuilder)object4).append((String)object3);
            object3 = " --> initMediaSessionCompat() --> it = ";
            ((StringBuilder)object4).append((String)object3);
            ((StringBuilder)object4).append(object);
            object = ((StringBuilder)object4).toString();
            ((i)object2).b((String)object);
        }
    }

    public MediaBrowserServiceCompat$e f(String object, int n8, Bundle bundle) {
        Intrinsics.h(object, "clientPackageName");
        object = new MediaBrowserServiceCompat$e("media_service_id", null);
        return object;
    }

    public void g(String string2, MediaBrowserServiceCompat$k mediaBrowserServiceCompat$k) {
        Intrinsics.h(string2, "parentId");
        Intrinsics.h(mediaBrowserServiceCompat$k, "result");
        mediaBrowserServiceCompat$k.f(null);
    }

    public void onCreate() {
        super.onCreate();
        i i8 = i.a;
        String string2 = this.s();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> onCreate()");
        string2 = stringBuilder.toString();
        i8.a(string2);
        h.a.l();
        this.t();
    }

    public void onDestroy() {
        super.onDestroy();
        i i8 = i.a;
        String string2 = this.s();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> onDestroy() --> \u670d\u52a1\u9500\u6bc1\u7684\u65f6\u5019\u505c\u6b62\u901a\u77e5");
        string2 = stringBuilder.toString();
        i8.b(string2);
    }
}

