/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.ugc.viewmodel;

import com.tn.lib.net.bean.BaseDto;
import com.transsnet.downloader.ugc.viewmodel.UGCDownloadViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.c;
import sy.a;
import sy.a$a;

final class UGCDownloadViewModel$loadUGCListData$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $collectionId;
    final /* synthetic */ int $finalResolution;
    final /* synthetic */ String $page;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ UGCDownloadViewModel this$0;

    UGCDownloadViewModel$loadUGCListData$1$1(UGCDownloadViewModel uGCDownloadViewModel, String string2, String string3, int n8, Continuation continuation) {
        this.this$0 = uGCDownloadViewModel;
        this.$collectionId = string2;
        this.$page = string3;
        this.$finalResolution = n8;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        UGCDownloadViewModel uGCDownloadViewModel = this.this$0;
        String string2 = this.$collectionId;
        String string3 = this.$page;
        int n8 = this.$finalResolution;
        UGCDownloadViewModel$loadUGCListData$1$1 uGCDownloadViewModel$loadUGCListData$1$1 = new UGCDownloadViewModel$loadUGCListData$1$1(uGCDownloadViewModel, string2, string3, n8, continuation);
        uGCDownloadViewModel$loadUGCListData$1$1.L$0 = object;
        return uGCDownloadViewModel$loadUGCListData$1$1;
    }

    public final Object invoke(c object, Continuation object2) {
        object = (UGCDownloadViewModel$loadUGCListData$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((UGCDownloadViewModel$loadUGCListData$1$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        block8: {
            a a9;
            Object object2;
            int n8;
            int n9;
            int n10;
            Object object3;
            block9: {
                block6: {
                    block7: {
                        object3 = IntrinsicsKt.f();
                        int n11 = this.label;
                        n10 = 3;
                        n9 = 2;
                        n8 = 1;
                        if (n11 == 0) break block6;
                        if (n11 == n8) break block7;
                        if (n11 != n9 && n11 != n10) {
                            object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            throw object;
                        }
                        ResultKt.b(object);
                        break block8;
                    }
                    object2 = (c)this.L$0;
                    ResultKt.b(object);
                    break block9;
                }
                ResultKt.b(object);
                object2 = object = this.L$0;
                object2 = (c)object;
                a9 = UGCDownloadViewModel.e(this.this$0);
                String string2 = this.$collectionId;
                String string3 = this.$page;
                int n12 = UGCDownloadViewModel.g(this.this$0);
                int n13 = this.$finalResolution;
                Integer n14 = Boxing.d(n13);
                this.L$0 = object2;
                this.label = n8;
                int n15 = 16;
                object = a$a.a(a9, string2, string3, n12, n14, null, this, n15, null);
                if (object == object3) {
                    return object3;
                }
            }
            object = (BaseDto)object;
            String string4 = ((BaseDto)object).getCode();
            n8 = Intrinsics.c(string4, "0") ? 1 : 0;
            a9 = null;
            if (n8 == 0) {
                this.L$0 = null;
                this.label = n9;
                object = object2.emit(null, this);
                if (object == object3) {
                    return object3;
                }
            } else {
                this.L$0 = null;
                this.label = n10;
                if ((object = object2.emit(object, this)) == object3) {
                    return object3;
                }
            }
        }
        return Unit.a;
    }
}

