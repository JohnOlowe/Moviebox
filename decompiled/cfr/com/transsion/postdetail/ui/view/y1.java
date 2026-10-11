/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.view;

import android.view.View;
import com.transsion.postdetail.ui.view.ShortTvImmVideoItemView;
import kotlin.jvm.internal.Ref$ObjectRef;

public final class y1
implements View.OnClickListener {
    public final /* synthetic */ ShortTvImmVideoItemView a;
    public final /* synthetic */ Ref$ObjectRef b;

    public /* synthetic */ y1(ShortTvImmVideoItemView shortTvImmVideoItemView, Ref$ObjectRef ref$ObjectRef) {
        this.a = shortTvImmVideoItemView;
        this.b = ref$ObjectRef;
    }

    public final void onClick(View view) {
        ShortTvImmVideoItemView shortTvImmVideoItemView = this.a;
        Ref$ObjectRef ref$ObjectRef = this.b;
        ShortTvImmVideoItemView.k(shortTvImmVideoItemView, ref$ObjectRef, view);
    }
}

