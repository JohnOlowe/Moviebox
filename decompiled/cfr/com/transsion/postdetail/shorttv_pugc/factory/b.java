/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.shorttv_pugc.factory;

import com.transsion.mb.config.manager.ConfigBean;
import com.transsion.postdetail.shorttv_pugc.factory.b$a;
import lg.a;
import lg.a$a;
import sm.f;

public final class b
implements st.b {
    public static final b$a a;

    static {
        b$a b$a;
        a = b$a = new b$a(null);
    }

    public String a() {
        Object object = f.c.a();
        Object object2 = "shorts_unlock_config";
        boolean bl = true;
        object = (object = ((f)object).c((String)object2, bl)) != null ? ((ConfigBean)object).getValue() : null;
        object2 = lg.a.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("getUnlockConfig config\uff1a");
        stringBuilder.append((String)object);
        String string2 = stringBuilder.toString();
        a$a.f((a$a)object2, "ShortTv", string2, false, 4, null);
        return object;
    }
}

