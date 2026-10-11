/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.hepler;

import android.view.View;
import com.transsion.play.detail.widget.PlayDetailResTabTitleView;
import com.transsion.ugcvideodetail.hepler.e;
import com.transsion.ugcvideodetail.hepler.e$b;

public final class f
implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ e b;
    public final /* synthetic */ PlayDetailResTabTitleView c;
    public final /* synthetic */ e$b d;

    public /* synthetic */ f(int n8, e e9, PlayDetailResTabTitleView playDetailResTabTitleView, e$b e$b) {
        this.a = n8;
        this.b = e9;
        this.c = playDetailResTabTitleView;
        this.d = e$b;
    }

    public final void onClick(View view) {
        int n8 = this.a;
        e e9 = this.b;
        PlayDetailResTabTitleView playDetailResTabTitleView = this.c;
        e$b e$b = this.d;
        e$b.i(n8, e9, playDetailResTabTitleView, e$b, view);
    }
}

