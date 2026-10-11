/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.base.widget;

import android.view.View;
import com.transsion.shorttv.base.widget.NoNetworkBigView;
import kotlin.jvm.functions.Function0;

public final class j
implements View.OnClickListener {
    public final /* synthetic */ Function0 a;

    public /* synthetic */ j(Function0 function0) {
        this.a = function0;
    }

    public final void onClick(View view) {
        NoNetworkBigView.i(this.a, view);
    }
}

