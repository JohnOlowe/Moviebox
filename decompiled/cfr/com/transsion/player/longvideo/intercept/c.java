/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.intercept;

import android.app.Activity;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.u;
import androidx.lifecycle.v;
import com.tencent.mmkv.MMKV;
import com.transsion.player.longvideo.constants.LongVodPageType;
import com.transsion.player.longvideo.intercept.a;
import com.transsion.player.longvideo.intercept.b;
import com.transsion.player.longvideo.ui.LongVodPlayerView;
import com.transsion.postdetail.layer.local.LocalBackAdHelper;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

public final class c {
    private LongVodPageType a;
    private LongVodPlayerView b;
    private LifecycleCoroutineScope c;
    private String d;
    private LocalBackAdHelper e;

    public static /* synthetic */ Unit a(c c9) {
        return com.transsion.player.longvideo.intercept.c.f(c9);
    }

    public static /* synthetic */ Activity b(c c9) {
        return com.transsion.player.longvideo.intercept.c.e(c9);
    }

    private final LocalBackAdHelper d() {
        Object object = this.b;
        LifecycleCoroutineScope lifecycleCoroutineScope = null;
        object = object != null ? ((View)object).getContext() : null;
        boolean bl = object instanceof AppCompatActivity;
        if ((object = bl ? (AppCompatActivity)object : null) != null) {
            lifecycleCoroutineScope = v.a((u)object);
        }
        this.c = lifecycleCoroutineScope;
        object = this.e;
        if (object == null) {
            Intrinsics.e(lifecycleCoroutineScope);
            a a9 = new a(this);
            b b9 = new b(this);
            boolean bl2 = true;
            String string2 = "StreamVideoBackInterstitialScene";
            this.e = object = new LocalBackAdHelper(string2, lifecycleCoroutineScope, a9, b9, bl2);
        }
        return object;
    }

    private static final Activity e(c object) {
        object = ((c)object).b;
        Object object2 = null;
        object = object != null ? ((View)object).getContext() : null;
        boolean bl = object instanceof AppCompatActivity;
        object = bl ? (AppCompatActivity)object : null;
        if (object != null && !(bl = ((Activity)object).isDestroyed()) && !(bl = ((Activity)object).isFinishing())) {
            object2 = object;
        }
        return (Activity)object2;
    }

    private static final Unit f(c object) {
        object = ((c)object).b;
        if (object != null) {
            int n8 = 3;
            LongVodPlayerView.backClick$default((LongVodPlayerView)object, false, false, n8, null);
        }
        return Unit.a;
    }

    public final void c() {
        LocalBackAdHelper localBackAdHelper = this.e;
        if (localBackAdHelper != null) {
            localBackAdHelper.o();
        }
        this.e = null;
    }

    public final void g() {
        Object object = this.a;
        Object object2 = LongVodPageType.STREAM;
        if (object != object2) {
            return;
        }
        object = this.d();
        object2 = this.d;
        ((LocalBackAdHelper)object).q((String)object2);
    }

    public final void h(String string2) {
        this.d = string2;
    }

    public final void i(LongVodPlayerView longVodPlayerView) {
        this.b = longVodPlayerView;
    }

    public final void j(LongVodPageType longVodPageType) {
        Intrinsics.h((Object)longVodPageType, "pageType");
        this.a = longVodPageType;
    }

    public final boolean k() {
        Object object = this.a;
        Object object2 = LongVodPageType.STREAM;
        if (object != object2) {
            return false;
        }
        object = com.transsion.ad.scene.a.a;
        object2 = "StreamVideoBackInterstitialScene";
        int n8 = ((com.transsion.ad.scene.a)object).k((String)object2);
        MMKV mMKV = com.transsion.baselib.report.launch.b.a.b();
        String string2 = "show_StreamVideoBackInterstitialScene_timestamp";
        long l8 = mMKV.getLong(string2, 0L);
        long l9 = System.currentTimeMillis() - l8;
        l8 = n8 * 60;
        long l10 = 1000L;
        long l11 = l9 - (l8 *= l10);
        n8 = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
        if (n8 < 0) {
            ii.b.d(ii.b.a, (String)object2, false, 2, null);
            return false;
        }
        object = this.d();
        object2 = this.d;
        ((LocalBackAdHelper)object).r((String)object2);
        return true;
    }
}

