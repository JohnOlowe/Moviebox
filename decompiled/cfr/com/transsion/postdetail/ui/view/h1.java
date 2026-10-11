/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.view;

import android.view.View;
import com.transsion.postdetail.ui.view.PostDetailOperationView;
import kotlin.jvm.functions.Function0;

public final class h1
implements View.OnClickListener {
    public final /* synthetic */ Function0 a;

    public /* synthetic */ h1(Function0 function0) {
        this.a = function0;
    }

    public final void onClick(View view) {
        PostDetailOperationView.o(this.a, view);
    }
}

