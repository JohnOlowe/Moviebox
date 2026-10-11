/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.sub.adapter.subscription;

import android.view.View;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.room.sub.adapter.subscription.c$b;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$ObjectRef;

public final class h
implements View.OnClickListener {
    public final /* synthetic */ Ref$BooleanRef a;
    public final /* synthetic */ Ref$ObjectRef b;
    public final /* synthetic */ BaseViewHolder c;
    public final /* synthetic */ c$b d;
    public final /* synthetic */ Ref$ObjectRef e;
    public final /* synthetic */ UGCVideo f;
    public final /* synthetic */ Ref$IntRef g;

    public /* synthetic */ h(Ref$BooleanRef ref$BooleanRef, Ref$ObjectRef ref$ObjectRef, BaseViewHolder baseViewHolder, c$b c$b, Ref$ObjectRef ref$ObjectRef2, UGCVideo uGCVideo, Ref$IntRef ref$IntRef) {
        this.a = ref$BooleanRef;
        this.b = ref$ObjectRef;
        this.c = baseViewHolder;
        this.d = c$b;
        this.e = ref$ObjectRef2;
        this.f = uGCVideo;
        this.g = ref$IntRef;
    }

    public final void onClick(View view) {
        Ref$BooleanRef ref$BooleanRef = this.a;
        Ref$ObjectRef ref$ObjectRef = this.b;
        BaseViewHolder baseViewHolder = this.c;
        c$b c$b = this.d;
        Ref$ObjectRef ref$ObjectRef2 = this.e;
        UGCVideo uGCVideo = this.f;
        Ref$IntRef ref$IntRef = this.g;
        c$b.D(ref$BooleanRef, ref$ObjectRef, baseViewHolder, c$b, ref$ObjectRef2, uGCVideo, ref$IntRef, view);
    }
}

