/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.layer.local;

import android.view.View;
import com.transsion.postdetail.layer.local.u0;
import com.transsion.postdetail.ui.fragment.LocalVideoDetailFragment;

public final class l0
implements View.OnClickListener {
    public final /* synthetic */ u0 a;
    public final /* synthetic */ String b;
    public final /* synthetic */ LocalVideoDetailFragment c;

    public /* synthetic */ l0(u0 u02, String string2, LocalVideoDetailFragment localVideoDetailFragment) {
        this.a = u02;
        this.b = string2;
        this.c = localVideoDetailFragment;
    }

    public final void onClick(View view) {
        u0 u02 = this.a;
        String string2 = this.b;
        LocalVideoDetailFragment localVideoDetailFragment = this.c;
        u0.u3(u02, string2, localVideoDetailFragment, view);
    }
}

