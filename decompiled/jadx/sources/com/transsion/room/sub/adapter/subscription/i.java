package com.transsion.room.sub.adapter.subscription;

import android.view.View;
import com.transsion.room.sub.adapter.subscription.c;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import kotlin.jvm.internal.Ref;

/* compiled from: source */
public final /* synthetic */ class i implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ c.b f60523a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ UGCVideo f60524b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Ref.IntRef f60525c;

    public /* synthetic */ i(c.b bVar, UGCVideo uGCVideo, Ref.IntRef intRef) {
        this.f60523a = bVar;
        this.f60524b = uGCVideo;
        this.f60525c = intRef;
    }

    public final void onClick(View view) {
        c.b.I(this.f60523a, this.f60524b, this.f60525c, view);
    }
}
