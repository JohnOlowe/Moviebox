package com.transsion.postdetail.ui.dialog;

import android.view.MotionEvent;
import android.view.View;
import kotlin.jvm.internal.Ref;

/* compiled from: source */
public final /* synthetic */ class g implements View.OnTouchListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Ref.FloatRef f58333a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ View f58334b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ float f58335c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ h f58336d;

    public /* synthetic */ g(Ref.FloatRef floatRef, View view, float f11, h hVar) {
        this.f58333a = floatRef;
        this.f58334b = view;
        this.f58335c = f11;
        this.f58336d = hVar;
    }

    public final boolean onTouch(View view, MotionEvent motionEvent) {
        return h.m(this.f58333a, this.f58334b, this.f58335c, this.f58336d, view, motionEvent);
    }
}
