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
import com.transsion.postdetail.ui.view.ImmVideoItemView;
import com.transsion.postdetail.util.n;
import com.transsion.shorttv.base.pager.PagerLayoutManager;
import java.util.concurrent.atomic.AtomicBoolean;
import jg.c;
import kotlin.jvm.internal.Intrinsics;

public final class ImmVideoItemView$d
implements f$a {
    private int a;
    private int b;
    private int c;
    private String d = "";
    private int e;
    final /* synthetic */ ImmVideoItemView f;

    ImmVideoItemView$d(ImmVideoItemView immVideoItemView) {
        int n8;
        this.f = immVideoItemView;
        this.e = n8 = a0.a(1.5f);
    }

    public void a() {
    }

    public void b(float f9, float f10) {
        CharSequence charSequence;
        Object object = this.f;
        int n8 = ImmVideoItemView.access$isHorizontalDragging$p((ImmVideoItemView)object);
        int n9 = 0;
        if (n8 == 0) {
            object = ImmVideoItemView.access$getPagerLayoutManager$p(this.f);
            if (object != null) {
                ((PagerLayoutManager)object).W(false);
            }
            this.a = n8 = ImmVideoItemView.access$getViewBinding$p((ImmVideoItemView)this.f).u.getProgress();
            ImmVideoItemView.access$setContentVisibility(this.f, false);
            object = ImmVideoItemView.access$getViewBinding$p((ImmVideoItemView)this.f).D;
            Intrinsics.g(object, "tvProgressDes");
            jg.c.k((View)object);
            object = ImmVideoItemView.access$getViewBinding$p((ImmVideoItemView)this.f).w;
            Intrinsics.g(object, "seekBar");
            jg.c.k((View)object);
            object = ImmVideoItemView.access$getViewBinding$p((ImmVideoItemView)this.f).u;
            charSequence = "progressBar";
            Intrinsics.g(object, (String)charSequence);
            jg.c.g((View)object);
            this.c = n8 = ImmVideoItemView.access$getViewBinding$p((ImmVideoItemView)this.f).u.getWidth();
            this.b = n8 = ImmVideoItemView.access$getViewBinding$p((ImmVideoItemView)this.f).u.getMax();
            this.d = object = n.c(n8);
        }
        object = this.f;
        boolean bl = true;
        ImmVideoItemView.access$setHorizontalDragging$p((ImmVideoItemView)object, bl);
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
        AppCompatTextView appCompatTextView = ImmVideoItemView.access$getViewBinding$p((ImmVideoItemView)this.f).D;
        String string2 = n.c(n9);
        object = this.d;
        charSequence = new StringBuilder();
        ((StringBuilder)charSequence).append(string2);
        ((StringBuilder)charSequence).append(" / ");
        ((StringBuilder)charSequence).append((String)object);
        string2 = ((StringBuilder)charSequence).toString();
        appCompatTextView.setText(string2);
        ImmVideoItemView.access$getViewBinding$p((ImmVideoItemView)this.f).u.setProgress(n9);
        ImmVideoItemView.access$getViewBinding$p((ImmVideoItemView)this.f).w.setProgress(n9);
    }

    public void c(float f9, float f10) {
    }

    public void d(float f9, float f10) {
    }

    public void e() {
        int n8;
        Object object = ImmVideoItemView.access$getPagerLayoutManager$p(this.f);
        boolean bl = true;
        if (object != null) {
            ((PagerLayoutManager)object).W(bl);
        }
        if ((n8 = ImmVideoItemView.access$isHorizontalDragging$p((ImmVideoItemView)(object = this.f))) != 0) {
            ImmVideoItemView.access$setHorizontalDragging$p(this.f, false);
            ImmVideoItemView.access$setContentVisibility(this.f, bl);
            object = ImmVideoItemView.access$getViewBinding$p((ImmVideoItemView)this.f).D;
            Intrinsics.g(object, "tvProgressDes");
            jg.c.g((View)object);
            object = ImmVideoItemView.access$getViewBinding$p((ImmVideoItemView)this.f).w;
            Intrinsics.g(object, "seekBar");
            jg.c.g((View)object);
            object = ImmVideoItemView.access$getViewBinding$p((ImmVideoItemView)this.f).u;
            String string2 = "progressBar";
            Intrinsics.g(object, string2);
            jg.c.k((View)object);
            n8 = ImmVideoItemView.access$getViewBinding$p((ImmVideoItemView)this.f).u.getProgress();
            long l8 = n8;
            object = this.f;
            AtomicBoolean atomicBoolean = ImmVideoItemView.access$isSeekToFinish$p((ImmVideoItemView)object);
            bl = atomicBoolean.compareAndSet(bl, false);
            if (bl) {
                g g9 = ImmVideoItemView.access$getOrPlayer$p(this.f);
                if (g9 != null) {
                    g9.seekTo(l8);
                }
                l8 = 0L;
            }
            ImmVideoItemView.access$setNextSeekTo$p((ImmVideoItemView)object, l8);
            object = ImmVideoItemView.access$getOrPlayer$p(this.f);
            if (object != null && (n8 = (int)(object.isPlaying() ? 1 : 0)) == 0 && (object = ImmVideoItemView.access$getOrPlayer$p(this.f)) != null) {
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

