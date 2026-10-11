/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.mediasession;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.support.v4.media.session.MediaSessionCompat;
import android.text.TextUtils;
import com.blankj.utilcode.util.Utils;
import com.bumptech.glide.request.target.CustomTarget;
import com.bumptech.glide.request.transition.Transition;
import com.transsion.player.R$mipmap;
import com.transsion.player.mediasession.MediaItem;
import com.transsion.player.mediasession.MediaService;
import com.transsion.player.mediasession.h;
import com.transsion.player.mediasession.i;
import kotlin.jvm.internal.Intrinsics;

public final class h$a
extends CustomTarget {
    h$a() {
    }

    public void onLoadCleared(Drawable object) {
        object = i.a;
        String string2 = h.a(h.a);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> loadAlbum --> onLoadCleared() ---> \u52a0\u8f7d\u5931\u8d25");
        string2 = stringBuilder.toString();
        ((i)object).a(string2);
    }

    public void onLoadFailed(Drawable object) {
        super.onLoadFailed((Drawable)object);
        object = i.a;
        h h9 = h.a;
        Object object2 = h.a(h9);
        Comparable<StringBuilder> comparable = new StringBuilder();
        comparable.append((String)object2);
        comparable.append(" --> loadAlbum --> onLoadFailed() ---> \u52a0\u8f7d\u5931\u8d25");
        object2 = comparable.toString();
        ((i)object).a((String)object2);
        object = ((Context)Utils.a()).getResources();
        int n8 = R$mipmap.player_ic_notification_icon;
        h.g(BitmapFactory.decodeResource((Resources)object, n8));
        object = h.f();
        object2 = h.c();
        comparable = h.e();
        MediaSessionCompat mediaSessionCompat = h.d();
        h9.o((MediaService)object, (MediaItem)object2, (Integer)comparable, mediaSessionCompat);
    }

    public void onResourceReady(Bitmap object, Transition object2) {
        Intrinsics.h(object, "resource");
        object2 = h.b();
        Object object3 = h.c();
        object3 = object3 != null ? ((MediaItem)object3).getCoverUrl() : null;
        boolean bl = TextUtils.equals((CharSequence)object2, (CharSequence)object3);
        if (bl) {
            h.g((Bitmap)object);
            object = h.a;
            object2 = h.f();
            object3 = h.c();
            Integer n8 = h.e();
            MediaSessionCompat mediaSessionCompat = h.d();
            ((h)object).o((MediaService)object2, (MediaItem)object3, n8, mediaSessionCompat);
        }
    }
}

