/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.core.pool;

import com.transsion.core.pool.TranssionPoolExecutor;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;

public class TranssionPoolExecutor$ComparableFutureTask
extends FutureTask
implements Comparable {
    private Object object;
    final /* synthetic */ TranssionPoolExecutor this$0;

    public TranssionPoolExecutor$ComparableFutureTask(TranssionPoolExecutor transsionPoolExecutor, Runnable runnable2, Object object) {
        this.this$0 = transsionPoolExecutor;
        super(runnable2, object);
        this.object = runnable2;
    }

    public TranssionPoolExecutor$ComparableFutureTask(TranssionPoolExecutor transsionPoolExecutor, Callable callable) {
        this.this$0 = transsionPoolExecutor;
        super(callable);
        this.object = callable;
    }

    public int compareTo(TranssionPoolExecutor$ComparableFutureTask object) {
        boolean bl;
        boolean bl2;
        Class<?> clazz;
        if (this == object) {
            return 0;
        }
        if (object == null) {
            return -1;
        }
        Class<?> clazz2 = this.object;
        if (clazz2 != null && (clazz = ((TranssionPoolExecutor$ComparableFutureTask)object).object) != null && (bl2 = (clazz2 = clazz2.getClass()).equals(clazz = ((TranssionPoolExecutor$ComparableFutureTask)object).object.getClass())) && (bl = (clazz2 = this.object) instanceof Comparable)) {
            clazz2 = (Comparable)((Object)clazz2);
            object = ((TranssionPoolExecutor$ComparableFutureTask)object).object;
            return clazz2.compareTo(object);
        }
        return 0;
    }
}

