/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.view.operation;

import android.view.MotionEvent;
import android.view.View;
import com.transsion.publish.view.operation.OperationVerticalBarView;

public final class OperationVerticalBarView$b
implements View.OnTouchListener {
    final /* synthetic */ OperationVerticalBarView a;

    OperationVerticalBarView$b(OperationVerticalBarView operationVerticalBarView) {
        this.a = operationVerticalBarView;
    }

    public boolean onTouch(View view, MotionEvent motionEvent) {
        return this.a.onTouchEvents(motionEvent);
    }
}

