/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.ui;

import android.view.View;
import android.widget.TextView;
import com.transsion.player.longvideo.ui.LongVodPlayerView;

public final class a
implements View.OnClickListener {
    public final /* synthetic */ TextView a;

    public /* synthetic */ a(TextView textView) {
        this.a = textView;
    }

    public final void onClick(View view) {
        LongVodPlayerView.O(this.a, view);
    }
}

