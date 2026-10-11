/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.adapter;

import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.transsion.ugcvideodetail.adapter.a$a;
import com.transsion.ugcvideodetail.adapter.c;
import com.transsion.ugcvideodetail.fragment.UGCImmVideoDetailFragment;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import r6.i;
import r6.l;

public final class a
extends BaseProviderMultiAdapter
implements i,
l {
    public static final a$a G;
    public static final int H = 1;

    static {
        a$a a$a;
        G = a$a = new a$a(null);
    }

    public a(UGCImmVideoDetailFragment uGCImmVideoDetailFragment, String string2, String string3, String string4) {
        Intrinsics.h(uGCImmVideoDetailFragment, "fragment");
        Intrinsics.h(string2, "trackId");
        super(null, 1, null);
        c c9 = new c(uGCImmVideoDetailFragment, string2, string3, string4);
        this.F1(c9);
    }

    public /* synthetic */ a(UGCImmVideoDetailFragment uGCImmVideoDetailFragment, String string2, String string3, String string4, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        int n9 = n8 & 4;
        if (n9 != 0) {
            string3 = null;
        }
        if ((n8 &= 8) != 0) {
            string4 = null;
        }
        this(uGCImmVideoDetailFragment, string2, string3, string4);
    }

    protected int N1(List list2, int n8) {
        Intrinsics.h(list2, "data");
        return 1;
    }
}

