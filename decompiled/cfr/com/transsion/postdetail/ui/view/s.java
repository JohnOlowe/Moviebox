/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.view;

import android.view.View;
import com.transsion.postdetail.ui.view.ImmVideoNoNetworkView;
import kotlin.jvm.functions.Function0;

public final class s
implements View.OnClickListener {
    public final /* synthetic */ ImmVideoNoNetworkView a;
    public final /* synthetic */ Function0 b;

    public /* synthetic */ s(ImmVideoNoNetworkView immVideoNoNetworkView, Function0 function0) {
        this.a = immVideoNoNetworkView;
        this.b = function0;
    }

    public final void onClick(View view) {
        ImmVideoNoNetworkView immVideoNoNetworkView = this.a;
        Function0 function0 = this.b;
        ImmVideoNoNetworkView.i(immVideoNoNetworkView, function0, view);
    }
}

