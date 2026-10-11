package com.transsion.home.adapter.suboperate.provider;

import ak.k;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.n;
import com.blankj.utilcode.util.y;
import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.material.imageview.ShapeableImageView;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.bean.AppointSubject;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.fragment.tab.SubTabFragment;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.PostItemType;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.web.api.WebConstants;
import ej.f;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import jg.c;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import rl.h;

/* compiled from: source */
public final class b0 extends BaseItemProvider {

    /* renamed from: e  reason: collision with root package name */
    private final int f53683e;

    /* renamed from: f  reason: collision with root package name */
    private final boolean f53684f;

    /* compiled from: source */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private Integer f53685a;

        /* renamed from: b  reason: collision with root package name */
        private List f53686b;

        public a(Integer num, List list) {
            Intrinsics.h(list, "subjects");
            this.f53685a = num;
            this.f53686b = list;
        }

        public final Integer a() {
            return this.f53685a;
        }

        public final List b() {
            return this.f53686b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.c(this.f53685a, aVar.f53685a) && Intrinsics.c(this.f53686b, aVar.f53686b)) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            int i11;
            Integer num = this.f53685a;
            if (num == null) {
                i11 = 0;
            } else {
                i11 = num.hashCode();
            }
            return (i11 * 31) + this.f53686b.hashCode();
        }

        public String toString() {
            Integer num = this.f53685a;
            List list = this.f53686b;
            return "MusicRankData(index=" + num + ", subjects=" + list + ")";
        }
    }

    public b0(int i11, boolean z10) {
        this.f53683e = i11;
        this.f53684f = z10;
    }

    /* access modifiers changed from: private */
    public static final Unit C(OperateItem operateItem, b0 b0Var) {
        String deepLink = operateItem.getDeepLink();
        if (deepLink == null || !StringsKt.c0(deepLink, "&showType=", false, 2, (Object) null)) {
            String deepLink2 = operateItem.getDeepLink();
            if (deepLink2 != null) {
                k.g(deepLink2, "&showType=2");
            }
        } else {
            String deepLink3 = operateItem.getDeepLink();
            if (deepLink3 != null) {
                k.h(deepLink3, (String) null, 1, (Object) null);
            }
        }
        b0Var.G(operateItem);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void D(Function0 function0, View view) {
        function0.invoke();
    }

    /* access modifiers changed from: private */
    public static final void E(Function0 function0, View view) {
        function0.invoke();
    }

    private final void F(OperateItem operateItem) {
        Integer num;
        List<Object> data;
        HashMap hashMap = new HashMap();
        hashMap.put("event_type", "browse_music_rank_more");
        BaseProviderMultiAdapter g11 = g();
        if (g11 == null || (data = g11.getData()) == null) {
            num = null;
        } else {
            num = Integer.valueOf(data.indexOf(operateItem));
        }
        hashMap.put("sequence", String.valueOf(num));
        String deepLink = operateItem.getDeepLink();
        String str = "";
        if (deepLink == null) {
            deepLink = str;
        }
        hashMap.put("deepLink", deepLink);
        String title = operateItem.getTitle();
        if (title != null) {
            str = title;
        }
        hashMap.put(CampaignEx.JSON_KEY_TITLE, str);
        hashMap.put("tabId", String.valueOf(this.f53683e));
        il.b.a(operateItem, hashMap);
        String value = PostItemType.RANKING_LIST_MUSIC.getValue();
        hashMap.put("opt_type", value + "_MORE");
        com.transsion.baselib.helper.a.f52514a.e(SubTabFragment.f54435u.a(this.f53683e), hashMap);
    }

    private final void G(OperateItem operateItem) {
        Integer num;
        List<Object> data;
        HashMap hashMap = new HashMap();
        hashMap.put("event_type", "click_music_rank_more");
        BaseProviderMultiAdapter g11 = g();
        if (g11 == null || (data = g11.getData()) == null) {
            num = null;
        } else {
            num = Integer.valueOf(data.indexOf(operateItem));
        }
        hashMap.put("sequence", String.valueOf(num));
        String deepLink = operateItem.getDeepLink();
        String str = "";
        if (deepLink == null) {
            deepLink = str;
        }
        hashMap.put("deepLink", deepLink);
        String title = operateItem.getTitle();
        if (title != null) {
            str = title;
        }
        hashMap.put(CampaignEx.JSON_KEY_TITLE, str);
        hashMap.put("tabId", String.valueOf(this.f53683e));
        il.b.a(operateItem, hashMap);
        String value = PostItemType.RANKING_LIST_MUSIC.getValue();
        hashMap.put("opt_type", value + "_MORE");
        com.transsion.baselib.helper.a.f52514a.f(SubTabFragment.f54435u.a(this.f53683e), hashMap);
    }

    /* renamed from: B */
    public void b(BaseViewHolder baseViewHolder, OperateItem operateItem) {
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(operateItem, WebConstants.FIELD_ITEM);
        TextView textView = (TextView) baseViewHolder.getView(R$id.main_operation_movie_rank_title);
        textView.setText(operateItem.getTitle());
        TextView textView2 = (TextView) baseViewHolder.getView(R$id.main_operation_movie_more_text);
        String deepLink = operateItem.getDeepLink();
        if (deepLink == null || deepLink.length() == 0) {
            c.h(textView2);
        } else {
            y yVar = new y(operateItem, this);
            c.k(textView2);
            textView.setOnClickListener(new z(yVar));
            textView2.setOnClickListener(new a0(yVar));
            F(operateItem);
        }
        RecyclerView recyclerView = (RecyclerView) baseViewHolder.getView(R$id.main_operation_movie_rank_recycler);
        b bVar = new b(0, operateItem, this.f53683e, this.f53684f, 1, (DefaultConstructorMarker) null);
        recyclerView.setAdapter(bVar);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(k(), 0, false);
        linearLayoutManager.setItemPrefetchEnabled(true);
        recyclerView.setLayoutManager(linearLayoutManager);
        if (!this.f53684f) {
            recyclerView.setOnFlingListener((RecyclerView.p) null);
            new n().attachToRecyclerView(recyclerView);
        }
        ArrayList arrayList = new ArrayList();
        List<AppointSubject> subjects = operateItem.getSubjects();
        if (subjects != null) {
            int i11 = RangesKt.i(subjects.size(), 9);
            a aVar = null;
            for (int i12 = 0; i12 < i11; i12++) {
                if (aVar == null) {
                    aVar = new a(Integer.valueOf(i12 / 3), new ArrayList());
                }
                aVar.b().add(subjects.get(i12));
                if (aVar.b().size() == 3) {
                    arrayList.add(aVar);
                    aVar = null;
                }
            }
            bVar.n1(arrayList);
        }
    }

    public int l() {
        return PostItemType.RANKING_LIST_MUSIC.ordinal();
    }

    public int m() {
        return R$layout.post_list_item_op_movie_rank;
    }

    @SourceDebugExtension
    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B)\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001d\u0010\u001cJ\u001f\u0010 \u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u0002H\u0014¢\u0006\u0004\b \u0010!R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010\b\u001a\u00020\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0004¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006("}, d2 = {"Lcom/transsion/home/adapter/suboperate/provider/b0$b;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/transsion/home/adapter/suboperate/provider/b0$a;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "", "layoutResId", "Lcom/transsion/home/bean/OperateItem;", "operateItem", "tabId", "", "isTablet", "<init>", "(ILcom/transsion/home/bean/OperateItem;IZ)V", "F1", "()I", "Landroid/content/Context;", "context", "Lcom/transsion/moviedetailapi/bean/Subject;", "subject", "Landroid/view/ViewGroup;", "parent", "position", "Landroid/view/View;", "E1", "(Landroid/content/Context;Lcom/transsion/moviedetailapi/bean/Subject;Landroid/view/ViewGroup;I)Landroid/view/View;", "rankListItem", "", "G1", "(Lcom/transsion/home/adapter/suboperate/provider/b0$a;I)V", "H1", "holder", "item", "C1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/transsion/home/adapter/suboperate/provider/b0$a;)V", "F", "Lcom/transsion/home/bean/OperateItem;", "G", "I", "H", "Z", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* compiled from: source */
    public static final class b extends BaseQuickAdapter {
        public static final int I = 8;
        private final OperateItem F;
        private final int G;
        private final boolean H;

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ b(int i11, OperateItem operateItem, int i12, boolean z10, int i13, DefaultConstructorMarker defaultConstructorMarker) {
            this((i13 & 1) != 0 ? R$layout.item_provider_ranklist : i11, operateItem, i12, z10);
        }

        /* access modifiers changed from: private */
        public static final void D1(Subject subject, b bVar, a aVar, int i11, View view) {
            h.f(subject, "opt_ranking_list");
            bVar.H1(aVar, i11);
        }

        private final View E1(Context context, Subject subject, ViewGroup viewGroup, int i11) {
            String str;
            View inflate = LayoutInflater.from(context).inflate(R$layout.item_provider_music_rank_item, viewGroup, false);
            View findViewById = inflate.findViewById(R$id.ivCover);
            Intrinsics.g(findViewById, "findViewById(...)");
            ShapeableImageView shapeableImageView = (ShapeableImageView) findViewById;
            f.b m11 = f.f61182a.m(context);
            Cover cover = subject.getCover();
            if (cover == null || (str = cover.getUrl()) == null) {
                str = "";
            }
            m11.g(str).d(shapeableImageView);
            ((TextView) inflate.findViewById(R$id.tvTitle)).setText(subject.getTitle());
            ((TextView) inflate.findViewById(R$id.tvRankNum)).setText(String.valueOf(i11 + 1));
            Intrinsics.e(inflate);
            return inflate;
        }

        private final int F1() {
            int i11;
            int e11 = y.e() - dk.a.b(68);
            if (this.H) {
                i11 = 2;
            } else {
                i11 = 1;
            }
            return e11 / i11;
        }

        private final void G1(a aVar, int i11) {
            HashMap hashMap = new HashMap();
            hashMap.put("event_type", "browse_music_rank_list_item");
            hashMap.put("sequence", String.valueOf(i11));
            hashMap.put("tabId", String.valueOf(this.G));
            il.b.a(this.F, hashMap);
            il.b.e((Subject) aVar.b().get(i11), hashMap);
            com.transsion.baselib.helper.a.f52514a.e(SubTabFragment.f54435u.a(this.G), hashMap);
        }

        private final void H1(a aVar, int i11) {
            HashMap hashMap = new HashMap();
            hashMap.put("event_type", "click_music_rank_list_item");
            hashMap.put("sequence", String.valueOf(i11));
            hashMap.put("tabId", String.valueOf(this.G));
            il.b.a(this.F, hashMap);
            il.b.e((Subject) aVar.b().get(i11), hashMap);
            com.transsion.baselib.helper.a.f52514a.f(SubTabFragment.f54435u.a(this.G), hashMap);
        }

        /* access modifiers changed from: protected */
        /* renamed from: C1 */
        public void F(BaseViewHolder baseViewHolder, a aVar) {
            int i11;
            Intrinsics.h(baseViewHolder, "holder");
            Intrinsics.h(aVar, WebConstants.FIELD_ITEM);
            LinearLayout linearLayout = (LinearLayout) baseViewHolder.getView(R$id.sub_operation_rankinglist_root);
            linearLayout.removeAllViews();
            ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
            Intrinsics.f(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.width = F1();
            marginLayoutParams.rightMargin = dk.a.b(8);
            linearLayout.setLayoutParams(marginLayoutParams);
            linearLayout.setBackground((Drawable) null);
            Integer a11 = aVar.a();
            int i12 = 0;
            if (a11 != null) {
                i11 = a11.intValue();
            } else {
                i11 = 0;
            }
            for (Object next : aVar.b()) {
                int i13 = i12 + 1;
                if (i12 < 0) {
                    CollectionsKt.u();
                }
                Subject subject = (Subject) next;
                View E1 = E1(getContext(), subject, linearLayout, (i11 * 3) + i12);
                linearLayout.addView(E1);
                E1.setOnClickListener(new c0(subject, this, aVar, i12));
                G1(aVar, i12);
                i12 = i13;
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(int i11, OperateItem operateItem, int i12, boolean z10) {
            super(i11, (List) null, 2, (DefaultConstructorMarker) null);
            Intrinsics.h(operateItem, "operateItem");
            this.F = operateItem;
            this.G = i12;
            this.H = z10;
        }
    }
}
