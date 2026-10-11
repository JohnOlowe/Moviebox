/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.operateUGC.provider;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.c0;
import androidx.lifecycle.u;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$b0;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$m;
import aq.h;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.tn.lib.view.layoutmanager.NpaGridLayoutManager;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.adapter.operateUGC.provider.RoomUGCProvider$PostAdapter;
import com.transsion.home.adapter.operateUGC.provider.RoomUGCProvider$a;
import com.transsion.home.adapter.operateUGC.provider.RoomUGCProvider$b;
import com.transsion.home.adapter.operateUGC.provider.a0;
import com.transsion.home.adapter.operateUGC.provider.x;
import com.transsion.home.adapter.operateUGC.provider.y;
import com.transsion.home.adapter.operateUGC.provider.z;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.bean.RoomEntranceResponse;
import com.transsion.home.fragment.tab.BaseHomeSubFragment;
import com.transsion.home.viewmodel.TrendingUGCViewModel;
import com.transsion.moviedetailapi.bean.Group;
import com.transsion.moviedetailapi.bean.Media;
import com.transsion.moviedetailapi.bean.MediaType;
import com.transsion.moviedetailapi.bean.PostItemType;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.moviedetailapi.bean.User;
import hj.i;
import ig.a;
import il.b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import jg.c;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

