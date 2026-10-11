package com.transsion.postdetail.video;

import android.content.Context;
import android.util.AttributeSet;
import android.view.SurfaceView;
import android.view.View;
import android.widget.FrameLayout;
import com.transsion.baseui.util.TimeUtilKt;
import com.transsion.player.ui.ORPlayerView;
import com.transsion.postdetail.R$layout;
import dp.f;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import so.t0;

@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\t¢\u0006\u0004\b\u0011\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\t¢\u0006\u0004\b\u0012\u0010\u000fJ\u000f\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ0\u0010#\u001a\u00020\r2!\u0010\"\u001a\u001d\u0012\u0013\u0012\u00110\u001a¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(!\u0012\u0004\u0012\u00020\r0\u001e¢\u0006\u0004\b#\u0010$J\u001b\u0010&\u001a\u00020\r2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\r0%¢\u0006\u0004\b&\u0010'J\r\u0010(\u001a\u00020\r¢\u0006\u0004\b(\u0010)R\u0014\u0010-\u001a\u00020*8\u0002X\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u00101\u001a\u00020.8\u0002X\u0004¢\u0006\u0006\n\u0004\b/\u00100R3\u00104\u001a\u001f\u0012\u0013\u0012\u00110\u001a¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(!\u0012\u0004\u0012\u00020\r\u0018\u00010\u001e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u001e\u00107\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010%8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b5\u00106¨\u00068"}, d2 = {"Lcom/transsion/postdetail/video/PostFeedVideoView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "progress", "", "setCountdown", "(I)V", "max", "setProgressMax", "setProgress", "Landroid/view/SurfaceView;", "getSurfaceView", "()Landroid/view/SurfaceView;", "", "duration", "setDurationTime", "(J)V", "", "mute", "updateMute", "(Z)V", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "isMute", "callback", "setMuteClickCallback", "(Lkotlin/jvm/functions/Function1;)V", "Lkotlin/Function0;", "setRemovePlayerCallback", "(Lkotlin/jvm/functions/Function0;)V", "removePlayer", "()V", "Lso/t0;", "a", "Lso/t0;", "viewBinding", "Lcom/transsion/player/ui/ORPlayerView;", "b", "Lcom/transsion/player/ui/ORPlayerView;", "orPlayerView", "c", "Lkotlin/jvm/functions/Function1;", "muteClickCallback", "d", "Lkotlin/jvm/functions/Function0;", "removePlayerCallback", "PostDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class PostFeedVideoView extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    private final t0 f59070a;

    /* renamed from: b  reason: collision with root package name */
    private final ORPlayerView f59071b;

    /* renamed from: c  reason: collision with root package name */
    private Function1 f59072c;

    /* renamed from: d  reason: collision with root package name */
    private Function0 f59073d;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public PostFeedVideoView(Context context) {
        super(context);
        Intrinsics.h(context, "context");
        View.inflate(getContext(), R$layout.view_post_feed_video, this);
        t0 a11 = t0.a(this);
        Intrinsics.g(a11, "bind(...)");
        this.f59070a = a11;
        Context context2 = getContext();
        Intrinsics.g(context2, "getContext(...)");
        ORPlayerView oRPlayerView = new ORPlayerView(context2);
        this.f59071b = oRPlayerView;
        addView(oRPlayerView, 0, new FrameLayout.LayoutParams(-1, -1));
        a11.f63561e.setOnClickListener(new f(this));
    }

    /* access modifiers changed from: private */
    public static final void b(PostFeedVideoView postFeedVideoView, View view) {
        boolean isSelected = postFeedVideoView.f59070a.f63558b.isSelected();
        postFeedVideoView.f59070a.f63558b.setSelected(!isSelected);
        Function1 function1 = postFeedVideoView.f59072c;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(isSelected));
        }
    }

    private final void setCountdown(int i11) {
        int max = this.f59070a.f63559c.getMax() - i11;
        if (max > 0) {
            this.f59070a.f63560d.setText(TimeUtilKt.g((long) max));
        }
    }

    public final SurfaceView getSurfaceView() {
        return this.f59071b.getSurface();
    }

    public final void removePlayer() {
        Function0 function0 = this.f59073d;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void setDurationTime(long j11) {
        this.f59070a.f63560d.setText(TimeUtilKt.g(j11));
    }

    public final void setMuteClickCallback(Function1<? super Boolean, Unit> function1) {
        Intrinsics.h(function1, "callback");
        this.f59072c = function1;
    }

    public final void setProgress(int i11) {
        this.f59070a.f63559c.setProgress(i11);
        setCountdown(i11);
    }

    public final void setProgressMax(int i11) {
        this.f59070a.f63559c.setMax(i11);
    }

    public final void setRemovePlayerCallback(Function0<Unit> function0) {
        Intrinsics.h(function0, "callback");
        this.f59073d = function0;
    }

    public final void updateMute(boolean z10) {
        this.f59070a.f63558b.setSelected(!z10);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public PostFeedVideoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.h(context, "context");
        View.inflate(getContext(), R$layout.view_post_feed_video, this);
        t0 a11 = t0.a(this);
        Intrinsics.g(a11, "bind(...)");
        this.f59070a = a11;
        Context context2 = getContext();
        Intrinsics.g(context2, "getContext(...)");
        ORPlayerView oRPlayerView = new ORPlayerView(context2);
        this.f59071b = oRPlayerView;
        addView(oRPlayerView, 0, new FrameLayout.LayoutParams(-1, -1));
        a11.f63561e.setOnClickListener(new f(this));
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public PostFeedVideoView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.h(context, "context");
        View.inflate(getContext(), R$layout.view_post_feed_video, this);
        t0 a11 = t0.a(this);
        Intrinsics.g(a11, "bind(...)");
        this.f59070a = a11;
        Context context2 = getContext();
        Intrinsics.g(context2, "getContext(...)");
        ORPlayerView oRPlayerView = new ORPlayerView(context2);
        this.f59071b = oRPlayerView;
        addView(oRPlayerView, 0, new FrameLayout.LayoutParams(-1, -1));
        a11.f63561e.setOnClickListener(new f(this));
    }
}
