/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videofloat.view;

import android.view.ScaleGestureDetector;
import android.view.WindowManager;
import com.transsion.videofloat.bean.FloatPlayType;
import com.transsion.videofloat.view.VideoFloatView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import px.a;
import rx.c;

public final class VideoFloatView$b
implements c {
    final /* synthetic */ VideoFloatView a;

    VideoFloatView$b(VideoFloatView videoFloatView) {
        this.a = videoFloatView;
    }

    public void a() {
        VideoFloatView.access$onSpaceClick(this.a);
    }

    public void b(float f9, float f10) {
        WindowManager.LayoutParams layoutParams = VideoFloatView.access$getWindowLp$p(this.a);
        if (layoutParams != null) {
            WindowManager windowManager;
            VideoFloatView videoFloatView = this.a;
            int n8 = layoutParams.x;
            int n9 = (int)f9;
            layoutParams.x = n8 += n9;
            n9 = layoutParams.y;
            int n10 = (int)f10;
            layoutParams.y = n9 += n10;
            n9 = VideoFloatView.access$getScreenWidth$p(videoFloatView);
            n10 = layoutParams.width;
            n9 -= n10;
            n10 = VideoFloatView.access$getScreenHeight$p(videoFloatView);
            n8 = layoutParams.height;
            n10 -= n8;
            n8 = layoutParams.x;
            if (n9 <= 0) {
                n9 = 0;
                windowManager = null;
                f9 = 0.0f;
            }
            layoutParams.x = n9 = RangesKt.m(n8, 0, n9);
            n9 = layoutParams.y;
            if (n10 <= 0) {
                n10 = 0;
                f10 = 0.0f;
            }
            layoutParams.y = n9 = RangesKt.m(n9, 0, n10);
            windowManager = VideoFloatView.access$getWindowManager$p(videoFloatView);
            windowManager.updateViewLayout(videoFloatView, layoutParams);
        }
    }

    public void onScale(ScaleGestureDetector object) {
        Intrinsics.h(object, "detector");
        WindowManager.LayoutParams layoutParams = VideoFloatView.access$getWindowLp$p(this.a);
        if (layoutParams != null) {
            int n8;
            VideoFloatView videoFloatView = this.a;
            float f9 = layoutParams.width;
            float f10 = ((ScaleGestureDetector)object).getScaleFactor();
            layoutParams.width = n8 = (int)(f9 *= f10);
            int n9 = VideoFloatView.access$getScreenWidth$p(videoFloatView);
            if (n8 > n9) {
                layoutParams.width = n8 = VideoFloatView.access$getScreenWidth$p(videoFloatView);
            }
            if ((n8 = layoutParams.width) < (n9 = VideoFloatView.access$getDefMinWidth$p(videoFloatView))) {
                layoutParams.width = n8 = VideoFloatView.access$getDefMinWidth$p(videoFloatView);
            }
            n8 = layoutParams.width;
            VideoFloatView.access$updateSubtitleSize(videoFloatView, n8);
            object = VideoFloatView.access$getFloatBean$p(videoFloatView);
            if (object != null) {
                object = ((a)object).i();
            } else {
                n8 = 0;
                f10 = 0.0f;
                object = null;
            }
            FloatPlayType floatPlayType = FloatPlayType.SHORT_TV;
            n8 = object == floatPlayType ? layoutParams.width * 16 / 9 : layoutParams.width * 9 / 16;
            layoutParams.height = n8;
            object = VideoFloatView.access$getWindowManager$p(videoFloatView);
            object.updateViewLayout(videoFloatView, layoutParams);
        }
    }
}

