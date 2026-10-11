package com.transsion.player.longvideo.intercept;

import android.app.Activity;
import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.v;
import com.transsion.ad.scene.a;
import com.transsion.baselib.report.launch.b;
import com.transsion.player.longvideo.constants.LongVodPageType;
import com.transsion.player.longvideo.ui.LongVodPlayerView;
import com.transsion.postdetail.layer.local.LocalBackAdHelper;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    private LongVodPageType f57006a;

    /* renamed from: b  reason: collision with root package name */
    private LongVodPlayerView f57007b;

    /* renamed from: c  reason: collision with root package name */
    private LifecycleCoroutineScope f57008c;

    /* renamed from: d  reason: collision with root package name */
    private String f57009d;

    /* renamed from: e  reason: collision with root package name */
    private LocalBackAdHelper f57010e;

    private final LocalBackAdHelper d() {
        Context context;
        AppCompatActivity appCompatActivity;
        LongVodPlayerView longVodPlayerView = this.f57007b;
        LifecycleCoroutineScope lifecycleCoroutineScope = null;
        if (longVodPlayerView != null) {
            context = longVodPlayerView.getContext();
        } else {
            context = null;
        }
        if (context instanceof AppCompatActivity) {
            appCompatActivity = (AppCompatActivity) context;
        } else {
            appCompatActivity = null;
        }
        if (appCompatActivity != null) {
            lifecycleCoroutineScope = v.a(appCompatActivity);
        }
        LifecycleCoroutineScope lifecycleCoroutineScope2 = lifecycleCoroutineScope;
        this.f57008c = lifecycleCoroutineScope2;
        LocalBackAdHelper localBackAdHelper = this.f57010e;
        if (localBackAdHelper != null) {
            return localBackAdHelper;
        }
        Intrinsics.e(lifecycleCoroutineScope2);
        LocalBackAdHelper localBackAdHelper2 = new LocalBackAdHelper("StreamVideoBackInterstitialScene", lifecycleCoroutineScope2, new a(this), new b(this), true);
        this.f57010e = localBackAdHelper2;
        return localBackAdHelper2;
    }

    /* access modifiers changed from: private */
    public static final Activity e(c cVar) {
        Context context;
        AppCompatActivity appCompatActivity;
        LongVodPlayerView longVodPlayerView = cVar.f57007b;
        if (longVodPlayerView != null) {
            context = longVodPlayerView.getContext();
        } else {
            context = null;
        }
        if (context instanceof AppCompatActivity) {
            appCompatActivity = (AppCompatActivity) context;
        } else {
            appCompatActivity = null;
        }
        if (appCompatActivity == null || appCompatActivity.isDestroyed() || appCompatActivity.isFinishing()) {
            return null;
        }
        return appCompatActivity;
    }

    /* access modifiers changed from: private */
    public static final Unit f(c cVar) {
        LongVodPlayerView longVodPlayerView = cVar.f57007b;
        if (longVodPlayerView != null) {
            LongVodPlayerView.backClick$default(longVodPlayerView, false, false, 3, (Object) null);
        }
        return Unit.f74408a;
    }

    public final void c() {
        LocalBackAdHelper localBackAdHelper = this.f57010e;
        if (localBackAdHelper != null) {
            localBackAdHelper.o();
        }
        this.f57010e = null;
    }

    public final void g() {
        if (this.f57006a == LongVodPageType.STREAM) {
            d().q(this.f57009d);
        }
    }

    public final void h(String str) {
        this.f57009d = str;
    }

    public final void i(LongVodPlayerView longVodPlayerView) {
        this.f57007b = longVodPlayerView;
    }

    public final void j(LongVodPageType longVodPageType) {
        Intrinsics.h(longVodPageType, "pageType");
        this.f57006a = longVodPageType;
    }

    public final boolean k() {
        if (this.f57006a != LongVodPageType.STREAM) {
            return false;
        }
        int k11 = a.f51559a.k("StreamVideoBackInterstitialScene");
        if (System.currentTimeMillis() - b.f1681a.b().getLong("show_StreamVideoBackInterstitialScene_timestamp", 0) < ((long) (k11 * 60)) * 1000) {
            ii.b.d(ii.b.f61994a, "StreamVideoBackInterstitialScene", false, 2, (Object) null);
            return false;
        }
        d().r(this.f57009d);
        return true;
    }
}
