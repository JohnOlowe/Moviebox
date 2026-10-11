/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail.music.adapter;

import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.transsion.videodetail.music.adapter.c;
import com.transsion.videodetail.music.bean.MusicLikedMultiItemEntity;
import com.transsion.videodetail.music.bean.MusicLikedUITypeEnum;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class a
extends BaseProviderMultiAdapter {
    public a(MusicLikedUITypeEnum musicLikedUITypeEnum) {
        Intrinsics.h((Object)musicLikedUITypeEnum, "uiType");
        super(null, 1, null);
        c c9 = new c(musicLikedUITypeEnum);
        this.F1(c9);
    }

    protected int N1(List list2, int n8) {
        Intrinsics.h(list2, "data");
        return ((MusicLikedMultiItemEntity)list2.get(n8)).getType();
    }
}

