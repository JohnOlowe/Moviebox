/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.lib_web.download_render.init;

import com.blankj.utilcode.util.o;
import com.google.gson.reflect.TypeToken;
import com.transsion.base.report.athena.sampler.EventConfig;
import com.transsion.base.report.athena.sampler.EventStrategyBean;
import com.transsion.lib_web.download_render.init.ConfigTask$a;
import com.transsion.lib_web.download_render.init.ConfigTask$invoke$type$1;
import com.transsion.lib_web.download_render.init.c;
import com.transsion.mb.config.manager.ConfigBean;
import gm.i;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import sm.f;
import sm.f$a;

public final class ConfigTask
implements c {
    public static final ConfigTask$a a;
    private static final String b;
    private static final String c;
    private static final String d;
    private static final EventStrategyBean e;
    private static final EventStrategyBean f;
    private static final EventStrategyBean g;

    static {
        EventStrategyBean eventStrategyBean;
        String string2;
        String string3;
        Object object = new ConfigTask$a(null);
        a = object;
        b = object = "(event =='files_download')";
        c = string3 = "(event =='render')";
        d = string2 = "(event =='pages_download')";
        Integer n8 = 1;
        String string4 = "pre_download";
        e = eventStrategyBean = new EventStrategyBean((String)object, string4, n8);
        f = object = new EventStrategyBean(string3, string4, n8);
        g = object = new EventStrategyBean(string2, string4, n8);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void invoke() {
        CharSequence charSequence;
        CharSequence charSequence2;
        Object object;
        Object object2;
        Object object3;
        Object object4;
        block14: {
            block13: {
                boolean bl;
                object4 = "DR_Config";
                object3 = new ArrayList();
                object2 = sm.f.c;
                object2 = ((f$a)object2).a();
                object = "point_config";
                boolean bl2 = true;
                object2 = ((f)object2).c((String)object, bl2);
                if (object2 == null || (object2 = ((ConfigBean)object2).getValue()) == null) {
                    object2 = "";
                }
                object = i.a;
                charSequence2 = new StringBuilder();
                Object object5 = "remote point config: ";
                ((StringBuilder)charSequence2).append((String)object5);
                ((StringBuilder)charSequence2).append((String)object2);
                charSequence2 = ((StringBuilder)charSequence2).toString();
                ((i)object).a((String)object4, (String)charSequence2);
                boolean bl3 = StringsKt.q0((CharSequence)object2);
                if (bl3) {
                    object2 = e;
                    object3.add(object2);
                    object2 = f;
                    object3.add(object2);
                    object2 = g;
                    object3.add(object2);
                    break block13;
                }
                object = new ConfigTask$invoke$type$1();
                object = ((TypeToken)object).getType();
                object2 = o.e((String)object2, (Type)object);
                object2 = (List)object2;
                try {
                    boolean bl4;
                    object3 = object2.iterator();
                    bl3 = bl2;
                    bl = bl2;
                    while (bl4 = object3.hasNext()) {
                        String string2;
                        object5 = object3.next();
                        object5 = (EventStrategyBean)object5;
                        String string3 = ((EventStrategyBean)object5).getEventExpr();
                        String string4 = b;
                        boolean bl5 = Intrinsics.c(string3, string4);
                        string4 = null;
                        if (bl5) {
                            bl2 = false;
                            charSequence = null;
                        }
                        if (bl5 = Intrinsics.c(string3 = ((EventStrategyBean)object5).getEventExpr(), string2 = c)) {
                            bl3 = false;
                            object = null;
                        }
                        if (!(bl4 = Intrinsics.c(object5 = ((EventStrategyBean)object5).getEventExpr(), string3 = d))) continue;
                        bl = false;
                        charSequence2 = null;
                    }
                }
                catch (Throwable throwable) {
                    Object object6 = object2;
                    object2 = throwable;
                    object3 = object6;
                    break block14;
                }
                if (bl2) {
                    object3 = e;
                    object2.add(object3);
                }
                if (bl3) {
                    object3 = f;
                    object2.add(object3);
                }
                if (bl) {
                    object3 = g;
                    object2.add(object3);
                }
                object3 = object2;
            }
            try {
                object2 = o.j(object3);
                object = i.a;
                charSequence = new StringBuilder();
                charSequence2 = "point config: ";
                charSequence.append((String)charSequence2);
                charSequence.append((String)object2);
                charSequence = charSequence.toString();
                ((i)object).a((String)object4, (String)charSequence);
                object = EventConfig.a;
                ((EventConfig)object).j((String)object2);
                return;
            }
            catch (Throwable throwable) {}
        }
        object3.clear();
        object = e;
        object3.add(object);
        object = f;
        object3.add(object);
        object = g;
        object3.add(object);
        object3 = o.j(object3);
        object = i.a;
        charSequence = new StringBuilder();
        charSequence2 = "fail: ";
        charSequence.append((String)charSequence2);
        charSequence.append(object2);
        charSequence.append(", point config: ");
        charSequence.append((String)object3);
        object2 = charSequence.toString();
        ((i)object).a((String)object4, (String)object2);
        object4 = EventConfig.a;
        ((EventConfig)object4).j((String)object3);
    }
}

