/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.sub.adapter.subscription;

import android.view.View;
import com.transsion.room.sub.adapter.subscription.c$b;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;

public final class e
implements View.OnClickListener {
    public final /* synthetic */ c$b a;
    public final /* synthetic */ UGCVideo b;

    public /* synthetic */ e(c$b c$b, UGCVideo uGCVideo) {
        this.a = c$b;
        this.b = uGCVideo;
    }

    public final void onClick(View view) {
        c$b c$b = this.a;
        UGCVideo uGCVideo = this.b;
        c$b.y(c$b, uGCVideo, view);
    }
}

