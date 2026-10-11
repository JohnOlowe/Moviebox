/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member;

import com.tn.lib.net.bean.BaseDto;
import com.transsion.memberapi.MemberAdTaskInfo;
import kotlin.jvm.internal.Intrinsics;
import lz.f;

final class MemberProvider$c
implements f {
    public static final MemberProvider$c a;

    static {
        MemberProvider$c memberProvider$c;
        a = memberProvider$c = new MemberProvider$c();
    }

    MemberProvider$c() {
    }

    public final void a(BaseDto serializable) {
        Intrinsics.h(serializable, "it");
        serializable = (MemberAdTaskInfo)serializable.getData();
    }
}

