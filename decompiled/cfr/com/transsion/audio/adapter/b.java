/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.audio.adapter;

import android.view.View;
import android.widget.ImageView;
import com.transsion.audio.adapter.c;
import com.transsion.baselib.db.audio.AudioBean;

public final class b
implements View.OnClickListener {
    public final /* synthetic */ AudioBean a;
    public final /* synthetic */ ImageView b;
    public final /* synthetic */ c c;

    public /* synthetic */ b(AudioBean audioBean, ImageView imageView, c c9) {
        this.a = audioBean;
        this.b = imageView;
        this.c = c9;
    }

    public final void onClick(View view) {
        AudioBean audioBean = this.a;
        ImageView imageView = this.b;
        c c9 = this.c;
        com.transsion.audio.adapter.c.B1(audioBean, imageView, c9, view);
    }
}

