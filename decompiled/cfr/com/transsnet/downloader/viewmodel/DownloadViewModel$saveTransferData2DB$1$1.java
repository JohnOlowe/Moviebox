/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.viewmodel;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.manager.DownloadEsHelper;
import com.transsnet.downloader.viewmodel.DownloadViewModel$saveTransferData2DB$1$1$1;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.u0;
import kotlinx.coroutines.y0;
import lg.a;
import lg.a$a;

final class DownloadViewModel$saveTransferData2DB$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Function0 $callback;
    final /* synthetic */ DownloadBean $this_apply;
    int label;

    DownloadViewModel$saveTransferData2DB$1$1(DownloadBean downloadBean, Function0 function0, Continuation continuation) {
        this.$this_apply = downloadBean;
        this.$callback = function0;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        DownloadBean downloadBean = this.$this_apply;
        Function0 function0 = this.$callback;
        object = new DownloadViewModel$saveTransferData2DB$1$1(downloadBean, function0, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (DownloadViewModel$saveTransferData2DB$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((DownloadViewModel$saveTransferData2DB$1$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        block7: {
            Object object2;
            int n8;
            int n9;
            Object object3;
            block8: {
                int n10;
                block9: {
                    block3: {
                        block4: {
                            block5: {
                                block6: {
                                    object3 = IntrinsicsKt.f();
                                    int n11 = this.label;
                                    n9 = 3;
                                    n10 = 2;
                                    n8 = 1;
                                    if (n11 == 0) break block3;
                                    if (n11 == n8) break block4;
                                    if (n11 == n10) break block5;
                                    if (n11 != n9) break block6;
                                    ResultKt.b(object);
                                    break block7;
                                }
                                object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                throw object;
                            }
                            ResultKt.b(object);
                            break block8;
                        }
                        ResultKt.b(object);
                        break block9;
                    }
                    ResultKt.b(object);
                    object = a.a;
                    object2 = this.$this_apply;
                    CharSequence charSequence = new StringBuilder();
                    String string2 = "1--\u4fdd\u5b58\u5230\u6570\u636e\u5e93, data:";
                    charSequence.append(string2);
                    charSequence.append(object2);
                    object2 = charSequence.toString();
                    object2 = new String[]{object2};
                    charSequence = "Transfer_d";
                    ((a$a)object).p((String)charSequence, (String[])object2, n8 != 0);
                    object = DownloadEsHelper.m.a();
                    object2 = this.$this_apply;
                    this.label = n8;
                    object = ((DownloadEsHelper)object).T((DownloadBean)object2, this);
                    if (object == object3) {
                        return object3;
                    }
                }
                this.label = n10;
                long l8 = 500L;
                object = u0.a(l8, this);
                if (object == object3) {
                    return object3;
                }
            }
            object = y0.c();
            Function0 function0 = this.$callback;
            n8 = 0;
            object2 = new DownloadViewModel$saveTransferData2DB$1$1$1(function0, null);
            this.label = n9;
            object = i.g((CoroutineContext)object, (Function2)object2, this);
            if (object == object3) {
                return object3;
            }
        }
        return Unit.a;
    }
}

