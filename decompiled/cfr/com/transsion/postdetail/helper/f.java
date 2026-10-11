/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.helper;

import com.tn.lib.net.bean.BaseDto;
import com.transsion.postdetail.bean.NegativeFeedbackAction;
import com.transsion.postdetail.helper.NegativeFeedbackHelper$show$1;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.n0;

public final class f
implements Function1 {
    public final /* synthetic */ BaseDto a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;
    public final /* synthetic */ n0 e;
    public final /* synthetic */ Function0 f;

    public /* synthetic */ f(BaseDto baseDto, String string2, String string3, String string4, n0 n02, Function0 function0) {
        this.a = baseDto;
        this.b = string2;
        this.c = string3;
        this.d = string4;
        this.e = n02;
        this.f = function0;
    }

    public final Object invoke(Object object) {
        BaseDto baseDto = this.a;
        String string2 = this.b;
        String string3 = this.c;
        String string4 = this.d;
        n0 n02 = this.e;
        Function0 function0 = this.f;
        Object object2 = object;
        object2 = (NegativeFeedbackAction)object;
        return NegativeFeedbackHelper$show$1.a(baseDto, string2, string3, string4, n02, function0, (NegativeFeedbackAction)object2);
    }
}

