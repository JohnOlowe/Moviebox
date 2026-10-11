/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.core.pool;

import com.transsion.core.pool.TranssionPoolExecutor$DefaultThreadFactory$1;
import com.transsion.core.pool.TranssionPoolExecutor$UncaughtThrowableStrategy;
import java.util.concurrent.ThreadFactory;

final class TranssionPoolExecutor$DefaultThreadFactory
implements ThreadFactory {
    private final String a;
    private final TranssionPoolExecutor$UncaughtThrowableStrategy b;
    private final boolean c;
    private int d;

    TranssionPoolExecutor$DefaultThreadFactory(String string2, TranssionPoolExecutor$UncaughtThrowableStrategy transsionPoolExecutor$UncaughtThrowableStrategy, boolean bl) {
        this.a = string2;
        this.b = transsionPoolExecutor$UncaughtThrowableStrategy;
        this.c = bl;
    }

    static /* synthetic */ boolean a(TranssionPoolExecutor$DefaultThreadFactory transsionPoolExecutor$DefaultThreadFactory) {
        return transsionPoolExecutor$DefaultThreadFactory.c;
    }

    static /* synthetic */ TranssionPoolExecutor$UncaughtThrowableStrategy b(TranssionPoolExecutor$DefaultThreadFactory transsionPoolExecutor$DefaultThreadFactory) {
        return transsionPoolExecutor$DefaultThreadFactory.b;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public Thread newThread(Runnable runnable2) {
        synchronized (this) {
            int n8;
            CharSequence charSequence = new StringBuilder();
            String string2 = "zero-";
            charSequence.append(string2);
            string2 = this.a;
            charSequence.append(string2);
            string2 = "-thread-";
            charSequence.append(string2);
            int n9 = this.d;
            charSequence.append(n9);
            charSequence = charSequence.toString();
            TranssionPoolExecutor$DefaultThreadFactory$1 transsionPoolExecutor$DefaultThreadFactory$1 = new TranssionPoolExecutor$DefaultThreadFactory$1(this, runnable2, (String)charSequence);
            this.d = n8 = this.d + 1;
            return transsionPoolExecutor$DefaultThreadFactory$1;
        }
    }
}

