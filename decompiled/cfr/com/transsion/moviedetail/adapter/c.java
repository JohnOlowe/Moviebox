/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.adapter;

import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.transsion.moviedetail.adapter.ForYouSubjectProvider;
import com.transsion.moviedetail.adapter.c$a;
import com.transsion.moviedetail.adapter.i;
import com.transsion.moviedetail.fragment.ForYouFragment;
import com.transsion.moviedetail.viewmodel.MovieDetailViewModel;
import com.transsion.moviedetailapi.bean.Subject;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class c
extends BaseProviderMultiAdapter
implements r6.i {
    public static final c$a G;
    public static final int H = 1002;
    public static final int I = 55635;

    static {
        c$a c$a;
        G = c$a = new c$a(null);
    }

    public c(ForYouFragment forYouFragment, String string2, int n8, MovieDetailViewModel movieDetailViewModel, Subject subject) {
        Intrinsics.h(forYouFragment, "fragment");
        Intrinsics.h(string2, "pageName");
        Intrinsics.h(movieDetailViewModel, "movieDetailViewModel");
        super(null, 1, null);
        ForYouSubjectProvider forYouSubjectProvider = new ForYouSubjectProvider(subject, n8);
        this.F1(forYouSubjectProvider);
        i i8 = new i(forYouFragment, string2, movieDetailViewModel);
        this.F1(i8);
    }

    protected int N1(List object, int n8) {
        int n9;
        String string2 = "data";
        Intrinsics.h(object, string2);
        object = ((Subject)object.get(n8)).getSubjectType();
        if (object == null || (n9 = ((Integer)object).intValue()) != (n8 = -9901)) {
            n8 = 1002;
        }
        return n8;
    }
}

