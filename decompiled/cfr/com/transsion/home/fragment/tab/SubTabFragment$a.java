/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.tab;

import android.os.BaseBundle;
import android.os.Bundle;
import com.transsion.home.fragment.tab.SubTabFragment;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class SubTabFragment$a {
    private SubTabFragment$a() {
    }

    public /* synthetic */ SubTabFragment$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final String a(int n8) {
        Map map2 = SubTabFragment.N0();
        Object object = n8;
        if ((object = (String)map2.get(object)) == null) {
            object = "home_sub_operate";
        }
        return object;
    }

    public final SubTabFragment b(int n8, String string2) {
        Object object;
        Object object2 = SubTabFragment.N0();
        boolean bl = object2.containsKey(object = Integer.valueOf(n8));
        if (!bl && string2 != null) {
            object2 = n8;
            object = SubTabFragment.N0();
            object.put(object2, string2);
        }
        object2 = new Bundle();
        ((BaseBundle)object2).putInt("tab_id", n8);
        ((BaseBundle)object2).putString("tab_code", string2);
        SubTabFragment subTabFragment = new SubTabFragment();
        subTabFragment.setArguments((Bundle)object2);
        return subTabFragment;
    }
}

