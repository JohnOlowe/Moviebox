package com.transsion.videodetail.music.adapter;

import android.text.TextUtils;
import androidx.recyclerview.widget.DiffUtil;
import com.transsion.baselib.db.music.MusicLikedDbBean;
import com.transsion.videodetail.music.bean.MusicLikedMultiItemEntity;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class b extends DiffUtil.a {

    /* renamed from: a  reason: collision with root package name */
    private final List f69829a;

    /* renamed from: b  reason: collision with root package name */
    private final List f69830b;

    public b(List list, List list2) {
        Intrinsics.h(list, "oldList");
        Intrinsics.h(list2, "newList");
        this.f69829a = list;
        this.f69830b = list2;
    }

    public boolean a(int i11, int i12) {
        return Intrinsics.c(this.f69829a.get(i11), this.f69830b.get(i12));
    }

    public boolean b(int i11, int i12) {
        String str;
        MusicLikedDbBean musicLikedDbBean = ((MusicLikedMultiItemEntity) this.f69829a.get(i11)).getMusicLikedDbBean();
        String str2 = null;
        if (musicLikedDbBean != null) {
            str = musicLikedDbBean.getSubjectId();
        } else {
            str = null;
        }
        MusicLikedDbBean musicLikedDbBean2 = ((MusicLikedMultiItemEntity) this.f69830b.get(i12)).getMusicLikedDbBean();
        if (musicLikedDbBean2 != null) {
            str2 = musicLikedDbBean2.getSubjectId();
        }
        return TextUtils.equals(str, str2);
    }

    public int d() {
        return this.f69830b.size();
    }

    public int e() {
        return this.f69829a.size();
    }
}
