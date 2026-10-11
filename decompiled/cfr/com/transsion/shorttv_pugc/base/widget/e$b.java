/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.base.widget;

import android.view.GestureDetector;
import android.view.MotionEvent;
import com.transsion.shorttv_pugc.base.widget.e;
import com.transsion.shorttv_pugc.base.widget.e$a;
import kotlin.jvm.internal.Intrinsics;

public final class e$b
implements GestureDetector.OnDoubleTapListener {
    final /* synthetic */ e a;

    e$b(e e9) {
        this.a = e9;
    }

    public boolean onDoubleTap(MotionEvent motionEvent) {
        Intrinsics.h(motionEvent, "e");
        e$a e$a = e.b(this.a);
        if (e$a != null) {
            e$a.onDoubleTap(motionEvent);
        }
        return false;
    }

    public boolean onDoubleTapEvent(MotionEvent motionEvent) {
        Intrinsics.h(motionEvent, "e");
        return false;
    }

    public boolean onSingleTapConfirmed(MotionEvent object) {
        String string2 = "e";
        Intrinsics.h(object, string2);
        object = e.b(this.a);
        if (object != null) {
            object.a();
        }
        return false;
    }
}

