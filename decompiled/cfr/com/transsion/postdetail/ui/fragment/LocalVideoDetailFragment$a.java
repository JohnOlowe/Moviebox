/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import android.os.Bundle;
import androidx.core.os.d;
import com.transsion.postdetail.ui.fragment.LocalVideoDetailFragment;
import java.io.Serializable;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class LocalVideoDetailFragment$a {
    private LocalVideoDetailFragment$a() {
    }

    public /* synthetic */ LocalVideoDetailFragment$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final LocalVideoDetailFragment a(String string2, String string3, String string4, String string5, String string6, String string7, String string8, Boolean bl, Boolean bl2, String string9, Integer n8, Integer n9, Integer n10, Integer pairArray) {
        LocalVideoDetailFragment localVideoDetailFragment = new LocalVideoDetailFragment();
        Object object = string2;
        Object object2 = TuplesKt.a("extra_local_path", string2);
        Object object3 = string3;
        object = TuplesKt.a("extra_url", string3);
        Object object4 = string8;
        object3 = TuplesKt.a("extra_proxy_url", string8);
        Object object5 = string4;
        object4 = TuplesKt.a("extra_name", string4);
        Object object6 = string5;
        object5 = TuplesKt.a("extra_resource_id", string5);
        Object object7 = string7;
        object6 = TuplesKt.a("extra_subject_id", string7);
        Object object8 = string6;
        object7 = TuplesKt.a("extra_post_id", string6);
        Serializable serializable = bl;
        object8 = TuplesKt.a("extra_completed", bl);
        Serializable serializable2 = bl2;
        serializable = TuplesKt.a("extra_is_series", bl2);
        Object object9 = string9;
        serializable2 = TuplesKt.a("extra_page_from", string9);
        Serializable serializable3 = n8;
        object9 = TuplesKt.a("extra_height", n8);
        Serializable serializable4 = n9;
        serializable3 = TuplesKt.a("extra_width", n9);
        Serializable serializable5 = n10;
        serializable4 = TuplesKt.a("extra_parent_position", n10);
        Pair[] pairArray2 = pairArray;
        serializable5 = TuplesKt.a("extra_position", pairArray);
        pairArray2 = new Pair[]{object2, object, object3, object4, object5, object6, object7, object8, serializable, serializable2, object9, serializable3, serializable4, serializable5};
        object2 = d.b(pairArray2);
        localVideoDetailFragment.setArguments((Bundle)object2);
        return localVideoDetailFragment;
    }
}

