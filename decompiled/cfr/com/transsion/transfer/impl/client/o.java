/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.impl.client;

import com.transsion.transfer.androidasync.http.AsyncHttpClient;
import com.transsion.transfer.androidasync.http.AsyncHttpClient$g;
import com.transsion.transfer.androidasync.http.Headers;
import com.transsion.transfer.androidasync.http.j;
import com.transsion.transfer.impl.TaskState;
import com.transsion.transfer.impl.client.TransferClient;
import com.transsion.transfer.impl.client.TransferClient$a;
import com.transsion.transfer.impl.client.o$a;
import com.transsion.transfer.impl.client.o$b;
import com.transsion.transfer.impl.client.o$c;
import com.transsion.transfer.impl.entity.FileData;
import com.transsion.transfer.impl.entity.FileData$a;
import com.transsion.transfer.impl.f;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import jv.a;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

public final class o {
    public static final o$a r;
    private final AsyncHttpClient a;
    private final String b;
    private final String c;
    private final String d;
    private final f e;
    private final Function2 f;
    private boolean g;
    private com.transsion.transfer.androidasync.future.f h;
    private long i;
    private final List j;
    private final List k;
    private final List l;
    private final List m;
    private final Map n;
    private boolean o;
    private Long p;
    private final o$c q;

    static {
        o$a o$a;
        r = o$a = new o$a(null);
    }

    public o(AsyncHttpClient object, String string2, String string3, String string4, f f9, Function2 function2) {
        Intrinsics.h(object, "httpClient");
        Intrinsics.h(string2, "clientIp");
        Intrinsics.h(string3, "transferId");
        Intrinsics.h(string4, "urlPath");
        Intrinsics.h(f9, "listener");
        Intrinsics.h(function2, "completeListener");
        this.a = object;
        this.b = string2;
        this.c = string3;
        this.d = string4;
        this.e = f9;
        this.f = function2;
        object = new ArrayList();
        this.j = object;
        object = new ArrayList();
        this.k = object;
        object = new ArrayList();
        this.l = object;
        object = new ArrayList();
        this.m = object;
        this.n = object;
        object = 0L;
        this.p = object;
        this.q = object = new o$c(this);
    }

    public static final /* synthetic */ List a(o o8) {
        return o8.m;
    }

    public static final /* synthetic */ Function2 b(o o8) {
        return o8.f;
    }

    public static final /* synthetic */ boolean c(o o8) {
        return o8.g;
    }

    public static final /* synthetic */ List d(o o8) {
        return o8.l;
    }

    public static final /* synthetic */ Long e(o o8) {
        return o8.p;
    }

    public static final /* synthetic */ long f(o o8) {
        return o8.i;
    }

    public static final /* synthetic */ f g(o o8) {
        return o8.e;
    }

    public static final /* synthetic */ Map h(o o8) {
        return o8.n;
    }

    public static final /* synthetic */ o$c i(o o8) {
        return o8.q;
    }

    public static final /* synthetic */ List j(o o8) {
        return o8.k;
    }

    public static final /* synthetic */ List k(o o8) {
        return o8.j;
    }

    public static final /* synthetic */ void l(o o8) {
        o8.r();
    }

    public static final /* synthetic */ void m(o o8, Long l8) {
        o8.p = l8;
    }

    public static final /* synthetic */ void n(o o8, long l8) {
        o8.i = l8;
    }

    public static final /* synthetic */ void o(o o8, boolean bl) {
        o8.o = bl;
    }

    private final void r() {
        boolean bl = this.g;
        if (bl) {
            return;
        }
        Object object = this.k;
        bl = object.isEmpty();
        if (bl && !(bl = (object = (Collection)this.j).isEmpty())) {
            object = this.k;
            Object e9 = this.j.remove(0);
            object.add(e9);
        }
        if (!(bl = (object = (Collection)this.k).isEmpty()) && !(bl = this.o)) {
            object = (FileData)this.k.get(0);
            this.s((FileData)object);
        }
    }

