/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.view;

import android.os.Handler;
import android.os.Message;
import com.transsion.publish.view.BaseFloatView;
import kotlin.jvm.internal.Intrinsics;

public final class BaseFloatView$b
extends Handler {
    final /* synthetic */ BaseFloatView a;

    BaseFloatView$b(BaseFloatView baseFloatView) {
        this.a = baseFloatView;
    }

    public void handleMessage(Message object) {
        String string2 = "msg";
        Intrinsics.h(object, string2);
        super.handleMessage((Message)object);
        int n8 = ((Message)object).what;
        int n9 = 1;
        if (n8 == n9) {
            object = this.a;
            ((BaseFloatView)object).dismiss();
        }
    }
}

