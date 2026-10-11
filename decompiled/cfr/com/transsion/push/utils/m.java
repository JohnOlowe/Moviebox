/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.utils;

import android.text.TextUtils;
import com.transsion.push.utils.m$a;
import com.transsion.push.utils.m$b;
import com.transsion.push.utils.m$c;
import com.transsion.push.utils.m$d;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import wl.a;
import yl.b;

public final class m {
    private static void a(int n8, String string2, m$c m$c) {
        Object object;
        try {
            object = a.a(qk.a.a()).f(true);
        }
        catch (Exception exception) {
            if (m$c != null) {
                n8 = 0;
                m$c.a(string2, null);
            }
            return;
        }
        int n9 = qk.a.c();
        object = (yl.a)((b)object).b(n9 != 0);
        n9 = 10000;
        object = ((yl.a)((yl.a)((yl.a)((b)object).a(n9)).c(n9)).d(string2)).e();
        m$b m$b = new m$b(string2, m$c, n8);
        ((wl.b)object).a(m$b);
    }

    public static void b(int n8, List object, m$d m$d) {
        HashMap hashMap = new HashMap();
        int n9 = object.size();
        AtomicInteger atomicInteger = new AtomicInteger(n9);
        object = object.iterator();
        while ((n9 = (int)(object.hasNext() ? 1 : 0)) != 0) {
            String string2 = (String)object.next();
            boolean bl = TextUtils.isEmpty(string2);
            if (bl) continue;
            m$a m$a = new m$a(hashMap, atomicInteger, m$d);
            m.a(n8, string2, m$a);
        }
    }
}

