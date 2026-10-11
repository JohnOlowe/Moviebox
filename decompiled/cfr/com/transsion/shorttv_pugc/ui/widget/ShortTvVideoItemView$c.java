/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.widget;

import android.view.MotionEvent;
import android.view.View;
import android.widget.ProgressBar;
import com.blankj.utilcode.util.a0;
import com.transsion.shorttv_pugc.ShorttvModel$UGCVideo;
import com.transsion.shorttv_pugc.base.pager.PagerLayoutManager;
import com.transsion.shorttv_pugc.base.widget.e$a;
import com.transsion.shorttv_pugc.ui.widget.ShortTvVideoItemView;
import com.transsion.shorttv_pugc.utils.j;
import ct.b;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import lg.a$a;
import ut.c;

public final class ShortTvVideoItemView$c
implements e$a {
    private int a;
    private int b;
    private int c;
    private String d = "";
    private int e;
    final /* synthetic */ ShortTvVideoItemView f;

    ShortTvVideoItemView$c(ShortTvVideoItemView shortTvVideoItemView) {
        int n8;
        this.f = shortTvVideoItemView;
        this.e = n8 = a0.a(1.5f);
    }

    public void a() {
    }

    public void b(float f9, float f10) {
        Object object = this.f;
        int n8 = ShortTvVideoItemView.access$isHorizontalDragging$p((ShortTvVideoItemView)object);
        int n9 = 0;
        if (n8 == 0) {
            object = ShortTvVideoItemView.access$getPagerLayoutManager$p(this.f);
            if (object != null) {
                ((PagerLayoutManager)object).W(false);
            }
            this.a = n8 = ShortTvVideoItemView.access$getViewBinding$p((ShortTvVideoItemView)this.f).r.getProgress();
            object = ShortTvVideoItemView.access$getViewBinding$p((ShortTvVideoItemView)this.f).u;
            Intrinsics.g(object, "seekBar");
            ct.b.d((View)object);
            object = ShortTvVideoItemView.access$getViewBinding$p((ShortTvVideoItemView)this.f).r;
            String string2 = "progressBar";
            Intrinsics.g(object, string2);
            ct.b.b((View)object);
            this.c = n8 = ShortTvVideoItemView.access$getViewBinding$p((ShortTvVideoItemView)this.f).r.getWidth();
            this.b = n8 = ShortTvVideoItemView.access$getViewBinding$p((ShortTvVideoItemView)this.f).r.getMax();
            this.d = object = j.a(n8);
        }
        object = this.f;
        boolean bl = true;
        ShortTvVideoItemView.access$setHorizontalDragging$p((ShortTvVideoItemView)object, bl);
        f10 -= f9;
        int n10 = this.b;
        float f11 = n10;
        f10 *= f11;
        f11 = this.c;
        f10 /= f11;
        n8 = this.a;
        f11 = (float)n8 + f10;
        int n11 = (int)f11;
        if (n11 >= 0) {
            n9 = n11 > n10 ? n10 : n11;
        }
        ShortTvVideoItemView shortTvVideoItemView = this.f;
        long l8 = n9;
        ShortTvVideoItemView.access$updateProgress(shortTvVideoItemView, l8);
    }

    public void c(float f9, float f10) {
    }

    public void d(float f9, float f10) {
    }

    public void e() {
        int n8;
        boolean bl;
        Object object = ShortTvVideoItemView.access$getPagerLayoutManager$p(this.f);
        if (object != null) {
            bl = true;
            ((PagerLayoutManager)object).W(bl);
        }
        if ((n8 = ShortTvVideoItemView.access$isHorizontalDragging$p((ShortTvVideoItemView)(object = this.f))) != 0) {
            object = this.f;
            bl = false;
            ShortTvVideoItemView.access$setHorizontalDragging$p((ShortTvVideoItemView)object, false);
            object = ShortTvVideoItemView.access$getViewBinding$p((ShortTvVideoItemView)this.f).u;
            Intrinsics.g(object, "seekBar");
            ct.b.b((View)object);
            object = ShortTvVideoItemView.access$getViewBinding$p((ShortTvVideoItemView)this.f).r;
            Object object2 = "progressBar";
            Intrinsics.g(object, (String)object2);
            ct.b.d((View)object);
            object = ShortTvVideoItemView.access$getViewBinding$p((ShortTvVideoItemView)this.f).r;
            n8 = ((ProgressBar)object).getProgress();
            long l8 = n8;
            Object object3 = ShortTvVideoItemView.access$getData$p(this.f);
            object3 = object3 != null ? ((ShorttvModel$UGCVideo)object3).getPlayUrl() : null;
            if (object3 != null) {
                object3 = ShortTvVideoItemView.access$getOrPlayer$p(this.f);
                if (object3 != null) {
                    object3.seekTo(l8);
                }
                if ((object = ShortTvVideoItemView.access$getOrPlayer$p(this.f)) != null && (n8 = (int)(object.isPlaying() ? 1 : 0)) == 0 && (object = ShortTvVideoItemView.access$getOrPlayer$p(this.f)) != null) {
                    object.play();
                }
                if ((object = ShortTvVideoItemView.access$getDotLayer$p(this.f)) != null) {
                    ((c)object).h();
                }
            } else {
                object2 = lg.a.a;
                object = this.f;
                object3 = ShortTvVideoItemView.access$getTAG$p((ShortTvVideoItemView)object);
                int n9 = 4;
                String string2 = "\u6570\u636e\u8fd8\u6ca1\u6709\u62c9\u4e0b\u6765\uff0c\u4e0d\u8fdb\u884cseek";
                a$a.f((a$a)object2, (String)object3, string2, false, n9, null);
            }
        }
    }

    public void onDoubleTap(MotionEvent motionEvent) {
        Intrinsics.h(motionEvent, "e");
    }

    public void onLongPress(MotionEvent motionEvent) {
        Intrinsics.h(motionEvent, "e");
    }
}

