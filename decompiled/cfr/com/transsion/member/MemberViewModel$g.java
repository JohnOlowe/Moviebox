/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member;

import com.blankj.utilcode.util.o;
import com.tencent.mmkv.MMKV;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.member.c0;
import com.transsion.memberapi.MemberPriceData;
import kotlin.jvm.internal.Intrinsics;
import lz.f;

final class MemberViewModel$g
implements f {
    public static final MemberViewModel$g a;

    static {
        MemberViewModel$g memberViewModel$g;
        a = memberViewModel$g = new MemberViewModel$g();
    }

    MemberViewModel$g() {
    }

    public final void a(BaseDto object) {
        Object object2 = "it";
        Intrinsics.h(object, (String)object2);
        object = (MemberPriceData)((BaseDto)object).getData();
        if (object != null) {
            object2 = c0.a.b();
            String string2 = "MEMBER_GOODS_JSON";
            object = o.j(object);
            ((MMKV)object2).putString(string2, (String)object);
        }
    }
}

