/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.view;

import android.view.View;
import com.transsion.postdetail.ui.view.ImmVideoItemView;

public final class n
implements View.OnClickListener {
    public final /* synthetic */ ImmVideoItemView a;
    public final /* synthetic */ String b;

    public /* synthetic */ n(ImmVideoItemView immVideoItemView, String string2) {
        this.a = immVideoItemView;
        this.b = string2;
    }

    public final void onClick(View view) {
        ImmVideoItemView immVideoItemView = this.a;
        String string2 = this.b;
        ImmVideoItemView.o(immVideoItemView, string2, view);
    }
}

