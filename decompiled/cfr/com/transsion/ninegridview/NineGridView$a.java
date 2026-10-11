/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ninegridview;

import android.content.Context;
import android.view.View;
import com.transsion.ninegridview.NineGridView;
import com.transsion.ninegridview.NineGridViewAdapter;
import java.util.List;

class NineGridView$a
implements View.OnClickListener {
    final /* synthetic */ int a;
    final /* synthetic */ NineGridView b;

    NineGridView$a(NineGridView nineGridView, int n8) {
        this.b = nineGridView;
        this.a = n8;
    }

    public void onClick(View object) {
        object = NineGridView.a(this.b);
        Context context = this.b.getContext();
        NineGridView nineGridView = this.b;
        int n8 = this.a;
        List list2 = NineGridView.a(nineGridView).getImageInfo();
        ((NineGridViewAdapter)object).onImageItemClick(context, nineGridView, n8, list2);
    }
}

