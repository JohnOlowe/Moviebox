/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member;

import com.therouter.TheRouter;
import com.transsion.member.MemberViewModel;
import com.transsion.memberapi.IMemberApi;
import com.transsion.memberapi.MemberDetail;
import io.reactivex.rxjava3.disposables.c;
import kotlin.jvm.internal.Intrinsics;
import sg.a;

public final class MemberViewModel$d
extends a {
    final /* synthetic */ MemberViewModel d;

    MemberViewModel$d(MemberViewModel memberViewModel) {
        this.d = memberViewModel;
    }

    public void a(String string2, String string3) {
        MemberViewModel.h(this.d).q(null);
    }

    public void e(MemberDetail memberDetail) {
        super.c(memberDetail);
        MemberViewModel.h(this.d).q(memberDetail);
        Object object = new Object[]{};
        Class<IMemberApi> clazz = IMemberApi.class;
        object = (IMemberApi)TheRouter.d(clazz, (Object[])object);
        if (object != null) {
            object.k(memberDetail);
        }
    }

    public void onSubscribe(c c9) {
        Intrinsics.h(c9, "d");
        super.onSubscribe(c9);
        MemberViewModel.r(this.d, c9);
    }
}

