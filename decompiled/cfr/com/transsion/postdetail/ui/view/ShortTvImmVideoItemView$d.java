/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.view;

import android.view.MotionEvent;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import com.blankj.utilcode.util.a0;
import com.transsion.baseui.widget.f$a;
import com.transsion.player.orplayer.g;
import com.transsion.postdetail.ui.view.ShortTvImmVideoItemView;
import com.transsion.postdetail.util.n;
import com.transsion.shorttv.base.pager.PagerLayoutManager;
import java.util.concurrent.atomic.AtomicBoolean;
import jg.c;
import kotlin.jvm.internal.Intrinsics;

public final class ShortTvImmVideoItemView$d
implements f$a {
    private int a;
    private int b;
    private int c;
    private String d = "";
    private int e;
    final /* synthetic */ ShortTvImmVideoItemView f;

    ShortTvImmVideoItemView$d(ShortTvImmVideoItemView shortTvImmVideoItemView) {
        int n8;
        this.f = shortTvImmVideoItemView;
        this.e = n8 = a0.a(1.5f);
    }

    public void a() {
    }

    public void b(float f9, float f10) {
        CharSequence charSequence;
        Object object = this.f;
        int n8 = ShortTvImmVideoItemView.access$isHorizontalDragging$p((ShortTvImmVideoItemView)object);
        int n9 = 0;
        if (n8 == 0) {
            object = ShortTvImmVideoItemView.access$getPagerLayoutManager$p(this.f);
            if (object != null) {
                ((PagerLayoutManager)object).W(false);
            }
            this.a = n8 = ShortTvImmVideoItemView.access$getViewBinding$p((ShortTvImmVideoItemView)this.f).m.getProgress();
            ShortTvImmVideoItemView.access$setContentVisibility(this.f, false);
            object = ShortTvImmVideoItemView.access$getViewBinding$p((ShortTvImmVideoItemView)this.f).t;
            Intrinsics.g(object, "tvProgressDes");
            jg.c.k((View)object);
            object = ShortTvImmVideoItemView.access$getViewBinding$p((ShortTvImmVideoItemView)this.f).o;
            Intrinsics.g(object, "seekBar");
            jg.c.k((View)object);
            object = ShortTvImmVideoItemView.access$getViewBinding$p((ShortTvImmVideoItemView)this.f).m;
            charSequence = "progressBar";
            Intrinsics.g(object, (String)charSequence);
            jg.c.g((View)object);
            this.c = n8 = ShortTvImmVideoItemView.access$getViewBinding$p((ShortTvImmVideoItemView)this.f).m.getWidth();
            this.b = n8 = ShortTvImmVideoItemView.access$getViewBinding$p((ShortTvImmVideoItemView)this.f).m.getMax();
            this.d = object = n.c(n8);
        }
        object = this.f;
        boolean bl = true;
        ShortTvImmVideoItemView.access$setHorizontalDragging$p((ShortTvImmVideoItemView)object, bl);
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
        AppCompatTextView appCompatTextView = ShortTvImmVideoItemView.access$getViewBinding$p((ShortTvImmVideoItemView)this.f).t;
        String string2 = n.c(n9);
        object = this.d;
        charSequence = new StringBuilder();
        ((StringBuilder)charSequence).append(string2);
        ((StringBuilder)charSequence).append(" / ");
        ((StringBuilder)charSequence).append((String)object);
        string2 = ((StringBuilder)charSequence).toString();
        appCompatTextView.setText(string2);
        ShortTvImmVideoItemView.access$getViewBinding$p((ShortTvImmVideoItemView)this.f).m.setProgress(n9);
        ShortTvImmVideoItemView.access$getViewBinding$p((ShortTvImmVideoItemView)this.f).o.setProgress(n9);
    }

    public void c(float f9, float f10) {
    }

    public void d(float f9, float f10) {
    }

    public void e() {
        int n8;
        Object object = ShortTvImmVideoItemView.access$getPagerLayoutManager$p(this.f);
        boolean bl = true;
        if (object != null) {
            ((PagerLayoutManager)object).W(bl);
        }
        if ((n8 = ShortTvImmVideoItemView.access$isHorizontalDragging$p((ShortTvImmVideoItemView)(object = this.f))) != 0) {
            ShortTvImmVideoItemView.access$setHorizontalDragging$p(this.f, false);
            ShortTvImmVideoItemView.access$setContentVisibility(this.f, bl);
            object = ShortTvImmVideoItemView.access$getViewBinding$p((ShortTvImmVideoItemView)this.f).t;
            Intrinsics.g(object, "tvProgressDes");
            jg.c.g((View)object);
            object = ShortTvImmVideoItemView.access$getViewBinding$p((ShortTvImmVideoItemView)this.f).o;
            Intrinsics.g(object, "seekBar");
            jg.c.g((View)object);
            object = ShortTvImmVideoItemView.access$getViewBinding$p((ShortTvImmVideoItemView)this.f).m;
            String string2 = "progressBar";
            Intrinsics.g(object, string2);
            jg.c.k((View)object);
            n8 = ShortTvImmVideoItemView.access$getViewBinding$p((ShortTvImmVideoItemView)this.f).m.getProgress();
            long l8 = n8;
            object = this.f;
            AtomicBoolean atomicBoolean = ShortTvImmVideoItemView.access$isSeekToFinish$p((ShortTvImmVideoItemView)object);
            bl = atomicBoolean.compareAndSet(bl, false);
            if (bl) {
                g g9 = ShortTvImmVideoItemView.access$getOrPlayer$p(this.f);
                if (g9 != null) {
                    g9.seekTo(l8);
                }
                l8 = 0L;
            }
            ShortTvImmVideoItemView.access$setNextSeekTo$p((ShortTvImmVideoItemView)object, l8);
            object = ShortTvImmVideoItemView.access$getOrPlayer$p(this.f);
            if (object != null && (n8 = (int)(object.isPlaying() ? 1 : 0)) == 0 && (object = ShortTvImmVideoItemView.access$getOrPlayer$p(this.f)) != null) {
                object.play();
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

