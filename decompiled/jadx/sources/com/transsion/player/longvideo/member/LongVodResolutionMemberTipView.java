package com.transsion.player.longvideo.member;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.v;
import com.transsion.ad.strategy.r;
import com.transsion.player.longvideo.R$id;
import com.transsion.player.longvideo.R$layout;
import com.transsion.player.longvideo.R$string;
import com.transsion.player.longvideo.constants.LongVodPlayerConfigType;
import com.transsion.player.longvideo.ui.LongVodPlayerView;
import go.a;
import go.b;
import hj.i;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import ok.c;

@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u001d\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0011\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J;\u0010\u001e\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u000f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u0019\u001a\u0004\u0018\u00010\t2\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\f¢\u0006\u0004\b \u0010\u000eJ\r\u0010!\u001a\u00020\f¢\u0006\u0004\b!\u0010\u000eR\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010+\u001a\u00020\u000f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\r\u0010*R\u0016\u0010/\u001a\u00020,8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u00103\u001a\u0002008\u0002X\u0004¢\u0006\u0006\n\u0004\b1\u00102¨\u00064"}, d2 = {"Lcom/transsion/player/longvideo/member/LongVodResolutionMemberTipView;", "Landroid/widget/FrameLayout;", "Lcom/transsion/ad/strategy/r$a;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "getClassTag", "()Ljava/lang/String;", "", "e", "()V", "", "isVisible", "onVisibilityChanged", "(Z)V", "Landroid/view/View;", "getVisibilityView", "()Landroid/view/View;", "hasAtLeast720P", "Lgo/a;", "curBean", "pageName", "Lcom/transsion/player/longvideo/ui/LongVodPlayerView;", "longVodPlayerView", "", "target", "showResolutionTip", "(ZLgo/a;Ljava/lang/String;Lcom/transsion/player/longvideo/ui/LongVodPlayerView;Ljava/lang/Integer;)V", "destroy", "onShowComplete", "a", "Lcom/transsion/player/longvideo/ui/LongVodPlayerView;", "b", "Ljava/lang/String;", "c", "Ljava/lang/Integer;", "d", "Lgo/a;", "Z", "isShowing", "", "f", "J", "currentTimestep", "Landroid/os/Handler;", "g", "Landroid/os/Handler;", "handler", "LongVideo_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class LongVodResolutionMemberTipView extends FrameLayout implements r.a {

    /* renamed from: a  reason: collision with root package name */
    private LongVodPlayerView f57073a;

    /* renamed from: b  reason: collision with root package name */
    private String f57074b;

    /* renamed from: c  reason: collision with root package name */
    private Integer f57075c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public a f57076d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public boolean f57077e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public long f57078f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public final Handler f57079g;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public LongVodResolutionMemberTipView(Context context) {
        this(context, (AttributeSet) null, 2, (DefaultConstructorMarker) null);
        Intrinsics.h(context, "context");
    }

    /* access modifiers changed from: private */
    public static final void c(LongVodResolutionMemberTipView longVodResolutionMemberTipView, Context context, View view) {
        String str;
        AppCompatActivity appCompatActivity;
        LifecycleCoroutineScope a11;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("module_name", "go_ad_free");
        a aVar = longVodResolutionMemberTipView.f57076d;
        if (aVar != null) {
            str = aVar.o();
        } else {
            str = null;
        }
        linkedHashMap.put("subject_id", str);
        i iVar = i.f61672a;
        String str2 = longVodResolutionMemberTipView.f57074b;
        if (str2 == null) {
            str2 = "vip_resolution";
        }
        iVar.p(str2, linkedHashMap);
        c.f62876a.a(longVodResolutionMemberTipView.getClassTag() + " --> tvRewardTip.setOnClickListener{} --> target = " + longVodResolutionMemberTipView.f57075c);
        LongVodPlayerView longVodPlayerView = longVodResolutionMemberTipView.f57073a;
        if (longVodPlayerView != null) {
            longVodPlayerView.showResolutionIntercept(new b(false, String.valueOf(longVodResolutionMemberTipView.f57075c), (LongVodPlayerConfigType) null, 5, (DefaultConstructorMarker) null), "LongVodResolutionMemberTipView");
        }
        if (context instanceof AppCompatActivity) {
            appCompatActivity = (AppCompatActivity) context;
        } else {
            appCompatActivity = null;
        }
        if (appCompatActivity != null && (a11 = v.a(appCompatActivity)) != null) {
            t1 unused = k.d(a11, (CoroutineContext) null, (CoroutineStart) null, new LongVodResolutionMemberTipView$1$1(longVodResolutionMemberTipView, (Continuation<? super LongVodResolutionMemberTipView$1$1>) null), 3, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public static final void d(LongVodResolutionMemberTipView longVodResolutionMemberTipView, View view) {
        longVodResolutionMemberTipView.setVisibility(8);
    }

    /* access modifiers changed from: private */
    public final void e() {
        this.f57079g.post(new LongVodResolutionMemberTipView$startTimer$timerRunnable$1(this));
    }

    /* access modifiers changed from: private */
    public final String getClassTag() {
        String simpleName = LongVodResolutionMemberTipView.class.getSimpleName();
        Intrinsics.g(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    public final void destroy() {
        r.f51598a.n(this);
        this.f57079g.removeCallbacksAndMessages((Object) null);
    }

    public double getVisibilityThreshold() {
        return r.a.C0659a.a(this);
    }

    public final void onShowComplete() {
        AppCompatActivity appCompatActivity;
        LifecycleCoroutineScope a11;
        Context context = getContext();
        if (context instanceof AppCompatActivity) {
            appCompatActivity = (AppCompatActivity) context;
        } else {
            appCompatActivity = null;
        }
        if (appCompatActivity != null && (a11 = v.a(appCompatActivity)) != null) {
            t1 unused = k.d(a11, (CoroutineContext) null, (CoroutineStart) null, new LongVodResolutionMemberTipView$onShowComplete$1(this, (Continuation<? super LongVodResolutionMemberTipView$onShowComplete$1>) null), 3, (Object) null);
        }
    }

    public void onVisibilityChanged(boolean z10) {
        this.f57077e = z10;
    }

    public final void showResolutionTip(boolean z10, a aVar, String str, LongVodPlayerView longVodPlayerView, Integer num) {
        AppCompatActivity appCompatActivity;
        LifecycleCoroutineScope a11;
        Intrinsics.h(longVodPlayerView, "longVodPlayerView");
        if (aVar != null) {
            this.f57074b = str;
            this.f57073a = longVodPlayerView;
            this.f57075c = num;
            Context context = getContext();
            if (context instanceof AppCompatActivity) {
                appCompatActivity = (AppCompatActivity) context;
            } else {
                appCompatActivity = null;
            }
            if (appCompatActivity != null && (a11 = v.a(appCompatActivity)) != null) {
                t1 unused = k.d(a11, (CoroutineContext) null, (CoroutineStart) null, new LongVodResolutionMemberTipView$showResolutionTip$1(aVar, this, z10, num, (Continuation<? super LongVodResolutionMemberTipView$showResolutionTip$1>) null), 3, (Object) null);
            }
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ LongVodResolutionMemberTipView(Context context, AttributeSet attributeSet, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public LongVodResolutionMemberTipView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.h(context, "context");
        this.f57079g = new Handler(Looper.getMainLooper());
        View inflate = LayoutInflater.from(context).inflate(R$layout.long_vod_resolution_member_tip_layout, this, false);
        addView(inflate);
        TextView textView = (TextView) inflate.findViewById(R$id.tvRewardTip);
        if (textView != null) {
            textView.setOnClickListener(new c(this, context));
        }
        ImageView imageView = (ImageView) inflate.findViewById(R$id.ivCloseTip);
        if (imageView != null) {
            imageView.setOnClickListener(new d(this));
        }
        TextView textView2 = (TextView) inflate.findViewById(R$id.tvTipText);
        if (textView2 != null) {
            String d11 = q.f57122a.d();
            String string = context.getString(R$string.long_vod_switch_to_720p_1080p, new Object[]{d11});
            Intrinsics.g(string, "getString(...)");
            textView2.setText(string);
        }
    }

    public View getVisibilityView() {
        return this;
    }
}
