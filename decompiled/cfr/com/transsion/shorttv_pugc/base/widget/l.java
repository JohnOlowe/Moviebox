/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.base.widget;

import android.view.View;
import com.transsion.shorttv_pugc.base.widget.StateView;
import kotlin.jvm.functions.Function0;

public final class l
implements View.OnClickListener {
    public final /* synthetic */ Function0 a;

    public /* synthetic */ l(Function0 function0) {
        this.a = function0;
    }

    public final void onClick(View view) {
        StateView.a(this.a, view);
    }
}

