package com.transsion.baselib.net;

import android.os.Handler;
import android.os.Message;
import kotlin.jvm.internal.Ref;

/* compiled from: source */
public final /* synthetic */ class e implements Handler.Callback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef f52563a;

    public /* synthetic */ e(Ref.ObjectRef objectRef) {
        this.f52563a = objectRef;
    }

    public final boolean handleMessage(Message message) {
        return f.d(this.f52563a, message);
    }
}
