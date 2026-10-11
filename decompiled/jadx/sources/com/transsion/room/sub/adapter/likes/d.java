package com.transsion.room.sub.adapter.likes;

import android.view.View;
import com.transsion.room.sub.adapter.likes.c;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import kotlin.jvm.internal.Ref;

/* compiled from: source */
public final /* synthetic */ class d implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ c.b f60499a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ UGCVideo f60500b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Ref.IntRef f60501c;

    public /* synthetic */ d(c.b bVar, UGCVideo uGCVideo, Ref.IntRef intRef) {
        this.f60499a = bVar;
        this.f60500b = uGCVideo;
        this.f60501c = intRef;
    }

    public final void onClick(View view) {
        c.b.A(this.f60499a, this.f60500b, this.f60501c, view);
    }
}
