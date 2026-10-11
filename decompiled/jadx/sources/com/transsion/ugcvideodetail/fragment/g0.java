package com.transsion.ugcvideodetail.fragment;

import androidx.fragment.app.FragmentActivity;
import com.transsion.videofloat.bean.FloatActionType;
import px.a;

/* compiled from: source */
public final /* synthetic */ class g0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ FragmentActivity f68353a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ a f68354b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ FloatActionType f68355c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ UGCLocalVideoDetailFragment f68356d;

    public /* synthetic */ g0(FragmentActivity fragmentActivity, a aVar, FloatActionType floatActionType, UGCLocalVideoDetailFragment uGCLocalVideoDetailFragment) {
        this.f68353a = fragmentActivity;
        this.f68354b = aVar;
        this.f68355c = floatActionType;
        this.f68356d = uGCLocalVideoDetailFragment;
    }

    public final void run() {
        UGCLocalVideoDetailFragment.k1(this.f68353a, this.f68354b, this.f68355c, this.f68356d);
    }
}
