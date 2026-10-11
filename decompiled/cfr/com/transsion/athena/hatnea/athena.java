/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.athena.hatnea;

import android.text.TextUtils;
import com.transsion.athena.config.data.model.anehat;
import com.transsion.athena.hatnea.anateh;
import com.transsion.athena.hatnea.atenha;
import com.transsion.athena.hatnea.athena$aethna;
import com.transsion.athena.hatnea.b;
import com.transsion.athena.hatnea.c;
import com.transsion.athena.hatnea.enatha;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Deque;
import java.util.Iterator;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class athena {
    private static volatile athena a;
    private final Deque b;
    private ThreadPoolExecutor c;

    private athena() {
        ArrayDeque arrayDeque;
        this.b = arrayDeque = new ArrayDeque();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static athena a() {
        Object object = a;
        if (object != null) return a;
        object = athena.class;
        synchronized (object) {
            try {
                athena athena2 = a;
                if (athena2 != null) return a;
                a = athena2 = new athena();
                return a;
            }
            catch (Throwable throwable) {}
            throw throwable;
        }
    }

    private static /* synthetic */ boolean a(String string2, anateh anateh2) {
        return TextUtils.equals(anateh2.b(), string2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean c() {
        synchronized (this) {
            Deque deque = this.b;
            c c9 = new c();
            boolean bl = anehat.a((Collection)deque, c9);
            if (bl <= false) return false;
            return true;
        }
    }

    private static /* synthetic */ boolean c(anateh anateh2) {
        return anateh2 instanceof atenha;
    }

    public static /* synthetic */ boolean d(anateh anateh2) {
        return athena.c(anateh2);
    }

    public static /* synthetic */ boolean e(String string2, anateh anateh2) {
        return athena.a(string2, anateh2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public int a(String string2) {
        synchronized (this) {
            Deque deque = this.b;
            b b9 = new b(string2);
            return anehat.a((Collection)deque, b9);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public void a(anateh anateh2) {
        block9: {
            // MONITORENTER : this
            Object object = anateh2.b();
            int n8 = this.a((String)object);
            if (n8 > 0) break block9;
            n8 = this.c() ? 1 : 0;
            if (n8 != 0) {
                return;
            }
            object = this.b;
            object.add(anateh2);
            // MONITORENTER : this
            object = this.c;
            if (object == null) {
                TimeUnit timeUnit = TimeUnit.SECONDS;
                LinkedBlockingQueue<Runnable> linkedBlockingQueue = new LinkedBlockingQueue<Runnable>();
                athena$aethna athena$aethna = new athena$aethna();
                int n9 = 2;
                long l8 = 0L;
                int n10 = 2;
                this.c = object = new ThreadPoolExecutor(n10, n9, l8, timeUnit, linkedBlockingQueue, athena$aethna);
            }
            object = this.c;
            // MONITOREXIT : this
            ((ThreadPoolExecutor)object).execute(anateh2);
            // MONITOREXIT : this
            return;
        }
        // MONITOREXIT : this
    }

    public void b() {
        boolean bl;
        Iterator iterator = this.b.iterator();
        while (bl = iterator.hasNext()) {
            Runnable runnable2 = (anateh)iterator.next();
            boolean bl2 = runnable2 instanceof enatha;
            if (!bl2) continue;
            runnable2 = (enatha)runnable2;
            Thread thread = ((anateh)runnable2).b;
            if (thread == null || (bl2 = thread.isInterrupted())) continue;
            runnable2 = ((anateh)runnable2).b;
            ((Thread)runnable2).interrupt();
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void b(anateh anateh2) {
        synchronized (this) {
            Deque deque = this.b;
            deque.remove(anateh2);
            return;
        }
    }
}

