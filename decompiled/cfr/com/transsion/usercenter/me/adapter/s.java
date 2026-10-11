/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.me.adapter;

import android.view.View;
import com.transsion.usercenter.me.adapter.u;
import com.transsion.usercenter.profile.bean.MeItemInfo;
import com.transsion.usercenter.profile.bean.MineNovel;
import kotlin.jvm.functions.Function1;

public final class s
implements Function1 {
    public final /* synthetic */ MineNovel a;
    public final /* synthetic */ u b;
    public final /* synthetic */ MeItemInfo c;

    public /* synthetic */ s(MineNovel mineNovel, u u8, MeItemInfo meItemInfo) {
        this.a = mineNovel;
        this.b = u8;
        this.c = meItemInfo;
    }

    public final Object invoke(Object object) {
        MineNovel mineNovel = this.a;
        u u8 = this.b;
        MeItemInfo meItemInfo = this.c;
        object = (View)object;
        return u.B(mineNovel, u8, meItemInfo, (View)object);
    }
}

