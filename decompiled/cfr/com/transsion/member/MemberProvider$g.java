/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member;

import com.blankj.utilcode.util.o;
import com.tencent.mmkv.MMKV;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.member.MemberProvider;
import com.transsion.member.c0;
import com.transsion.memberapi.MemberTaskInfo;
import kotlin.jvm.internal.Intrinsics;
import lz.f;

final class MemberProvider$g
implements f {
    final /* synthetic */ MemberProvider a;

    MemberProvider$g(MemberProvider memberProvider) {
        this.a = memberProvider;
    }

    public final void a(BaseDto object) {
        Object object2 = "it";
        Intrinsics.h(object, (String)object2);
        object = (MemberTaskInfo)((BaseDto)object).getData();
        if (object != null) {
            object2 = this.a;
            MMKV mMKV = c0.a.b();
            String string2 = "MEMBER_TASK_JSON";
            String string3 = o.j(object);
            mMKV.putString(string2, string3);
            MemberProvider.S((MemberProvider)object2, (MemberTaskInfo)object);
            object = MemberProvider.L((MemberProvider)object2);
            MemberProvider.Q((MemberProvider)object2, (String)object);
        }
    }
}

