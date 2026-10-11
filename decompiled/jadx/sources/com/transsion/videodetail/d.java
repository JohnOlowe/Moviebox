package com.transsion.videodetail;

import androidx.fragment.app.FragmentActivity;
import com.transsion.videofloat.bean.FloatActionType;
import px.a;

/* compiled from: source */
public final /* synthetic */ class d implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ FragmentActivity f69793a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ a f69794b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ FloatActionType f69795c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ StreamDetailFragment f69796d;

    public /* synthetic */ d(FragmentActivity fragmentActivity, a aVar, FloatActionType floatActionType, StreamDetailFragment streamDetailFragment) {
        this.f69793a = fragmentActivity;
        this.f69794b = aVar;
        this.f69795c = floatActionType;
        this.f69796d = streamDetailFragment;
    }

    public final void run() {
        StreamDetailFragment.h2(this.f69793a, this.f69794b, this.f69795c, this.f69796d);
    }
}
