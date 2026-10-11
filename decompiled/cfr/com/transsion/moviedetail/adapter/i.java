/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.adapter;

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
import androidx.recyclerview.widget.StaggeredGridLayoutManager$b;
import aq.h;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.tn.lib.view.layoutmanager.NpaGridLayoutManager;
import com.transsion.moviedetail.R$id;
import com.transsion.moviedetail.R$layout;
import com.transsion.moviedetail.adapter.e;
import com.transsion.moviedetail.adapter.f;
import com.transsion.moviedetail.adapter.i$a;
import com.transsion.moviedetail.adapter.i$b;
import com.transsion.moviedetail.fragment.ForYouFragment;
import com.transsion.moviedetail.viewmodel.MovieDetailViewModel;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.moviedetailapi.bean.RoomEntranceResponse;
import com.transsion.moviedetailapi.bean.Subject;
import ig.a;
import java.util.Collection;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import lg.a$a;

final class i
extends BaseItemProvider {
    private final ForYouFragment e;
    private final String f;
    private final MovieDetailViewModel g;
    private final MovieDetailViewModel h;

    public i(ForYouFragment forYouFragment, String string2, MovieDetailViewModel movieDetailViewModel) {
        Intrinsics.h(forYouFragment, "fragment");
        Intrinsics.h(string2, "pageName");
        Intrinsics.h(movieDetailViewModel, "movieDetailViewModel");
        this.e = forYouFragment;
        this.f = string2;
        this.g = movieDetailViewModel;
        this.h = movieDetailViewModel;
    }

    private static final Unit B(BaseViewHolder iterator, i$a object, i i8, RoomEntranceResponse object2) {
        boolean bl;
        int n8 = 1;
        a$a a$a = lg.a.a;
        int n9 = 4;
        Object object3 = "ForYouFragment \u63a8\u8350\u5e16\u5b50-\u5f00\u59cb\u6e32\u67d3";
        Pair pair = null;
        a$a.f(a$a, "MovieDetailViewModel", (String)object3, false, n9, null);
        int n10 = R$id.tvTitle;
        int n11 = 0;
        Object object4 = null;
        object3 = object2 != null ? ((RoomEntranceResponse)object2).getTitle() : null;
        ((BaseViewHolder)((Object)iterator)).setText(n10, (CharSequence)object3);
        if (object2 != null) {
            iterator = ((RoomEntranceResponse)object2).getPosts();
        } else {
            bl = false;
            iterator = null;
        }
        iterator = (Collection)((Object)iterator);
        if (iterator != null && !(bl = iterator.isEmpty())) {
            if (object2 != null) {
                object4 = ((RoomEntranceResponse)object2).getPosts();
            }
            object4 = (Collection)object4;
            ((BaseQuickAdapter)object).n1((Collection)object4);
            if (object2 != null && (iterator = ((RoomEntranceResponse)object2).getPosts()) != null) {
                boolean bl2;
                iterator = ((Iterable)((Object)iterator)).iterator();
                int n12 = 0;
                object = null;
                while (bl2 = iterator.hasNext()) {
                    object2 = iterator.next();
                    n10 = n12 + 1;
                    if (n12 < 0) {
                        CollectionsKt.u();
                    }
                    object2 = (PostSubjectItem)object2;
                    object4 = TuplesKt.a("source", "for_you");
                    object3 = ((PostSubjectItem)object2).getPostId();
                    if (object3 == null) {
                        object3 = "";
                    }
                    object3 = TuplesKt.a("post_id", object3);
                    object = String.valueOf(n12);
                    object = TuplesKt.a("position", object);
                    pair = TuplesKt.a("module_name", "item");
                    object2 = ((PostSubjectItem)object2).getOps();
                    object2 = TuplesKt.a("ops", object2);
                    n9 = 5;
                    Pair[] pairArray = new Pair[n9];
                    pairArray[0] = object4;
                    pairArray[n8] = object3;
                    n11 = 2;
                    pairArray[n11] = object;
                    pairArray[3] = pair;
                    pairArray[4] = object2;
                    object = MapsKt.m(pairArray);
                    object2 = hj.i.a;
                    object4 = i8.f;
                    ((hj.i)object2).D((String)object4, (Map)object);
                    n12 = n10;
                }
            }
        }
        return Unit.a;
    }

    private static final void C(i i8, View object) {
        object = TuplesKt.a("source", "for_you");
        Object object2 = TuplesKt.a("module_name", "explore");
        Object object3 = new Pair[]{object, object2};
        object = MapsKt.m(object3);
        object2 = hj.i.a;
        object3 = i8.f;
        ((hj.i)object2).p((String)object3, (Map)object);
        h h9 = aq.h.a;
        String string2 = i8.f;
        aq.h.i(h9, null, null, string2, true, 3, null);
    }

    public static /* synthetic */ void y(i i8, View view) {
        i.C(i8, view);
    }

    public static /* synthetic */ Unit z(BaseViewHolder baseViewHolder, i$a i$a, i i8, RoomEntranceResponse roomEntranceResponse) {
        return i.B(baseViewHolder, i$a, i8, roomEntranceResponse);
    }

    public void A(BaseViewHolder object, Subject object2) {
        Intrinsics.h(object, "holder");
        Object object3 = "item";
        Intrinsics.h(object2, (String)object3);
        Object object4 = lg.a.a;
        int n8 = 4;
        Object object5 = "MovieDetailViewModel";
        String string2 = "ForYouFragment \u63a8\u8350\u5e16\u5b50 item convert ";
        a$a.f((a$a)object4, (String)object5, string2, false, n8, null);
        object2 = ((RecyclerView$b0)object).itemView.getLayoutParams();
        int n9 = object2 instanceof StaggeredGridLayoutManager$b;
        if (n9 != 0) {
            object2 = (StaggeredGridLayoutManager$b)object2;
            n9 = 1;
            ((StaggeredGridLayoutManager$b)object2).c(n9 != 0);
        }
        object3 = this.f;
        object2 = new i$a((String)object3);
        n9 = R$id.recyclerView;
        object3 = (RecyclerView)((BaseViewHolder)object).getView(n9);
        int n10 = dk.a.b(6);
        object4 = new a(n10, 0, 0, 0);
        ((RecyclerView)object3).addItemDecoration((RecyclerView$l)object4);
        object5 = ((View)object3).getContext();
        object4 = new NpaGridLayoutManager((Context)object5, 3);
        ((RecyclerView)object3).setLayoutManager((RecyclerView$m)object4);
        ((RecyclerView)object3).setAdapter((RecyclerView$Adapter)object2);
        object3 = this.h.I();
        object4 = this.e;
        object5 = new e((BaseViewHolder)object, (i$a)object2, this);
        object2 = new i$b((Function1)object5);
        ((LiveData)object3).j((u)object4, (c0)object2);
        int n11 = R$id.tvMore;
        object = (TextView)((BaseViewHolder)object).getView(n11);
        object2 = new f(this);
        ((View)object).setOnClickListener((View.OnClickListener)object2);
    }

    public int l() {
        return -9901;
    }

    public int m() {
        return R$layout.movie_detail_item_for_you_recommend_posts;
    }
}

