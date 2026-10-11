/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.sub.adapter.subscription;

import android.view.View;
import com.transsion.room.sub.adapter.subscription.c$b;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import kotlin.jvm.internal.Ref$IntRef;

public final class f
implements View.OnClickListener {
    public final /* synthetic */ c$b a;
    public final /* synthetic */ UGCVideo b;
    public final /* synthetic */ Ref$IntRef c;

    public /* synthetic */ f(c$b c$b, UGCVideo uGCVideo, Ref$IntRef ref$IntRef) {
        this.a = c$b;
        this.b = uGCVideo;
        this.c = ref$IntRef;
    }

    public final void onClick(View view) {
        c$b c$b = this.a;
        UGCVideo uGCVideo = this.b;
        Ref$IntRef ref$IntRef = this.c;
        c$b.C(c$b, uGCVideo, ref$IntRef, view);
    }
}

