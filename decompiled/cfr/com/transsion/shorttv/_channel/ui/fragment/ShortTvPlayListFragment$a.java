/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv._channel.ui.fragment;

import android.os.Bundle;
import androidx.core.os.d;
import com.transsion.shorttv._channel.ui.fragment.ShortTvPlayListFragment;
import java.io.Serializable;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class ShortTvPlayListFragment$a {
    private ShortTvPlayListFragment$a() {
    }

    public /* synthetic */ ShortTvPlayListFragment$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final ShortTvPlayListFragment a(String object, String object2, String object3, String object4, int n8) {
        ShortTvPlayListFragment shortTvPlayListFragment = new ShortTvPlayListFragment();
        object = TuplesKt.a("label", object);
        object2 = TuplesKt.a("category", object2);
        object3 = TuplesKt.a("recType", object3);
        object4 = TuplesKt.a("topIds", object4);
        Serializable serializable = n8;
        serializable = TuplesKt.a("tab_id", serializable);
        Pair[] pairArray = new Pair[]{object, object2, object3, object4, serializable};
        object = d.b(pairArray);
        shortTvPlayListFragment.setArguments((Bundle)object);
        return shortTvPlayListFragment;
    }
}

