/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.core.pool;

import com.transsion.core.pool.TranssionPoolExecutor$UncaughtThrowableStrategy$1;
import com.transsion.core.pool.TranssionPoolExecutor$UncaughtThrowableStrategy$2;
import com.transsion.core.pool.TranssionPoolExecutor$a;

public class TranssionPoolExecutor$UncaughtThrowableStrategy
extends Enum {
    private static final /* synthetic */ TranssionPoolExecutor$UncaughtThrowableStrategy[] $VALUES;
    public static final TranssionPoolExecutor$UncaughtThrowableStrategy DEFAULT;
    public static final /* enum */ TranssionPoolExecutor$UncaughtThrowableStrategy IGNORE;
    public static final /* enum */ TranssionPoolExecutor$UncaughtThrowableStrategy LOG;
    public static final /* enum */ TranssionPoolExecutor$UncaughtThrowableStrategy THROW;

    static {
        TranssionPoolExecutor$UncaughtThrowableStrategy transsionPoolExecutor$UncaughtThrowableStrategy;
        IGNORE = transsionPoolExecutor$UncaughtThrowableStrategy = new TranssionPoolExecutor$UncaughtThrowableStrategy("IGNORE", 0);
        int n8 = 1;
        TranssionPoolExecutor$UncaughtThrowableStrategy$1 transsionPoolExecutor$UncaughtThrowableStrategy$1 = new TranssionPoolExecutor$UncaughtThrowableStrategy$1();
        LOG = transsionPoolExecutor$UncaughtThrowableStrategy$1;
        int n9 = 2;
        TranssionPoolExecutor$UncaughtThrowableStrategy$2 transsionPoolExecutor$UncaughtThrowableStrategy$2 = new TranssionPoolExecutor$UncaughtThrowableStrategy$2();
        THROW = transsionPoolExecutor$UncaughtThrowableStrategy$2;
        TranssionPoolExecutor$UncaughtThrowableStrategy[] transsionPoolExecutor$UncaughtThrowableStrategyArray = new TranssionPoolExecutor$UncaughtThrowableStrategy[3];
        transsionPoolExecutor$UncaughtThrowableStrategyArray[0] = transsionPoolExecutor$UncaughtThrowableStrategy;
        transsionPoolExecutor$UncaughtThrowableStrategyArray[n8] = transsionPoolExecutor$UncaughtThrowableStrategy$1;
        transsionPoolExecutor$UncaughtThrowableStrategyArray[n9] = transsionPoolExecutor$UncaughtThrowableStrategy$2;
        $VALUES = transsionPoolExecutor$UncaughtThrowableStrategyArray;
        DEFAULT = transsionPoolExecutor$UncaughtThrowableStrategy$1;
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private TranssionPoolExecutor$UncaughtThrowableStrategy() {
        void var2_-1;
        void var1_-1;
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    /* synthetic */ TranssionPoolExecutor$UncaughtThrowableStrategy(TranssionPoolExecutor.a a9) {
        this((String)var1_-1, (int)var2_1);
        void var2_1;
        void var1_-1;
    }

    public static TranssionPoolExecutor$UncaughtThrowableStrategy valueOf(String string2) {
        return Enum.valueOf(TranssionPoolExecutor$UncaughtThrowableStrategy.class, string2);
    }

    public static TranssionPoolExecutor$UncaughtThrowableStrategy[] values() {
        return (TranssionPoolExecutor$UncaughtThrowableStrategy[])$VALUES.clone();
    }

    protected void handle(Throwable throwable) {
    }
}

