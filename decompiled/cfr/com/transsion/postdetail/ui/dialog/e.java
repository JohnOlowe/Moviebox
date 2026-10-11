/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.dialog;

import android.view.View;
import com.transsion.postdetail.bean.NegativeFeedbackAction;
import com.transsion.postdetail.ui.dialog.h;

public final class e
implements View.OnClickListener {
    public final /* synthetic */ h a;
    public final /* synthetic */ int b;
    public final /* synthetic */ NegativeFeedbackAction c;

    public /* synthetic */ e(h h9, int n8, NegativeFeedbackAction negativeFeedbackAction) {
        this.a = h9;
        this.b = n8;
        this.c = negativeFeedbackAction;
    }

    public final void onClick(View view) {
        h h9 = this.a;
        int n8 = this.b;
        NegativeFeedbackAction negativeFeedbackAction = this.c;
        h.g(h9, n8, negativeFeedbackAction, view);
    }
}

