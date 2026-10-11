/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.view;

import android.view.View;
import com.transsion.postdetail.ui.view.ImmVideoItemView;
import kotlin.jvm.internal.Ref$ObjectRef;

public final class o
implements View.OnClickListener {
    public final /* synthetic */ ImmVideoItemView a;
    public final /* synthetic */ Ref$ObjectRef b;

    public /* synthetic */ o(ImmVideoItemView immVideoItemView, Ref$ObjectRef ref$ObjectRef) {
        this.a = immVideoItemView;
        this.b = ref$ObjectRef;
    }

    public final void onClick(View view) {
        ImmVideoItemView immVideoItemView = this.a;
        Ref$ObjectRef ref$ObjectRef = this.b;
        ImmVideoItemView.p(immVideoItemView, ref$ObjectRef, view);
    }
}

