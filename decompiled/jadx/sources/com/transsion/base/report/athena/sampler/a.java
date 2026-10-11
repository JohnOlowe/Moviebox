package com.transsion.base.report.athena.sampler;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import lg.a;
import org.json.JSONObject;
import org.mvel2.d;

/* compiled from: source */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public static final a f52309a = new a();

    private a() {
    }

    private final boolean b(String str, Map map) {
        Object obj;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            Result.Companion companion = Result.Companion;
            Map w11 = MapsKt.w(map);
            for (MatchResult a11 : Regex.findAll$default(new Regex("\\b([a-zA-Z_][a-zA-Z0-9_]*)\\b"), str, 0, 2, (Object) null)) {
                String str2 = (String) a11.a().get(1);
                if (!w11.containsKey(str2)) {
                    w11.put(str2, (Object) null);
                }
            }
            Object p11 = d.p(str, w11);
            Intrinsics.f(p11, "null cannot be cast to non-null type kotlin.Boolean");
            Boolean bool = (Boolean) p11;
            bool.booleanValue();
            obj = Result.m1constructorimpl(bool);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m1constructorimpl(ResultKt.a(th2));
        }
        Throwable r22 = Result.m4exceptionOrNullimpl(obj);
        if (r22 != null) {
            a.C0299a aVar = lg.a.f27369a;
            aVar.i("sampler", "Eval --> safeEval() --> it = " + r22 + " --> rule = " + str + " --> safeVars = " + map, true);
            obj = Boolean.FALSE;
        }
        return ((Boolean) obj).booleanValue();
    }

    public final Triple a(String str, Bundle bundle) {
        Object obj;
        Triple triple;
        Intrinsics.h(str, NotificationCompat.CATEGORY_EVENT);
        Intrinsics.h(bundle, "bundle");
        try {
            Result.Companion companion = Result.Companion;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            String string = bundle.getString("ext");
            if (string == null) {
                string = "{}";
            }
            JSONObject jSONObject = new JSONObject(string);
            Iterator<String> keys = jSONObject.keys();
            Intrinsics.g(keys, "keys(...)");
            while (keys.hasNext()) {
                String next = keys.next();
                linkedHashMap.put(next, jSONObject.optString(next));
            }
            String string2 = bundle.getString("page_name");
            if (string2 == null) {
                string2 = "";
            }
            linkedHashMap.put("page_name", string2);
            linkedHashMap.put(NotificationCompat.CATEGORY_EVENT, str);
            List e11 = EventConfig.f52304a.e();
            if (e11 != null) {
                Iterator it = e11.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    EventStrategyBean eventStrategyBean = (EventStrategyBean) it.next();
                    if (!TextUtils.isEmpty(eventStrategyBean.getEventExpr())) {
                        String eventExpr = eventStrategyBean.getEventExpr();
                        if (eventExpr == null) {
                            eventExpr = "";
                        }
                        if (b(eventExpr, linkedHashMap)) {
                            triple = new Triple(Boolean.TRUE, eventStrategyBean.getSamplingRate(), eventStrategyBean.getBatchKey());
                            break;
                        }
                        a.C0299a aVar = lg.a.f27369a;
                        a.C0299a.f(aVar, "sampler", "Eval --> eval() --> 没有命中 继续下一个表达式判断 --> eventExpr = " + eventStrategyBean.getEventExpr() + " --> contextVars = " + linkedHashMap, false, 4, (Object) null);
                    }
                }
            }
            triple = new Triple(Boolean.FALSE, 100, "没有命中，返回默认值");
            obj = Result.m1constructorimpl(triple);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m1constructorimpl(ResultKt.a(th2));
        }
        if (Result.m4exceptionOrNullimpl(obj) != null) {
            obj = new Triple(Boolean.FALSE, 100, "没有命中，返回默认值");
        }
        return (Triple) obj;
    }
}
