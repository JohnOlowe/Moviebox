/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.hepler;

import androidx.recyclerview.widget.RecyclerView;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.hepler.g$a;
import com.transsion.ugcvideodetail.hepler.h;
import com.transsion.ugcvideodetail.viewmodel.UGCVideoDetailViewModel;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import sj.b;

public final class g {
    public static final g a;

    static {
        g g9;
        a = g9 = new g();
    }

    private g() {
    }

    public static /* synthetic */ b b(g g9, RecyclerView recyclerView, UGCVideoDetailViewModel uGCVideoDetailViewModel, String string2, Function1 function1, String string3, String string4, String string5, Boolean bl, int n8, Object object) {
        int n9 = n8;
        int n10 = n8 & 0x10;
        String string6 = n10 != 0 ? null : string3;
        n10 = n9 & 0x20;
        String string7 = n10 != 0 ? null : string4;
        n10 = n9 & 0x40;
        String string8 = n10 != 0 ? null : string5;
        Boolean bl2 = (n9 &= 0x80) != 0 ? null : bl;
        return g9.a(recyclerView, uGCVideoDetailViewModel, string2, function1, string6, string7, string8, bl2);
    }

    public final b a(RecyclerView recyclerView, UGCVideoDetailViewModel object, String string2, Function1 object2, String string3, String string4, String string5, Boolean bl) {
        b b9;
        Intrinsics.h(recyclerView, "recyclerView");
        Intrinsics.h(object, "viewModel");
        Intrinsics.h(object2, "getItemAtPosition");
        g$a g$a = new g$a((Function1)object2, (UGCVideoDetailViewModel)object, string2, string3, string4, string5, bl);
        object = b9;
        float f9 = 0.6f;
        object2 = g$a;
        int n8 = 4;
        b9 = new b(f9, g$a, false, n8, null);
        b9.n(2);
        recyclerView.addOnScrollListener(b9);
        return b9;
    }

    public final void c(UGCVideo uGCVideo, int n8, String string2, String string3, String string4, String string5) {
        if (uGCVideo != null && string2 != null) {
            h h9 = h.a;
            h9.f(string2, uGCVideo, n8, string3, string4, string5);
        }
    }
}

