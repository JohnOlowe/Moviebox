/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.adapter;

import android.view.View;
import com.transsion.publish.adapter.r;
import kotlin.jvm.internal.Ref$ObjectRef;

public final class j
implements View.OnClickListener {
    public final /* synthetic */ r a;
    public final /* synthetic */ Ref$ObjectRef b;

    public /* synthetic */ j(r r8, Ref$ObjectRef ref$ObjectRef) {
        this.a = r8;
        this.b = ref$ObjectRef;
    }

    public final void onClick(View view) {
        r r8 = this.a;
        Ref$ObjectRef ref$ObjectRef = this.b;
        r.i(r8, ref$ObjectRef, view);
    }
}

