package com.transsion.room.sub.adapter.subscription;

import android.view.View;
import com.transsion.room.sub.adapter.subscription.c;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import kotlin.jvm.internal.Ref;

/* compiled from: source */
public final /* synthetic */ class g implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ c.b f60513a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ UGCVideo f60514b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Ref.IntRef f60515c;

    public /* synthetic */ g(c.b bVar, UGCVideo uGCVideo, Ref.IntRef intRef) {
        this.f60513a = bVar;
        this.f60514b = uGCVideo;
        this.f60515c = intRef;
    }

    public final void onClick(View view) {
        c.b.M(this.f60513a, this.f60514b, this.f60515c, view);
    }
}
