/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member;

import com.transsion.member.h;
import com.transsion.member.i;
import com.transsion.member.i$a;
import com.transsion.memberapi.MemberFeatureData;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.text.StringsKt;

public final class g {
    public static final g a;

    static {
        g g9;
        a = g9 = new g();
    }

    private g() {
    }

    public final List a(List object) {
        boolean bl;
        if (object == null) {
            object = CollectionsKt.l();
        }
        object = (Iterable)object;
        ArrayList<h> arrayList = new ArrayList<h>();
        object = object.iterator();
        while (bl = object.hasNext()) {
            int n8;
            Object object2 = (MemberFeatureData)object.next();
            Object object3 = ((MemberFeatureData)object2).getFeatureIcon();
            h h9 = null;
            if (object3 != null) {
                object3 = ((Object)StringsKt.n1((CharSequence)object3)).toString();
            } else {
                n8 = 0;
                object3 = null;
            }
            Object object4 = "";
            Object object5 = object3 == null ? object4 : object3;
            object3 = ((MemberFeatureData)object2).getFeatureName();
            if (object3 != null) {
                object3 = ((Object)StringsKt.n1((CharSequence)object3)).toString();
            } else {
                n8 = 0;
                object3 = null;
            }
            Object object6 = object3 == null ? object4 : object3;
            n8 = object5.length();
            if (n8 != 0 && (n8 = object6.length()) != 0) {
                object3 = ((MemberFeatureData)object2).getFeatureLink();
                Object object7 = object3 == null ? object4 : object3;
                object3 = i.a;
                object4 = ((MemberFeatureData)object2).getBasic();
                i i8 = ((i$a)object3).a((Integer)object4);
                object2 = ((MemberFeatureData)object2).getPro();
                i i9 = ((i$a)object3).a((Integer)object2);
                h9 = new h((String)object5, (String)object6, (String)object7, i8, i9);
            }
            if (h9 == null) continue;
            arrayList.add(h9);
        }
        return arrayList;
    }
}

