/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.layer.local;

import android.view.View;
import com.transsion.postdetail.layer.local.q1$a;
import kotlin.jvm.functions.Function0;

public final class m1
implements View.OnClickListener {
    public final /* synthetic */ View a;
    public final /* synthetic */ Function0 b;

    public /* synthetic */ m1(View view, Function0 function0) {
        this.a = view;
        this.b = function0;
    }

    public final void onClick(View view) {
        View view2 = this.a;
        Function0 function0 = this.b;
        q1$a.b(view2, function0, view);
    }
}

