/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.fragment;

import android.os.Bundle;
import androidx.core.os.d;
import com.transsion.moviedetail.fragment.RestrictTipsDialog;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class RestrictTipsDialog$a {
    private RestrictTipsDialog$a() {
    }

    public /* synthetic */ RestrictTipsDialog$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final RestrictTipsDialog a(String object, String object2, String object3) {
        Pair[] pairArray = "tips";
        Intrinsics.h(object, (String)pairArray);
        Intrinsics.h(object2, "pageFrom");
        RestrictTipsDialog restrictTipsDialog = new RestrictTipsDialog();
        object = TuplesKt.a(pairArray, object);
        object2 = TuplesKt.a("page_from", object2);
        object3 = TuplesKt.a("subject_id", object3);
        pairArray = new Pair[]{object, object2, object3};
        object = d.b(pairArray);
        restrictTipsDialog.setArguments((Bundle)object);
        return restrictTipsDialog;
    }
}

