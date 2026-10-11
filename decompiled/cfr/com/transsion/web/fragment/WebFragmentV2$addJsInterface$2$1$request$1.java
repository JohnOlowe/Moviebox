/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.web.fragment;

import com.transsion.web.bean.ApiRequestData;
import com.transsion.web.fragment.WebFragmentV2;
import com.transsion.web.fragment.WebFragmentV2$addJsInterface$2$1;
import com.transsion.web.fragment.WebFragmentV2$addJsInterface$2$1$request$1$1;
import com.transsion.web.fragment.WebFragmentV2$addJsInterface$2$1$request$1$2;
import com.transsion.web.fragment.WebFragmentV2$addJsInterface$2$1$request$1$3;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.b;
import kotlinx.coroutines.flow.c;
import kotlinx.coroutines.flow.d;
import kotlinx.coroutines.n0;

final class WebFragmentV2$addJsInterface$2$1$request$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $callbackId;
    final /* synthetic */ ApiRequestData $requestData;
    final /* synthetic */ String $url;
    int label;
    final /* synthetic */ WebFragmentV2 this$0;
    final /* synthetic */ WebFragmentV2$addJsInterface$2$1 this$1;

    WebFragmentV2$addJsInterface$2$1$request$1(ApiRequestData apiRequestData, WebFragmentV2 webFragmentV2, String string2, WebFragmentV2$addJsInterface$2$1 webFragmentV2$addJsInterface$2$1, String string3, Continuation continuation) {
        this.$requestData = apiRequestData;
        this.this$0 = webFragmentV2;
        this.$url = string2;
        this.this$1 = webFragmentV2$addJsInterface$2$1;
        this.$callbackId = string3;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        ApiRequestData apiRequestData = this.$requestData;
        WebFragmentV2 webFragmentV2 = this.this$0;
        String string2 = this.$url;
        WebFragmentV2$addJsInterface$2$1 webFragmentV2$addJsInterface$2$1 = this.this$1;
        String string3 = this.$callbackId;
        object = new WebFragmentV2$addJsInterface$2$1$request$1(apiRequestData, webFragmentV2, string2, webFragmentV2$addJsInterface$2$1, string3, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (WebFragmentV2$addJsInterface$2$1$request$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((WebFragmentV2$addJsInterface$2$1$request$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Object object2 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 1;
        if (n8 == 0) {
            ResultKt.b(object);
            Object object3 = this.$requestData;
            Object object4 = this.this$0;
            String string2 = this.$url;
            object = new WebFragmentV2$addJsInterface$2$1$request$1$1((ApiRequestData)object3, (WebFragmentV2)object4, string2, null);
            object = d.s((Function2)object);
            object4 = this.this$1;
            object3 = new WebFragmentV2$addJsInterface$2$1$request$1$2((WebFragmentV2$addJsInterface$2$1)object4, null);
            object = d.f((b)object, (Function3)object3);
            object4 = this.this$0;
            string2 = this.$callbackId;
            WebFragmentV2$addJsInterface$2$1 webFragmentV2$addJsInterface$2$1 = this.this$1;
            object3 = new WebFragmentV2$addJsInterface$2$1$request$1$3((WebFragmentV2)object4, string2, webFragmentV2$addJsInterface$2$1);
            this.label = n9;
            object = object.a((c)object3, this);
            if (object != object2) return Unit.a;
            return object2;
        }
        if (n8 == n9) {
            ResultKt.b(object);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

