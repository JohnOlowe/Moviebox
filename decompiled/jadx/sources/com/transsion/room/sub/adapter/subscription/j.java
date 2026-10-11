package com.transsion.room.sub.adapter.subscription;

import android.view.View;
import com.transsion.room.sub.adapter.subscription.c;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;

/* compiled from: source */
public final /* synthetic */ class j implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ c.b f60526a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ UGCVideo f60527b;

    public /* synthetic */ j(c.b bVar, UGCVideo uGCVideo) {
        this.f60526a = bVar;
        this.f60527b = uGCVideo;
    }

    public final void onClick(View view) {
        c.b.J(this.f60526a, this.f60527b, view);
    }
}
