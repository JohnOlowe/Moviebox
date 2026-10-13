package com.transsion.subroom.activity;

import android.widget.ImageView;
import cx.b;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class l implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MainActivity a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ImageView b;

    public /* synthetic */ l(MainActivity mainActivity, ImageView imageView) {
        this.a = mainActivity;
        this.b = imageView;
    }

    public final Object invoke(Object obj) {
        return MainActivity.g1(this.a, this.b, (b) obj);
    }
}
