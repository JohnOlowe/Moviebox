/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.tv.fragment;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.core.os.d;
import com.transsion.home.tv.fragment.TVChannelHomeFragment;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class TVChannelHomeFragment$a {
    private TVChannelHomeFragment$a() {
    }

    public /* synthetic */ TVChannelHomeFragment$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final String a() {
        return TVChannelHomeFragment.A0();
    }

    public final String b(int n8) {
        Map map2 = TVChannelHomeFragment.x0();
        Object object = n8;
        if ((object = (String)map2.get(object)) == null) {
            object = this.a();
        }
        return object;
    }

    public final TVChannelHomeFragment c(int n8, String object) {
        Object object2;
        Pair[] pairArray;
        Intrinsics.h(object, "tabCode");
        TVChannelHomeFragment tVChannelHomeFragment = new TVChannelHomeFragment();
        boolean bl = TextUtils.isEmpty((CharSequence)object);
        if (!bl) {
            pairArray = TVChannelHomeFragment.k;
            pairArray.d((String)object);
        }
        if (!(bl = (pairArray = TVChannelHomeFragment.x0()).containsKey(object2 = Integer.valueOf(n8)))) {
            pairArray = n8;
            object2 = TVChannelHomeFragment.x0();
            object2.put(pairArray, object);
        }
        Object object3 = n8;
        object3 = TuplesKt.a("tab_id", object3);
        object = TuplesKt.a("tab_code", object);
        pairArray = new Pair[]{object3, object};
        object3 = d.b(pairArray);
        tVChannelHomeFragment.setArguments((Bundle)object3);
        return tVChannelHomeFragment;
    }

    public final void d(String string2) {
        Intrinsics.h(string2, "<set-?>");
        TVChannelHomeFragment.C0(string2);
    }
}

