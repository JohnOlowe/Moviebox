/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.fragment.hot;

import android.content.Context;
import android.os.BaseBundle;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$m;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.search.R$drawable;
import com.transsion.search_pugc.bean.HotRank;
import com.transsion.search_pugc.fragment.hot.SearchRankPagerFragment$a;
import com.transsion.search_pugc.fragment.hot.adapter.g;
import com.transsion.search_pugc.g$b;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import java.util.Collection;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import rq.f;

public final class SearchRankPagerFragment
extends BaseFragment {
    public static final SearchRankPagerFragment$a c;
    private boolean a;
    private int b;

    static {
        SearchRankPagerFragment$a searchRankPagerFragment$a;
        c = searchRankPagerFragment$a = new SearchRankPagerFragment$a(null);
    }

    public f a0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = f.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public final void b0() {
        boolean bl = this.a;
        if (!bl) {
            boolean bl2;
            String string2;
            Object object = this.getArguments();
            Parcelable parcelable = null;
            if (object != null) {
                string2 = "hotRank";
                object = (HotRank)((Bundle)object).getParcelable(string2);
            } else {
                bl = false;
                object = null;
            }
            int n8 = object instanceof HotRank;
            if (n8 != 0) {
                parcelable = object;
            }
            if (parcelable == null) {
                return;
            }
            object = ((Iterable)((HotRank)parcelable).getVideos()).iterator();
            n8 = 0;
            string2 = null;
            while (bl2 = object.hasNext()) {
                Object object2 = object.next();
                int n9 = n8 + 1;
                if (n8 < 0) {
                    CollectionsKt.u();
                }
                object2 = (UGCVideo)object2;
                Object object3 = com.transsion.search_pugc.g.h;
                Object object4 = this.getContext();
                object3 = ((g$b)object3).a((Context)object4);
                object4 = ((HotRank)parcelable).getName();
                int n10 = this.b;
                ((com.transsion.search_pugc.g)object3).s((UGCVideo)object2, n8, (String)object4, n10);
                n8 = n9;
            }
            this.a = bl = true;
        }
    }

    public void initView(View object, Bundle object2) {
        Object object3;
        Object object4;
        boolean bl;
        String string2;
        block14: {
            int n8;
            block15: {
                block16: {
                    int n9;
                    Intrinsics.h(object, "view");
                    object = this.getArguments();
                    object2 = null;
                    if (object != null) {
                        string2 = "hotRank";
                        object = (HotRank)((Bundle)object).getParcelable(string2);
                    } else {
                        n9 = 0;
                        object = null;
                    }
                    bl = object instanceof HotRank;
                    if (bl) {
                        object2 = object;
                    }
                    if (object2 == null) {
                        return;
                    }
                    object = this.getArguments();
                    if (object != null) {
                        string2 = "index";
                        n9 = ((BaseBundle)object).getInt(string2);
                    } else {
                        n9 = 0;
                        object = null;
                    }
                    this.b = n9;
                    object = ((HotRank)object2).getVideos();
                    n9 = object.isEmpty() ? 1 : 0;
                    if (n9 != 0) {
                        return;
                    }
                    object = (f)this.getMViewBinding();
                    string2 = "For you";
                    if (object == null || (object = ((f)object).c) == null) break block14;
                    object4 = ((HotRank)object2).getCategory();
                    int n10 = ((String)object4).hashCode();
                    switch (n10) {
                        default: {
                            break;
                        }
                        case 1215329543: {
                            object3 = "Binge-watch";
                            n8 = ((String)object4).equals(object3) ? 1 : 0;
                            if (n8 == 0) break;
                            n8 = R$drawable.rank_type_tv;
                            break block15;
                        }
                        case 984938536: {
                            n8 = ((String)object4).equals(string2) ? 1 : 0;
                            if (n8 == 0) break;
                            n8 = R$drawable.rank_type_foryou;
                            break block15;
                        }
                        case 82650203: {
                            object3 = "Video";
                            n8 = ((String)object4).equals(object3) ? 1 : 0;
                            if (n8 == 0) break;
                            n8 = R$drawable.rank_type_movie;
                            break block15;
                        }
                        case 74710533: {
                            object3 = "Music";
                            n8 = ((String)object4).equals(object3) ? 1 : 0;
                            if (n8 != 0) break block16;
                        }
                    }
                    n8 = R$drawable.rank_type_movie;
                    break block15;
                }
                n8 = R$drawable.rank_type_music;
            }
            ((ImageView)object).setImageResource(n8);
        }
        if ((object = (f)this.getMViewBinding()) != null && (object = ((f)object).b) != null) {
            object3 = ((View)object).getContext();
            object4 = new LinearLayoutManager((Context)object3);
            ((RecyclerView)object).setLayoutManager((RecyclerView$m)object4);
            object3 = ((HotRank)object2).getName();
            int n11 = this.b;
            String string3 = ((HotRank)object2).getCategory();
            bl = Intrinsics.c(string3, string2);
            object4 = new g((String)object3, n11, bl);
            object2 = ((HotRank)object2).getVideos();
            ((BaseQuickAdapter)object4).n1((Collection)object2);
            ((RecyclerView)object).setAdapter((RecyclerView$Adapter)object4);
        }
    }

    public void lazyLoadData() {
    }
}

