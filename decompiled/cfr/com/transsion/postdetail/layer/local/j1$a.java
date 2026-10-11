/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.layer.local;

import android.animation.Animator;
import android.view.View;
import android.widget.TextView;
import com.transsion.postdetail.layer.local.j1;
import jg.c;
import kotlin.jvm.internal.Intrinsics;

public final class j1$a
implements Animator.AnimatorListener {
    final /* synthetic */ j1 a;
    final /* synthetic */ TextView b;
    final /* synthetic */ String c;

    j1$a(j1 j12, TextView textView, String string2) {
        this.a = j12;
        this.b = textView;
        this.c = string2;
    }

    public void onAnimationCancel(Animator animator2) {
        Intrinsics.h(animator2, "animation");
    }

    public void onAnimationEnd(Animator animator2) {
        Intrinsics.h(animator2, "animation");
    }

    public void onAnimationRepeat(Animator animator2) {
        Intrinsics.h(animator2, "animation");
    }

    public void onAnimationStart(Animator object) {
        String string2 = "animation";
        Intrinsics.h(object, string2);
        object = this.a;
        long l8 = System.currentTimeMillis();
        j1.c((j1)object, l8);
        object = this.b;
        if (object != null) {
            jg.c.k((View)object);
        }
        if ((object = this.b) != null) {
            string2 = this.c;
            ((TextView)object).setText(string2);
        }
    }
}

