/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.impl.client;

import com.transsion.transfer.androidasync.http.AsyncHttpClient$g;
import com.transsion.transfer.androidasync.http.k;
import com.transsion.transfer.impl.client.n;
import com.transsion.transfer.impl.entity.FileData;
import java.io.File;

public final class n$b
extends AsyncHttpClient$g {
    final /* synthetic */ n a;
    final /* synthetic */ File b;
    final /* synthetic */ File c;
    final /* synthetic */ FileData d;

    n$b(n n8, File file, File file2, FileData fileData) {
        this.a = n8;
        this.b = file;
        this.c = file2;
        this.d = fileData;
    }

    public void a(k k8, long l8, long l9) {
        super.a(k8, l8, l9);
    }

    public void b(k k8) {
    }

    public void d(Exception object, k object2, File comparable) {
        Object object3;
        object2 = null;
        if (comparable != null) {
            boolean bl = comparable.exists();
            object3 = bl;
        } else {
            boolean bl = false;
            object3 = null;
        }
        if (comparable != null) {
            long l8 = comparable.length();
            comparable = l8;
        } else {
            comparable = null;
        }
        if (object != null) {
            object2 = ((Throwable)object).getMessage();
        }
        StringBuilder stringBuilder = new StringBuilder();
        String string2 = "onCompleted: exist:";
        stringBuilder.append(string2);
        stringBuilder.append(object3);
        object3 = " , length:";
        stringBuilder.append((String)object3);
        stringBuilder.append(comparable);
        stringBuilder.append(" , e:");
        stringBuilder.append((String)object2);
        object2 = this.a;
        comparable = null;
        n.d((n)object2, false);
        if (object == null) {
            object = this.b;
            object2 = this.c;
            ((File)object).renameTo((File)object2);
            object = n.a(this.a);
            object2 = this.d.getFileRemotePath();
            object.o((String)object2);
        }
        object = n.b(this.a);
        object2 = this.d;
        object.remove(object2);
        n.c(this.a);
    }
}

