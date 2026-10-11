package com.transsion.videofloat.manager;

import androidx.fragment.app.FragmentActivity;
import com.transsion.videofloat.bean.FloatActionType;
import kotlin.jvm.functions.Function1;
import px.a;

/* compiled from: source */
public final /* synthetic */ class v implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ VideoPipManagerImp f70086a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ FragmentActivity f70087b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ a f70088c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ FloatActionType f70089d;

    public /* synthetic */ v(VideoPipManagerImp videoPipManagerImp, FragmentActivity fragmentActivity, a aVar, FloatActionType floatActionType) {
        this.f70086a = videoPipManagerImp;
        this.f70087b = fragmentActivity;
        this.f70088c = aVar;
        this.f70089d = floatActionType;
    }

    public final Object invoke(Object obj) {
        return VideoPipManagerImp.E(this.f70086a, this.f70087b, this.f70088c, this.f70089d, ((Boolean) obj).booleanValue());
    }
}
