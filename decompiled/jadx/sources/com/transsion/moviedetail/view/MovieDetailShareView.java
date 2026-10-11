package com.transsion.moviedetail.view;

import ak.x;
import android.content.Context;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.lifecycle.e;
import androidx.lifecycle.f;
import androidx.lifecycle.u;
import com.google.android.gms.location.DeviceOrientationRequest;
import com.transsion.moviedetail.R$mipmap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u000e2\b\b\u0001\u0010\u0011\u001a\u00020\t¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0019\u001a\u00020\u00168\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\u00168\u0002XD¢\u0006\u0006\n\u0004\b\u001a\u0010\u0018R\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0018\u0010!\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b \u0010\u001eR\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020\u000e0\"8\u0002X\u0004¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006&"}, d2 = {"Lcom/transsion/moviedetail/view/MovieDetailShareView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroidx/lifecycle/u;", "lifecycleOwner", "", "init", "(Landroidx/lifecycle/u;)V", "res", "setImageResource", "(I)V", "onDetachedFromWindow", "()V", "", "a", "J", "showTime", "b", "MAX_SHOW_TIME", "Landroid/widget/ImageView;", "c", "Landroid/widget/ImageView;", "imageView", "d", "whatsAppImageview", "Lkotlin/Function0;", "e", "Lkotlin/jvm/functions/Function0;", "showWhatAppIconRunnable", "MovieDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class MovieDetailShareView extends FrameLayout {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public long f56291a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final long f56292b;

    /* renamed from: c  reason: collision with root package name */
    private final ImageView f56293c;

    /* renamed from: d  reason: collision with root package name */
    private ImageView f56294d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public final Function0 f56295e;

    /* compiled from: source */
    public static final class a implements f {

        /* renamed from: a  reason: collision with root package name */
        private long f56296a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ MovieDetailShareView f56297b;

        a(MovieDetailShareView movieDetailShareView) {
            this.f56297b = movieDetailShareView;
        }

        /* access modifiers changed from: private */
        public static final void c(Function0 function0) {
            function0.invoke();
        }

        /* access modifiers changed from: private */
        public static final void d(Function0 function0) {
            function0.invoke();
        }

        public /* synthetic */ void onCreate(u uVar) {
            e.a(this, uVar);
        }

        public /* synthetic */ void onDestroy(u uVar) {
            e.b(this, uVar);
        }

        public void onPause(u uVar) {
            Intrinsics.h(uVar, "owner");
            e.c(this, uVar);
            MovieDetailShareView movieDetailShareView = this.f56297b;
            movieDetailShareView.f56291a = movieDetailShareView.f56291a + (SystemClock.elapsedRealtime() - this.f56296a);
            MovieDetailShareView movieDetailShareView2 = this.f56297b;
            movieDetailShareView2.removeCallbacks(new s(movieDetailShareView2.f56295e));
        }

        public void onResume(u uVar) {
            Intrinsics.h(uVar, "owner");
            e.d(this, uVar);
            this.f56296a = SystemClock.elapsedRealtime();
            if (this.f56297b.f56291a < this.f56297b.f56292b) {
                MovieDetailShareView movieDetailShareView = this.f56297b;
                movieDetailShareView.postDelayed(new t(movieDetailShareView.f56295e), this.f56297b.f56292b - this.f56297b.f56291a);
            }
        }

        public /* synthetic */ void onStart(u uVar) {
            e.e(this, uVar);
        }

        public /* synthetic */ void onStop(u uVar) {
            e.f(this, uVar);
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public MovieDetailShareView(Context context) {
        this(context, (AttributeSet) null);
        Intrinsics.h(context, "context");
    }

    /* access modifiers changed from: private */
    public static final void d(Function0 function0) {
        function0.invoke();
    }

    /* access modifiers changed from: private */
    public static final Unit e(MovieDetailShareView movieDetailShareView) {
        if (movieDetailShareView.f56294d == null) {
            ImageView imageView = new ImageView(movieDetailShareView.getContext());
            imageView.setAlpha(0.0f);
            imageView.setScaleX(0.0f);
            imageView.setScaleY(0.0f);
            imageView.setImageResource(R$mipmap.movie_detail_icon_whatapp);
            movieDetailShareView.addView(imageView, new FrameLayout.LayoutParams(-1, -1));
            movieDetailShareView.f56294d = imageView;
        }
        ViewPropertyAnimator animate = movieDetailShareView.f56293c.animate();
        animate.setDuration(240);
        animate.scaleX(1.1f);
        animate.scaleY(1.1f);
        animate.withEndAction(new r(movieDetailShareView)).start();
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void f(MovieDetailShareView movieDetailShareView) {
        ViewPropertyAnimator animate;
        ViewPropertyAnimator animate2 = movieDetailShareView.f56293c.animate();
        animate2.setDuration(240);
        animate2.scaleX(0.0f);
        animate2.scaleY(0.0f);
        animate2.alpha(0.0f);
        animate2.start();
        ImageView imageView = movieDetailShareView.f56294d;
        if (imageView != null && (animate = imageView.animate()) != null) {
            animate.setDuration(240);
            animate.scaleX(1.0f);
            animate.scaleY(1.0f);
            animate.alpha(1.0f);
            animate.start();
        }
    }

    public final void init(u uVar) {
        Intrinsics.h(uVar, "lifecycleOwner");
        if (x.f50116a.a()) {
            this.f56293c.setImageResource(R$mipmap.movie_share_night);
        } else {
            this.f56293c.setImageResource(R$mipmap.movie_share_light);
        }
        addView(this.f56293c, new FrameLayout.LayoutParams(-1, -1));
        uVar.getLifecycle().a(new a(this));
    }

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        ViewPropertyAnimator animate;
        super.onDetachedFromWindow();
        this.f56293c.animate().cancel();
        ImageView imageView = this.f56294d;
        if (!(imageView == null || (animate = imageView.animate()) == null)) {
            animate.cancel();
        }
        removeCallbacks(new q(this.f56295e));
    }

    public final void setImageResource(int i11) {
        this.f56293c.setImageResource(i11);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public MovieDetailShareView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.h(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public MovieDetailShareView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, 0);
        Intrinsics.h(context, "context");
        this.f56292b = DeviceOrientationRequest.OUTPUT_PERIOD_DEFAULT;
        this.f56293c = new ImageView(getContext());
        this.f56295e = new p(this);
    }
}
