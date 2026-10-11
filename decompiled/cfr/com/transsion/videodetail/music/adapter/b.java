/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail.music.adapter;

import android.text.TextUtils;
import androidx.recyclerview.widget.DiffUtil$a;
import com.transsion.baselib.db.music.MusicLikedDbBean;
import com.transsion.videodetail.music.bean.MusicLikedMultiItemEntity;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class b
extends DiffUtil$a {
    private final List a;
    private final List b;

    public b(List list2, List list3) {
        Intrinsics.h(list2, "oldList");
        Intrinsics.h(list3, "newList");
        this.a = list2;
        this.b = list3;
    }

    public boolean a(int n8, int n9) {
        Object e9 = this.a.get(n8);
        Object e10 = this.b.get(n9);
        return Intrinsics.c(e9, e10);
    }

    public boolean b(int n8, int n9) {
        Object object = ((MusicLikedMultiItemEntity)this.a.get(n8)).getMusicLikedDbBean();
        String string2 = null;
        if (object != null) {
            object = ((MusicLikedDbBean)object).getSubjectId();
        } else {
            n8 = 0;
            object = null;
        }
        List list2 = this.b;
        MusicLikedDbBean musicLikedDbBean = ((MusicLikedMultiItemEntity)list2.get(n9)).getMusicLikedDbBean();
        if (musicLikedDbBean != null) {
            string2 = musicLikedDbBean.getSubjectId();
        }
        return TextUtils.equals((CharSequence)object, string2);
    }

    public int d() {
        return this.b.size();
    }

    public int e() {
        return this.a.size();
    }
}

