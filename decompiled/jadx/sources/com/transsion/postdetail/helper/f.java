package com.transsion.postdetail.helper;

import com.tn.lib.net.bean.BaseDto;
import com.transsion.postdetail.bean.NegativeFeedbackAction;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.n0;

/* compiled from: source */
public final /* synthetic */ class f implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ BaseDto f57758a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f57759b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f57760c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ String f57761d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ n0 f57762e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ Function0 f57763f;

    public /* synthetic */ f(BaseDto baseDto, String str, String str2, String str3, n0 n0Var, Function0 function0) {
        this.f57758a = baseDto;
        this.f57759b = str;
        this.f57760c = str2;
        this.f57761d = str3;
        this.f57762e = n0Var;
        this.f57763f = function0;
    }

    public final Object invoke(Object obj) {
        return NegativeFeedbackHelper$show$1.d(this.f57758a, this.f57759b, this.f57760c, this.f57761d, this.f57762e, this.f57763f, (NegativeFeedbackAction) obj);
    }
}
