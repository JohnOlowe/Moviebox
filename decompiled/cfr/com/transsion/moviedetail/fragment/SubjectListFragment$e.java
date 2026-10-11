/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.fragment;

import com.transsion.moviedetail.fragment.SubjectListFragment;
import com.transsion.moviedetailapi.AbsSubjectListViewModel;
import com.transsion.share.bean.PostType;
import com.transsion.share.share.a;
import kotlin.jvm.internal.Intrinsics;
import lg.a$a;

public final class SubjectListFragment$e
implements a {
    final /* synthetic */ SubjectListFragment a;

    SubjectListFragment$e(SubjectListFragment subjectListFragment) {
        this.a = subjectListFragment;
    }

    public void a(String string2, PostType object) {
        Intrinsics.h(string2, "id");
        object = SubjectListFragment.access$getMHotViewModel$p(this.a);
        if (object != null) {
            ((AbsSubjectListViewModel)object).m(string2);
        }
    }

    public void b(String string2) {
        a$a a$a = lg.a.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("id");
        stringBuilder.append(string2);
        String string3 = stringBuilder.toString();
        a$a.f(a$a, "MoveListFragment", string3, false, 4, null);
        SubjectListFragment.access$removePost(this.a, string2);
    }

    public void c(String string2, String string3, String string4, String string5) {
        Intrinsics.h(string2, "url");
        Intrinsics.h(string3, "fileName");
        Intrinsics.h(string4, "fileSize");
        Intrinsics.h(string5, "fileImage");
    }

    public void d(String string2) {
        Intrinsics.h(string2, "id");
    }

    public void e(String string2) {
        com.transsion.share.share.a$a.c(this, string2);
    }
}

