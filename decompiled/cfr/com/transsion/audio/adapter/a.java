/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.audio.adapter;

import android.view.View;
import com.transsion.audio.adapter.c;
import com.transsion.baselib.db.audio.AudioBean;

public final class a
implements View.OnClickListener {
    public final /* synthetic */ c a;
    public final /* synthetic */ AudioBean b;

    public /* synthetic */ a(c c9, AudioBean audioBean) {
        this.a = c9;
        this.b = audioBean;
    }

    public final void onClick(View view) {
        c c9 = this.a;
        AudioBean audioBean = this.b;
        c.C1(c9, audioBean, view);
    }
}

