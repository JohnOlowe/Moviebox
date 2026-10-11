/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.hashtag;

import android.view.View;
import com.transsion.home.fragment.hashtag.HashTagPageFragment;

public final class c
implements View.OnClickListener {
    public final /* synthetic */ View a;
    public final /* synthetic */ HashTagPageFragment b;

    public /* synthetic */ c(View view, HashTagPageFragment hashTagPageFragment) {
        this.a = view;
        this.b = hashTagPageFragment;
    }

    public final void onClick(View view) {
        View view2 = this.a;
        HashTagPageFragment hashTagPageFragment = this.b;
        HashTagPageFragment.f0(view2, hashTagPageFragment, view);
    }
}

