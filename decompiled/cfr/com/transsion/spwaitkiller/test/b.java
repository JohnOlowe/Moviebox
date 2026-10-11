/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.spwaitkiller.test;

import android.view.View;
import com.transsion.spwaitkiller.test.TestSpWaitActivity;

public final class b
implements View.OnClickListener {
    public final /* synthetic */ TestSpWaitActivity a;

    public /* synthetic */ b(TestSpWaitActivity testSpWaitActivity) {
        this.a = testSpWaitActivity;
    }

    public final void onClick(View view) {
        TestSpWaitActivity.U(this.a, view);
    }
}

