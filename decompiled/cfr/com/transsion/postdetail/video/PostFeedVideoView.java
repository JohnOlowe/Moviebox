/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.video;

import android.content.Context;
import android.util.AttributeSet;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import com.noober.background.view.BLImageView;
import com.noober.background.view.BLTextView;
import com.transsion.baseui.util.TimeUtilKt;
import com.transsion.player.ui.ORPlayerView;
import com.transsion.postdetail.R$layout;
import dp.f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import so.t0;

public final class PostFeedVideoView
extends FrameLayout {
    private final t0 a;
    private final ORPlayerView b;
    private Function1 c;
    private Function0 d;

    public PostFeedVideoView(Context object) {
        Intrinsics.h(object, "context");
        super((Context)object);
        object = this.getContext();
        int n8 = R$layout.view_post_feed_video;
        View.inflate((Context)object, n8, this);
        object = t0.a(this);
        Intrinsics.g(object, "bind(...)");
        this.a = object;
        Object object2 = this.getContext();
        Intrinsics.g(object2, "getContext(...)");
        Object object3 = new ORPlayerView((Context)object2);
        this.b = object3;
        int n9 = -1;
        object2 = new FrameLayout.LayoutParams(n9, n9);
        this.addView((View)object3, 0, (ViewGroup.LayoutParams)object2);
        object = ((t0)object).e;
        object3 = new f(this);
        ((View)object).setOnClickListener((View.OnClickListener)object3);
    }

    public PostFeedVideoView(Context object, AttributeSet object2) {
        Intrinsics.h(object, "context");
        super((Context)object, (AttributeSet)object2);
        object = this.getContext();
        int n8 = R$layout.view_post_feed_video;
        View.inflate((Context)object, n8, this);
        object = t0.a(this);
        Intrinsics.g(object, "bind(...)");
        this.a = object;
        Object object3 = this.getContext();
        Intrinsics.g(object3, "getContext(...)");
        this.b = object2 = new ORPlayerView((Context)object3);
        int n9 = -1;
        object3 = new FrameLayout.LayoutParams(n9, n9);
        this.addView((View)object2, 0, (ViewGroup.LayoutParams)object3);
        object = ((t0)object).e;
        object2 = new f(this);
        ((View)object).setOnClickListener((View.OnClickListener)object2);
    }

    public PostFeedVideoView(Context object, AttributeSet object2, int n8) {
        Intrinsics.h(object, "context");
        super((Context)object, (AttributeSet)object2, n8);
        object = this.getContext();
        int n9 = R$layout.view_post_feed_video;
        View.inflate((Context)object, n9, this);
        object = t0.a(this);
        Intrinsics.g(object, "bind(...)");
        this.a = object;
        Object object3 = this.getContext();
        Intrinsics.g(object3, "getContext(...)");
        this.b = object2 = new ORPlayerView((Context)object3);
        int n10 = -1;
        object3 = new FrameLayout.LayoutParams(n10, n10);
        this.addView((View)object2, 0, (ViewGroup.LayoutParams)object3);
        object = ((t0)object).e;
        object2 = new f(this);
        ((View)object).setOnClickListener((View.OnClickListener)object2);
    }

    public static /* synthetic */ void a(PostFeedVideoView postFeedVideoView, View view) {
        PostFeedVideoView.b(postFeedVideoView, view);
    }

    private static final void b(PostFeedVideoView object, View object2) {
        object2 = ((PostFeedVideoView)object).a.b;
        boolean bl = ((View)object2).isSelected();
        BLImageView bLImageView = ((PostFeedVideoView)object).a.b;
        boolean bl2 = bl ^ true;
        ((View)bLImageView).setSelected(bl2);
        object = ((PostFeedVideoView)object).c;
        if (object != null) {
            object2 = bl;
            object.invoke(object2);
        }
    }

    private final void setCountdown(int n8) {
        Object object = this.a.c;
        int n9 = ((ProgressBar)object).getMax() - n8;
        if (n9 > 0) {
            BLTextView bLTextView = this.a.d;
            long l8 = n9;
            object = TimeUtilKt.g(l8);
            bLTextView.setText((CharSequence)object);
        }
    }

    public final SurfaceView getSurfaceView() {
        return this.b.getSurface();
    }

    public final void removePlayer() {
        Function0 function0 = this.d;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void setDurationTime(long l8) {
        BLTextView bLTextView = this.a.d;
        String string2 = TimeUtilKt.g(l8);
        bLTextView.setText(string2);
    }

    public final void setMuteClickCallback(Function1 function1) {
        Intrinsics.h(function1, "callback");
        this.c = function1;
    }

    public final void setProgress(int n8) {
        this.a.c.setProgress(n8);
        this.setCountdown(n8);
    }

    public final void setProgressMax(int n8) {
        this.a.c.setMax(n8);
    }

    public final void setRemovePlayerCallback(Function0 function0) {
        Intrinsics.h(function0, "callback");
        this.d = function0;
    }

    public final void updateMute(boolean bl) {
        BLImageView bLImageView = this.a.b;
        ((View)bLImageView).setSelected(bl ^= true);
    }
}

