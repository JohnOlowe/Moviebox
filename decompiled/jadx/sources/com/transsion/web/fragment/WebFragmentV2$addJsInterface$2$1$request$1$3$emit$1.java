package com.transsion.web.fragment;

import com.transsion.web.fragment.WebFragmentV2$addJsInterface$2$1$request$1;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.transsion.web.fragment.WebFragmentV2$addJsInterface$2$1$request$1$3", f = "WebFragmentV2.kt", l = {375}, m = "emit")
/* compiled from: source */
final class WebFragmentV2$addJsInterface$2$1$request$1$3$emit$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ WebFragmentV2$addJsInterface$2$1$request$1.AnonymousClass3 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    WebFragmentV2$addJsInterface$2$1$request$1$3$emit$1(WebFragmentV2$addJsInterface$2$1$request$1.AnonymousClass3 r12, Continuation<? super WebFragmentV2$addJsInterface$2$1$request$1$3$emit$1> continuation) {
        super(continuation);
        this.this$0 = r12;
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit((String) null, this);
    }
}
