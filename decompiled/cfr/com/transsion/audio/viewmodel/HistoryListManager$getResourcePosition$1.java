/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.audio.viewmodel;

import com.transsion.audio.viewmodel.HistoryListManager;
import com.transsion.audio.viewmodel.HistoryListManager$getResourcePosition$1$1;
import com.transsion.audio.viewmodel.HistoryListManager$getResourcePosition$1$2;
import com.transsion.audio.viewmodel.HistoryListManager$getResourcePosition$1$3;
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

final class HistoryListManager$getResourcePosition$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $postId;
    final /* synthetic */ int $resourceNum;
    final /* synthetic */ String $subjectId;
    int label;
    final /* synthetic */ HistoryListManager this$0;

    HistoryListManager$getResourcePosition$1(HistoryListManager historyListManager, String string2, String string3, int n8, Continuation continuation) {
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
        object = new HistoryListManager$getResourcePosition$1(historyListManager, string2, string3, n8, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (HistoryListManager$getResourcePosition$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((HistoryListManager$getResourcePosition$1)object).invokeSuspend(object2);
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
            Object object3 = this.this$0;
            String string2 = this.$subjectId;
            String string3 = this.$postId;
            int n10 = this.$resourceNum;
            Object object4 = object;
            object = new HistoryListManager$getResourcePosition$1$1((HistoryListManager)object3, string2, string3, n10, null);
            object = d.s((Function2)object);
            Object object5 = new HistoryListManager$getResourcePosition$1$2(null);
            object = d.f((b)object, (Function3)object5);
            object4 = this.this$0;
            object3 = this.$subjectId;
            string2 = this.$postId;
            object5 = new HistoryListManager$getResourcePosition$1$3((HistoryListManager)object4, (String)object3, string2);
            this.label = n9;
            object = object.a((c)object5, this);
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

