/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import com.transsnet.downloader.fragment.TransferInnerMainFragment;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import lg.a;
import lg.a$a;

final class TransferInnerMainFragment$serverConnectListener$1$invoke$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ boolean $isConnect;
    int label;
    final /* synthetic */ TransferInnerMainFragment this$0;

    TransferInnerMainFragment$serverConnectListener$1$invoke$1(TransferInnerMainFragment transferInnerMainFragment, boolean bl, Continuation continuation) {
        this.this$0 = transferInnerMainFragment;
        this.$isConnect = bl;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        TransferInnerMainFragment transferInnerMainFragment = this.this$0;
        boolean bl = this.$isConnect;
        object = new TransferInnerMainFragment$serverConnectListener$1$invoke$1(transferInnerMainFragment, bl, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (TransferInnerMainFragment$serverConnectListener$1$invoke$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((TransferInnerMainFragment$serverConnectListener$1$invoke$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int bl = this.label;
        if (bl == 0) {
            ResultKt.b(object);
            a$a a$a = a.a;
            object = TransferInnerMainFragment.O0(this.this$0);
            boolean bl2 = this.$isConnect;
            CharSequence charSequence = new StringBuilder();
            charSequence.append((String)object);
            charSequence.append(" TransferConnect listener, isConnect:");
            charSequence.append(bl2);
            String string2 = charSequence.toString();
            int n8 = 4;
            charSequence = "Transfer_d";
            a$a.v(a$a, (String)charSequence, string2, false, n8, null);
            object = this.this$0;
            boolean bl3 = this.$isConnect;
            TransferInnerMainFragment.S0((TransferInnerMainFragment)object, bl3);
            boolean bl4 = this.$isConnect;
            if (bl4) {
                object = this.this$0;
                TransferInnerMainFragment.Q0((TransferInnerMainFragment)object);
            } else {
                object = this.this$0;
                TransferInnerMainFragment.R0((TransferInnerMainFragment)object);
            }
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

