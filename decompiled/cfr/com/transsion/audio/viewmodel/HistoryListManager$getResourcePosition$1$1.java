/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.audio.viewmodel;

import com.tn.lib.net.bean.BaseDto;
import com.transsion.audio.viewmodel.HistoryListManager;
import com.transsnet.downloader.bean.DownloadListBean;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.c;
import vg.a;

final class HistoryListManager$getResourcePosition$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $postId;
    final /* synthetic */ int $resourceNum;
    final /* synthetic */ String $subjectId;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ HistoryListManager this$0;

    HistoryListManager$getResourcePosition$1$1(HistoryListManager historyListManager, String string2, String string3, int n8, Continuation continuation) {
        this.this$0 = historyListManager;
        this.$subjectId = string2;
        this.$postId = string3;
        this.$resourceNum = n8;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        HistoryListManager historyListManager = this.this$0;
        String string2 = this.$subjectId;
        String string3 = this.$postId;
        int n8 = this.$resourceNum;
        HistoryListManager$getResourcePosition$1$1 historyListManager$getResourcePosition$1$1 = new HistoryListManager$getResourcePosition$1$1(historyListManager, string2, string3, n8, continuation);
        historyListManager$getResourcePosition$1$1.L$0 = object;
        return historyListManager$getResourcePosition$1$1;
    }

    public final Object invoke(c object, Continuation object2) {
        object = (HistoryListManager$getResourcePosition$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((HistoryListManager$getResourcePosition$1$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        block8: {
            String string2;
            Object object2;
            Object object3;
            int n8;
            int n9;
            int n10;
            Object object4;
            block9: {
                block5: {
                    block6: {
                        block7: {
                            object4 = IntrinsicsKt.f();
                            int n11 = this.label;
                            n10 = 3;
                            n9 = 2;
                            n8 = 1;
                            if (n11 == 0) break block5;
                            if (n11 == n8) break block6;
                            if (n11 != n9 && n11 != n10) break block7;
                            ResultKt.b(object);
                            break block8;
                        }
                        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw object;
                    }
                    object3 = (c)this.L$0;
                    ResultKt.b(object);
                    break block9;
                }
                ResultKt.b(object);
                object3 = object = this.L$0;
                object3 = (c)object;
                object2 = HistoryListManager.i(this.this$0);
                string2 = a.a.a();
                String string3 = this.$subjectId;
                String string4 = this.$postId;
                int n12 = this.$resourceNum;
                this.L$0 = object3;
                this.label = n8;
                object = object2.a(string2, string3, string4, n12, this);
                if (object == object4) {
                    return object4;
                }
            }
            object = (BaseDto)object;
            object2 = ((BaseDto)object).getCode();
            int n13 = Intrinsics.c(object2, "0");
            string2 = null;
            if (n13 != 0 && ((object2 = (DownloadListBean)((BaseDto)object).getData()) == null || (object2 = ((DownloadListBean)object2).getItems()) == null || (n13 = object2.isEmpty()) != n8)) {
                object = ((BaseDto)object).getData();
                this.L$0 = null;
                this.label = n10;
                if ((object = object3.emit(object, this)) == object4) {
                    return object4;
                }
            } else {
                this.L$0 = null;
                this.label = n9;
                object = object3.emit(null, this);
                if (object == object4) {
                    return object4;
                }
            }
        }
        return Unit.a;
    }
}

