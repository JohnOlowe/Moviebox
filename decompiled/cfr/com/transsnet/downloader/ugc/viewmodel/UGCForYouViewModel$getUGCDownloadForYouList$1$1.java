/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.ugc.viewmodel;

import com.tn.lib.net.bean.BaseDto;
import com.transsnet.downloader.ugc.viewmodel.UGCForYouViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.c;
import sy.a;
import sy.a$a;

final class UGCForYouViewModel$getUGCDownloadForYouList$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ boolean $isRefresh;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ UGCForYouViewModel this$0;

    UGCForYouViewModel$getUGCDownloadForYouList$1$1(boolean bl, UGCForYouViewModel uGCForYouViewModel, Continuation continuation) {
        this.$isRefresh = bl;
        this.this$0 = uGCForYouViewModel;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        boolean bl = this.$isRefresh;
        UGCForYouViewModel uGCForYouViewModel = this.this$0;
        UGCForYouViewModel$getUGCDownloadForYouList$1$1 uGCForYouViewModel$getUGCDownloadForYouList$1$1 = new UGCForYouViewModel$getUGCDownloadForYouList$1$1(bl, uGCForYouViewModel, continuation);
        uGCForYouViewModel$getUGCDownloadForYouList$1$1.L$0 = object;
        return uGCForYouViewModel$getUGCDownloadForYouList$1$1;
    }

    public final Object invoke(c object, Continuation object2) {
        object = (UGCForYouViewModel$getUGCDownloadForYouList$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((UGCForYouViewModel$getUGCDownloadForYouList$1$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        block10: {
            Object object2;
            Object object3;
            int n8;
            int n9;
            int n10;
            Object object4;
            block11: {
                block8: {
                    block9: {
                        object4 = IntrinsicsKt.f();
                        int n11 = this.label;
                        n10 = 3;
                        n9 = 2;
                        n8 = 1;
                        if (n11 == 0) break block8;
                        if (n11 == n8) break block9;
                        if (n11 != n9 && n11 != n10) {
                            object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            throw object;
                        }
                        ResultKt.b(object);
                        break block10;
                    }
                    object3 = (c)this.L$0;
                    ResultKt.b(object);
                    break block11;
                }
                ResultKt.b(object);
                object3 = object = this.L$0;
                object3 = (c)object;
                boolean bl = this.$isRefresh;
                if (bl) {
                    object = this.this$0;
                    ((UGCForYouViewModel)object).k(null);
                }
                object2 = UGCForYouViewModel.c(this.this$0);
                object = this.this$0.i();
                if (object == null) {
                    object = "";
                }
                this.L$0 = object3;
                this.label = n8;
                int n12 = 8;
                int n13 = 4;
                if ((object = a$a.b((a)object2, (String)object, n12, null, this, n13, null)) == object4) {
                    return object4;
                }
            }
            object = (BaseDto)object;
            String string2 = ((BaseDto)object).getCode();
            object2 = "0";
            n8 = Intrinsics.c(string2, object2) ? 1 : 0;
            if (n8 == 0) {
                this.L$0 = null;
                this.label = n9;
                object = object3.emit(null, this);
                if (object == object4) {
                    return object4;
                }
            } else {
                object = ((BaseDto)object).getData();
                this.L$0 = null;
                this.label = n10;
                if ((object = object3.emit(object, this)) == object4) {
                    return object4;
                }
            }
        }
        return Unit.a;
    }
}

