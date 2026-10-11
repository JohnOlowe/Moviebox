/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member;

import com.blankj.utilcode.util.o;
import com.tencent.mmkv.MMKV;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.member.c0;
import com.transsion.memberapi.SkuData;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import lz.f;

final class MemberViewModel$k
implements f {
    public static final MemberViewModel$k a;

    static {
        MemberViewModel$k memberViewModel$k;
        a = memberViewModel$k = new MemberViewModel$k();
    }

    MemberViewModel$k() {
    }

    public final void a(BaseDto object) {
        List list2 = "it";
        Intrinsics.h(object, (String)((Object)list2));
        object = (SkuData)((BaseDto)object).getData();
        if (object != null) {
            list2 = ((SkuData)object).getSkuList();
            Object object2 = null;
            int n8 = 3;
            if ((list2 = list2 != null ? CollectionsKt.K0(list2, n8) : null) == null) {
                list2 = CollectionsKt.l();
            }
            ((SkuData)object).setSkuList(list2);
            list2 = ((SkuData)object).getSkuPointList();
            if (list2 != null) {
                list2 = list2;
                object2 = CollectionsKt.K0(list2, n8);
            }
            if (object2 == null) {
                object2 = CollectionsKt.l();
            }
            ((SkuData)object).setSkuPointList((List)object2);
            list2 = c0.a.b();
            object2 = "SKU_LIST_JSON";
            object = o.j(object);
            ((MMKV)((Object)list2)).putString((String)object2, (String)object);
        }
    }
}

