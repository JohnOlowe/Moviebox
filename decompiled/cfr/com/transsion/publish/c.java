/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish;

import android.text.TextUtils;
import com.transsion.publish.a;
import com.transsion.publish.api.LinkEntity;
import com.transsion.publish.b;
import com.transsion.publish.c$a;
import com.transsion.publish.p;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.Intrinsics;
import lg.a$a;
import org.jsoup.nodes.Document;

public final class c {
    public static final c$a a;
    private static final Lazy b;

    static {
        Object object;
        a = object = new c$a(null);
        object = LazyThreadSafetyMode.SYNCHRONIZED;
        b b9 = new b();
        b = LazyKt.a((LazyThreadSafetyMode)((Object)object), b9);
    }

    public static /* synthetic */ c a() {
        return c.c();
    }

    public static /* synthetic */ void b(c c9, String string2) {
        c.h(c9, string2);
    }

    private static final c c() {
        c c9 = new c();
        return c9;
    }

    public static final /* synthetic */ Lazy d() {
        return b;
    }

    private final void e(Runnable runnable2) {
        p.b.a().d(runnable2);
    }

    private final void f(String object, String object2, String string2, boolean bl) {
        LinkEntity linkEntity = new LinkEntity();
        linkEntity.setTitle((String)object);
        linkEntity.setCover((String)object2);
        linkEntity.setUrl(string2);
        int n8 = 4;
        linkEntity.setType(n8);
        linkEntity.setLoading(bl);
        object2 = new fp.a();
        object = n8;
        ((fp.a)object2).o((Integer)object);
        object = 1;
        ((fp.a)object2).n((Integer)object);
        ((fp.a)object2).p(linkEntity);
        object = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
        string2 = fp.a.class.getName();
        Intrinsics.g(string2, "getName(...)");
        ((FlowEventBus)object).postEvent(string2, object2, 0L);
    }

    private static final void h(c c9, String string2) {
        block5: {
            String string3 = "";
            String string4 = string2 == null ? string3 : string2;
            Object object = string2 == null ? string3 : string2;
            String string5 = null;
            c9.f(string4, string3, (String)object, false);
            if (string2 == null) break block5;
            try {
                c9.i(string2);
            }
            catch (Exception exception) {
                boolean bl;
                String string6 = exception.getMessage();
                if (string6 != null) {
                    object = lg.a.a;
                    int n8 = 4;
                    string5 = "LinkParseManager";
                    a$a.f((a$a)object, string5, string6, false, n8, null);
                }
                if (bl = TextUtils.isEmpty(string2)) break block5;
                String string7 = string2 == null ? string3 : string2;
                if (string2 == null) {
                    string2 = string3;
                }
                boolean bl2 = true;
                c9.f(string7, string3, string2, bl2);
            }
        }
    }

    private final void i(String string2) {
        Object object = d10.a.a(string2);
        boolean bl = true;
        object = object.a(bl).get();
        Intrinsics.g(object, "get(...)");
        object = ((Document)object).j1();
        Intrinsics.g(object, "title(...)");
        a$a a$a = lg.a.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("title:");
        stringBuilder.append((String)object);
        String string3 = stringBuilder.toString();
        a$a.f(a$a, "LinkParseManager", string3, false, 4, null);
        this.f((String)object, "", string2, bl);
    }

    public final void g(String string2) {
        boolean bl = TextUtils.isEmpty(string2);
        if (bl) {
            uh.b.a.e("Not a valid link");
            return;
        }
        a a9 = new a(this, string2);
        this.e(a9);
    }
}

