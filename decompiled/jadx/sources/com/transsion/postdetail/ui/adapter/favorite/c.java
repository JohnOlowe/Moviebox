package com.transsion.postdetail.ui.adapter.favorite;

import android.view.View;
import com.transsion.postdetail.ui.adapter.favorite.b;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import kotlin.jvm.internal.Ref;

/* compiled from: source */
public final /* synthetic */ class c implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ b.C0697b f58283a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ UGCVideo f58284b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Ref.IntRef f58285c;

    public /* synthetic */ c(b.C0697b bVar, UGCVideo uGCVideo, Ref.IntRef intRef) {
        this.f58283a = bVar;
        this.f58284b = uGCVideo;
        this.f58285c = intRef;
    }

    public final void onClick(View view) {
        b.C0697b.A(this.f58283a, this.f58284b, this.f58285c, view);
    }
}
