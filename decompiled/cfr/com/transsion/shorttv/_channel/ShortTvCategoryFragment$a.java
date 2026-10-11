/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv._channel;

import android.os.Bundle;
import androidx.core.os.d;
import androidx.fragment.app.Fragment;
import com.transsion.shorttv._channel.ShortTvCategoryFragment;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class ShortTvCategoryFragment$a {
    private ShortTvCategoryFragment$a() {
    }

    public /* synthetic */ ShortTvCategoryFragment$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final Fragment a(String object, String string2) {
        Bundle bundle = d.a();
        String string3 = "category_type";
        bundle.putString(string3, (String)object);
        if (string2 == null) {
            string2 = "1";
        }
        bundle.putString("showType", string2);
        object = new ShortTvCategoryFragment();
        ((Fragment)object).setArguments(bundle);
        return object;
    }
}

