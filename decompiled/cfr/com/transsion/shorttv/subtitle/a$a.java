/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.subtitle;

import androidx.fragment.app.FragmentActivity;
import com.transsion.shorttv.subtitle.ShortTVSubtitleControlImp;
import com.transsion.shorttv.subtitle.a;
import com.transsion.shorttv.viewmodel.ShortTvViewModel;
import js.e;
import kotlin.jvm.internal.Intrinsics;
import ms.k0;

public final class a$a {
    static final /* synthetic */ a$a a;

    static {
        a$a a$a;
        a = a$a = new a$a();
    }

    private a$a() {
    }

    public final a a(FragmentActivity fragmentActivity, k0 k02, ShortTvViewModel shortTvViewModel, e e9, String string2) {
        Intrinsics.h(fragmentActivity, "activity");
        Intrinsics.h(k02, "viewBinding");
        Intrinsics.h(e9, "epItem");
        ShortTVSubtitleControlImp shortTVSubtitleControlImp = new ShortTVSubtitleControlImp(fragmentActivity, k02, shortTvViewModel, e9, string2);
        return shortTVSubtitleControlImp;
    }
}

