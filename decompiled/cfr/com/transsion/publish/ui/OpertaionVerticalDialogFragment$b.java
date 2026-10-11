/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.ui;

import android.content.Context;
import android.view.View;
import com.transsion.publish.ui.OpertaionVerticalDialogFragment;
import com.transsion.publish.view.operation.OperationBean;
import kotlin.jvm.internal.Intrinsics;
import op.b;

public final class OpertaionVerticalDialogFragment$b
implements b {
    final /* synthetic */ OpertaionVerticalDialogFragment a;
    final /* synthetic */ View b;

    OpertaionVerticalDialogFragment$b(OpertaionVerticalDialogFragment opertaionVerticalDialogFragment, View view) {
        this.a = opertaionVerticalDialogFragment;
        this.b = view;
    }

    public void a(OperationBean object, int n8) {
        Intrinsics.h(object, "item");
        int n9 = ((OperationBean)object).getType();
        String string2 = "getContext(...)";
        if (n9 != 0) {
            int n10 = 1;
            if (n9 != n10) {
                n10 = 2;
                if (n9 != n10) {
                    n10 = 3;
                    if (n9 != n10) {
                        n10 = 4;
                        if (n9 == n10 && (object = OpertaionVerticalDialogFragment.n0(this.a)) != null) {
                            Context context = this.b.getContext();
                            Intrinsics.g(context, string2);
                            object.startLink(context);
                        }
                    } else {
                        object = OpertaionVerticalDialogFragment.n0(this.a);
                        if (object != null) {
                            Context context = this.b.getContext();
                            Intrinsics.g(context, string2);
                            object.startWork(context);
                        }
                    }
                } else {
                    object = OpertaionVerticalDialogFragment.n0(this.a);
                    if (object != null) {
                        Context context = this.b.getContext();
                        Intrinsics.g(context, string2);
                        object.startAudio(context);
                    }
                }
            } else {
                object = OpertaionVerticalDialogFragment.n0(this.a);
                if (object != null) {
                    Context context = this.b.getContext();
                    Intrinsics.g(context, string2);
                    object.startVideo(context);
                }
            }
        } else {
            object = OpertaionVerticalDialogFragment.n0(this.a);
            if (object != null) {
                Context context = this.b.getContext();
                Intrinsics.g(context, string2);
                object.startPhoto(context);
            }
        }
    }
}

