/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import androidx.activity.u;
import com.transsion.postdetail.layer.a;
import com.transsion.postdetail.layer.listener.LayerFlag;
import com.transsion.postdetail.ui.fragment.LocalVideoDetailFragment;
import lg.a$a;

public final class LocalVideoDetailFragment$f
extends u {
    final /* synthetic */ LocalVideoDetailFragment a;

    LocalVideoDetailFragment$f(LocalVideoDetailFragment localVideoDetailFragment) {
        this.a = localVideoDetailFragment;
        super(true);
    }

    public void handleOnBackPressed() {
        Object object = lg.a.a;
        Object object2 = LocalVideoDetailFragment.e1(this.a);
        a$a.f((a$a)object, object2, "----------handleOnBackPressed", false, 4, null);
        object = LocalVideoDetailFragment.U0(this.a);
        object2 = LayerFlag.BACK_PRESSED;
        Object[] objectArray = new Object[]{};
        ((a)object).h((LayerFlag)((Object)object2), objectArray);
    }
}

