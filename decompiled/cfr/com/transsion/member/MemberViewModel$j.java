/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member;

import com.blankj.utilcode.util.o;
import com.tencent.mmkv.MMKV;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.member.c0;
import com.transsion.memberapi.SkuData;
import io.reactivex.rxjava3.core.j;
import io.reactivex.rxjava3.core.m;
import java.lang.reflect.Type;
import kotlin.jvm.internal.Intrinsics;
import lz.h;

final class MemberViewModel$j
implements h {
    public static final MemberViewModel$j a;

    static {
        MemberViewModel$j memberViewModel$j;
        a = memberViewModel$j = new MemberViewModel$j();
    }

    MemberViewModel$j() {
    }

    public final m a(Throwable throwable) {
        int n8;
        Intrinsics.h(throwable, "it");
        Object object = c0.a.b();
        Object object2 = "SKU_LIST_JSON";
        Object object3 = null;
        object = ((MMKV)object).getString((String)object2, null);
        if (object != null && (n8 = object.length()) != 0) {
            object2 = SkuData.class;
            object3 = null;
            try {
                object3 = new Type[]{};
            }
            catch (Exception exception) {
                return j.l(throwable);
            }
            object2 = o.h((Type)object2, object3);
            object = o.e((String)object, (Type)object2);
            object = (SkuData)object;
            object2 = new BaseDto();
            object3 = "0";
            ((BaseDto)object2).setCode((String)object3);
            ((BaseDto)object2).setData(object);
            return j.t(object2);
        }
        return j.l(throwable);
    }
}

