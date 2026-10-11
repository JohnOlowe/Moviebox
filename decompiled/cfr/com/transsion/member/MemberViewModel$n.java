/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member;

import com.tn.lib.net.bean.BaseDto;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;
import lz.g;

final class MemberViewModel$n
implements g {
    public static final MemberViewModel$n a;

    static {
        MemberViewModel$n memberViewModel$n;
        a = memberViewModel$n = new MemberViewModel$n();
    }

    MemberViewModel$n() {
    }

    public final Triple b(BaseDto object, BaseDto object2, BaseDto object3) {
        Intrinsics.h(object, "response1");
        Intrinsics.h(object2, "response2");
        Intrinsics.h(object3, "response3");
        object = ((BaseDto)object).getData();
        object2 = ((BaseDto)object2).getData();
        object3 = ((BaseDto)object3).getData();
        Triple triple = new Triple(object, object2, object3);
        return triple;
    }
}

