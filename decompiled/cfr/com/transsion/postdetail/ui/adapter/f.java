/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.adapter;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView$b0;
import androidx.recyclerview.widget.RecyclerView$m;
import bp.h;
import bp.k;
import bp.m;
import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.moviedetailapi.bean.Media;
import com.transsion.moviedetailapi.bean.MediaType;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import r6.i;
import sj.b;

public final class f
extends BaseProviderMultiAdapter
implements i {
    private final List G;
    private final b H;

    public f(List object, b b9) {
        Intrinsics.h(object, "list");
        super((List)object);
        this.G = object;
        this.H = b9;
        object = new h();
        this.F1((BaseItemProvider)object);
        object = new m();
        this.F1((BaseItemProvider)object);
        object = new k();
        this.F1((BaseItemProvider)object);
        object = new bp.f();
        this.F1((BaseItemProvider)object);
    }

    public void B0(BaseViewHolder object) {
        String string2 = "holder";
        Intrinsics.h(object, string2);
        super.B0((BaseViewHolder)object);
        int n8 = ((RecyclerView$b0)object).getAdapterPosition();
        b b9 = this.H;
        if (b9 != null) {
            object = this.getRecyclerView().getLayoutManager();
            string2 = "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager";
            Intrinsics.f(object, string2);
            Object object2 = object;
            object2 = (LinearLayoutManager)object;
            int n9 = 8;
            boolean bl = true;
            b.j(b9, (RecyclerView$m)object2, n8, bl, false, n9, null);
        }
    }

    protected int N1(List object, int n8) {
        int n9;
        Intrinsics.h(object, "data");
        Object object2 = ((PostSubjectItem)object.get(n8)).getNonAdDelegate();
        if (object2 != null) {
            return MediaType.POST_DETAIL_FOR_YOU_NATIVE_AD.ordinal();
        }
        if ((object = ((PostSubjectItem)object.get(n8)).getMedia()) != null) {
            object = ((Media)object).getMediaType();
        } else {
            n9 = 0;
            object = null;
        }
        Object object3 = MediaType.TEXT.getValue();
        n8 = Intrinsics.c(object, object3) ? 1 : 0;
        if (n8 != 0) {
            object = MediaType.IMAGE;
            n9 = ((Enum)object).ordinal();
        } else {
            String string2;
            boolean bl;
            object3 = MediaType.IMAGE;
            object2 = ((MediaType)((Object)object3)).getValue();
            boolean bl2 = Intrinsics.c(object, object2);
            n9 = bl2 ? ((Enum)object3).ordinal() : ((bl = Intrinsics.c(object, string2 = ((MediaType)((Object)(object2 = MediaType.AUDIO))).getValue())) ? ((Enum)object2).ordinal() : ((n9 = (int)(Intrinsics.c(object, string2 = ((MediaType)((Object)(object2 = MediaType.VIDEO))).getValue()) ? 1 : 0)) != 0 ? ((Enum)object2).ordinal() : ((Enum)object3).ordinal()));
        }
        return n9;
    }

    public final b Q1() {
        return this.H;
    }

    public final List R1() {
        return this.G;
    }
}

