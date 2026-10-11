/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.util;

import android.app.Activity;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import com.transsion.postdetail.util.m$a;
import com.transsion.postdetail.util.m$b;

public final class m {
    private View a;
    private int b;
    private m$a c;
    private final ViewTreeObserver.OnGlobalLayoutListener d;

    public m() {
        m$b m$b = new m$b(this);
        this.d = m$b;
    }

    public static final /* synthetic */ m$a a(m m8) {
        return m8.c;
    }

    public static final /* synthetic */ View b(m m8) {
        return m8.a;
    }

    public final int c() {
        return this.b;
    }

    public final void d(Activity object, m$a object2) {
        this.c = object2;
        object = object != null && (object = ((Activity)object).getWindow()) != null ? ((Window)object).getDecorView() : null;
        this.a = object;
        if (object2 == null) {
            if (object != null && (object = ((View)object).getViewTreeObserver()) != null) {
                object2 = this.d;
                ((ViewTreeObserver)object).removeOnGlobalLayoutListener((ViewTreeObserver.OnGlobalLayoutListener)object2);
            }
        } else if (object != null && (object = ((View)object).getViewTreeObserver()) != null) {
            object2 = this.d;
            ((ViewTreeObserver)object).addOnGlobalLayoutListener((ViewTreeObserver.OnGlobalLayoutListener)object2);
        }
    }

    public final void e(int n8) {
        this.b = n8;
    }
}

