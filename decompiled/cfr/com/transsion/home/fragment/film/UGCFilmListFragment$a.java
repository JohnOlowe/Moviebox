/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.film;

import android.os.Bundle;
import androidx.core.os.d;
import com.transsion.home.fragment.film.UGCFilmListFragment;
import java.io.Serializable;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class UGCFilmListFragment$a {
    private UGCFilmListFragment$a() {
    }

    public /* synthetic */ UGCFilmListFragment$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static /* synthetic */ UGCFilmListFragment b(UGCFilmListFragment$a uGCFilmListFragment$a, String string2, String string3, String string4, boolean bl, String string5, String string6, int n8, Object object) {
        if ((n8 &= 8) != 0) {
            bl = false;
        }
        return uGCFilmListFragment$a.a(string2, string3, string4, bl, string5, string6);
    }

    public final UGCFilmListFragment a(String object, String object2, String object3, boolean bl, String object4, String object5) {
        Pair[] pairArray = "tabId";
        Intrinsics.h(object, (String)pairArray);
        String string2 = "filmType";
        Intrinsics.h(object2, string2);
        Intrinsics.h(object3, "mFilmListTitle");
        String string3 = "videoType";
        Intrinsics.h(object4, string3);
        String string4 = "fromOptId";
        Intrinsics.h(object5, string4);
        UGCFilmListFragment uGCFilmListFragment = new UGCFilmListFragment();
        object = TuplesKt.a(pairArray, object);
        object2 = TuplesKt.a(string2, object2);
        object3 = TuplesKt.a("filmListTitle", object3);
        Serializable serializable = bl;
        serializable = TuplesKt.a("onlyShowList", serializable);
        object4 = TuplesKt.a(string3, object4);
        object5 = TuplesKt.a(string4, object5);
        pairArray = new Pair[]{object, object2, object3, serializable, object4, object5};
        object = d.b(pairArray);
        uGCFilmListFragment.setArguments((Bundle)object);
        return uGCFilmListFragment;
    }
}

