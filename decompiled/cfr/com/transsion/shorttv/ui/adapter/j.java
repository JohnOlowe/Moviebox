/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.adapter;

import android.view.View;
import android.view.ViewGroup;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.shorttv.R$id;
import com.transsion.shorttv.R$layout;
import com.transsion.shorttv.ui.fragment.ShortTvDetailListFragment;
import com.transsion.shorttv.ui.widget.ShortTvVideoItemView;
import com.transsion.shorttv.ui.widget.d;
import com.transsion.shorttv.ui.widget.d$a;
import com.transsion.shorttv.utils.e;
import com.transsion.shorttv.utils.e$a;
import java.util.List;
import js.k;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

public final class j
extends BaseItemProvider {
    private final ShortTvDetailListFragment e;
    private boolean f;
    private final String g;
    private final String h;
    private final boolean i;
    private final int j;
    private final int k;

    public j(ShortTvDetailListFragment shortTvDetailListFragment, boolean bl, String string2, String string3, boolean bl2) {
        int n8;
        Intrinsics.h(shortTvDetailListFragment, "fragment");
        this.e = shortTvDetailListFragment;
        this.f = bl;
        this.g = string2;
        this.h = string3;
        this.i = bl2;
        this.j = 1;
        this.k = n8 = R$layout.short_tv_item_video;
    }

    public int l() {
        return this.j;
    }

    public int m() {
        return this.k;
    }

    public BaseViewHolder r(ViewGroup object, int n8) {
        Intrinsics.h(object, "parent");
        Object object2 = com.transsion.shorttv.utils.e.c;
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

    public void y(BaseViewHolder object, k k8) {
        Intrinsics.h(object, "holder");
        Object object2 = "item";
        Intrinsics.h(k8, (String)object2);
        int n8 = k8 instanceof js.e;
        if (n8 != 0) {
            n8 = R$id.view_video_item;
            object2 = object = ((BaseViewHolder)object).getView(n8);
            object2 = (ShortTvVideoItemView)object;
            k k9 = k8;
            k9 = (js.e)k8;
            ShortTvDetailListFragment shortTvDetailListFragment = this.e;
            object = this.g();
            if (object != null) {
                int n9 = ((BaseQuickAdapter)object).g0(k8);
                object = n9;
            } else {
                boolean bl = false;
                object = null;
            }
            boolean bl = this.f;
            String string2 = this.g;
            String string3 = this.h;
            boolean bl2 = this.i;
            int n10 = 64;
            d$a.a((d)object2, (js.e)k9, shortTvDetailListFragment, (Integer)object, bl, string2, string3, false, bl2, n10, null);
        }
    }

    public void z(BaseViewHolder object, k k8, List object2) {
        Intrinsics.h(object, "helper");
        Intrinsics.h(k8, "item");
        Object object3 = "payloads";
        Intrinsics.h(object2, (String)object3);
        super.f((BaseViewHolder)object, k8, (List)object2);
        int n8 = k8 instanceof js.e;
        if (n8 != 0) {
            object2 = CollectionsKt.k0((List)object2);
            n8 = R$id.view_video_item;
            object3 = object = ((BaseViewHolder)object).getView(n8);
            object3 = (ShortTvVideoItemView)object;
            int n9 = object2 instanceof Integer;
            if (n9 != 0) {
                k k9 = k8;
                k9 = (js.e)k8;
                ShortTvDetailListFragment shortTvDetailListFragment = this.e;
                object = this.g();
                if (object != null) {
                    n9 = ((BaseQuickAdapter)object).g0(k8);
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
                ((ShortTvVideoItemView)object3).setData((js.e)k9, shortTvDetailListFragment, (Integer)object, bl, string2, string3, bl2, bl3);
            } else {
                n9 = object2 instanceof Boolean;
                if (n9 != 0) {
                    k8 = (js.e)k8;
                    ((ShortTvVideoItemView)object3).updateLockState((js.e)k8);
                }
            }
        }
    }
}

