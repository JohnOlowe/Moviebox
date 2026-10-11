package com.transsion.room.sub.adapter.subscription;

import android.view.View;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.room.sub.adapter.subscription.c;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import kotlin.jvm.internal.Ref;

/* compiled from: source */
public final /* synthetic */ class h implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Ref.BooleanRef f60516a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef f60517b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ BaseViewHolder f60518c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ c.b f60519d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef f60520e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ UGCVideo f60521f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ Ref.IntRef f60522g;

    public /* synthetic */ h(Ref.BooleanRef booleanRef, Ref.ObjectRef objectRef, BaseViewHolder baseViewHolder, c.b bVar, Ref.ObjectRef objectRef2, UGCVideo uGCVideo, Ref.IntRef intRef) {
        this.f60516a = booleanRef;
        this.f60517b = objectRef;
        this.f60518c = baseViewHolder;
        this.f60519d = bVar;
        this.f60520e = objectRef2;
        this.f60521f = uGCVideo;
        this.f60522g = intRef;
    }

    public final void onClick(View view) {
        c.b.H(this.f60516a, this.f60517b, this.f60518c, this.f60519d, this.f60520e, this.f60521f, this.f60522g, view);
    }
}
