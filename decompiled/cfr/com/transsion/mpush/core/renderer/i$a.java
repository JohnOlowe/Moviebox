/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mpush.core.renderer;

import android.graphics.Bitmap;
import com.transsion.mpush.api.IPushImageLoader$Callback;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import lg.a$a;

public final class i$a
implements IPushImageLoader$Callback {
    final /* synthetic */ AtomicBoolean a;
    final /* synthetic */ Continuation b;

    i$a(AtomicBoolean atomicBoolean, Continuation continuation) {
        this.a = atomicBoolean;
        this.b = continuation;
    }

    public void onFailed(Exception object) {
        Object object2 = this.a;
        a$a a$a = null;
        boolean bl = true;
        boolean bl2 = ((AtomicBoolean)object2).compareAndSet(false, bl);
        if (bl2) {
            a$a = lg.a.a;
            object2 = new StringBuilder();
            ((StringBuilder)object2).append("suspendLoadImage: failed ");
            ((StringBuilder)object2).append(object);
            String string2 = ((StringBuilder)object2).toString();
            int n8 = 4;
            String string3 = "M_PUSH_SDK";
            a$a.l(a$a, string3, string2, false, n8, null);
            object = this.b;
            bl2 = false;
            object2 = Result.constructor-impl(null);
            object.resumeWith(object2);
        }
    }

    public void onSuccess(Bitmap object) {
        Intrinsics.h(object, "bitmap");
        Object object2 = this.a;
        a$a a$a = null;
        boolean bl = true;
        boolean bl2 = ((AtomicBoolean)object2).compareAndSet(false, bl);
        if (bl2) {
            a$a = lg.a.a;
            String[] stringArray = new String[]{"suspendLoadImage: success"};
            int n8 = 4;
            String string2 = "M_PUSH_SDK";
            a$a.r(a$a, string2, stringArray, false, n8, null);
            object2 = this.b;
            object = Result.constructor-impl(object);
            object2.resumeWith(object);
        }
    }
}

