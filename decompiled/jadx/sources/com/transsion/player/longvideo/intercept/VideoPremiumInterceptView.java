package com.transsion.player.longvideo.intercept;

import android.content.Context;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import com.transsion.baselib.helper.f;
import go.a;
import ho.p;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import ti.n;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010R\u0018\u0010\t\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0018\u001a\u00020\u00158\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0017\u0010\u001e\u001a\u00020\u00198\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0016\u0010\"\u001a\u00020\u001f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b \u0010!¨\u0006#"}, d2 = {"Lcom/transsion/player/longvideo/intercept/VideoPremiumInterceptView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;", "interceptionManager", "", "setInterceptionManager", "(Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;)V", "Lgo/a;", "bean", "setLongVdPlayerBean", "(Lgo/a;)V", "a", "Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;", "b", "Lgo/a;", "", "c", "Ljava/lang/String;", "traceId", "Lho/p;", "d", "Lho/p;", "getBinding", "()Lho/p;", "binding", "", "e", "J", "lastTrigger", "LongVideo_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class VideoPremiumInterceptView extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    private PlaybackInterceptionManager f56981a;

    /* renamed from: b  reason: collision with root package name */
    private a f56982b;

    /* renamed from: c  reason: collision with root package name */
    private String f56983c;

    /* renamed from: d  reason: collision with root package name */
    private final p f56984d;

    /* renamed from: e  reason: collision with root package name */
    private long f56985e;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public VideoPremiumInterceptView(Context context) {
        this(context, (AttributeSet) null, 2, (DefaultConstructorMarker) null);
        Intrinsics.h(context, "context");
    }

    /* access modifiers changed from: private */
    public static final void c(VideoPremiumInterceptView videoPremiumInterceptView, View view) {
        String str;
        String str2;
        String o11;
        f fVar = f.f52521a;
        a aVar = videoPremiumInterceptView.f56982b;
        if (aVar == null || (str = aVar.i()) == null) {
            str = "";
        }
        String str3 = videoPremiumInterceptView.f56983c;
        a aVar2 = videoPremiumInterceptView.f56982b;
        if (aVar2 == null || (o11 = aVar2.o()) == null) {
            str2 = "";
        } else {
            str2 = o11;
        }
        fVar.f(str, "player/vip_preview_expire", str3, str2, 0);
        PlaybackInterceptionManager playbackInterceptionManager = videoPremiumInterceptView.f56981a;
        if (playbackInterceptionManager != null) {
            PlaybackInterceptionManager.X(playbackInterceptionManager, true, "player/vip_preview_expire", videoPremiumInterceptView.f56983c, false, 8, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public static final void d(VideoPremiumInterceptView videoPremiumInterceptView, View view) {
        PlaybackInterceptionManager playbackInterceptionManager = videoPremiumInterceptView.f56981a;
        if (playbackInterceptionManager != null) {
            playbackInterceptionManager.C();
        }
    }

    public final p getBinding() {
        return this.f56984d;
    }

    public final void setInterceptionManager(PlaybackInterceptionManager playbackInterceptionManager) {
        Intrinsics.h(playbackInterceptionManager, "interceptionManager");
        this.f56981a = playbackInterceptionManager;
    }

    public final void setLongVdPlayerBean(a aVar) {
        String str;
        String str2;
        String o11;
        this.f56982b = aVar;
        if (SystemClock.elapsedRealtime() - this.f56985e < 1000) {
            a.C0299a.f(lg.a.f27369a, "premium_p", "VideoPremiumInterceptView --> setLongVdPlayerBean() --> 资源内容拦截 --> 重复触发", false, 4, (Object) null);
            return;
        }
        this.f56985e = SystemClock.elapsedRealtime();
        this.f56983c = n.f63665a.b();
        f fVar = f.f52521a;
        if (aVar == null || (str = aVar.i()) == null) {
            str = "";
        }
        String str3 = this.f56983c;
        if (aVar == null || (o11 = aVar.o()) == null) {
            str2 = "";
        } else {
            str2 = o11;
        }
        fVar.h(str, "player/vip_preview_expire", str3, str2, 0);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ VideoPremiumInterceptView(Context context, AttributeSet attributeSet, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public VideoPremiumInterceptView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.h(context, "context");
        this.f56983c = "";
        p c11 = p.c(LayoutInflater.from(context), this, true);
        Intrinsics.g(c11, "inflate(...)");
        this.f56984d = c11;
        c11.f61861c.setOnClickListener(new n0(this));
        c11.f61860b.setOnClickListener(new o0(this));
    }
}
