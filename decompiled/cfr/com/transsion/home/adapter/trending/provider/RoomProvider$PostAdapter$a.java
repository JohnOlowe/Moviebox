/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.trending.provider;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView$b0;
import aq.h;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.y;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.adapter.trending.provider.RoomProvider;
import com.transsion.home.adapter.trending.provider.RoomProvider$a;
import com.transsion.home.adapter.trending.provider.w;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.postdetail.helper.a;
import hj.i;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

public final class RoomProvider$PostAdapter$a
extends BaseItemProvider {
    private final String e;
    private final int f;

    public RoomProvider$PostAdapter$a() {
        this(null, 1, null);
    }

    public RoomProvider$PostAdapter$a(String string2) {
        this.e = string2;
        int n8 = y.e();
        int n9 = y.c();
        float f9 = (float)(a0.b(RangesKt.i(n8, n9)) + -60) * 1.0f;
        float f10 = 3;
        this.f = n8 = a0.a(f9 / f10);
    }

    public /* synthetic */ RoomProvider$PostAdapter$a(String string2, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 1) != 0) {
            string2 = null;
        }
        this(string2);
    }

    private static final void A(RoomProvider$PostAdapter$a object, BaseViewHolder object2, PostSubjectItem object3, View view) {
        Object object4 = com.transsion.postdetail.helper.a.a;
        String string2 = ((RoomProvider$PostAdapter$a)object).e;
        String string3 = RoomProvider.F();
        int n8 = ((RecyclerView$b0)object2).getBindingAdapterPosition();
        com.transsion.postdetail.helper.a.z((a)object4, string2, string3, "", n8, "item", (PostSubjectItem)object3, null, 64, null);
        object = ((RoomProvider$PostAdapter$a)object).e;
        object = TuplesKt.a("page_from", object);
        object2 = TuplesKt.a("module_name", "item_post_more");
        object3 = new Pair[]{object, object2};
        object = MapsKt.m(object3);
        object2 = i.a;
        object3 = RoomProvider.F();
        ((i)object2).p((String)object3, (Map)object);
        object4 = h.a;
        String string4 = RoomProvider.F();
        h.i((h)object4, null, null, string4, false, 11, null);
    }

    public static /* synthetic */ void y(RoomProvider$PostAdapter$a roomProvider$PostAdapter$a, BaseViewHolder baseViewHolder, PostSubjectItem postSubjectItem, View view) {
        RoomProvider$PostAdapter$a.A(roomProvider$PostAdapter$a, baseViewHolder, postSubjectItem, view);
    }

    public int l() {
        return 2;
    }

    public int m() {
        return R$layout.item_adapter_room_entrance_post_more;
    }

    public BaseViewHolder r(ViewGroup object, int n8) {
        int n9;
        Intrinsics.h(object, "parent");
        object = super.r((ViewGroup)object, n8);
        ViewGroup.LayoutParams layoutParams = ((RecyclerView$b0)object).itemView.getLayoutParams();
        layoutParams.width = n9 = this.f;
        return object;
    }

    /*
     * Enabled aggressive block sorting
     */
    public void z(BaseViewHolder object, PostSubjectItem object2) {
        Intrinsics.h(object, "helper");
        Intrinsics.h(object2, "item");
        View view = ((RecyclerView$b0)object).itemView;
        w w8 = new w(this, (BaseViewHolder)object, (PostSubjectItem)object2);
        view.setOnClickListener(w8);
        int n8 = R$id.root_view;
        object = ((BaseViewHolder)object).getView(n8).getLayoutParams();
        object2 = RoomProvider.p;
        n8 = ((RoomProvider$a)object2).a() ? 1 : 0;
        n8 = n8 != 0 ? 182 : 168;
        n8 = dk.a.b(n8);
        ((ViewGroup.LayoutParams)object).height = n8;
    }
}

