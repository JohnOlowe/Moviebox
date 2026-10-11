package com.transsion.home.adapter.operateUGC.provider;

import android.view.View;
import com.transsion.home.adapter.operateUGC.provider.s;
import com.transsion.ugcvideodetail.api.bean.UGCContent;

/* compiled from: source */
public final /* synthetic */ class t implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ UGCContent f53513a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ s.b f53514b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ s.a f53515c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f53516d;

    public /* synthetic */ t(UGCContent uGCContent, s.b bVar, s.a aVar, int i11) {
        this.f53513a = uGCContent;
        this.f53514b = bVar;
        this.f53515c = aVar;
        this.f53516d = i11;
    }

    public final void onClick(View view) {
        s.b.D1(this.f53513a, this.f53514b, this.f53515c, this.f53516d, view);
    }
}
