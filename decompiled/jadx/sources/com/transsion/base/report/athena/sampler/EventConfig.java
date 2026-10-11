package com.transsion.base.report.athena.sampler;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.blankj.utilcode.util.o;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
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

/* compiled from: source */
public final class EventConfig {

    /* renamed from: a  reason: collision with root package name */
    public static final EventConfig f52304a = new EventConfig();

    /* renamed from: b  reason: collision with root package name */
    private static final String f52305b = "[\n    {\n        \"eventExpr\":\"(event =='ad_trigger')\",\n        \"batchKey\":\"客户端采样因子A\",\n        \"samplingRate\":0\n    },\n    {\n       \"eventExpr\":\"(event =='ad_display')\",\n        \"batchKey\":\"客户端采样因子b\",\n        \"samplingRate\":10\n    },\n    {\n       \"eventExpr\":\"(event =='ad_click')\",\n        \"batchKey\":\"客户端采样因子b\",\n        \"samplingRate\":90\n    }\n]";

    /* renamed from: c  reason: collision with root package name */
    private static volatile List f52306c;

    /* renamed from: d  reason: collision with root package name */
    private static final Set f52307d;

    /* renamed from: e  reason: collision with root package name */
    private static final Set f52308e;

    static {
        Set newSetFromMap = Collections.newSetFromMap(new ConcurrentHashMap());
        Intrinsics.g(newSetFromMap, "newSetFromMap(...)");
        f52307d = newSetFromMap;
        Set newSetFromMap2 = Collections.newSetFromMap(new ConcurrentHashMap());
        Intrinsics.g(newSetFromMap2, "newSetFromMap(...)");
        f52308e = newSetFromMap2;
    }

    private EventConfig() {
    }

    private final void f(String str) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            f52306c = (List) o.f().fromJson(str, new EventConfig$initEventStrategy$1$listType$1().getType());
            obj = Result.m1constructorimpl(Unit.f74408a);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m1constructorimpl(ResultKt.a(th2));
        }
        Throwable r72 = Result.m4exceptionOrNullimpl(obj);
        if (r72 != null) {
            a.C0299a aVar = a.f27369a;
            a.C0299a.l(aVar, "sampler", "EventConfig --> initEventStrategy() --> error = " + r72, false, 4, (Object) null);
            f52306c = null;
        }
    }

    private final boolean g(String str) {
        if (str == null || StringsKt.q0(str)) {
            return false;
        }
        try {
            JsonElement parseString = JsonParser.parseString(str);
            Intrinsics.g(parseString, "parseString(...)");
            if (parseString.isJsonObject() || parseString.isJsonArray()) {
                return true;
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    public final void a(String str) {
        Intrinsics.h(str, NotificationCompat.CATEGORY_EVENT);
        f52308e.add(str);
    }

    public final void b(String str) {
        Intrinsics.h(str, NotificationCompat.CATEGORY_EVENT);
        f52307d.add(str);
    }

    public final Set c() {
        return CollectionsKt.W0(f52308e);
    }

    public final Set d() {
        return CollectionsKt.W0(f52307d);
    }

    public final List e() {
        return f52306c;
    }

    public final void h(String str) {
        Intrinsics.h(str, NotificationCompat.CATEGORY_EVENT);
        f52308e.remove(str);
    }

    public final void i(String str) {
        Intrinsics.h(str, NotificationCompat.CATEGORY_EVENT);
        f52307d.remove(str);
    }

    public final void j(String str) {
        a.C0299a aVar = a.f27369a;
        a.C0299a.f(aVar, "sampler", "EventConfig --> saveEventStrategy() --> eventStrategy = " + str, false, 4, (Object) null);
        if (TextUtils.isEmpty(str)) {
            a.C0299a.l(aVar, "sampler", "EventConfig --> saveEventStrategy() --> eventStrategy is empty!", false, 4, (Object) null);
        } else if (!g(str)) {
            a.C0299a.l(aVar, "sampler", "EventConfig --> saveEventStrategy() --> eventStrategy is not json!", false, 4, (Object) null);
        } else {
            f(str);
        }
    }
}
