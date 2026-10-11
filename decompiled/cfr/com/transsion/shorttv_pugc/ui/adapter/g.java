/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.adapter;

import android.view.View;
import android.view.ViewGroup;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.shorttv.R$id;
import com.transsion.shorttv.R$layout;
import com.transsion.shorttv_pugc.ShorttvModel$UGCVideo;
import com.transsion.shorttv_pugc.ui.fragment.ShortTvDetailListFragment;
import com.transsion.shorttv_pugc.ui.widget.ShortTvVideoItemView;
import com.transsion.shorttv_pugc.ui.widget.a;
import com.transsion.shorttv_pugc.ui.widget.a$a;
import com.transsion.shorttv_pugc.utils.e;
import com.transsion.shorttv_pugc.utils.e$a;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

public final class g
extends BaseItemProvider {
    private final ShortTvDetailListFragment e;
    private boolean f;
    private final String g;
    private final String h;
    private final boolean i;
    private final int j;
    private final int k;

    public g(ShortTvDetailListFragment shortTvDetailListFragment, boolean bl, String string2, String string3, boolean bl2) {
        int n8;
        Intrinsics.h(shortTvDetailListFragment, "fragment");
        this.e = shortTvDetailListFragment;
        this.f = bl;
        this.g = string2;
        this.h = string3;
        this.i = bl2;
        this.j = 1;
        this.k = n8 = R$layout.pugc_short_tv_item_video;
    }

    public int l() {
        return this.j;
    }

    public int m() {
        return this.k;
    }

    public BaseViewHolder r(ViewGroup object, int n8) {
        Intrinsics.h(object, "parent");
        Object object2 = com.transsion.shorttv_pugc.utils.e.c;
        Object object3 = ((e$a)object2).a().d();
        boolean bl = object3.isEmpty();
        if (!bl) {
            object2 = ((e$a)object2).a().d();
            bl = false;
            object3 = ((View)(object2 = (View)object2.remove(0))).getParent();
            if (object3 == null) {
                n8 = -1;
                object = new ViewGroup.LayoutParams(n8, n8);
                ((View)object2).setLayoutParams((ViewGroup.LayoutParams)object);
                object = new BaseViewHolder((View)object2);
                return object;
            }
        }
        return super.r((ViewGroup)object, n8);
    }

    public void y(BaseViewHolder object, ShorttvModel$UGCVideo shorttvModel$UGCVideo) {
        Intrinsics.h(object, "holder");
        Intrinsics.h(shorttvModel$UGCVideo, "item");
        int n8 = R$id.view_video_item;
        Object object2 = object = ((BaseViewHolder)object).getView(n8);
        object2 = (ShortTvVideoItemView)object;
        ShortTvDetailListFragment shortTvDetailListFragment = this.e;
        object = this.g();
        if (object != null) {
            int n9 = ((BaseQuickAdapter)object).g0(shorttvModel$UGCVideo);
            object = n9;
        } else {
            boolean bl = false;
            object = null;
        }
        boolean bl = this.f;
        String string2 = this.g;
        String string3 = this.h;
        boolean bl2 = this.i;
        a$a.a((a)object2, shorttvModel$UGCVideo, shortTvDetailListFragment, (Integer)object, bl, string2, string3, false, bl2, 64, null);
    }

    public void z(BaseViewHolder object, ShorttvModel$UGCVideo shorttvModel$UGCVideo, List object2) {
        Intrinsics.h(object, "helper");
        Intrinsics.h(shorttvModel$UGCVideo, "item");
        Intrinsics.h(object2, "payloads");
        super.f((BaseViewHolder)object, shorttvModel$UGCVideo, (List)object2);
        object2 = CollectionsKt.k0((List)object2);
        int n8 = R$id.view_video_item;
        Object object3 = object = ((BaseViewHolder)object).getView(n8);
        object3 = (ShortTvVideoItemView)object;
        int n9 = object2 instanceof Integer;
        if (n9 != 0) {
            ShortTvDetailListFragment shortTvDetailListFragment = this.e;
            object = this.g();
            if (object != null) {
                n9 = ((BaseQuickAdapter)object).g0(shorttvModel$UGCVideo);
                object = n9;
            } else {
                n9 = 0;
                object = null;
            }
            boolean bl = this.f;
            String string2 = this.g;
            String string3 = this.h;
            boolean bl2 = true;
            boolean bl3 = this.i;
            ((ShortTvVideoItemView)object3).setData(shorttvModel$UGCVideo, shortTvDetailListFragment, (Integer)object, bl, string2, string3, bl2, bl3);
        } else {
            n9 = object2 instanceof Boolean;
            if (n9 != 0) {
                ((ShortTvVideoItemView)object3).updateLockState(shorttvModel$UGCVideo);
            }
        }
    }
}

