/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member;

import androidx.lifecycle.b0;
import com.transsion.member.MemberViewModel;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import lz.f;

final class MemberViewModel$p
implements f {
    final /* synthetic */ MemberViewModel a;

    MemberViewModel$p(MemberViewModel memberViewModel) {
        this.a = memberViewModel;
    }

    public final void a(Throwable object) {
        Intrinsics.h(object, "it");
        object = MemberViewModel.l(this.a);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ((b0)object).q(linkedHashMap);
    }
}

