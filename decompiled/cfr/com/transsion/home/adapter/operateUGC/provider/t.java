/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.operateUGC.provider;

import android.view.View;
import com.transsion.home.adapter.operateUGC.provider.s$a;
import com.transsion.home.adapter.operateUGC.provider.s$b;
import com.transsion.ugcvideodetail.api.bean.UGCContent;

public final class t
implements View.OnClickListener {
    public final /* synthetic */ UGCContent a;
    public final /* synthetic */ s$b b;
    public final /* synthetic */ s$a c;
    public final /* synthetic */ int d;

    public /* synthetic */ t(UGCContent uGCContent, s$b s$b, s$a s$a, int n8) {
        this.a = uGCContent;
        this.b = s$b;
        this.c = s$a;
        this.d = n8;
    }

    public final void onClick(View view) {
        UGCContent uGCContent = this.a;
        s$b s$b = this.b;
        s$a s$a = this.c;
        int n8 = this.d;
        s$b.B1(uGCContent, s$b, s$a, n8, view);
    }
}

