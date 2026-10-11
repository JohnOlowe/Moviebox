/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.impl.server.service;

import bv.e;
import com.transsion.transfer.impl.TaskState;
import com.transsion.transfer.impl.i;
import com.transsion.transfer.impl.server.service.a;
import com.transsion.transfer.impl.server.service.a$a;
import kotlin.jvm.internal.Ref$LongRef;

public final class a$b
implements e {
    final /* synthetic */ a a;
    final /* synthetic */ String b;
    final /* synthetic */ String c;
    final /* synthetic */ Ref$LongRef d;
    final /* synthetic */ long e;
    final /* synthetic */ Ref$LongRef f;

    a$b(a a9, String string2, String string3, Ref$LongRef ref$LongRef, long l8, Ref$LongRef ref$LongRef2) {
        this.a = a9;
        this.b = string2;
        this.c = string3;
        this.d = ref$LongRef;
        this.e = l8;
        this.f = ref$LongRef2;
    }

    public void a(long l8, long l9) {
        long l10 = System.currentTimeMillis();
        Object object = this.f;
        long l11 = ((Ref$LongRef)object).element;
        long l12 = (l10 -= l11) - (l11 = 2000L);
        long l13 = l12 == 0L ? 0 : (l12 < 0L ? -1 : 1);
        if (l13 < 0) {
            return;
        }
        ((Ref$LongRef)object).element = l10 = System.currentTimeMillis();
        i i8 = com.transsion.transfer.impl.server.service.a.a(this.a);
        object = this.b;
        String string2 = this.c;
        long l14 = this.d.element;
        l8 += l14;
        long l15 = l9 + l14;
        l14 = l8;
        i8.h((String)object, string2, l8, l15);
    }

    public void b(Exception object) {
        Object object2 = com.transsion.transfer.impl.server.service.a.c;
        ((a$a)object2).a();
        object2 = object != null ? object.getMessage() : null;
        Object object3 = new StringBuilder();
        ((StringBuilder)object3).append("transfer file onComplete: ");
        ((StringBuilder)object3).append((String)object2);
        object2 = this.a;
        object3 = com.transsion.transfer.impl.server.service.a.a((a)object2);
        String string2 = this.b;
        String string3 = this.c;
        object = object == null ? TaskState.FINISH : TaskState.ERROR;
        long l8 = this.e;
        object3.K(string2, string3, (TaskState)((Object)object), l8, l8);
    }
}

