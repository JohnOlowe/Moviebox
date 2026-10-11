package com.transsion.home.adapter.trending.provider;

import ak.k;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.adapter.trending.adapter.OpMovieRankAdapter;
import com.transsion.home.bean.AppointSubject;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.bean.RankingData;
import com.transsion.home.fragment.tab.SubTabFragment;
import com.transsion.home.preload.b;
import com.transsion.moviedetailapi.bean.PostItemType;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.web.api.WebConstants;
import ig.f;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import rl.c;
import rl.h;

/* compiled from: source */
public final class p extends BaseItemProvider {

    /* renamed from: i  reason: collision with root package name */
    public static final a f53933i = new a((DefaultConstructorMarker) null);

    /* renamed from: j  reason: collision with root package name */
    public static final int f53934j = 8;

    /* renamed from: e  reason: collision with root package name */
    private final int f53935e;

    /* renamed from: f  reason: collision with root package name */
    private final b f53936f;

    /* renamed from: g  reason: collision with root package name */
    private final boolean f53937g;

    /* renamed from: h  reason: collision with root package name */
    private final boolean f53938h;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public p(int i11, b bVar, boolean z10, boolean z11) {
        this.f53935e = i11;
        this.f53936f = bVar;
        this.f53937g = z10;
        this.f53938h = z11;
    }

    /* access modifiers changed from: private */
    public static final void C(p pVar, OperateItem operateItem, boolean z10, View view) {
        pVar.F(operateItem, z10);
    }

    /* access modifiers changed from: private */
    public static final void D(p pVar, OperateItem operateItem, boolean z10, View view) {
        pVar.F(operateItem, z10);
    }

    /* access modifiers changed from: private */
    public static final void E(OperateItem operateItem, OpMovieRankAdapter opMovieRankAdapter, p pVar, boolean z10, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        int i12;
        List<AppointSubject> subjects;
        AppointSubject appointSubject;
        Intrinsics.h(baseQuickAdapter, "<unused var>");
        Intrinsics.h(view, "<unused var>");
        List<AppointSubject> subjects2 = operateItem.getSubjects();
        if (subjects2 != null) {
            i12 = subjects2.size();
        } else {
            i12 = 0;
        }
        if (i11 < i12 && (subjects = operateItem.getSubjects()) != null && (appointSubject = subjects.get(i11)) != null) {
            if (opMovieRankAdapter.getItemViewType(i11) == 100) {
                pVar.F(operateItem, z10);
            } else {
                pVar.G(appointSubject, i11, operateItem, z10);
            }
        }
    }

    private final void F(OperateItem operateItem, boolean z10) {
        String str;
        List<Object> data;
        String deepLink = operateItem.getDeepLink();
        Integer num = null;
        if (deepLink != null) {
            k.h(deepLink, (String) null, 1, (Object) null);
        }
        BaseProviderMultiAdapter g11 = g();
        if (!(g11 == null || (data = g11.getData()) == null)) {
            num = Integer.valueOf(data.indexOf(operateItem));
        }
        if (this.f53937g) {
            HashMap hashMap = new HashMap();
            if (z10) {
                str = "click_rank_horiz_more";
            } else {
                str = "click_rank_more";
            }
            hashMap.put("event_type", str);
            hashMap.put("sequence", String.valueOf(num));
            String deepLink2 = operateItem.getDeepLink();
            String str2 = "";
            if (deepLink2 == null) {
                deepLink2 = str2;
            }
            hashMap.put("deepLink", deepLink2);
            String title = operateItem.getTitle();
            if (title != null) {
                str2 = title;
            }
            hashMap.put(CampaignEx.JSON_KEY_TITLE, str2);
            hashMap.put("tabId", String.valueOf(this.f53935e));
            il.b.a(operateItem, hashMap);
            String type = operateItem.getType();
            hashMap.put("opt_type", type + "_RANK_MORE");
            com.transsion.baselib.helper.a.f52514a.f(SubTabFragment.f54435u.a(this.f53935e), hashMap);
            return;
        }
        c.f63044a.i(operateItem, num);
    }

    private final void G(Subject subject, int i11, OperateItem operateItem, boolean z10) {
        String str;
        h.f(subject, "opt_movie_rank");
        if (this.f53937g) {
            HashMap hashMap = new HashMap();
            if (z10) {
                str = "click_rank_horiz_item";
            } else {
                str = "click_rank_item";
            }
            hashMap.put("event_type", str);
            hashMap.put("sequence", String.valueOf(i11));
            hashMap.put("tabId", String.valueOf(this.f53935e));
            if (operateItem != null) {
                il.b.a(operateItem, hashMap);
            }
            il.b.e(subject, hashMap);
            com.transsion.baselib.helper.a.f52514a.f(SubTabFragment.f54435u.a(this.f53935e), hashMap);
            return;
        }
        c.f63044a.h(subject, i11, operateItem);
    }

