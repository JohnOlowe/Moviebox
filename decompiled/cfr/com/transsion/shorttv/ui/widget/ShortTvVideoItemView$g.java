/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.widget;

import android.view.MotionEvent;
import android.view.View;
import com.blankj.utilcode.util.a0;
import com.transsion.shorttv.base.pager.PagerLayoutManager;
import com.transsion.shorttv.base.widget.e$a;
import com.transsion.shorttv.ui.widget.ShortTvVideoItemView;
import com.transsion.shorttv.utils.m;
import js.e;
import js.l;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import lg.a$a;
import yr.b;

public final class ShortTvVideoItemView$g
implements e$a {
    private int a;
    private int b;
    private int c;
    private String d = "";
    private int e;
    final /* synthetic */ ShortTvVideoItemView f;

    ShortTvVideoItemView$g(ShortTvVideoItemView shortTvVideoItemView) {
        int n8;
        this.f = shortTvVideoItemView;
        this.e = n8 = a0.a(1.5f);
    }

    public void a() {
    }

    public void b(float f9, float f10) {
        CharSequence charSequence;
        Object object = this.f;
        int n8 = ShortTvVideoItemView.access$isHorizontalDragging$p((ShortTvVideoItemView)object);
        int n9 = 0;
        if (n8 == 0) {
            object = ShortTvVideoItemView.access$getPagerLayoutManager$p(this.f);
            if (object != null) {
                ((PagerLayoutManager)object).W(false);
            }
            this.a = n8 = ShortTvVideoItemView.access$getViewBinding$p((ShortTvVideoItemView)this.f).s.getProgress();
            object = ShortTvVideoItemView.access$getViewBinding$p((ShortTvVideoItemView)this.f).C;
            Intrinsics.g(object, "tvProgressDes");
            yr.b.e((View)object);
            object = ShortTvVideoItemView.access$getViewBinding$p((ShortTvVideoItemView)this.f).u;
            Intrinsics.g(object, "seekBar");
            yr.b.e((View)object);
            object = ShortTvVideoItemView.access$getViewBinding$p((ShortTvVideoItemView)this.f).s;
            charSequence = "progressBar";
            Intrinsics.g(object, (String)charSequence);
            yr.b.b((View)object);
            this.c = n8 = ShortTvVideoItemView.access$getViewBinding$p((ShortTvVideoItemView)this.f).s.getWidth();
            this.b = n8 = ShortTvVideoItemView.access$getViewBinding$p((ShortTvVideoItemView)this.f).s.getMax();
            this.d = object = m.a(n8);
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
        View view = ShortTvVideoItemView.access$getViewBinding$p((ShortTvVideoItemView)this.f).C;
        String string2 = m.a(n9);
        object = this.d;
        charSequence = new StringBuilder();
        ((StringBuilder)charSequence).append(string2);
        ((StringBuilder)charSequence).append(" / ");
        ((StringBuilder)charSequence).append((String)object);
        string2 = ((StringBuilder)charSequence).toString();
        view.setText(string2);
        view = this.f;
        long l8 = n9;
        ShortTvVideoItemView.access$updateProgress((ShortTvVideoItemView)view, l8);
    }

    public void c(float f9, float f10) {
    }

    public void d(float f9, float f10) {
    }

    public void e() {
        int n8;
        Object object = ShortTvVideoItemView.access$getPagerLayoutManager$p(this.f);
        int n9 = 1;
        if (object != null) {
            ((PagerLayoutManager)object).W(n9 != 0);
        }
        if ((n8 = ShortTvVideoItemView.access$isHorizontalDragging$p((ShortTvVideoItemView)(object = this.f))) != 0) {
            ShortTvVideoItemView.access$setHorizontalDragging$p(this.f, false);
            object = ShortTvVideoItemView.access$getViewBinding$p((ShortTvVideoItemView)this.f).C;
            Intrinsics.g(object, "tvProgressDes");
            yr.b.b((View)object);
            object = ShortTvVideoItemView.access$getViewBinding$p((ShortTvVideoItemView)this.f).u;
            Intrinsics.g(object, "seekBar");
            yr.b.b((View)object);
            object = ShortTvVideoItemView.access$getViewBinding$p((ShortTvVideoItemView)this.f).s;
            String string2 = "progressBar";
            Intrinsics.g(object, string2);
            yr.b.e((View)object);
            n8 = ShortTvVideoItemView.access$getViewBinding$p((ShortTvVideoItemView)this.f).s.getProgress();
            long l8 = n8;
            object = ShortTvVideoItemView.access$getData$p(this.f);
            if (object != null && (n8 = (int)(l.a((e)object) ? 1 : 0)) == n9) {
                object = ShortTvVideoItemView.access$getOrPlayer$p(this.f);
                if (object != null) {
                    object.seekTo(l8);
                }
                if ((object = ShortTvVideoItemView.access$getOrPlayer$p(this.f)) != null && (n8 = (int)(object.isPlaying() ? 1 : 0)) == 0) {
                    object = this.f;
                    ShortTvVideoItemView.access$playVideo((ShortTvVideoItemView)object);
                }
            } else {
                a$a a$a = lg.a.a;
                object = this.f;
                string2 = ShortTvVideoItemView.access$getTAG$p((ShortTvVideoItemView)object);
                int n10 = 4;
                String string3 = "\u6570\u636e\u8fd8\u6ca1\u6709\u62c9\u4e0b\u6765\uff0c\u4e0d\u8fdb\u884cseek";
                a$a.f(a$a, string2, string3, false, n10, null);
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

