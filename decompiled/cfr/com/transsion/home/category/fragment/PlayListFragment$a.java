/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.category.fragment;

import android.os.Bundle;
import androidx.core.os.d;
import com.transsion.home.category.fragment.PlayListFragment;
import java.io.Serializable;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class PlayListFragment$a {
    private PlayListFragment$a() {
    }

    public /* synthetic */ PlayListFragment$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final PlayListFragment a(String object, String object2, String object3, String object4, int n8) {
        PlayListFragment playListFragment = new PlayListFragment();
        object = TuplesKt.a("label", object);
        object2 = TuplesKt.a("category", object2);
        object3 = TuplesKt.a("recType", object3);
        object4 = TuplesKt.a("topIds", object4);
        Serializable serializable = n8;
        serializable = TuplesKt.a("tabId", serializable);
        Pair[] pairArray = new Pair[]{object, object2, object3, object4, serializable};
        object = d.b(pairArray);
        playListFragment.setArguments((Bundle)object);
        return playListFragment;
    }
}

