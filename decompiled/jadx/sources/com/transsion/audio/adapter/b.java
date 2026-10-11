package com.transsion.audio.adapter;

import android.view.View;
import android.widget.ImageView;
import com.transsion.baselib.db.audio.AudioBean;

/* compiled from: source */
public final /* synthetic */ class b implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AudioBean f52119a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ImageView f52120b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ c f52121c;

    public /* synthetic */ b(AudioBean audioBean, ImageView imageView, c cVar) {
        this.f52119a = audioBean;
        this.f52120b = imageView;
        this.f52121c = cVar;
    }

    public final void onClick(View view) {
        c.H1(this.f52119a, this.f52120b, this.f52121c, view);
    }
}
