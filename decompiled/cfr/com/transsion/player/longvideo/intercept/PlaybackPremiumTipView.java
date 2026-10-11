/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.intercept;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.u;
import androidx.lifecycle.v;
import com.blankj.utilcode.util.Utils;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.AppDatabase$g1;
import com.transsion.baselib.db.download.VipInfo;
import com.transsion.baselib.db.video.PlaybackRecordDao;
import com.transsion.baselib.helper.f;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.player.longvideo.intercept.PlaybackInterceptionManager;
import com.transsion.player.longvideo.intercept.PlaybackPremiumTipView$setPreviewing$1$1;
import com.transsion.player.longvideo.intercept.c0;
import com.transsion.player.longvideo.intercept.d0;
import com.transsion.player.longvideo.intercept.e0;
import com.transsion.player.longvideo.intercept.f0;
import com.transsion.player.longvideo.intercept.g0;
import com.transsion.postdetail.R$string;
import go.a;
import ho.r;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import lg.a$a;
import ti.n;

public final class PlaybackPremiumTipView
extends FrameLayout {
    private final r a;
    private final Handler b;
    private final Lazy c;
    private String d;

    public PlaybackPremiumTipView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null, 2, null);
    }

    public PlaybackPremiumTipView(Context object, AttributeSet object2) {
        Intrinsics.h(object, "context");
        super((Context)object, (AttributeSet)object2);
        object = r.c(LayoutInflater.from((Context)object), this, true);
        Intrinsics.g(object, "inflate(...)");
        this.a = object;
        object2 = Looper.getMainLooper();
        this.b = object = new Handler((Looper)object2);
        object = new c0();
        this.c = object = LazyKt.b((Function0)object);
        this.d = "";
    }

    public /* synthetic */ PlaybackPremiumTipView(Context context, AttributeSet attributeSet, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 2) != 0) {
            attributeSet = null;
        }
        this(context, attributeSet);
    }

    public static /* synthetic */ PlaybackRecordDao a() {
        return PlaybackPremiumTipView.f();
    }

    public static final /* synthetic */ PlaybackRecordDao access$getPlaybackRecordDao(PlaybackPremiumTipView playbackPremiumTipView) {
        return playbackPremiumTipView.getPlaybackRecordDao();
    }

    public static final /* synthetic */ String access$getTraceId$p(PlaybackPremiumTipView playbackPremiumTipView) {
        return playbackPremiumTipView.d;
    }

    public static final /* synthetic */ void access$setClick(PlaybackPremiumTipView playbackPremiumTipView, String string2, String string3, PlaybackInterceptionManager playbackInterceptionManager) {
        playbackPremiumTipView.g(string2, string3, playbackInterceptionManager);
    }

    public static final /* synthetic */ void access$setTraceId$p(PlaybackPremiumTipView playbackPremiumTipView, String string2) {
        playbackPremiumTipView.d = string2;
    }

    public static /* synthetic */ void b(PlaybackPremiumTipView playbackPremiumTipView) {
        PlaybackPremiumTipView.setPremiumTip$lambda$1(playbackPremiumTipView);
    }

    public static /* synthetic */ void c(String string2, PlaybackPremiumTipView playbackPremiumTipView, String string3, PlaybackInterceptionManager playbackInterceptionManager, View view) {
        PlaybackPremiumTipView.h(string2, playbackPremiumTipView, string3, playbackInterceptionManager, view);
    }

    public static /* synthetic */ void d(String string2, String string3, a a9, PlaybackInterceptionManager playbackInterceptionManager, View view) {
        PlaybackPremiumTipView.j(string2, string3, a9, playbackInterceptionManager, view);
    }

    public static /* synthetic */ void e(PlaybackPremiumTipView playbackPremiumTipView, a a9, TextView textView, String string2, PlaybackInterceptionManager playbackInterceptionManager) {
        PlaybackPremiumTipView.i(playbackPremiumTipView, a9, textView, string2, playbackInterceptionManager);
    }

    private static final PlaybackRecordDao f() {
        AppDatabase$g1 appDatabase$g1 = AppDatabase.p;
        Application application = Utils.a();
        Intrinsics.g(application, "getApp(...)");
        return appDatabase$g1.b(application).v1();
    }

    private final void g(String string2, String string3, PlaybackInterceptionManager playbackInterceptionManager) {
        TextView textView = this.a.f;
        e0 e02 = new e0(string2, this, string3, playbackInterceptionManager);
        textView.setOnClickListener(e02);
    }

    private final PlaybackRecordDao getPlaybackRecordDao() {
        return (PlaybackRecordDao)this.c.getValue();
    }

    private static final void h(String string2, PlaybackPremiumTipView playbackPremiumTipView, String string3, PlaybackInterceptionManager playbackInterceptionManager, View view) {
        PlaybackPremiumTipView playbackPremiumTipView2 = playbackPremiumTipView;
        f f9 = f.a;
        String string4 = string2 == null ? "" : string2;
        String string5 = playbackPremiumTipView2.d;
        String string6 = "player/resolution_upgrade";
        f9.f(string4, string6, string5, string3, 0);
        if (playbackInterceptionManager != null) {
            String string7 = playbackPremiumTipView2.d;
            int n8 = 8;
            boolean bl = true;
            String string8 = "player/resolution_upgrade";
            PlaybackInterceptionManager.X(playbackInterceptionManager, bl, string8, string7, false, n8, null);
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    private static final void i(PlaybackPremiumTipView object, a a9, TextView textView, String string2, PlaybackInterceptionManager playbackInterceptionManager) {
        String string3;
        int n8 = 8;
        ((View)object).setVisibility(n8);
        object = n.a.b();
        Object object2 = f.a;
        if (a9 == null || (string3 = a9.i()) == null) {
            string3 = "";
        }
        String string4 = a9 != null ? a9.o() : null;
        String string5 = string4;
        string4 = "player/unlock_hd";
        ((f)object2).h(string3, string4, (String)object, string5, 0);
        if (textView != null) {
            n8 = 0;
            object2 = null;
            textView.setVisibility(0);
        }
        if (textView != null) {
            object2 = new g0(string2, (String)object, a9, playbackInterceptionManager);
            textView.setOnClickListener((View.OnClickListener)object2);
        }
    }

    private static final void j(String string2, String string3, a a9, PlaybackInterceptionManager playbackInterceptionManager, View view) {
        f f9 = f.a;
        String string4 = string2 == null ? "" : string2;
        String string5 = a9 != null ? a9.o() : null;
        f9.f(string4, "player/unlock_hd", string3, string5, 0);
        PlaybackInterceptionManager.X(playbackInterceptionManager, true, "player/unlock_hd", string3, false, 8, null);
    }

    private static final void setPremiumTip$lambda$1(PlaybackPremiumTipView playbackPremiumTipView) {
        playbackPremiumTipView.setVisibility(8);
    }

    public final void destroy() {
        this.b.removeCallbacksAndMessages(null);
        this.setVisibility(8);
    }

    public final r getBinding() {
        return this.a;
    }

    public final void setPremiumTip() {
        a$a.f(lg.a.a, "premium_p", "PlaybackPremiumTipView --> setPremiumTip() --> \u4f1a\u5458\u63d0\u793a,3\u79d2\u81ea\u52a8\u6d88\u5931", false, 4, null);
        this.setVisibility(0);
        this.a.d.setVisibility(0);
        this.a.c.setVisibility(8);
        d0 d02 = new d0(this);
        this.postDelayed(d02, 3000L);
    }

    public final void setPreviewing(a a9, PlaybackInterceptionManager playbackInterceptionManager) {
        LifecycleCoroutineScope lifecycleCoroutineScope;
        boolean bl;
        Object object = "manager";
        Intrinsics.h(playbackInterceptionManager, (String)object);
        if (a9 != null && (object = (bl = (object = this.getContext()) instanceof AppCompatActivity) ? (AppCompatActivity)object : null) != null && (lifecycleCoroutineScope = v.a((u)object)) != null) {
            object = new PlaybackPremiumTipView$setPreviewing$1$1(this, a9, a9, playbackInterceptionManager, null);
            int n8 = 3;
            i.d(lifecycleCoroutineScope, null, null, (Function2)object, n8, null);
        }
    }

    public final void setPreviewingEnded(a object, String string2, PlaybackInterceptionManager playbackInterceptionManager, TextView textView) {
        f0 f02;
        int n8;
        Intrinsics.h(playbackInterceptionManager, "manager");
        Object object2 = lg.a.a;
        Object object3 = new StringBuilder();
        ((StringBuilder)object3).append("PlaybackPremiumTipView --> setPreviewingEnded() --> \u8bd5\u770b\u63d0\u793a --> pageName = ");
        ((StringBuilder)object3).append(string2);
        ((StringBuilder)object3).append(" --> \u8bd5\u770b\u7ed3\u675f");
        Object object4 = ((StringBuilder)object3).toString();
        int n9 = 4;
        Object object5 = "premium_p";
        a$a.f((a$a)object2, (String)object5, (String)object4, false, n9, null);
        this.a.d.setVisibility(8);
        object3 = this.a.c;
        int n10 = 0;
        object2 = null;
        ((View)object3).setVisibility(0);
        if (object != null && (object3 = ((a)object).m()) != null && (object3 = ((Subject)object3).getVipInfo()) != null && (object3 = ((VipInfo)object3).getRequireMemberType()) != null && (n8 = ((Integer)object3).intValue()) == (n10 = 1)) {
            object3 = this.a.e;
            object2 = this.getContext();
            int n11 = R$string.p_v2_previewing;
            object2 = ((Context)object2).getString(n11);
            ((TextView)object3).setText((CharSequence)object2);
            object3 = this.a.f;
            object2 = this.getContext();
            n11 = R$string.p_v2_unlock_full_access;
            object2 = ((Context)object2).getString(n11);
            ((TextView)object3).setText((CharSequence)object2);
        } else {
            object3 = this.a.e;
            object2 = this.getContext();
            int n12 = R$string.p_v2_hd_preview_ended;
            object2 = ((Context)object2).getString(n12);
            ((TextView)object3).setText((CharSequence)object2);
            object3 = this.a.f;
            object2 = this.getContext();
            n12 = R$string.p_v2_unlock_hd;
            object2 = ((Context)object2).getString(n12);
            ((TextView)object3).setText((CharSequence)object2);
        }
        object3 = this.b;
        object2 = f02;
        object5 = this;
        object4 = object;
        f02 = new f0(this, (a)object, textView, string2, playbackInterceptionManager);
        long l8 = 5000L;
        ((Handler)object3).postDelayed(f02, l8);
        object = object != null ? ((a)object).o() : null;
        this.g(string2, (String)object, playbackInterceptionManager);
    }
}

