package com.transsion.room.helper;

import android.animation.ObjectAnimator;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: source */
public final /* synthetic */ class m implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ObjectAnimator f60487a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ FrameLayout f60488b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ View f60489c;

    public /* synthetic */ m(ObjectAnimator objectAnimator, FrameLayout frameLayout, View view) {
        this.f60487a = objectAnimator;
        this.f60488b = frameLayout;
        this.f60489c = view;
    }

    public final void run() {
        n.d(this.f60487a, this.f60488b, this.f60489c);
    }
}
