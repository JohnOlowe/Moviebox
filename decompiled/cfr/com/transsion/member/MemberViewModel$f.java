/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member;

import com.blankj.utilcode.util.o;
import com.tencent.mmkv.MMKV;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.member.c0;
import com.transsion.memberapi.MemberPriceData;
import io.reactivex.rxjava3.core.j;
import io.reactivex.rxjava3.core.m;
import kotlin.jvm.internal.Intrinsics;
import lz.h;

final class MemberViewModel$f
implements h {
    public static final MemberViewModel$f a;

    static {
        MemberViewModel$f memberViewModel$f;
        a = memberViewModel$f = new MemberViewModel$f();
    }

    MemberViewModel$f() {
    }

    public final m a(Throwable throwable) {
        int n8;
        Intrinsics.h(throwable, "it");
        Object object = c0.a.b();
        Object object2 = "MEMBER_GOODS_JSON";
        String string2 = null;
        object = ((MMKV)object).getString((String)object2, null);
        if (object != null && (n8 = object.length()) != 0) {
            object2 = MemberPriceData.class;
            try {
                object = o.d((String)object, (Class)object2);
            }
            catch (Exception exception) {
                return j.l(throwable);
            }
            object = (MemberPriceData)object;
            object2 = new BaseDto();
            string2 = "0";
            ((BaseDto)object2).setCode(string2);
            ((BaseDto)object2).setData(object);
            return j.t(object2);
        }
        return j.l(throwable);
    }
}

