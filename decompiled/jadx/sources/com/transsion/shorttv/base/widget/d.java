package com.transsion.shorttv.base.widget;

import android.view.MotionEvent;
import android.view.View;

/* compiled from: source */
public final /* synthetic */ class d implements View.OnTouchListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ e f65078a;

    public /* synthetic */ d(e eVar) {
        this.f65078a = eVar;
    }

    public final boolean onTouch(View view, MotionEvent motionEvent) {
        return e.m(this.f65078a, view, motionEvent);
    }
}
