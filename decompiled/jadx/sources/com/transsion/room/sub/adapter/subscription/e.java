package com.transsion.room.sub.adapter.subscription;

import android.view.View;
import com.transsion.room.sub.adapter.subscription.c;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;

/* compiled from: source */
public final /* synthetic */ class e implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ c.b f60508a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ UGCVideo f60509b;

    public /* synthetic */ e(c.b bVar, UGCVideo uGCVideo) {
        this.f60508a = bVar;
        this.f60509b = uGCVideo;
    }

    public final void onClick(View view) {
        c.b.K(this.f60508a, this.f60509b, view);
    }
}
