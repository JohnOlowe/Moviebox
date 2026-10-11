package com.transsion.room.sub.adapter.subscription;

import android.view.View;
import com.transsion.room.sub.adapter.subscription.c;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import kotlin.jvm.internal.Ref;

/* compiled from: source */
public final /* synthetic */ class f implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ c.b f60510a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ UGCVideo f60511b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Ref.IntRef f60512c;

    public /* synthetic */ f(c.b bVar, UGCVideo uGCVideo, Ref.IntRef intRef) {
        this.f60510a = bVar;
        this.f60511b = uGCVideo;
        this.f60512c = intRef;
    }

    public final void onClick(View view) {
        c.b.L(this.f60510a, this.f60511b, this.f60512c, view);
    }
}
