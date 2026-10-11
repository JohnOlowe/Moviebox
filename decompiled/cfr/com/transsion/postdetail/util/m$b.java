/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.util;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import com.transsion.postdetail.util.m;
import kotlin.jvm.internal.Intrinsics;

public final class m$b
implements ViewTreeObserver.OnGlobalLayoutListener {
    final /* synthetic */ m a;

    m$b(m m8) {
        this.a = m8;
    }

    public void onGlobalLayout() {
        int n8;
        Object object = m.b(this.a);
        if (object == null) {
            object = m.b(this.a);
            Intrinsics.e(object);
            ((View)object).getViewTreeObserver().removeGlobalOnLayoutListener(this);
            return;
        }
        object = new Rect();
        Object object2 = m.b(this.a);
        Intrinsics.e(object2);
        ((View)object2).getWindowVisibleDisplayFrame((Rect)object);
        int n9 = ((Rect)object).height();
        object2 = this.a;
        int n10 = ((m)object2).c();
        if (n10 == 0) {
            this.a.e(n9);
            return;
        }
        object2 = this.a;
        n10 = ((m)object2).c();
        if (n10 == n9) {
            return;
        }
        object2 = this.a;
        n10 = ((m)object2).c() - n9;
        if (n10 > (n8 = 200)) {
            object2 = m.a(this.a);
            if (object2 != null) {
                object2 = m.a(this.a);
                Intrinsics.e(object2);
                m m8 = this.a;
                n8 = m8.c() - n9;
                object2.b(n8);
            }
            this.a.e(n9);
            return;
        }
        object2 = this.a;
        n10 = ((m)object2).c();
        if ((n10 = n9 - n10) > n8) {
            object2 = m.a(this.a);
            if (object2 != null) {
                object2 = m.a(this.a);
                Intrinsics.e(object2);
                m m9 = this.a;
                n8 = m9.c();
                n8 = n9 - n8;
                object2.a(n8);
            }
            object2 = this.a;
            ((m)object2).e(n9);
        }
    }
}

