package com.transsion.postdetail.shorttv.factory;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.transsion.postdetail.shorttv.factory.ShortTvDownloadProvider", f = "ShortTvDownloadProvider.kt", l = {185}, m = "getDownloadSubject")
/* compiled from: source */
final class ShortTvDownloadProvider$getDownloadSubject$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ShortTvDownloadProvider this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ShortTvDownloadProvider$getDownloadSubject$1(ShortTvDownloadProvider shortTvDownloadProvider, Continuation<? super ShortTvDownloadProvider$getDownloadSubject$1> continuation) {
        super(continuation);
        this.this$0 = shortTvDownloadProvider;
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.k((String) null, this);
    }
}
