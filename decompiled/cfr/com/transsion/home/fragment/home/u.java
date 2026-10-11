/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.home;

import android.view.View;
import com.transsion.home.fragment.home.HomeNovelIconBean;
import com.transsion.home.fragment.home.v;

public final class u
implements View.OnClickListener {
    public final /* synthetic */ v a;
    public final /* synthetic */ HomeNovelIconBean b;

    public /* synthetic */ u(v v8, HomeNovelIconBean homeNovelIconBean) {
        this.a = v8;
        this.b = homeNovelIconBean;
    }

    public final void onClick(View view) {
        v v8 = this.a;
        HomeNovelIconBean homeNovelIconBean = this.b;
        v.a(v8, homeNovelIconBean, view);
    }
}