public final class RoomUGCProvider
extends BaseItemProvider {
    public static final RoomUGCProvider$a h;
    public static final int i;
    private final int e;
    private final BaseHomeSubFragment f;
    private final TrendingUGCViewModel g;

    static {
        RoomUGCProvider$a roomUGCProvider$a;
        h = roomUGCProvider$a = new RoomUGCProvider$a(null);
        i = 8;
    }

    public RoomUGCProvider(int n8, BaseHomeSubFragment baseHomeSubFragment, TrendingUGCViewModel trendingUGCViewModel) {
        Intrinsics.h(baseHomeSubFragment, "fragment");
        this.e = n8;
        this.f = baseHomeSubFragment;
        this.g = trendingUGCViewModel;
    }

    public static /* synthetic */ void A(Function0 function0, View view) {
        RoomUGCProvider.E(function0, view);
    }

    public static /* synthetic */ Unit B(RoomUGCProvider roomUGCProvider, OperateItem operateItem) {
        return RoomUGCProvider.D(roomUGCProvider, operateItem);
    }

    private static final Unit D(RoomUGCProvider roomUGCProvider, OperateItem operateItem) {
        roomUGCProvider.I(operateItem);
        aq.h.i(aq.h.a, null, null, "UgcTrending", false, 11, null);
        return Unit.a;
    }

    private static final void E(Function0 function0, View view) {
        function0.invoke();
    }

    private static final void F(Function0 function0, View view) {
        function0.invoke();
    }

    private static final Unit G(OperateItem object, BaseViewHolder object2, RoomUGCProvider$PostAdapter roomUGCProvider$PostAdapter, RoomUGCProvider roomUGCProvider, RoomEntranceResponse object3) {
        Object object4 = ((RoomEntranceResponse)object3).getTitle();
        ((OperateItem)object).setTitle((String)object4);
        int n8 = R$id.tvProviderVerticalTitle;
        String string2 = ((RoomEntranceResponse)object3).getTitle();
        ((BaseViewHolder)object2).setText(n8, string2);
        object4 = ((RoomEntranceResponse)object3).getPosts();
        string2 = "itemView";
        if (object4 != null && (n8 = (int)(object4.isEmpty() ? 1 : 0)) == 0) {
            boolean bl;
            object2 = ((RecyclerView$b0)object2).itemView;
            Intrinsics.g(object2, string2);
            c.k((View)object2);
            object2 = new ArrayList();
            object3 = ((RoomEntranceResponse)object3).getPosts();
            Intrinsics.e(object3);
            object3 = (Collection)object3;
            object2.addAll(object3);
            roomUGCProvider$PostAdapter.n1((Collection)object2);
            object2 = object2.iterator();
            int n9 = 0;
            roomUGCProvider$PostAdapter = null;
            while (bl = object2.hasNext()) {
                object3 = object2.next();
                n8 = n9 + 1;
                if (n9 < 0) {
                    CollectionsKt.u();
                }
                object3 = (PostSubjectItem)object3;
                roomUGCProvider.J(n9, (OperateItem)object, (PostSubjectItem)object3);
                n9 = n8;
            }
        } else {
            object = ((RecyclerView$b0)object2).itemView;
            Intrinsics.g(object, string2);
            c.g((View)object);
        }
        return Unit.a;
    }

    private final void H(OperateItem operateItem) {
        Object object = TuplesKt.a("module_name", "all");
        Object object2 = this.g();
        if (object2 != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null) {
            int n8 = object2.indexOf(operateItem);
            object2 = n8;
        } else {
            boolean bl = false;
            object2 = null;
        }
        object2 = String.valueOf(object2);
        object2 = TuplesKt.a("position", object2);
        int n9 = this.e;
        Object object3 = String.valueOf(n9);
        object3 = TuplesKt.a("tabId", object3);
        Object object4 = operateItem.getTitle();
        if (object4 == null) {
            object4 = "";
        }
        object4 = TuplesKt.a("title", object4);
        Pair[] pairArray = new Pair[]{object, object2, object3, object4};
        object = MapsKt.m(pairArray);
        b.a(operateItem, (Map)object);
        hj.i.a.D("UgcTrending", (Map)object);
    }

    private final void I(OperateItem operateItem) {
        Object object = TuplesKt.a("module_name", "all");
        Object object2 = this.g();
        if (object2 != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null) {
            int n8 = object2.indexOf(operateItem);
            object2 = n8;
        } else {
            boolean bl = false;
            object2 = null;
        }
        object2 = String.valueOf(object2);
        object2 = TuplesKt.a("position", object2);
        int n9 = this.e;
        Object object3 = String.valueOf(n9);
        object3 = TuplesKt.a("tabId", object3);
        Object object4 = operateItem.getTitle();
        if (object4 == null) {
            object4 = "";
        }
        object4 = TuplesKt.a("title", object4);
        Pair[] pairArray = new Pair[]{object, object2, object3, object4};
        object = MapsKt.m(pairArray);
        b.a(operateItem, (Map)object);
        hj.i.a.p("UgcTrending", (Map)object);
    }

    private final void J(int n8, OperateItem operateItem, PostSubjectItem object) {
        Object object2 = ((PostSubjectItem)object).getPostId();
        Pair[] pairArray = "";
        if (object2 == null) {
            object2 = pairArray;
        }
        object2 = TuplesKt.a("post_id", object2);
        Object object3 = String.valueOf(n8);
        object3 = TuplesKt.a("position", object3);
        Pair pair = TuplesKt.a("module_name", "item");
        boolean bl = ((PostSubjectItem)object).isRoomCache();
        Object object4 = String.valueOf(bl);
        object4 = TuplesKt.a("is_cache_post", object4);
        Object object5 = ((PostSubjectItem)object).getUser();
        if (object5 == null || (object5 = ((User)object5).getUserId()) == null) {
            object5 = pairArray;
        }
        object5 = TuplesKt.a("user_id", object5);
        Object object6 = ((PostSubjectItem)object).getGroup();
        if (object6 == null || (object6 = ((Group)object6).getGroupId()) == null) {
            object6 = pairArray;
        }
        object6 = TuplesKt.a("group_id", object6);
        Object object7 = ((PostSubjectItem)object).getSubject();
        if (object7 == null || (object7 = ((Subject)object7).getSubjectId()) == null) {
            object7 = pairArray;
        }
        object7 = TuplesKt.a("subject_id", object7);
        Object object8 = ((PostSubjectItem)object).getSubject();
        if (object8 == null || (object8 = ((Subject)object8).getSubjectType()) == null || (object8 = ((Integer)object8).toString()) == null) {
            object8 = pairArray;
        }
        Object object9 = "subject_type";
        object8 = TuplesKt.a(object9, object8);
        boolean bl2 = ((PostSubjectItem)object).getBuiltIn();
        object9 = bl2 ? "1" : "0";
        object9 = TuplesKt.a("builtin", object9);
        Object object10 = ((PostSubjectItem)object).getMedia();
        if (object10 == null || (object10 = ((Media)object10).getMediaType()) == null) {
            object10 = MediaType.TEXT.getValue();
        }
        object10 = TuplesKt.a("post_media_type", object10);
        int n9 = this.e;
        Object object11 = String.valueOf(n9);
        String string2 = "tabId";
        object11 = TuplesKt.a(string2, object11);
        if (operateItem != null && (string2 = operateItem.getOps()) != null) {
            pairArray = string2;
        } else if ((object = ((PostSubjectItem)object).getOps()) != null) {
            pairArray = object;
        }
        object = TuplesKt.a("ops", pairArray);
        int n10 = 12;
        pairArray = new Pair[n10];
        string2 = null;
        pairArray[0] = object2;
        int n11 = 1;
        pairArray[n11] = object3;
        pairArray[2] = pair;
        pairArray[3] = object4;
        pairArray[4] = object5;
        pairArray[5] = object6;
        pairArray[6] = object7;
        pairArray[7] = object8;
        pairArray[8] = object9;
        pairArray[9] = object10;
        pairArray[10] = object11;
        n8 = 11;
        pairArray[n8] = object;
        object3 = MapsKt.m(pairArray);
        if (operateItem != null) {
            b.a(operateItem, (Map)object3);
        }
        hj.i.a.D("UgcTrending", (Map)object3);
    }

    public static /* synthetic */ Unit y(OperateItem operateItem, BaseViewHolder baseViewHolder, RoomUGCProvider$PostAdapter roomUGCProvider$PostAdapter, RoomUGCProvider roomUGCProvider, RoomEntranceResponse roomEntranceResponse) {
        return RoomUGCProvider.G(operateItem, baseViewHolder, roomUGCProvider$PostAdapter, roomUGCProvider, roomEntranceResponse);
    }

    public static /* synthetic */ void z(Function0 function0, View view) {
        RoomUGCProvider.F(function0, view);
    }

    public void C(BaseViewHolder object, OperateItem operateItem) {
        int n8;
        Intrinsics.h(object, "helper");
        Intrinsics.h(operateItem, "item");
        Object object2 = new x(this, operateItem);
        int n9 = R$id.tvProviderVerticalTitle;
        Object object3 = (TextView)((BaseViewHolder)object).getView(n9);
        Object object4 = new y((Function0)object2);
        ((View)object3).setOnClickListener((View.OnClickListener)object4);
        n9 = R$id.tvProviderVerticalMore;
        object3 = (TextView)((BaseViewHolder)object).getView(n9);
        object4 = new z((Function0)object2);
        ((View)object3).setOnClickListener((View.OnClickListener)object4);
        this.H(operateItem);
        object2 = operateItem.getTitle();
        if (object2 != null && (n8 = object2.length()) != 0) {
            n8 = R$id.tvProviderVerticalTitle;
            object2 = (TextView)((BaseViewHolder)object).getView(n8);
            object3 = operateItem.getTitle();
            ((TextView)object2).setText((CharSequence)object3);
        }
        n9 = this.e;
        object2 = new RoomUGCProvider$PostAdapter(n9, operateItem);
        n9 = R$id.rvProviderVerticalPost;
        object3 = (RecyclerView)((BaseViewHolder)object).getView(n9);
        Object object5 = ((View)object3).getContext();
        int n10 = 3;
        object4 = new NpaGridLayoutManager((Context)object5, n10);
        ((RecyclerView)object3).setLayoutManager((RecyclerView$m)object4);
        int n11 = ((RecyclerView)object3).getItemDecorationCount();
        if (n11 == 0) {
            int n12 = dk.a.b(8);
            n10 = 0;
            object4 = new a(n12, 0, 0, 0);
            ((RecyclerView)object3).addItemDecoration((RecyclerView$l)object4);
        }
        ((RecyclerView)object3).setAdapter((RecyclerView$Adapter)object2);
        object3 = this.g;
        if (object3 != null && (object3 = ((TrendingUGCViewModel)object3).B()) != null) {
            object4 = this.f;
            ((LiveData)object3).p((u)object4);
        }
        if ((object3 = this.g) != null && (object3 = ((TrendingUGCViewModel)object3).B()) != null) {
            object4 = this.f;
            object5 = new a0(operateItem, (BaseViewHolder)object, (RoomUGCProvider$PostAdapter)object2, this);
            object = new RoomUGCProvider$b((Function1)object5);
            ((LiveData)object3).j((u)object4, (c0)object);
        }
    }

    public int l() {
        return PostItemType.ROOM.ordinal();
    }

    public int m() {
        return R$layout.provider_ugc_vertical_content;
    }
}

