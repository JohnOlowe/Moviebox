/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member;

import com.blankj.utilcode.util.o;
import com.tencent.mmkv.MMKV;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.member.c0;
import com.transsion.memberapi.MemberDetail;
import kotlin.jvm.internal.Intrinsics;
import lz.f;

final class MemberViewModel$c
implements f {
    public static final MemberViewModel$c a;

    static {
        MemberViewModel$c memberViewModel$c;
        a = memberViewModel$c = new MemberViewModel$c();
    }

    MemberViewModel$c() {
    }

    public final void a(BaseDto object) {
        Object object2 = "it";
        Intrinsics.h(object, (String)object2);
        object = (MemberDetail)((BaseDto)object).getData();
        if (object != null) {
            object2 = c0.a.b();
            String string2 = "MEMBER_JSON";
            object = o.j(object);
            ((MMKV)object2).putString(string2, (String)object);
        }
    }
}

