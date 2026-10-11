/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.view;

import ak.x;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.t;
import androidx.lifecycle.u;
import com.transsion.moviedetail.R$mipmap;
import com.transsion.moviedetail.view.MovieDetailShareView$a;
import com.transsion.moviedetail.view.p;
import com.transsion.moviedetail.view.q;
import com.transsion.moviedetail.view.r;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

public final class MovieDetailShareView
extends FrameLayout {
    private long a;
    private final long b;
    private final ImageView c;
    private ImageView d;
    private final Function0 e;

    public MovieDetailShareView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null);
    }

    public MovieDetailShareView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0);
    }

    public MovieDetailShareView(Context object, AttributeSet object2, int n8) {
        Intrinsics.h(object, "context");
        super((Context)object, (AttributeSet)object2, 0);
        this.b = 20000L;
        object2 = this.getContext();
        this.c = object = new ImageView((Context)object2);
        this.e = object = new p(this);
    }

    public static /* synthetic */ void a(Function0 function0) {
        MovieDetailShareView.d(function0);
    }

    public static final /* synthetic */ long access$getMAX_SHOW_TIME$p(MovieDetailShareView movieDetailShareView) {
        return movieDetailShareView.b;
    }

    public static final /* synthetic */ long access$getShowTime$p(MovieDetailShareView movieDetailShareView) {
        return movieDetailShareView.a;
    }

    public static final /* synthetic */ Function0 access$getShowWhatAppIconRunnable$p(MovieDetailShareView movieDetailShareView) {
        return movieDetailShareView.e;
    }

    public static final /* synthetic */ void access$setShowTime$p(MovieDetailShareView movieDetailShareView, long l8) {
        movieDetailShareView.a = l8;
    }

    public static /* synthetic */ Unit b(MovieDetailShareView movieDetailShareView) {
        return MovieDetailShareView.e(movieDetailShareView);
    }

    public static /* synthetic */ void c(MovieDetailShareView movieDetailShareView) {
        MovieDetailShareView.f(movieDetailShareView);
    }

    private static final void d(Function0 function0) {
        function0.invoke();
    }

    private static final Unit e(MovieDetailShareView movieDetailShareView) {
        float f9;
        Object object;
        Object object2 = movieDetailShareView.d;
        if (object2 == null) {
            object = movieDetailShareView.getContext();
            object2 = new ImageView((Context)object);
            f9 = 0.0f;
            ((View)object2).setAlpha(0.0f);
            ((View)object2).setScaleX(0.0f);
            ((View)object2).setScaleY(0.0f);
            int n8 = R$mipmap.movie_detail_icon_whatapp;
            ((ImageView)object2).setImageResource(n8);
            int n9 = -1;
            object = new FrameLayout.LayoutParams(n9, n9);
            movieDetailShareView.addView((View)object2, (ViewGroup.LayoutParams)object);
            movieDetailShareView.d = object2;
        }
        object2 = movieDetailShareView.c.animate();
        ((ViewPropertyAnimator)object2).setDuration(240L);
        f9 = 1.1f;
        ((ViewPropertyAnimator)object2).scaleX(f9);
        ((ViewPropertyAnimator)object2).scaleY(f9);
        object = new r(movieDetailShareView);
        ((ViewPropertyAnimator)object2).withEndAction((Runnable)object).start();
        return Unit.a;
    }

    private static final void f(MovieDetailShareView object) {
        ViewPropertyAnimator viewPropertyAnimator = ((MovieDetailShareView)object).c.animate();
        long l8 = 240L;
        viewPropertyAnimator.setDuration(l8);
        viewPropertyAnimator.scaleX(0.0f);
        viewPropertyAnimator.scaleY(0.0f);
        viewPropertyAnimator.alpha(0.0f);
        viewPropertyAnimator.start();
        object = ((MovieDetailShareView)object).d;
        if (object != null && (object = ((View)object).animate()) != null) {
            ((ViewPropertyAnimator)object).setDuration(l8);
            float f9 = 1.0f;
            ((ViewPropertyAnimator)object).scaleX(f9);
            ((ViewPropertyAnimator)object).scaleY(f9);
            ((ViewPropertyAnimator)object).alpha(f9);
            ((ViewPropertyAnimator)object).start();
        }
    }

    public final void init(u object) {
        Intrinsics.h(object, "lifecycleOwner");
        Object object2 = x.a;
        boolean bl = ((x)object2).a();
        if (bl) {
            object2 = this.c;
            int n8 = R$mipmap.movie_share_night;
            ((ImageView)object2).setImageResource(n8);
        } else {
            object2 = this.c;
            int n9 = R$mipmap.movie_share_light;
            ((ImageView)object2).setImageResource(n9);
        }
        object2 = this.c;
        int n10 = -1;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(n10, n10);
        this.addView((View)object2, layoutParams);
        object = object.getLifecycle();
        object2 = new MovieDetailShareView$a(this);
        ((Lifecycle)object).a((t)object2);
    }

    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.c.animate().cancel();
        Object object = this.d;
        if (object != null && (object = ((View)object).animate()) != null) {
            ((ViewPropertyAnimator)object).cancel();
        }
        object = this.e;
        q q8 = new q((Function0)object);
        this.removeCallbacks(q8);
    }

    public final void setImageResource(int n8) {
        this.c.setImageResource(n8);
    }
}

