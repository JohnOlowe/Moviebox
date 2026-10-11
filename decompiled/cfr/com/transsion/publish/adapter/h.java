/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.adapter;

import android.view.View;
import com.transsion.publish.adapter.r;
import kotlin.jvm.internal.Ref$ObjectRef;

public final class h
implements View.OnClickListener {
    public final /* synthetic */ r a;
    public final /* synthetic */ Ref$ObjectRef b;
    public final /* synthetic */ Ref$ObjectRef c;

    public /* synthetic */ h(r r8, Ref$ObjectRef ref$ObjectRef, Ref$ObjectRef ref$ObjectRef2) {
        this.a = r8;
        this.b = ref$ObjectRef;
        this.c = ref$ObjectRef2;
    }

    public final void onClick(View view) {
        r r8 = this.a;
        Ref$ObjectRef ref$ObjectRef = this.b;
        Ref$ObjectRef ref$ObjectRef2 = this.c;
        r.k(r8, ref$ObjectRef, ref$ObjectRef2, view);
    }
}

