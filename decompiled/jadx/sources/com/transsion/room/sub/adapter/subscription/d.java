package com.transsion.room.sub.adapter.subscription;

import android.view.View;
import com.transsion.room.sub.adapter.subscription.c;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import kotlin.jvm.internal.Ref;

/* compiled from: source */
public final /* synthetic */ class d implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ c.b f60505a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ UGCVideo f60506b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Ref.IntRef f60507c;

    public /* synthetic */ d(c.b bVar, UGCVideo uGCVideo, Ref.IntRef intRef) {
        this.f60505a = bVar;
        this.f60506b = uGCVideo;
        this.f60507c = intRef;
    }

    public final void onClick(View view) {
        c.b.G(this.f60505a, this.f60506b, this.f60507c, view);
    }
}
