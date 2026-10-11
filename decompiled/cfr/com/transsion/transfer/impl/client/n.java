/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.impl.client;

import com.transsion.transfer.androidasync.http.AsyncHttpClient;
import com.transsion.transfer.androidasync.http.AsyncHttpClient$g;
import com.transsion.transfer.androidasync.http.j;
import com.transsion.transfer.impl.client.TransferClient;
import com.transsion.transfer.impl.client.TransferClient$a;
import com.transsion.transfer.impl.client.n$a;
import com.transsion.transfer.impl.client.n$b;
import com.transsion.transfer.impl.entity.FileData;
import com.transsion.transfer.impl.f;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import jv.a;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

public final class n {
    public static final n$a i;
    private final AsyncHttpClient a;
    private final String b;
    private final String c;
    private final String d;
    private final f e;
    private final List f;
    private final List g;
    private boolean h;

    static {
        n$a n$a;
        i = n$a = new n$a(null);
    }

    public n(AsyncHttpClient arrayList, String string2, String string3, String string4, f f9) {
        Intrinsics.h(arrayList, "httpClient");
        Intrinsics.h(string2, "clientIp");
        Intrinsics.h(string3, "transferId");
        Intrinsics.h(string4, "urlPath");
        Intrinsics.h(f9, "listener");
        this.a = arrayList;
        this.b = string2;
        this.c = string3;
        this.d = string4;
        this.e = f9;
        this.f = arrayList = new ArrayList();
        this.g = arrayList = new ArrayList();
    }

    public static final /* synthetic */ f a(n n8) {
        return n8.e;
    }

    public static final /* synthetic */ List b(n n8) {
        return n8.g;
    }

    public static final /* synthetic */ void c(n n8) {
        n8.f();
    }

    public static final /* synthetic */ void d(n n8, boolean bl) {
        n8.h = bl;
    }

    private final void f() {
        Object object = this.g;
        boolean bl = object.isEmpty();
        if (bl && !(bl = (object = (Collection)this.f).isEmpty())) {
            object = this.g;
            Object e9 = this.f.remove(0);
            object.add(e9);
        }
        if (!(bl = (object = (Collection)this.g).isEmpty()) && !(bl = this.h)) {
            object = Result.Companion;
            object = this.g;
            object = object.get(0);
            object = (FileData)object;
            this.g((FileData)object);
            object = Unit.a;
            try {
                object = Result.constructor-impl(object);
            }
            catch (Throwable throwable) {
                object = Result.constructor-impl(ResultKt.a(throwable));
            }
            Result.box-impl(object);
        }
    }

    private final void g(FileData fileData) {
        Object object = fileData.getTempCoverFile();
        Object object2 = fileData.getCoverFile();
        Object object3 = fileData.getCoverUrl();
        int n8 = 2;
        AsyncHttpClient asyncHttpClient = null;
        Object object4 = "/";
        String string2 = null;
        boolean bl = StringsKt.W((String)object3, (String)object4, false, n8, null);
        if (bl && !(bl = ((File)object2).exists())) {
            this.h = true;
            object3 = fileData.getCoverUrl();
            String string3 = ((File)object).getAbsolutePath();
            asyncHttpClient = this.a;
            object4 = TransferClient.t;
            string2 = this.d;
            object3 = jv.a.b((String)object3);
            CharSequence charSequence = new StringBuilder();
            charSequence.append(string2);
            charSequence.append("/client/fetchFile?file=");
            charSequence.append((String)object3);
            object3 = charSequence.toString();
            string2 = this.b;
            charSequence = this.c;
            object3 = ((TransferClient$a)object4).c((String)object3, string2, (String)charSequence);
            object4 = new n$b(this, (File)object, (File)object2, fileData);
            asyncHttpClient.t((j)object3, string3, (AsyncHttpClient$g)object4);
            return;
        }
        object = this.e;
        object2 = fileData.getFileRemotePath();
        object.o((String)object2);
        this.g.remove(fileData);
        this.f();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void e(List collection) {
        synchronized (this) {
            Object object = "files";
            Intrinsics.h(collection, (String)object);
            object = this.f;
            collection = collection;
            object.addAll(collection);
            this.f();
            return;
        }
    }
}

