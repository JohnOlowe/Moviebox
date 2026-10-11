package com.transsion.postdetail.shorttv.widget;

import android.view.KeyEvent;
import android.view.View;

/* compiled from: source */
public final /* synthetic */ class h implements View.OnKeyListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ShortTVGuideView f58180a;

    public /* synthetic */ h(ShortTVGuideView shortTVGuideView) {
        this.f58180a = shortTVGuideView;
    }

    public final boolean onKey(View view, int i11, KeyEvent keyEvent) {
        return ShortTVGuideView.k(this.f58180a, view, i11, keyEvent);
    }
}
