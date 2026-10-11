/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.startup;

import com.wecloud.load.lib.j$a;
import hj.i;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import lg.a$a;

public final class StartupManager$h
implements j$a {
    StartupManager$h() {
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(String string2, Map object) {
        int n8;
        LinkedHashMap linkedHashMap;
        block5: {
            Intrinsics.h(string2, "eventName");
            linkedHashMap = "data";
            Intrinsics.h(object, (String)((Object)linkedHashMap));
            try {
                n8 = object.size();
                n8 = MapsKt.e(n8);
                linkedHashMap = new LinkedHashMap(n8);
                object = object.entrySet();
                object = (Iterable)object;
                object = object.iterator();
                break block5;
            }
            catch (Throwable throwable) {}
            linkedHashMap = a.a;
            object = new StringBuilder();
            ((StringBuilder)object).append("network probe report error: ");
            ((StringBuilder)object).append(throwable);
            String string3 = ((StringBuilder)object).toString();
            int n9 = 4;
            String string4 = "StartupManager";
            a$a.l(linkedHashMap, string4, string3, false, n9, null);
            return;
        }
        while (true) {
            if ((n8 = (int)(object.hasNext() ? 1 : 0)) == 0) {
                object = i.a;
                ((i)object).t(string2, linkedHashMap);
                return;
            }
            Object object2 = object.next();
            Object object3 = object2;
            object3 = (Map.Entry)object2;
            object3 = object3.getKey();
            object2 = (Map.Entry)object2;
            if ((object2 = object2.getValue()) == null || (object2 = object2.toString()) == null) {
                object2 = "";
            }
            linkedHashMap.put(object3, object2);
        }
    }
}

