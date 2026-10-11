/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subroom.activity;

import android.view.View;
import com.transsion.subroom.activity.NotAvailableActivity;
import kotlin.jvm.internal.Ref$IntRef;

public final class b0
implements View.OnClickListener {
    public final /* synthetic */ Ref$IntRef a;
    public final /* synthetic */ NotAvailableActivity b;

    public /* synthetic */ b0(Ref$IntRef ref$IntRef, NotAvailableActivity notAvailableActivity) {
        this.a = ref$IntRef;
        this.b = notAvailableActivity;
    }

    public final void onClick(View view) {
        Ref$IntRef ref$IntRef = this.a;
        NotAvailableActivity notAvailableActivity = this.b;
        NotAvailableActivity.f0(ref$IntRef, notAvailableActivity, view);
    }
}

