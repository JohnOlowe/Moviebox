/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync;

import bv.a;
import bv.j;
import com.transsion.transfer.androidasync.AsyncServer;
import com.transsion.transfer.androidasync.ByteBufferList;
import com.transsion.transfer.androidasync.k;
import com.transsion.transfer.androidasync.l;
import com.transsion.transfer.androidasync.m;
import com.transsion.transfer.androidasync.s;

public class n
implements s {
    s a;
    boolean b;
    final ByteBufferList c;
    j d;
    int e;
    boolean f;

    public n(s s8) {
        ByteBufferList byteBufferList;
        this.c = byteBufferList = new ByteBufferList();
        this.e = -1 >>> 1;
        this.m(s8);
    }

    public static /* synthetic */ void e(n n8) {
        n8.r();
    }

    public static /* synthetic */ void f(n n8) {
        n8.r();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    private void r() {
        boolean bl = this.b;
        if (bl) {
            return;
        }
        Object object = this.c;
        // MONITORENTER : object
        Object object2 = this.a;
        ByteBufferList byteBufferList = this.c;
        object2.l(byteBufferList);
        object2 = this.c;
        boolean bl2 = ((ByteBufferList)object2).s();
        // MONITOREXIT : object
        if (bl2 && (bl = this.f)) {
            object = this.a;
            object.d();
        }
        if (!bl2) return;
        object = this.d;
        if (object == null) return;
        object.a();
    }

    public AsyncServer a() {
        return this.a.a();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void d() {
        Object object;
        Object object2 = this.a().o();
        if (object2 != (object = Thread.currentThread())) {
            object2 = this.a();
            object = new m(this);
            ((AsyncServer)object2).D((Runnable)object);
            return;
        }
        object2 = this.c;
        synchronized (object2) {
            try {
                object = this.c;
                boolean bl = ((ByteBufferList)object).r();
                if (bl) {
                    this.f = bl = true;
                    return;
                }
                // MONITOREXIT @DISABLED, blocks:[0, 2] lbl17 : MonitorExitStatement: MONITOREXIT : var1_1
                this.a.d();
                return;
            }
            catch (Throwable throwable) {}
            throw throwable;
        }
    }

    public void g(boolean bl) {
        this.b = bl;
        if (!bl) {
            this.r();
        }
    }

    public boolean h() {
        ByteBufferList byteBufferList = this.c;
        boolean bl = byteBufferList.r();
        if (!bl && !(bl = this.b)) {
            bl = false;
            byteBufferList = null;
        } else {
            bl = true;
        }
        return bl;
    }

    public j i() {
        return this.d;
    }

    protected void j(ByteBufferList byteBufferList) {
    }

    public int k() {
        return this.c.C();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public void l(ByteBufferList object) {
        Object object2;
        Object object3 = this.a().o();
        if (object3 != (object2 = Thread.currentThread())) {
            object3 = this.c;
            // MONITORENTER : object3
            object2 = this.c;
            int n8 = ((ByteBufferList)object2).C();
            int n9 = this.e;
            if (n8 >= n9) {
                // MONITOREXIT : object3
                return;
            }
            this.j((ByteBufferList)object);
            object2 = this.c;
            ((ByteBufferList)object).f((ByteBufferList)object2);
            // MONITOREXIT : object3
            object = this.a();
            object3 = new l(this);
            ((AsyncServer)object).D((Runnable)object3);
            return;
        }
        this.j((ByteBufferList)object);
        boolean bl = this.h();
        if (!bl) {
            object3 = this.a;
            object3.l((ByteBufferList)object);
        }
        object3 = this.c;
        // MONITORENTER : object3
        object2 = this.c;
        ((ByteBufferList)object).f((ByteBufferList)object2);
        // MONITOREXIT : object3
    }

    public void m(s s8) {
        this.a = s8;
        k k8 = new k(this);
        s8.o(k8);
    }

    public void o(j j8) {
        this.d = j8;
    }

    public void p(a a9) {
        this.a.p(a9);
    }

    public void q(int n8) {
        this.e = n8;
    }
}

