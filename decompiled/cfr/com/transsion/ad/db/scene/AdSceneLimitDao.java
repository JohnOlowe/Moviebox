/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.db.scene;

import com.transsion.ad.db.scene.AdSceneLimit;
import kotlin.coroutines.Continuation;

public interface AdSceneLimitDao {
    public Object a(String var1, Continuation var2);

    public Object b(String var1, String var2, long var3, long var5, int var7, Continuation var8);

    public Object c(String var1, String var2, long var3, Continuation var5);

    public Object d(String var1, String var2, Continuation var3);

    public Object e(AdSceneLimit var1, Continuation var2);

    public Object f(AdSceneLimit var1, Continuation var2);
}

