/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ninegridview;

import android.view.View;
import com.transsion.ninegridview.NineGridViewNew;

public final class b
implements View.OnClickListener {
    public final /* synthetic */ NineGridViewNew a;
    public final /* synthetic */ int b;

    public /* synthetic */ b(NineGridViewNew nineGridViewNew, int n8) {
        this.a = nineGridViewNew;
        this.b = n8;
    }

    public final void onClick(View view) {
        NineGridViewNew nineGridViewNew = this.a;
        int n8 = this.b;
        NineGridViewNew.a(nineGridViewNew, n8, view);
    }
}

