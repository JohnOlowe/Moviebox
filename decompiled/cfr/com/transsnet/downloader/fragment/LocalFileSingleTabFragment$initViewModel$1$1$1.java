/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import androidx.recyclerview.widget.RecyclerView$Adapter;
import com.transsnet.downloader.fragment.LocalFileSingleTabFragment;
import com.transsnet.downloader.viewmodel.a0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class LocalFileSingleTabFragment$initViewModel$1$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ int $it;
    int label;
    final /* synthetic */ LocalFileSingleTabFragment this$0;

    LocalFileSingleTabFragment$initViewModel$1$1$1(int n8, LocalFileSingleTabFragment localFileSingleTabFragment, Continuation continuation) {
        this.$it = n8;
        this.this$0 = localFileSingleTabFragment;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        int n8 = this.$it;
        LocalFileSingleTabFragment localFileSingleTabFragment = this.this$0;
        object = new LocalFileSingleTabFragment$initViewModel$1$1$1(n8, localFileSingleTabFragment, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (LocalFileSingleTabFragment$initViewModel$1$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((LocalFileSingleTabFragment$initViewModel$1$1$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            int n9 = this.$it;
            if (n9 >= 0) {
                object = this.this$0.F0();
                if (object != null) {
                    n8 = this.$it;
                    ((RecyclerView$Adapter)object).notifyItemChanged(n8);
                }
                object = a0.a;
                n8 = this.$it;
                StringBuilder stringBuilder = new StringBuilder();
                String string2 = "\u5237\u65b0UI index = ";
                stringBuilder.append(string2);
                stringBuilder.append(n8);
                String string3 = stringBuilder.toString();
                ((a0)object).t(string3);
            } else {
                a0 a02 = a0.a;
                StringBuilder stringBuilder = new StringBuilder();
                String string4 = " \u5f02\u5e38  index = ";
                stringBuilder.append(string4);
                stringBuilder.append(n9);
                object = stringBuilder.toString();
                a02.t((String)object);
            }
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

