/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.audio.fragment;

import android.os.Bundle;
import com.transsion.audio.fragment.SubjectListFragment;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class SubjectListFragment$a {
    private SubjectListFragment$a() {
    }

    public /* synthetic */ SubjectListFragment$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final String a() {
        return SubjectListFragment.q0();
    }

    public final SubjectListFragment b(String string2) {
        SubjectListFragment subjectListFragment = new SubjectListFragment();
        Bundle bundle = new Bundle();
        bundle.putString("subjectId", string2);
        subjectListFragment.setArguments(bundle);
        return subjectListFragment;
    }
}

