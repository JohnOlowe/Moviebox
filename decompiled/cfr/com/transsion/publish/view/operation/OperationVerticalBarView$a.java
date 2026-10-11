/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.view.operation;

import android.content.Context;
import android.view.View;
import com.transsion.publish.view.operation.OperationBean;
import com.transsion.publish.view.operation.OperationVerticalBarView;
import kotlin.jvm.internal.Intrinsics;
import op.b;

public final class OperationVerticalBarView$a
implements b {
    final /* synthetic */ OperationVerticalBarView a;
    final /* synthetic */ View b;

    OperationVerticalBarView$a(OperationVerticalBarView operationVerticalBarView, View view) {
        this.a = operationVerticalBarView;
        this.b = view;
    }

    public void a(OperationBean object, int n8) {
        Object object2 = "item";
        Intrinsics.h(object, (String)object2);
        boolean n9 = ((OperationBean)object).getStatus();
        int n10 = 3;
        if (!n9 && n8 != n10) {
            return;
        }
        int n11 = ((OperationBean)object).getType();
        String string2 = "getContext(...)";
        if (n11 != 0) {
            int n12 = 1;
            if (n11 != n12) {
                int n13 = 2;
                if (n11 != n13) {
                    if (n11 != n10) {
                        int n14 = 4;
                        if (n11 == n14 && (object = OperationVerticalBarView.access$getListener$p(this.a)) != null) {
                            object2 = this.b.getContext();
                            Intrinsics.g(object2, string2);
                            object.startLink((Context)object2);
                        }
                    } else {
                        object = OperationVerticalBarView.access$getListener$p(this.a);
                        if (object != null) {
                            object2 = this.b.getContext();
                            Intrinsics.g(object2, string2);
                            object.startWork((Context)object2);
                        }
                    }
                } else {
                    object = OperationVerticalBarView.access$getListener$p(this.a);
                    if (object != null) {
                        object2 = this.b.getContext();
                        Intrinsics.g(object2, string2);
                        object.startAudio((Context)object2);
                    }
                }
            } else {
                object = OperationVerticalBarView.access$getListener$p(this.a);
                if (object != null) {
                    object2 = this.b.getContext();
                    Intrinsics.g(object2, string2);
                    object.startVideo((Context)object2);
                }
            }
        } else {
            object = OperationVerticalBarView.access$getListener$p(this.a);
            if (object != null) {
                object2 = this.b.getContext();
                Intrinsics.g(object2, string2);
                object.startPhoto((Context)object2);
            }
        }
    }
}

