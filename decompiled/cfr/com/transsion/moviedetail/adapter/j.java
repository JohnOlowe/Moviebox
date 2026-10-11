/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.adapter;

import android.view.View;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.recyclerview.widget.RecyclerView$b0;
import androidx.recyclerview.widget.RecyclerView$s;
import bn.b;
import bn.d;
import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.therouter.TheRouter;
import com.transsion.moviedetail.R$id;
import com.transsion.moviedetailapi.AbsSubjectListViewModel;
import com.transsion.moviedetailapi.bean.MediaType;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.moviedetailapi.enum.PostListSource;
import com.transsion.postdetailapi.IPostDetailApi;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import r6.i;

public final class j
extends BaseProviderMultiAdapter
implements i {
    private final AbsSubjectListViewModel G;
    private final String H;
    private final RecyclerView$s I;

    /*
     * Unable to fully structure code
     */
    public j(List var1_1, AbsSubjectListViewModel var2_2, String var3_3, String var4_4) {
        block5: {
            Intrinsics.h(var1_1, "postSubjectList");
            var1_1 = CollectionsKt.U0((Collection)var1_1);
            super((List)var1_1);
            this.G = var2_2;
            this.H = var3_3;
            this.I = var1_1 = new RecyclerView$s();
            var5_5 = null;
            var6_6 = var2_2 != null ? var2_2.A() : null;
            var7_7 = PostListSource.PROFILE;
            var8_8 = IPostDetailApi.class;
            if (var6_6 != var7_7) ** GOTO lbl19
            var6_6 = new Object[]{};
            if ((var6_6 = (IPostDetailApi)TheRouter.d(var8_8, (Object[])var6_6)) != null) {
                var1_1 = var6_6.o(var3_3, var4_4, (RecyclerView$s)var1_1);
            } else {
                while (true) {
                    var1_1 = null;
                    break block5;
                    break;
                }
lbl19:
                // 1 sources

                var6_6 = new Object[]{};
                if ((var6_6 = (IPostDetailApi)TheRouter.d(var8_8, (Object[])var6_6)) == null) ** continue;
                var1_1 = var6_6.h(var3_3, var4_4, (RecyclerView$s)var1_1);
            }
        }
        if (var1_1 != null) {
            this.F1((BaseItemProvider)var1_1);
        }
        var1_1 = new b();
        this.F1((BaseItemProvider)var1_1);
        if (var2_2 != null && (var2_2 = var2_2.B()) != null) {
            var5_5 = var2_2.getValue();
        }
        var1_1 = new d(var3_3, var5_5);
        this.F1((BaseItemProvider)var1_1);
    }

    protected int N1(List object, int n8) {
        Intrinsics.h(object, "data");
        PostSubjectItem postSubjectItem = (PostSubjectItem)object.get(n8);
        boolean bl = postSubjectItem.isRoomList();
        if (bl) {
            return MediaType.ROOM_LIST.ordinal();
        }
        if ((object = ((PostSubjectItem)object.get(n8)).getNonAdDelegate()) != null) {
            return MediaType.SUBJECT_DETAIL_NATIVE_AD.ordinal();
        }
        return MediaType.CONTENT_ALL.ordinal();
    }

    public final void Q1() {
        this.getData().clear();
        this.notifyDataSetChanged();
    }

    public final String R1() {
        return this.H;
    }

    public final AbsSubjectListViewModel S1() {
        return this.G;
    }

    public void w0(BaseViewHolder object, int n8) {
        Object object2 = "holder";
        Intrinsics.h(object, (String)object2);
        super.w0((BaseViewHolder)object, n8);
        object = ((RecyclerView$b0)object).itemView;
        int n9 = R$id.root;
        object = (LinearLayoutCompat)((View)object).findViewById(n9);
        if (object != null) {
            object = this.G;
            if (object != null) {
                object2 = (PostSubjectItem)this.getData().get(n8);
                ((AbsSubjectListViewModel)object).H((PostSubjectItem)object2, n8);
            }
            if (n8 != 0) {
                this.getItemCount();
            }
        }
    }
}

