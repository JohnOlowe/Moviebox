/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.intercept;

import android.content.Context;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import com.transsion.baselib.helper.f;
import com.transsion.player.longvideo.intercept.PlaybackInterceptionManager;
import com.transsion.player.longvideo.intercept.n0;
import com.transsion.player.longvideo.intercept.o0;
import go.a;
import ho.p;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import lg.a$a;
import ti.n;

public final class VideoPremiumInterceptView
extends FrameLayout {
    private PlaybackInterceptionManager a;
    private a b;
    private String c;
    private final p d;
    private long e;

    public VideoPremiumInterceptView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null, 2, null);
    }

    public VideoPremiumInterceptView(Context object, AttributeSet object2) {
        Intrinsics.h(object, "context");
        super((Context)object, (AttributeSet)object2);
        this.c = "";
        object = p.c(LayoutInflater.from((Context)object), this, true);
        Intrinsics.g(object, "inflate(...)");
        this.d = object;
        object2 = ((p)object).c;
        n0 n02 = new n0(this);
        ((View)object2).setOnClickListener(n02);
        object = ((p)object).b;
        object2 = new o0(this);
        ((View)object).setOnClickListener((View.OnClickListener)object2);
    }

    public /* synthetic */ VideoPremiumInterceptView(Context context, AttributeSet attributeSet, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 2) != 0) {
            attributeSet = null;
        }
        this(context, attributeSet);
    }

    public static /* synthetic */ void a(VideoPremiumInterceptView videoPremiumInterceptView, View view) {
        VideoPremiumInterceptView.c(videoPremiumInterceptView, view);
    }

    public static /* synthetic */ void b(VideoPremiumInterceptView videoPremiumInterceptView, View view) {
        VideoPremiumInterceptView.d(videoPremiumInterceptView, view);
    }

    private static final void c(VideoPremiumInterceptView videoPremiumInterceptView, View object) {
        f f9 = f.a;
        object = videoPremiumInterceptView.b;
        Object object2 = "";
        if (object == null || (object = ((a)object).i()) == null) {
            object = object2;
        }
        String string2 = videoPremiumInterceptView.c;
        Object object3 = videoPremiumInterceptView.b;
        Object object4 = object3 != null && (object3 = ((a)object3).o()) != null ? object3 : object2;
        object3 = "player/vip_preview_expire";
        object2 = object;
        f9.f((String)object, (String)object3, string2, (String)object4, 0);
        PlaybackInterceptionManager playbackInterceptionManager = videoPremiumInterceptView.a;
        if (playbackInterceptionManager != null) {
            String string3 = videoPremiumInterceptView.c;
            int n8 = 8;
            boolean bl = true;
            String string4 = "player/vip_preview_expire";
            PlaybackInterceptionManager.X(playbackInterceptionManager, bl, string4, string3, false, n8, null);
        }
    }

    private static final void d(VideoPremiumInterceptView object, View view) {
        object = ((VideoPremiumInterceptView)object).a;
        if (object != null) {
            ((PlaybackInterceptionManager)object).C();
        }
    }

    public final p getBinding() {
        return this.d;
    }

    public final void setInterceptionManager(PlaybackInterceptionManager playbackInterceptionManager) {
        Intrinsics.h(playbackInterceptionManager, "interceptionManager");
        this.a = playbackInterceptionManager;
    }

    public final void setLongVdPlayerBean(a object) {
        String string2;
        String string3;
        this.b = object;
        long l8 = SystemClock.elapsedRealtime();
        long l9 = this.e;
        long l10 = (l8 -= l9) - (l9 = 1000L);
        long l11 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (l11 < 0) {
            a$a.f(lg.a.a, "premium_p", "VideoPremiumInterceptView --> setLongVdPlayerBean() --> \u8d44\u6e90\u5185\u5bb9\u62e6\u622a --> \u91cd\u590d\u89e6\u53d1", false, 4, null);
            return;
        }
        this.e = l8 = SystemClock.elapsedRealtime();
        this.c = string3 = n.a.b();
        f f9 = f.a;
        string3 = "";
        if (object == null || (string2 = ((a)object).i()) == null) {
            string2 = string3;
        }
        String string4 = this.c;
        Object object2 = object != null && (object = ((a)object).o()) != null ? object : string3;
        f9.h(string2, "player/vip_preview_expire", string4, (String)object2, 0);
    }
}

