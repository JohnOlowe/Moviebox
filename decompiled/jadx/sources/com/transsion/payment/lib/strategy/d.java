package com.transsion.payment.lib.strategy;

import androidx.appcompat.app.AppCompatActivity;
import com.transsion.payment.lib.b;
import com.transsion.payment.lib.bean.CreateOrderReq;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class d implements Function0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ GoogleStrategy f56709a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f56710b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ CreateOrderReq f56711c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ boolean f56712d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ b f56713e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ Function1 f56714f;

    public /* synthetic */ d(GoogleStrategy googleStrategy, AppCompatActivity appCompatActivity, CreateOrderReq createOrderReq, boolean z10, b bVar, Function1 function1) {
        this.f56709a = googleStrategy;
        this.f56710b = appCompatActivity;
        this.f56711c = createOrderReq;
        this.f56712d = z10;
        this.f56713e = bVar;
        this.f56714f = function1;
    }

    public final Object invoke() {
        return GoogleStrategy.I(this.f56709a, this.f56710b, this.f56711c, this.f56712d, this.f56713e, this.f56714f);
    }
}
