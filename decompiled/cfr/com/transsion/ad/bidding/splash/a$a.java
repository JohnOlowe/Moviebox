/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.splash;

import android.text.TextUtils;
import com.transsion.ad.bidding.splash.a;
import java.util.HashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class a$a {
    private a$a() {
    }

    public /* synthetic */ a$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private final HashMap b() {
        return (HashMap)a.v().getValue();
    }

    public final a a(String string2) {
        boolean bl = TextUtils.isEmpty(string2);
        a a9 = null;
        if (bl) {
            return null;
        }
        String string3 = com.transsion.ad.scene.a.a.h(string2);
        if (string3 == null) {
            return null;
        }
        a9 = (a)this.b().get(string3);
        if (a9 == null) {
            a9 = new a();
            a9.q(string3);
            HashMap hashMap = this.b();
            hashMap.put(string3, a9);
        }
        a9.y(string2);
        return a9;
    }
}

