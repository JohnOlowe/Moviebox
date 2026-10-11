/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.tvlink;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import com.tn.lib.view.StateView;
import com.transsion.baseui.fragment.BaseFragment;
import fw.o0;
import kotlin.jvm.internal.Intrinsics;

public final class TvDownloadWebEmptyFragment
extends BaseFragment {
    public o0 a0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = o0.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public void initView(View object, Bundle object2) {
        StateView stateView;
        object2 = "view";
        Intrinsics.h(object, (String)object2);
        object = (o0)this.getMViewBinding();
        if (object != null && (stateView = ((o0)object).b) != null) {
            int n8 = 16;
            int n9 = 2;
            int n10 = 2;
            String string2 = "";
            StateView.showData$default(stateView, n9, n10, false, string2, null, n8, null);
        }
    }

    public void lazyLoadData() {
    }
}

