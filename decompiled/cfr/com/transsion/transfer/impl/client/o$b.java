/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.impl.client;

import com.transsion.transfer.androidasync.http.AsyncHttpClient$g;
import com.transsion.transfer.androidasync.http.k;
import com.transsion.transfer.impl.TaskState;
import com.transsion.transfer.impl.client.o;
import com.transsion.transfer.impl.client.o$c;
import com.transsion.transfer.impl.entity.FileData;
import com.transsion.transfer.impl.f;
import java.io.File;

public final class o$b
extends AsyncHttpClient$g {
    final /* synthetic */ o a;
    final /* synthetic */ FileData b;
    final /* synthetic */ long c;

    o$b(o o8, FileData fileData, long l8) {
        this.a = o8;
        this.b = fileData;
        this.c = l8;
    }

    public void a(k object, long l8, long l9) {
        Object object2 = this.a;
        boolean bl = o.c((o)object2);
        if (bl && object != null) {
            object.close();
        }
        super.a((k)object, l8, l9);
        long l10 = System.currentTimeMillis();
        object = this.a;
        long l11 = o.f((o)object);
        l10 -= l11;
        l11 = 2000L;
        long l12 = l10 == l11 ? 0 : (l10 < l11 ? -1 : 1);
        if (l12 < 0) {
            return;
        }
        object = this.a;
        l10 = System.currentTimeMillis();
        o.n((o)object, l10);
        object2 = o.g(this.a);
        String string2 = this.b.getFileRemotePath();
        l11 = this.c;
        long l13 = l8 + l11;
        long l14 = l9 + l11;
        l11 = l13;
        object2.B(string2, l13, l14);
    }

    public void b(k k8) {
        f f9 = o.g(this.a);
        String string2 = this.b.getFileRemotePath();
        TaskState taskState = TaskState.TRANSFERRING;
        long l8 = this.c;
        long l9 = this.b.getFileSize();
        f9.I(string2, taskState, l8, l9, 0L, null);
    }

    public void d(Exception exception, k object, File object2) {
        object2 = this.a;
        FileData fileData = null;
        o.o((o)object2, false);
        if (object != null) {
            int n8 = object.b();
            object = n8;
        } else {
            boolean bl = false;
            object = null;
        }
        object2 = o.i(this.a);
        fileData = this.b;
        ((o$c)object2).a(fileData, (Integer)object, exception);
    }
}

