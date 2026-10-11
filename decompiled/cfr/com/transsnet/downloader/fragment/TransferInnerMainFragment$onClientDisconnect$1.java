/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import com.transsnet.downloader.fragment.TransferInnerMainFragment;
import com.transsnet.downloader.widget.TransferBottomToolsView;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import lg.a;
import lg.a$a;
import py.l0;

final class TransferInnerMainFragment$onClientDisconnect$1
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ TransferInnerMainFragment this$0;

    TransferInnerMainFragment$onClientDisconnect$1(TransferInnerMainFragment transferInnerMainFragment, Continuation continuation) {
        this.this$0 = transferInnerMainFragment;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        TransferInnerMainFragment transferInnerMainFragment = this.this$0;
        object = new TransferInnerMainFragment$onClientDisconnect$1(transferInnerMainFragment, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (TransferInnerMainFragment$onClientDisconnect$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((TransferInnerMainFragment$onClientDisconnect$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            boolean bl;
            ResultKt.b(object);
            object = TransferInnerMainFragment.P0(this.this$0);
            n8 = 0;
            Object object2 = null;
            object = object != null ? object.j() : null;
            if (object == null || !(bl = object.length())) {
                object = TransferInnerMainFragment.N0(this.this$0);
            }
            Object object3 = a.a;
            String string2 = TransferInnerMainFragment.O0(this.this$0);
            CharSequence charSequence = new StringBuilder();
            charSequence.append(string2);
            charSequence.append(" TransferMainFragment \u5ba2\u6237\u7aef ,onSocketLost, \u65ad\u5f00\u8fde\u63a5\uff0c serverInfo:");
            charSequence.append((String)object);
            charSequence = charSequence.toString();
            int n9 = 4;
            string2 = "Transfer_d";
            int n10 = 0;
            a$a.v((a$a)object3, string2, (String)charSequence, false, n9, null);
            object3 = (l0)this.this$0.getMViewBinding();
            if (object3 != null && (object3 = ((l0)object3).d) != null) {
                string2 = "status_default";
                ((TransferBottomToolsView)object3).changeStatus(string2);
            }
            if ((object3 = (l0)this.this$0.getMViewBinding()) != null && (object3 = ((l0)object3).d) != null) {
                string2 = "icon_status_close";
                ((TransferBottomToolsView)object3).setLeftIconStatus(string2);
            }
            object3 = (l0)this.this$0.getMViewBinding();
            string2 = null;
            if (object3 != null && (object3 = ((l0)object3).d) != null) {
                charSequence = "SEND_STATUS_NONE";
                n10 = 2;
                TransferBottomToolsView.setSendIconStatus$default((TransferBottomToolsView)object3, (String)charSequence, 0, n10, null);
            }
            if ((object2 = (l0)this.this$0.getMViewBinding()) != null && (object2 = ((l0)object2).d) != null) {
                bl = true;
                ((TransferBottomToolsView)object2).showConnectUI(bl);
            }
            if ((object2 = (l0)this.this$0.getMViewBinding()) != null && (object2 = ((l0)object2).d) != null) {
                ((TransferBottomToolsView)object2).showConnectContent(false, (String)object);
            }
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

