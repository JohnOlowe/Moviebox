/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.net;

import android.os.Handler;
import android.os.Message;
import com.transsion.baselib.net.f;
import kotlin.jvm.internal.Ref$ObjectRef;

public final class e
implements Handler.Callback {
    public final /* synthetic */ Ref$ObjectRef a;

    public /* synthetic */ e(Ref$ObjectRef ref$ObjectRef) {
        this.a = ref$ObjectRef;
    }

    public final boolean handleMessage(Message message) {
        return f.a(this.a, message);
    }
}

