package com.transsion.baseui.music;

import android.view.MotionEvent;
import android.view.View;
import kotlin.jvm.internal.Ref;

/* compiled from: source */
public final /* synthetic */ class b implements View.OnTouchListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MusicFloatManager f52675a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef f52676b;

    public /* synthetic */ b(MusicFloatManager musicFloatManager, Ref.ObjectRef objectRef) {
        this.f52675a = musicFloatManager;
        this.f52676b = objectRef;
    }

    public final boolean onTouch(View view, MotionEvent motionEvent) {
        return MusicFloatManager.m(this.f52675a, this.f52676b, view, motionEvent);
    }
}
