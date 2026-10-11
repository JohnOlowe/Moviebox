/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.commercialization.aha;

import android.os.Build;
import com.blankj.utilcode.util.c;
import ih.b;
import java.util.LinkedHashMap;
import java.util.Map;

public final class g$a {
    static final /* synthetic */ g$a a;

    static {
        g$a g$a;
        a = g$a = new g$a();
    }

    private g$a() {
    }

    private final String b() {
        return "https://api.ahagamecenter.com/bff/game.moviebox";
    }

    public final Map a() {
        LinkedHashMap<String, Object> linkedHashMap = new LinkedHashMap<String, Object>();
        Object object = this.b();
        linkedHashMap.put("multiple_base_url", object);
        Object object2 = b.a;
        object = ((b)object2).f();
        linkedHashMap.put("X-Country", object);
        String string2 = ((b)object2).i();
        linkedHashMap.put("X-Gaid", string2);
        string2 = ((b)object2).j();
        linkedHashMap.put("X-Language", string2);
        string2 = Build.MODEL;
        linkedHashMap.put("X-Model", string2);
        object = c.f();
        linkedHashMap.put("X-VersionCode", object);
        object2 = ((b)object2).e();
        linkedHashMap.put("X-CPU", object2);
        return linkedHashMap;
    }
}