    private final void s(FileData object) {
        long l8;
        String string2 = ((FileData)object).getFileReceiveCachePath();
        Object object2 = new File(string2);
        object2 = ((File)object2).getParentFile();
        long l9 = 0L;
        long l10 = object2 != null ? ((File)object2).getFreeSpace() : l9;
        long l11 = l10 - (l8 = ((FileData)object).getFileSize());
        long l12 = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
        if (l12 < 0) {
            f f9 = this.e;
            String string3 = ((FileData)object).getFileRemotePath();
            TaskState taskState = TaskState.SPACE_LIMIT;
            long l13 = ((FileData)object).getFileSize();
            f9.I(string3, taskState, 0L, l13, 0L, null);
            this.k.remove(object);
            this.r();
            return;
        }
        object2 = new StringBuilder();
        ((StringBuilder)object2).append("receiveFile:start:");
        ((StringBuilder)object2).append(object);
        ((StringBuilder)object2).append(" ");
        this.o = true;
        object2 = FileData.Companion;
        Object object3 = TaskState.CONNECTING;
        l12 = ((FileData$a)object2).a((TaskState)((Object)object3));
        ((FileData)object).setState((int)l12);
        ((FileData)object).filePrepare();
        object2 = ((FileData)object).getTempFile();
        Object object4 = ((FileData)object).getTempBackFile();
        boolean bl = ((File)object2).exists();
        Object object5 = bl ? object4 : object2;
        boolean bl2 = ((File)object2).exists();
        if (bl2) {
            l9 = ((File)object2).length();
        }
        this.p = object2 = Long.valueOf(System.currentTimeMillis());
        object4 = this.e;
        Object object6 = ((FileData)object).getFileRemotePath();
        long l14 = ((FileData)object).getFileSize();
        object4.I((String)object6, (TaskState)((Object)object3), l9, l14, 0L, null);
        object2 = this.a;
        object4 = TransferClient.t;
        object6 = this.d;
        object3 = jv.a.b(((FileData)object).getFileRemotePath());
        CharSequence charSequence = new StringBuilder();
        ((StringBuilder)charSequence).append((String)object6);
        ((StringBuilder)charSequence).append("/client/fetchFile?file=");
        ((StringBuilder)charSequence).append((String)object3);
        object6 = ((StringBuilder)charSequence).toString();
        object3 = this.b;
        charSequence = this.c;
        object4 = ((TransferClient$a)object4).c((String)object6, (String)object3, (String)charSequence);
        object6 = new StringBuilder();
        ((StringBuilder)object6).append("transferFile: bytes=");
        ((StringBuilder)object6).append(l9);
        object3 = "-";
        ((StringBuilder)object6).append((String)object3);
        object6 = new StringBuilder();
        ((StringBuilder)object6).append("transferFile: fileData=");
        ((StringBuilder)object6).append(object);
        object6 = ((j)object4).h();
        charSequence = new StringBuilder();
        ((StringBuilder)charSequence).append("bytes=");
        ((StringBuilder)charSequence).append(l9);
        ((StringBuilder)charSequence).append((String)object3);
        object3 = ((StringBuilder)charSequence).toString();
        ((Headers)object6).a("Range", (String)object3);
        object6 = Unit.a;
        object6 = ((File)object5).getAbsolutePath();
        object3 = new o$b(this, (FileData)object, l9);
        this.h = object = ((AsyncHttpClient)object2).t((j)object4, (String)object6, (AsyncHttpClient$g)object3);
    }

    public final void p(List object) {
        boolean bl;
        Object object2;
        Iterator iterator;
        int n8;
        Intrinsics.h(object, "files");
        int n9 = 0;
        this.g = false;
        Object object3 = new ArrayList();
        Iterable iterable = object;
        iterable = (Iterable)object;
        Object object4 = iterable.iterator();
        while ((n8 = object4.hasNext()) != 0) {
            Object var10_10;
            boolean bl2;
            Object object5;
            String string2;
            boolean bl3;
            FileData fileData;
            block8: {
                block7: {
                    fileData = (FileData)object4.next();
                    iterator = ((Iterable)this.k).iterator();
                    do {
                        bl2 = iterator.hasNext();
                        var10_10 = null;
                        if (!bl2) break block7;
                        object2 = iterator.next();
                        object5 = object2;
                        object5 = (FileData)object2;
                    } while (!(bl3 = Intrinsics.c(string2 = fileData.getFileRemotePath(), object5 = ((FileData)object5).getFileRemotePath())));
                    break block8;
                }
                bl2 = false;
                object2 = null;
            }
            if (object2 == null) {
                iterator = ((Iterable)this.j).iterator();
                while (bl2 = iterator.hasNext()) {
                    object2 = iterator.next();
                    object5 = object2;
                    object5 = (FileData)object2;
                    string2 = fileData.getFileRemotePath();
                    bl3 = Intrinsics.c(string2, object5 = ((FileData)object5).getFileRemotePath());
                    if (!bl3) continue;
                    var10_10 = object2;
                    break;
                }
                if (var10_10 == null) continue;
            }
            object3.add(fileData);
        }
        int n10 = object3.isEmpty();
        if (n10 == 0) {
            object.removeAll((Collection<?>)object3);
        }
        object = this.j;
        n9 = 10;
        n10 = MapsKt.e(CollectionsKt.v((Iterable)object, n9));
        n8 = 16;
        n10 = RangesKt.f(n10, n8);
        iterator = new Iterator(n10);
        object = object.iterator();
        while ((n10 = (int)(object.hasNext() ? 1 : 0)) != 0) {
            object4 = object.next();
            object2 = object4;
            object2 = ((FileData)object4).getFileRemotePath();
            iterator.put(object2, object4);
        }
        int n11 = RangesKt.f(MapsKt.e(CollectionsKt.v(iterable, n9)), n8);
        object3 = new LinkedHashMap(n11);
        object = iterable.iterator();
        while (bl = object.hasNext()) {
            iterable = object.next();
            object4 = iterable;
            object4 = ((FileData)((Object)iterable)).getFileRemotePath();
            object3.put(object4, iterable);
        }
        object = CollectionsKt.R0(MapsKt.o(iterator, object3).values());
        this.j.clear();
        object3 = this.j;
        object = (Collection)object;
        object3.addAll(object);
        this.r();
    }

    public final void q() {
        com.transsion.transfer.androidasync.future.f f9 = this.h;
        boolean bl = true;
        if (f9 != null) {
            f9.cancel(bl);
        }
        this.g = bl;
        this.k.clear();
        this.j.clear();
        this.m.clear();
        this.l.clear();
        this.n.clear();
    }

    public final void t(FileData fileData) {
        if (fileData != null) {
            List list2 = this.k;
            boolean bl = list2.contains(fileData);
            if (!bl) {
                list2 = this.j;
                list2.remove(fileData);
            }
            this.k.remove(fileData);
            list2 = this.k;
            list2.add(0, fileData);
        }
        this.r();
    }
}

