/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.fragment;

import android.os.Bundle;
import com.transsion.moviedetail.fragment.SubjectListFragment;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class SubjectListFragment$a {
    private SubjectListFragment$a() {
    }

    public /* synthetic */ SubjectListFragment$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final SubjectListFragment a(Bundle bundle, Class clazz) {
        Intrinsics.h(bundle, "params");
        Intrinsics.h(clazz, "type");
        SubjectListFragment subjectListFragment = new SubjectListFragment();
        bundle.putSerializable("view_model_type", clazz);
        subjectListFragment.setArguments(bundle);
        return subjectListFragment;
    }
}

