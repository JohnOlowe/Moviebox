/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db.member;

import com.transsion.baselib.db.member.MemberResolutionBean;
import kotlin.coroutines.Continuation;

public interface MemberResolutionDao {
    public Object a(String var1, int var2, int var3, boolean var4, Continuation var5);

    public Object b(String var1, int var2, int var3, Continuation var4);

    public Object c(String var1, int var2, int var3, boolean var4, Continuation var5);

    public Object d(MemberResolutionBean var1, Continuation var2);

    public Object e(String var1, int var2, int var3, boolean var4, Continuation var5);

    public Object f(String var1, int var2, int var3, boolean var4, Continuation var5);
}

