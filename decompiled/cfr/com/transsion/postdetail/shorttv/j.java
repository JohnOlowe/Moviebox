/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.shorttv;

import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.postdetail.shorttv.j$a;
import hj.i;
import java.util.HashSet;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

public final class j {
    public static final j$a b;
    private final HashSet a;

    static {
        j$a j$a;
        b = j$a = new j$a(null);
    }

    public j() {
        HashSet hashSet;
        this.a = hashSet = new HashSet();
    }

    public final void a(String string2, Subject object, int n8, long l8, String string3) {
        Intrinsics.h(string2, "pageName");
        Intrinsics.h(object, "item");
        Intrinsics.h(string3, "optType");
        LinkedHashMap<String, Object> linkedHashMap = new LinkedHashMap<String, Object>();
        HashSet hashSet = this.a;
        String string4 = ((Subject)object).getSubjectId();
        boolean bl = hashSet.contains(string4);
        if (bl) {
            return;
        }
        hashSet = this.a;
        string4 = ((Subject)object).getSubjectId();
        hashSet.add(string4);
        String string5 = String.valueOf(n8);
        linkedHashMap.put("position", string5);
        linkedHashMap.put("opt_type", string3);
        string5 = String.valueOf(((Subject)object).getOps());
        linkedHashMap.put("ops", string5);
        object = String.valueOf(((Subject)object).getSubjectId());
        linkedHashMap.put("subject_id", object);
        linkedHashMap.put("item_type", "subject");
        string5 = String.valueOf(l8);
        linkedHashMap.put("browse_duration", string5);
        i.a.D(string2, linkedHashMap);
    }

    public final void b(String string2, Subject object, int n8, String string3) {
        Intrinsics.h(string2, "pageName");
        Intrinsics.h(string3, "optType");
        LinkedHashMap<String, Object> linkedHashMap = new LinkedHashMap<String, Object>();
        String string4 = "position";
        String string5 = String.valueOf(n8);
        linkedHashMap.put(string4, string5);
        linkedHashMap.put("opt_type", string3);
        n8 = 0;
        string5 = null;
        string3 = object != null ? ((Subject)object).getSubjectId() : null;
        string3 = String.valueOf(string3);
        linkedHashMap.put("subject_id", string3);
        string3 = "item_type";
        string4 = "subject";
        linkedHashMap.put(string3, string4);
        if (object != null) {
            string5 = ((Subject)object).getOps();
        }
        object = String.valueOf(string5);
        linkedHashMap.put("ops", object);
        i.a.p(string2, linkedHashMap);
    }
}

