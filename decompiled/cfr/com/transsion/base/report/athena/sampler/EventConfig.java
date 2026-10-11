/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.base.report.athena.sampler;

import android.text.TextUtils;
import com.blankj.utilcode.util.o;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import com.google.gson.reflect.TypeToken;
import com.transsion.base.report.athena.sampler.EventConfig$initEventStrategy$1$listType$1;
import java.lang.reflect.Type;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import lg.a;
import lg.a$a;

public final class EventConfig {
    public static final EventConfig a;
    private static final String b;
    private static volatile List c;
    private static final Set d;
    private static final Set e;

    static {
        Object object = new EventConfig();
        a = object;
        b = "[\n    {\n        \"eventExpr\":\"(event =='ad_trigger')\",\n        \"batchKey\":\"\u5ba2\u6237\u7aef\u91c7\u6837\u56e0\u5b50A\",\n        \"samplingRate\":0\n    },\n    {\n       \"eventExpr\":\"(event =='ad_display')\",\n        \"batchKey\":\"\u5ba2\u6237\u7aef\u91c7\u6837\u56e0\u5b50b\",\n        \"samplingRate\":10\n    },\n    {\n       \"eventExpr\":\"(event =='ad_click')\",\n        \"batchKey\":\"\u5ba2\u6237\u7aef\u91c7\u6837\u56e0\u5b50b\",\n        \"samplingRate\":90\n    }\n]";
        object = new ConcurrentHashMap();
        object = Collections.newSetFromMap(object);
        String string2 = "newSetFromMap(...)";
        Intrinsics.g(object, string2);
        d = object;
        object = new ConcurrentHashMap();
        object = Collections.newSetFromMap(object);
        Intrinsics.g(object, string2);
        e = object;
    }

    private EventConfig() {
    }

    private final void f(String object) {
        Object object2 = Result.Companion;
        object2 = o.f();
        Object object3 = new EventConfig$initEventStrategy$1$listType$1();
        object3 = ((TypeToken)object3).getType();
        object = ((Gson)object2).fromJson((String)object, (Type)object3);
        object = (List)object;
        c = object;
        object = Unit.a;
        try {
            object = Result.constructor-impl(object);
        }
        catch (Throwable throwable) {
            object2 = Result.Companion;
            object = Result.constructor-impl(ResultKt.a(throwable));
        }
        object = Result.exceptionOrNull-impl(object);
        if (object != null) {
            object2 = lg.a.a;
            object3 = new StringBuilder();
            ((StringBuilder)object3).append("EventConfig --> initEventStrategy() --> error = ");
            ((StringBuilder)object3).append(object);
            String string2 = ((StringBuilder)object3).toString();
            int n8 = 4;
            object3 = "sampler";
            a$a.l((a$a)object2, (String)object3, string2, false, n8, null);
            object = null;
            c = null;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final boolean g(String object) {
        boolean bl = false;
        if (object == null) return bl;
        boolean bl2 = StringsKt.q0((CharSequence)object);
        if (bl2) {
            return bl;
        }
        try {
            object = JsonParser.parseString((String)object);
            String string2 = "parseString(...)";
            Intrinsics.g(object, string2);
            bl2 = ((JsonElement)object).isJsonObject();
            if (bl2) return true;
            boolean bl3 = ((JsonElement)object).isJsonArray();
            if (!bl3) return bl;
            return true;
        }
        catch (Exception exception) {
            return bl;
        }
    }

    public final void a(String string2) {
        Intrinsics.h(string2, "event");
        e.add(string2);
    }

    public final void b(String string2) {
        Intrinsics.h(string2, "event");
        d.add(string2);
    }

    public final Set c() {
        return CollectionsKt.W0(e);
    }

    public final Set d() {
        return CollectionsKt.W0(d);
    }

    public final List e() {
        return c;
    }

    public final void h(String string2) {
        Intrinsics.h(string2, "event");
        e.remove(string2);
    }

    public final void i(String string2) {
        Intrinsics.h(string2, "event");
        d.remove(string2);
    }

    public final void j(String string2) {
        a$a a$a = lg.a.a;
        Object object = new StringBuilder();
        ((StringBuilder)object).append("EventConfig --> saveEventStrategy() --> eventStrategy = ");
        ((StringBuilder)object).append(string2);
        String string3 = ((StringBuilder)object).toString();
        int n8 = 4;
        String string4 = "sampler";
        object = a$a;
        a$a.f(a$a, string4, string3, false, n8, null);
        boolean bl = TextUtils.isEmpty(string2);
        if (bl) {
            a$a.l(a$a, "sampler", "EventConfig --> saveEventStrategy() --> eventStrategy is empty!", false, 4, null);
            return;
        }
        bl = this.g(string2);
        if (!bl) {
            a$a.l(a$a, "sampler", "EventConfig --> saveEventStrategy() --> eventStrategy is not json!", false, 4, null);
            return;
        }
        this.f(string2);
    }
}

