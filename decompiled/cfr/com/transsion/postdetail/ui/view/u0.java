/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.view;

import android.view.View;
import com.transsion.postdetail.ui.view.PostBaseItemView;
import kotlin.jvm.functions.Function0;

public final class u0
implements View.OnClickListener {
    public final /* synthetic */ Function0 a;

    public /* synthetic */ u0(Function0 function0) {
        this.a = function0;
    }

    public final void onClick(View view) {
        PostBaseItemView.A(this.a, view);
    }
}

