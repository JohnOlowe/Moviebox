package com.transsion.rewardscenter.prize;

import android.content.Context;
import android.view.View;
import com.transsion.rewardscenterapi.DrawResult;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class j implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PrizeButtonState f59855a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Context f59856b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ k f59857c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ DrawResult f59858d;

    public /* synthetic */ j(PrizeButtonState prizeButtonState, Context context, k kVar, DrawResult drawResult) {
        this.f59855a = prizeButtonState;
        this.f59856b = context;
        this.f59857c = kVar;
        this.f59858d = drawResult;
    }

    public final Object invoke(Object obj) {
        return k.A(this.f59855a, this.f59856b, this.f59857c, this.f59858d, (View) obj);
    }
}
