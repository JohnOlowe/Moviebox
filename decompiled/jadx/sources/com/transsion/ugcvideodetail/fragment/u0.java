package com.transsion.ugcvideodetail.fragment;

import androidx.fragment.app.FragmentActivity;
import com.transsion.videofloat.bean.FloatActionType;
import px.a;

/* compiled from: source */
public final /* synthetic */ class u0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ FragmentActivity f68404a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ a f68405b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ FloatActionType f68406c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ UGCVideoDetailFragment f68407d;

    public /* synthetic */ u0(FragmentActivity fragmentActivity, a aVar, FloatActionType floatActionType, UGCVideoDetailFragment uGCVideoDetailFragment) {
        this.f68404a = fragmentActivity;
        this.f68405b = aVar;
        this.f68406c = floatActionType;
        this.f68407d = uGCVideoDetailFragment;
    }

    public final void run() {
        UGCVideoDetailFragment.y1(this.f68404a, this.f68405b, this.f68406c, this.f68407d);
    }
}
