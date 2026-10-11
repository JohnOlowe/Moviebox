package com.transsion.audio.adapter;

import android.view.View;
import com.transsion.baselib.db.audio.AudioBean;

/* compiled from: source */
public final /* synthetic */ class a implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ c f52117a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AudioBean f52118b;

    public /* synthetic */ a(c cVar, AudioBean audioBean) {
        this.f52117a = cVar;
        this.f52118b = audioBean;
    }

    public final void onClick(View view) {
        c.L1(this.f52117a, this.f52118b, view);
    }
}
