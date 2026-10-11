/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.view.operation;

import android.content.Context;
import android.view.View;
import com.blankj.utilcode.util.KeyboardUtils;
import com.transsion.publish.view.operation.OperationBarView;
import com.transsion.publish.view.operation.OperationBean;
import kotlin.jvm.internal.Intrinsics;
import op.a;

public final class OperationBarView$a
implements a {
    final /* synthetic */ OperationBarView a;

    OperationBarView$a(OperationBarView operationBarView) {
        this.a = operationBarView;
    }

    public void a(OperationBean object, int n8) {
        Object object2;
        int n9;
        Object object3;
        block25: {
            block24: {
                object3 = "item";
                Intrinsics.h(object, (String)object3);
                boolean n92 = ((OperationBean)object).getStatus();
                if (!n92 && n8 != 0) break block24;
                n8 = ((OperationBean)object).getStatus() ? 1 : 0;
                n9 = 1;
                if (n8 != 0 || (n8 = ((Number)(object2 = (Number)this.a.getSelectItem().get(0))).intValue()) != n9) break block25;
            }
            return;
        }
        object2 = this.a.getRv();
        if (object2 != null) {
            KeyboardUtils.e((View)object2);
        }
        int n10 = ((OperationBean)object).getType();
        object2 = "getContext(...)";
        if (n10 != 0) {
            if (n10 != n9) {
                int n11 = 2;
                if (n10 != n11) {
                    int n12 = 3;
                    if (n10 != n12) {
                        int n13 = 4;
                        if (n10 != n13) {
                            int n14 = 6;
                            if (n10 != n14) {
                                int n15 = 8;
                                if (n10 == n15 && (object = OperationBarView.access$getListener$p(this.a)) != null) {
                                    object3 = this.a.getContext();
                                    Intrinsics.g(object3, (String)object2);
                                    object.startLocation((Context)object3);
                                }
                            } else {
                                object = OperationBarView.access$getListener$p(this.a);
                                if (object != null) {
                                    object3 = this.a.getContext();
                                    Intrinsics.g(object3, (String)object2);
                                    object.startGroup((Context)object3);
                                }
                            }
                        } else {
                            object = OperationBarView.access$getListener$p(this.a);
                            if (object != null) {
                                object3 = this.a.getContext();
                                Intrinsics.g(object3, (String)object2);
                                object.startLink((Context)object3);
                            }
                        }
                    } else {
                        object = OperationBarView.access$getListener$p(this.a);
                        if (object != null) {
                            object3 = this.a.getContext();
                            Intrinsics.g(object3, (String)object2);
                            object.startWork((Context)object3);
                        }
                    }
                } else {
                    object = OperationBarView.access$getListener$p(this.a);
                    if (object != null) {
                        object3 = this.a.getContext();
                        Intrinsics.g(object3, (String)object2);
                        object.startAudio((Context)object3);
                    }
                }
            } else {
                object = OperationBarView.access$getListener$p(this.a);
                if (object != null) {
                    object3 = this.a.getContext();
                    Intrinsics.g(object3, (String)object2);
                    object.startVideo((Context)object3);
                }
            }
        } else {
            object = OperationBarView.access$getListener$p(this.a);
            if (object != null) {
                object3 = this.a.getContext();
                Intrinsics.g(object3, (String)object2);
                object.startPhoto((Context)object3);
            }
        }
    }
}

