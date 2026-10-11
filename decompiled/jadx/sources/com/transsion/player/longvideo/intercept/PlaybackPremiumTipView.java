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
import androidx.lifecycle.v;
import com.blankj.utilcode.util.Utils;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.download.VipInfo;
import com.transsion.baselib.db.video.PlaybackRecordDao;
import com.transsion.baselib.helper.f;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.postdetail.R$string;
import go.a;
import ho.r;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import lg.a;
import ti.n;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J-\u0010\u000e\u001a\u00020\r2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\n\u001a\u0004\u0018\u00010\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u0011J\u001f\u0010\u0015\u001a\u00020\r2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0015\u0010\u0016J3\u0010\u0019\u001a\u00020\r2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010 \u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010$\u001a\u00020!8\u0002X\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u001b\u0010*\u001a\u00020%8BX\u0002¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0016\u0010-\u001a\u00020\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b+\u0010,¨\u0006."}, d2 = {"Lcom/transsion/player/longvideo/intercept/PlaybackPremiumTipView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "pageName", "subjectId", "Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;", "manager", "", "g", "(Ljava/lang/String;Ljava/lang/String;Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;)V", "destroy", "()V", "setPremiumTip", "Lgo/a;", "bean", "setPreviewing", "(Lgo/a;Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;)V", "Landroid/widget/TextView;", "tvUnlockHD", "setPreviewingEnded", "(Lgo/a;Ljava/lang/String;Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;Landroid/widget/TextView;)V", "Lho/r;", "a", "Lho/r;", "getBinding", "()Lho/r;", "binding", "Landroid/os/Handler;", "b", "Landroid/os/Handler;", "mHandler", "Lcom/transsion/baselib/db/video/PlaybackRecordDao;", "c", "Lkotlin/Lazy;", "getPlaybackRecordDao", "()Lcom/transsion/baselib/db/video/PlaybackRecordDao;", "playbackRecordDao", "d", "Ljava/lang/String;", "traceId", "LongVideo_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class PlaybackPremiumTipView extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    private final r f56972a;

    /* renamed from: b  reason: collision with root package name */
    private final Handler f56973b;

    /* renamed from: c  reason: collision with root package name */
    private final Lazy f56974c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public String f56975d;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PlaybackPremiumTipView(Context context) {
        this(context, (AttributeSet) null, 2, (DefaultConstructorMarker) null);
        Intrinsics.h(context, "context");
    }

    /* access modifiers changed from: private */
    public static final PlaybackRecordDao f() {
        AppDatabase.g1 g1Var = AppDatabase.f1616p;
        Application a11 = Utils.a();
        Intrinsics.g(a11, "getApp(...)");
        return g1Var.b(a11).v1();
    }

    /* access modifiers changed from: private */
    public final void g(String str, String str2, PlaybackInterceptionManager playbackInterceptionManager) {
        this.f56972a.f61873f.setOnClickListener(new e0(str, this, str2, playbackInterceptionManager));
    }

    /* access modifiers changed from: private */
    public final PlaybackRecordDao getPlaybackRecordDao() {
        return (PlaybackRecordDao) this.f56974c.getValue();
    }

    /* access modifiers changed from: private */
    public static final void h(String str, PlaybackPremiumTipView playbackPremiumTipView, String str2, PlaybackInterceptionManager playbackInterceptionManager, View view) {
        String str3;
        PlaybackPremiumTipView playbackPremiumTipView2 = playbackPremiumTipView;
        f fVar = f.f52521a;
        if (str == null) {
            str3 = "";
        } else {
            str3 = str;
        }
        fVar.f(str3, "player/resolution_upgrade", playbackPremiumTipView2.f56975d, str2, 0);
        if (playbackInterceptionManager != null) {
            PlaybackInterceptionManager.X(playbackInterceptionManager, true, "player/resolution_upgrade", playbackPremiumTipView2.f56975d, false, 8, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public static final void i(PlaybackPremiumTipView playbackPremiumTipView, a aVar, TextView textView, String str, PlaybackInterceptionManager playbackInterceptionManager) {
        String str2;
        String str3;
        playbackPremiumTipView.setVisibility(8);
        String b11 = n.f63665a.b();
        f fVar = f.f52521a;
        if (aVar == null || (str2 = aVar.i()) == null) {
            str2 = "";
        }
        if (aVar != null) {
            str3 = aVar.o();
        } else {
            str3 = null;
        }
        fVar.h(str2, "player/unlock_hd", b11, str3, 0);
        if (textView != null) {
            textView.setVisibility(0);
        }
        if (textView != null) {
            textView.setOnClickListener(new g0(str, b11, aVar, playbackInterceptionManager));
        }
    }

    /* access modifiers changed from: private */
    public static final void j(String str, String str2, a aVar, PlaybackInterceptionManager playbackInterceptionManager, View view) {
        String str3;
        String str4;
        f fVar = f.f52521a;
        if (str == null) {
            str3 = "";
        } else {
            str3 = str;
        }
        if (aVar != null) {
            str4 = aVar.o();
        } else {
            str4 = null;
        }
        fVar.f(str3, "player/unlock_hd", str2, str4, 0);
        PlaybackInterceptionManager.X(playbackInterceptionManager, true, "player/unlock_hd", str2, false, 8, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final void setPremiumTip$lambda$1(PlaybackPremiumTipView playbackPremiumTipView) {
        playbackPremiumTipView.setVisibility(8);
    }

    public final void destroy() {
        this.f56973b.removeCallbacksAndMessages((Object) null);
        setVisibility(8);
    }

    public final r getBinding() {
        return this.f56972a;
    }

    public final void setPremiumTip() {
        a.C0299a.f(lg.a.f27369a, "premium_p", "PlaybackPremiumTipView --> setPremiumTip() --> 会员提示,3秒自动消失", false, 4, (Object) null);
        setVisibility(0);
        this.f56972a.f61871d.setVisibility(0);
        this.f56972a.f61870c.setVisibility(8);
        postDelayed(new d0(this), 3000);
    }

    public final void setPreviewing(go.a aVar, PlaybackInterceptionManager playbackInterceptionManager) {
        AppCompatActivity appCompatActivity;
        LifecycleCoroutineScope a11;
        Intrinsics.h(playbackInterceptionManager, "manager");
        if (aVar != null) {
            Context context = getContext();
            if (context instanceof AppCompatActivity) {
                appCompatActivity = (AppCompatActivity) context;
            } else {
                appCompatActivity = null;
            }
            if (appCompatActivity != null && (a11 = v.a(appCompatActivity)) != null) {
                t1 unused = k.d(a11, (CoroutineContext) null, (CoroutineStart) null, new PlaybackPremiumTipView$setPreviewing$1$1(this, aVar, aVar, playbackInterceptionManager, (Continuation<? super PlaybackPremiumTipView$setPreviewing$1$1>) null), 3, (Object) null);
            }
        }
    }

    public final void setPreviewingEnded(go.a aVar, String str, PlaybackInterceptionManager playbackInterceptionManager, TextView textView) {
        String str2;
        Subject m11;
        VipInfo vipInfo;
        Integer requireMemberType;
        Intrinsics.h(playbackInterceptionManager, "manager");
        a.C0299a aVar2 = lg.a.f27369a;
        a.C0299a.f(aVar2, "premium_p", "PlaybackPremiumTipView --> setPreviewingEnded() --> 试看提示 --> pageName = " + str + " --> 试看结束", false, 4, (Object) null);
        this.f56972a.f61871d.setVisibility(8);
        this.f56972a.f61870c.setVisibility(0);
        if (aVar == null || (m11 = aVar.m()) == null || (vipInfo = m11.getVipInfo()) == null || (requireMemberType = vipInfo.getRequireMemberType()) == null || requireMemberType.intValue() != 1) {
            this.f56972a.f61872e.setText(getContext().getString(R$string.p_v2_hd_preview_ended));
            this.f56972a.f61873f.setText(getContext().getString(R$string.p_v2_unlock_hd));
        } else {
            this.f56972a.f61872e.setText(getContext().getString(R$string.p_v2_previewing));
            this.f56972a.f61873f.setText(getContext().getString(R$string.p_v2_unlock_full_access));
        }
        this.f56973b.postDelayed(new f0(this, aVar, textView, str, playbackInterceptionManager), 5000);
        if (aVar != null) {
            str2 = aVar.o();
        } else {
            str2 = null;
        }
        g(str, str2, playbackInterceptionManager);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ PlaybackPremiumTipView(Context context, AttributeSet attributeSet, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PlaybackPremiumTipView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.h(context, "context");
        r c11 = r.c(LayoutInflater.from(context), this, true);
        Intrinsics.g(c11, "inflate(...)");
        this.f56972a = c11;
        this.f56973b = new Handler(Looper.getMainLooper());
        this.f56974c = LazyKt.b(new c0());
        this.f56975d = "";
    }
}