    /* renamed from: B */
    public void b(BaseViewHolder baseViewHolder, OperateItem operateItem) {
        boolean z10;
        String str;
        Integer num;
        List<Object> data;
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(operateItem, WebConstants.FIELD_ITEM);
        RankingData rankingData = operateItem.getRankingData();
        if (rankingData == null || !rankingData.getRankingHorizontal()) {
            z10 = false;
        } else {
            z10 = true;
        }
        TextView textView = (TextView) baseViewHolder.getView(R$id.main_operation_movie_rank_title);
        textView.setText(operateItem.getTitle());
        TextView textView2 = (TextView) baseViewHolder.getView(R$id.main_operation_movie_more_text);
        String deepLink = operateItem.getDeepLink();
        if (deepLink == null || deepLink.length() == 0) {
            jg.c.h(textView2);
        } else {
            jg.c.k(textView2);
            textView.setOnClickListener(new m(this, operateItem, z10));
            textView2.setOnClickListener(new n(this, operateItem, z10));
        }
        RecyclerView recyclerView = (RecyclerView) baseViewHolder.getView(R$id.main_operation_movie_rank_recycler);
        OpMovieRankAdapter opMovieRankAdapter = new OpMovieRankAdapter(0, operateItem, this.f53937g, this.f53935e, z10, this.f53938h, 1, (DefaultConstructorMarker) null);
        recyclerView.setAdapter(opMovieRankAdapter);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(k(), 0, false);
        linearLayoutManager.setItemPrefetchEnabled(true);
        recyclerView.setLayoutManager(linearLayoutManager);
        if (recyclerView.getItemDecorationCount() == 0) {
            recyclerView.addItemDecoration(new f(8.0f, 0.0f, 12.0f, 2, (DefaultConstructorMarker) null));
        }
        List subjects = operateItem.getSubjects();
        if (subjects == null) {
            subjects = new ArrayList();
        }
        if (subjects.size() > 30) {
            subjects = subjects.subList(0, 31);
        }
        opMovieRankAdapter.n1(subjects);
        opMovieRankAdapter.w1(new o(operateItem, opMovieRankAdapter, this, z10));
        if (this.f53937g) {
            HashMap hashMap = new HashMap();
            if (z10) {
                str = "browse_rank_horiz_more";
            } else {
                str = "browse_rank_more";
            }
            hashMap.put("event_type", str);
            BaseProviderMultiAdapter g11 = g();
            if (g11 == null || (data = g11.getData()) == null) {
                num = null;
            } else {
                num = Integer.valueOf(data.indexOf(operateItem));
            }
            hashMap.put("sequence", String.valueOf(num));
            String deepLink2 = operateItem.getDeepLink();
            String str2 = "";
            if (deepLink2 == null) {
                deepLink2 = str2;
            }
            hashMap.put("deepLink", deepLink2);
            String title = operateItem.getTitle();
            if (title != null) {
                str2 = title;
            }
            hashMap.put(CampaignEx.JSON_KEY_TITLE, str2);
            hashMap.put("tabId", String.valueOf(this.f53935e));
            il.b.a(operateItem, hashMap);
            hashMap.put("opt_type", operateItem.getType() + "_RANK_MORE");
            com.transsion.baselib.helper.a.f52514a.e(SubTabFragment.f54435u.a(this.f53935e), hashMap);
        }
    }

    public int l() {
        return PostItemType.OP_SUBJECTS_MOVIE.ordinal();
    }

    public int m() {
        return R$layout.post_list_item_op_movie_rank;
    }

    public BaseViewHolder r(ViewGroup viewGroup, int i11) {
        Intrinsics.h(viewGroup, "parent");
        b bVar = this.f53936f;
        if (bVar == null || bVar.a() || this.f53936f.c() == null) {
            return super.r(viewGroup, i11);
        }
        a.C0299a.f(lg.a.f27369a, "MainXMLPreload", "subjectOpView", false, 4, (Object) null);
        View c11 = this.f53936f.c();
        if (c11 == null) {
            return super.r(viewGroup, i11);
        }
        c11.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        return new BaseViewHolder(c11);
    }
}
