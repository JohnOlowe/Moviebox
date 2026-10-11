/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.view;

import android.view.View;
import com.transsion.postdetail.ui.view.ImmSpeedView;

public final class b
implements View.OnClickListener {
    public final /* synthetic */ ImmSpeedView a;

    public /* synthetic */ b(ImmSpeedView immSpeedView) {
        this.a = immSpeedView;
    }

    public final void onClick(View view) {
        ImmSpeedView.b(this.a, view);
    }
}

