/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.monopoly.intercept;

import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;

public abstract class c {
    public static /* bridge */ /* synthetic */ Object a(ConcurrentHashMap concurrentHashMap, Object object, Function function) {
        return concurrentHashMap.computeIfAbsent(object, function);
    }
}

