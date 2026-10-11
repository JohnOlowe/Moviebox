/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import android.view.View;
import com.transsnet.downloader.fragment.TransferInnerMainFragment;
import com.transsnet.downloader.fragment.j7;
import com.transsnet.downloader.widget.TransferBottomToolsView;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import lg.a;
import lg.a$a;
import py.l0;

final class TransferInnerMainFragment$onStatusChange$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ int $failCount;
    final /* synthetic */ int $transmittingCount;
    int label;
    final /* synthetic */ TransferInnerMainFragment this$0;

    TransferInnerMainFragment$onStatusChange$1(TransferInnerMainFragment transferInnerMainFragment, int n8, int n9, Continuation continuation) {
        this.this$0 = transferInnerMainFragment;
        this.$transmittingCount = n8;
        this.$failCount = n9;
        super(2, continuation);
    }

    public static /* synthetic */ void a(TransferInnerMainFragment transferInnerMainFragment, int n8, int n9) {
        TransferInnerMainFragment$onStatusChange$1.d(transferInnerMainFragment, n8, n9);
    }

    private static final void d(TransferInnerMainFragment transferInnerMainFragment, int n8, int n9) {
        CharSequence charSequence;
        Object object = (l0)transferInnerMainFragment.getMViewBinding();
        if (object != null && (object = ((l0)object).d) != null) {
            charSequence = "status_send";
            ((TransferBottomToolsView)object).changeStatus((String)charSequence);
        }
        if ((object = (l0)transferInnerMainFragment.getMViewBinding()) != null && (object = ((l0)object).d) != null) {
            charSequence = "icon_status_send";
            ((TransferBottomToolsView)object).setLeftIconStatus((String)charSequence);
        }
        a$a a$a = a.a;
        object = TransferInnerMainFragment.O0(transferInnerMainFragment);
        charSequence = new StringBuilder();
        ((StringBuilder)charSequence).append((String)object);
        ((StringBuilder)charSequence).append(" ====== onStatusChange ,\u8fde\u63a5\u6210\u529fonTaskStateChange, transmittingCount\uff1a");
        ((StringBuilder)charSequence).append(n8);
        ((StringBuilder)charSequence).append(",failCount:");
        ((StringBuilder)charSequence).append(n9);
        ((StringBuilder)charSequence).append(" ");
        String string2 = ((StringBuilder)charSequence).toString();
        a$a.v(a$a, "Transfer_d", string2, false, 4, null);
        TransferInnerMainFragment.U0(transferInnerMainFragment, n8, n9);
    }

    public final Continuation create(Object object, Continuation continuation) {
        TransferInnerMainFragment transferInnerMainFragment = this.this$0;
        int n8 = this.$transmittingCount;
        int n9 = this.$failCount;
        object = new TransferInnerMainFragment$onStatusChange$1(transferInnerMainFragment, n8, n9, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (TransferInnerMainFragment$onStatusChange$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((TransferInnerMainFragment$onStatusChange$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            object = (l0)this.this$0.getMViewBinding();
            if (object != null && (object = ((l0)object).d) != null) {
                TransferInnerMainFragment transferInnerMainFragment = this.this$0;
                int n9 = this.$transmittingCount;
                int n10 = this.$failCount;
                j7 j72 = new j7(transferInnerMainFragment, n9, n10);
                boolean bl = ((View)object).post(j72);
                Boxing.a(bl);
            }
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

