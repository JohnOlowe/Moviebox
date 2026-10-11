/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.adapter;

import android.content.Context;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.recyclerview.widget.RecyclerView$b0;
import androidx.recyclerview.widget.RecyclerView$m;
import androidx.recyclerview.widget.RecyclerView$s;
import aq.c;
import bp.r;
import bp.s;
import bp.t;
import bp.u;
import bp.v;
import bp.w;
import bp.z;
import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.therouter.TheRouter;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.moviedetailapi.bean.MediaType;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.postdetail.ui.adapter.PostAdapterFrom;
import com.transsion.postdetail.ui.adapter.i$a;
import com.transsion.room.api.IRoomApi;
import com.transsion.room.api.RoomsViewType;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import sj.b;

public final class i
extends BaseProviderMultiAdapter
implements r6.i {
    private final b G;
    private final RecyclerView$s H;

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     */
    public i(Context object, PostAdapterFrom postAdapterFrom, b object2, String clazz, String string2, LifecycleCoroutineScope lifecycleCoroutineScope) {
        PostAdapterFrom postAdapterFrom2;
        Object object3;
        Object object4;
        c c9;
        void var2_8;
        block9: {
            void var5_11;
            RecyclerView$s recyclerView$s;
            block10: {
                Intrinsics.h(object, "context");
                Intrinsics.h(var2_8, "adapterFrom");
                c9 = null;
                int n8 = 1;
                super(null, n8, null);
                this.G = object4;
                this.H = recyclerView$s = new RecyclerView$s();
                object4 = i$a.a;
                int n9 = var2_8.ordinal();
                int n10 = object4[n9];
                if (n10 == n8) break block10;
                n8 = 2;
                if (n10 != n8) {
                    n8 = 3;
                    if (n10 != n8) {
                        void var6_12;
                        n8 = 4;
                        if (n10 != n8) {
                            NoWhenBranchMatchedException noWhenBranchMatchedException = new NoWhenBranchMatchedException();
                            throw noWhenBranchMatchedException;
                        }
                        object4 = new z;
                        super((String)object3, (String)var5_11, recyclerView$s, (Context)object, (LifecycleCoroutineScope)var6_12);
                        this.F1((BaseItemProvider)object4);
                        break block9;
                    } else {
                        object4 = new t;
                        super((String)object3, (String)var5_11, recyclerView$s);
                        this.F1((BaseItemProvider)object4);
                    }
                    break block9;
                } else {
                    object4 = new v;
                    super((String)object3, (String)var5_11, recyclerView$s);
                    this.F1((BaseItemProvider)object4);
                }
                break block9;
            }
            object4 = new u;
            super((String)object3, (String)var5_11, recyclerView$s);
            this.F1((BaseItemProvider)object4);
        }
        object4 = (Object)PostAdapterFrom.NEARBY;
        if (var2_8 == object4) {
            boolean bl = false;
            object4 = new Object[0];
            object3 = IRoomApi.class;
            if ((object4 = (Object)((IRoomApi)TheRouter.d(object3, (Object[])object4))) != null) {
                object3 = RoomsViewType.TYPE_ROOM_HOME;
                c9 = object4.c((Context)object, (RoomsViewType)((Object)object3));
            }
            if (c9 != null) {
                w w8 = new w(c9);
                this.F1(w8);
            }
        }
        if (var2_8 == (postAdapterFrom2 = PostAdapterFrom.DEFAULT)) {
            s s8 = new s();
            this.F1(s8);
            r r8 = new r();
            this.F1(r8);
        }
    }

    public /* synthetic */ i(Context context, PostAdapterFrom postAdapterFrom, b b9, String string2, String string3, LifecycleCoroutineScope lifecycleCoroutineScope, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 0x20) != 0) {
            lifecycleCoroutineScope = null;
        }
        this(context, postAdapterFrom, b9, string2, string3, lifecycleCoroutineScope);
    }

    public void B0(BaseViewHolder object) {
        String string2 = "holder";
        Intrinsics.h(object, string2);
        super.B0((BaseViewHolder)object);
        int n8 = ((RecyclerView$b0)object).getAdapterPosition();
        b b9 = this.G;
        if (b9 != null) {
            RecyclerView$m recyclerView$m = this.getRecyclerView().getLayoutManager();
            object = "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutManager";
            Intrinsics.f(recyclerView$m, (String)object);
            int n9 = 8;
            boolean bl = true;
            b.j(b9, recyclerView$m, n8, bl, false, n9, null);
        }
    }

    protected int N1(List object, int n8) {
        String string2 = "data";
        Intrinsics.h(object, string2);
        object = (PostSubjectItem)object.get(n8);
        BiddingNativeManager biddingNativeManager = ((PostSubjectItem)object).getNonAdDelegate();
        if (biddingNativeManager != null) {
            return MediaType.POST_DETAIL_FOR_YOU_NATIVE_AD.ordinal();
        }
        n8 = ((PostSubjectItem)object).isRoomList() ? 1 : 0;
        if (n8 != 0) {
            return MediaType.ROOM_LIST.ordinal();
        }
        n8 = ((PostSubjectItem)object).isRoomCacheListStart() ? 1 : 0;
        if (n8 != 0) {
            return MediaType.ROOM_CACHE_LIST_START.ordinal();
        }
        boolean bl = ((PostSubjectItem)object).isRoomCacheListEnd();
        if (bl) {
            return MediaType.ROOM_CACHE_LIST_END.ordinal();
        }
        return MediaType.CONTENT_ALL.ordinal();
    }
}

