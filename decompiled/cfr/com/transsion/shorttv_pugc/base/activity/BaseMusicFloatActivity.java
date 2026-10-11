/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.base.activity;

import android.view.MotionEvent;
import com.transsion.shorttv_pugc.base.activity.BaseCommonActivity;
import com.transsion.shorttv_pugc.base.activity.a;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import st.g;

public abstract class BaseMusicFloatActivity
extends BaseCommonActivity {
    private final Lazy c;

    public BaseMusicFloatActivity() {
        Object object = new a();
        this.c = object = LazyKt.b((Function0)object);
    }

    public static /* synthetic */ g R() {
        return BaseMusicFloatActivity.U();
    }

    private static final g U() {
        Object object = ys.a.a.b();
        object = object != null ? object.g() : null;
        return object;
    }

    protected final g T() {
        return (g)this.c.getValue();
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

