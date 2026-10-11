/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.adapter.favorite;

import android.view.View;
import com.transsion.postdetail.ui.adapter.favorite.b$b;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import kotlin.jvm.internal.Ref$IntRef;

public final class c
implements View.OnClickListener {
    public final /* synthetic */ b$b a;
    public final /* synthetic */ UGCVideo b;
    public final /* synthetic */ Ref$IntRef c;

    public /* synthetic */ c(b$b b$b, UGCVideo uGCVideo, Ref$IntRef ref$IntRef) {
        this.a = b$b;
        this.b = uGCVideo;
        this.c = ref$IntRef;
    }

    public final void onClick(View view) {
        b$b b$b = this.a;
        UGCVideo uGCVideo = this.b;
        Ref$IntRef ref$IntRef = this.c;
        b$b.y(b$b, uGCVideo, ref$IntRef, view);
    }
}

