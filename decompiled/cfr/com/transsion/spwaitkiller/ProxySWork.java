/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.spwaitkiller;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import com.transsion.spwaitkiller.ProxySWork$AboveAndroid12Processor;
import com.transsion.spwaitkiller.a;
import java.util.AbstractCollection;
import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;

public final class ProxySWork
extends LinkedList {
    private final ProxySWork$AboveAndroid12Processor aboveAndroid12Processor;
    private final LinkedList proxy;
    private Handler sHandler;

    public ProxySWork(LinkedList object, Looper looper, ProxySWork$AboveAndroid12Processor proxySWork$AboveAndroid12Processor) {
        Intrinsics.h(object, "proxy");
        Intrinsics.h(looper, "looper");
        this.proxy = object;
        this.aboveAndroid12Processor = proxySWork$AboveAndroid12Processor;
        this.sHandler = object = new Handler(looper);
    }

    public static /* synthetic */ void a(LinkedList linkedList) {
        ProxySWork.delegateWork$lambda$0(linkedList);
    }

    private final void delegateWork() {
        Object object = this.proxy;
        int n8 = ((LinkedList)object).size();
        if (n8 == 0) {
            return;
        }
        object = this.proxy.clone();
        Intrinsics.f(object, "null cannot be cast to non-null type java.util.LinkedList<java.lang.Runnable>");
        object = (LinkedList)object;
        this.proxy.clear();
        Handler handler = this.sHandler;
        if (handler != null) {
            a a9 = new a((LinkedList)object);
            handler.post(a9);
        }
    }

    private static final void delegateWork$lambda$0(LinkedList object) {
        boolean bl;
        object = ((AbstractCollection)object).iterator();
        Object object2 = "iterator(...)";
        Intrinsics.g(object, (String)object2);
        while (bl = object.hasNext()) {
            object2 = object.next();
            String string2 = "next(...)";
            Intrinsics.g(object2, string2);
            object2 = (Runnable)object2;
            object2.run();
        }
    }

    public boolean add(Object object) {
        return this.proxy.add(object);
    }

    public void clear() {
        this.proxy.clear();
    }

    public Object clone() {
        LinkedList linkedList;
        int n8 = Build.VERSION.SDK_INT;
        int n9 = 31;
        if (n8 < n9) {
            this.delegateWork();
            linkedList = new LinkedList();
        } else {
            linkedList = this.proxy.clone();
            Intrinsics.e(linkedList);
        }
        return linkedList;
    }

    public int getSize() {
        int n8 = Build.VERSION.SDK_INT;
        int n9 = 31;
        if (n8 >= n9) {
            this.delegateWork();
            ProxySWork$AboveAndroid12Processor proxySWork$AboveAndroid12Processor = this.aboveAndroid12Processor;
            if (proxySWork$AboveAndroid12Processor != null) {
                proxySWork$AboveAndroid12Processor.reProxySWork();
            }
            n8 = 0;
            proxySWork$AboveAndroid12Processor = null;
        } else {
            LinkedList linkedList = this.proxy;
            n8 = linkedList.size();
        }
        return n8;
    }

    public boolean isEmpty() {
        return true;
    }
}

