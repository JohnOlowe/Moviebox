/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.base.activity;

import android.view.MotionEvent;
import com.transsion.shorttv.base.activity.BaseCommonActivity;
import com.transsion.shorttv.base.activity.c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import qs.j;

public abstract class BaseMusicFloatActivity
extends BaseCommonActivity {
    private final Lazy c;

    public BaseMusicFloatActivity() {
        Object object = new c();
        this.c = object = LazyKt.b((Function0)object);
    }

    public static /* synthetic */ j R() {
        return BaseMusicFloatActivity.U();
    }

    private static final j U() {
        Object object = lr.c.a.c();
        object = object != null ? object.g() : null;
        return object;
    }

    protected final j T() {
        return (j)this.c.getValue();
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        Object object;
        int n8;
        if (motionEvent != null) {
            n8 = motionEvent.getAction();
            object = n8;
        } else {
            n8 = 0;
            object = null;
        }
        if (object != null && (n8 = ((Integer)object).intValue()) == 0 && (object = this.T()) != null) {
            object.c(this, motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}

