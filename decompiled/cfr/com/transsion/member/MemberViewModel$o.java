/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member;

import androidx.lifecycle.b0;
import com.transsion.member.MemberViewModel;
import java.util.LinkedHashMap;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;
import lz.f;

final class MemberViewModel$o
implements f {
    final /* synthetic */ MemberViewModel a;

    MemberViewModel$o(MemberViewModel memberViewModel) {
        this.a = memberViewModel;
    }

    public final void a(Triple object) {
        Intrinsics.h(object, "it");
        b0 b02 = MemberViewModel.l(this.a);
        LinkedHashMap<String, Object> linkedHashMap = new LinkedHashMap<String, Object>();
        Object object2 = ((Triple)object).getFirst();
        linkedHashMap.put("WhatsApp", object2);
        Object object3 = ((Triple)object).getSecond();
        linkedHashMap.put("Telegram", object3);
        object = ((Triple)object).getThird();
        linkedHashMap.put("CopyLink", object);
        b02.q(linkedHashMap);
    }
}

