/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member;

import com.transsion.member.i;
import com.transsion.member.i$b;
import com.transsion.member.i$c;
import com.transsion.member.i$d;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class i$a {
    private i$a() {
    }

    public /* synthetic */ i$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final i a(Integer object) {
        int n8;
        int n9;
        if (object != null && (n9 = ((Integer)object).intValue()) == (n8 = -1)) {
            object = i$b.b;
        } else if (object != null && (n9 = ((Integer)object).intValue()) == (n8 = -2)) {
            object = i$d.b;
        } else {
            int n10;
            if (object != null) {
                n10 = (Integer)object;
            } else {
                n10 = 0;
                object = null;
            }
            i$c i$c = new i$c(n10);
            object = i$c;
        }
        return object;
    }
}

