/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.base.report.athena.sampler;

import android.os.BaseBundle;
import android.os.Bundle;
import android.text.TextUtils;
import com.transsion.base.report.athena.sampler.EventConfig;
import com.transsion.base.report.athena.sampler.EventStrategyBean;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import lg.a$a;
import org.json.JSONObject;
import org.mvel2.d;

public final class a {
    public static final a a;

    static {
        a a9;
        a = a9 = new a();
    }

    private a() {
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final boolean b(String string2, Map object) {
        Object object2;
        String string3;
        Object object3;
        Object object4;
        boolean bl;
        block6: {
            Throwable throwable2;
            block5: {
                bl = TextUtils.isEmpty(string2);
                object4 = null;
                if (bl) {
                    return false;
                }
                bl = true;
                try {
                    boolean bl2;
                    object3 = Result.Companion;
                    object3 = MapsKt.w((Map)object);
                    string3 = "\\b([a-zA-Z_][a-zA-Z0-9_]*)\\b";
                    object2 = new Regex(string3);
                    int n8 = 2;
                    object4 = Regex.findAll$default((Regex)object2, string2, 0, n8, null);
                    object4 = object4.iterator();
                    while (bl2 = object4.hasNext()) {
                        object2 = object4.next();
                        object2 = (MatchResult)object2;
                        object2 = object2.a();
                        object2 = object2.get(bl ? 1 : 0);
                        n8 = object3.containsKey(object2 = (String)object2) ? 1 : 0;
                        if (n8 != 0) continue;
                        object3.put(object2, null);
                    }
                }
                catch (Throwable throwable2) {
                    break block5;
                }
                object4 = d.p(string2, (Map)object3);
                object3 = "null cannot be cast to non-null type kotlin.Boolean";
                Intrinsics.f(object4, (String)object3);
                object4 = (Boolean)object4;
                ((Boolean)object4).booleanValue();
                object4 = Result.constructor-impl(object4);
                break block6;
            }
            object3 = Result.Companion;
            object4 = Result.constructor-impl(ResultKt.a(throwable2));
        }
        object3 = Result.exceptionOrNull-impl(object4);
        if (object3 == null) {
            return (Boolean)object4;
        }
        object4 = lg.a.a;
        object2 = new StringBuilder();
        string3 = "Eval --> safeEval() --> it = ";
        ((StringBuilder)object2).append(string3);
        ((StringBuilder)object2).append(object3);
        object3 = " --> rule = ";
        ((StringBuilder)object2).append((String)object3);
        ((StringBuilder)object2).append(string2);
        ((StringBuilder)object2).append(" --> safeVars = ");
        ((StringBuilder)object2).append(object);
        string2 = ((StringBuilder)object2).toString();
        object = "sampler";
        ((a$a)object4).i((String)object, string2, bl);
        object4 = Boolean.FALSE;
        return (Boolean)object4;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Triple a(String object, Bundle object2) {
        int n8;
        Object object3;
        String string2;
        block13: {
            block10: {
                block11: {
                    boolean bl;
                    String string3;
                    String string4;
                    Object object4;
                    Object object5;
                    LinkedHashMap<String, String> linkedHashMap;
                    Object object6;
                    block12: {
                        Throwable throwable2;
                        block9: {
                            boolean bl2;
                            block8: {
                                string2 = "\u6ca1\u6709\u547d\u4e2d\uff0c\u8fd4\u56de\u9ed8\u8ba4\u503c";
                                object3 = "page_name";
                                object6 = "event";
                                Intrinsics.h(object, (String)object6);
                                String string5 = "bundle";
                                Intrinsics.h(object2, string5);
                                n8 = 100;
                                try {
                                    linkedHashMap = Result.Companion;
                                    linkedHashMap = new LinkedHashMap<String, String>();
                                    object5 = "ext";
                                    object5 = ((BaseBundle)object2).getString((String)object5);
                                    if (object5 != null) break block8;
                                    object5 = "{}";
                                }
                                catch (Throwable throwable2) {
                                    break block9;
                                }
                            }
                            object4 = new JSONObject((String)object5);
                            object5 = ((JSONObject)object4).keys();
                            string4 = "keys(...)";
                            Intrinsics.g(object5, string4);
                            while (bl2 = object5.hasNext()) {
                                string4 = object5.next();
                                string3 = ((JSONObject)object4).optString(string4);
                                linkedHashMap.put(string4, string3);
                            }
                            object2 = ((BaseBundle)object2).getString((String)object3);
                            object4 = "";
                            if (object2 == null) {
                                object2 = object4;
                            }
                            linkedHashMap.put((String)object3, (String)object2);
                            linkedHashMap.put((String)object6, (String)object);
                            object = EventConfig.a;
                            object = ((EventConfig)object).e();
                            if (object == null) break block11;
                            object = (Iterable)object;
                            object = object.iterator();
                            break block12;
                        }
                        object2 = Result.Companion;
                        object = Result.constructor-impl(ResultKt.a(throwable2));
                        break block13;
                    }
                    while (bl = object.hasNext()) {
                        object2 = object.next();
                        object3 = ((EventStrategyBean)(object2 = (EventStrategyBean)object2)).getEventExpr();
                        boolean bl3 = TextUtils.isEmpty((CharSequence)object3);
                        if (bl3) continue;
                        object3 = ((EventStrategyBean)object2).getEventExpr();
                        if (object3 == null) {
                            object3 = object4;
                        }
                        if (bl3 = this.b((String)object3, linkedHashMap)) {
                            object3 = Boolean.TRUE;
                            object6 = ((EventStrategyBean)object2).getSamplingRate();
                            object2 = ((EventStrategyBean)object2).getBatchKey();
                            object = new Triple(object3, object6, object2);
                            break block10;
                        }
                        object5 = lg.a.a;
                        string4 = "sampler";
                        object3 = new StringBuilder();
                        object6 = "Eval --> eval() --> \u6ca1\u6709\u547d\u4e2d \u7ee7\u7eed\u4e0b\u4e00\u4e2a\u8868\u8fbe\u5f0f\u5224\u65ad --> eventExpr = ";
                        ((StringBuilder)object3).append((String)object6);
                        object2 = ((EventStrategyBean)object2).getEventExpr();
                        ((StringBuilder)object3).append((String)object2);
                        object2 = " --> contextVars = ";
                        ((StringBuilder)object3).append((String)object2);
                        ((StringBuilder)object3).append(linkedHashMap);
                        string3 = ((StringBuilder)object3).toString();
                        int n9 = 4;
                        a$a.f((a$a)object5, string4, string3, false, n9, null);
                    }
                }
                object2 = Boolean.FALSE;
                object3 = n8;
                object = new Triple(object2, object3, string2);
            }
            object = Result.constructor-impl(object);
        }
        object2 = Result.exceptionOrNull-impl(object);
        if (object2 == null) {
            return (Triple)object;
        }
        object2 = Boolean.FALSE;
        object3 = n8;
        object = new Triple(object2, object3, string2);
        return (Triple)object;
    }
}

