package com.transsion.shorttv.ui.adapter.provider;

import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.c0;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.shorttv.R$id;
import com.transsion.shorttv.R$layout;
import com.transsion.shorttv.R$string;
import com.transsion.shorttv.base.widget.NpaLinearLayoutManager;
import com.transsion.shorttv.bean.OperateItem;
import com.transsion.shorttv.bean.Pager;
import com.transsion.shorttv.bean.ShortTVRespData;
import com.transsion.shorttv.bean.ShortTvItemType;
import com.transsion.shorttv.bean.Subject;
import com.transsion.shorttv.ui.adapter.ShortTVHeaderViewAdapter;
import com.transsion.shorttv.viewmodel.ShortTvViewModel;
import com.transsion.web.api.WebConstants;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import lg.a;

/* compiled from: source */
public final class ShortTvFavoriteProvider extends BaseItemProvider {

    /* renamed from: m  reason: collision with root package name */
    public static final a f65362m = new a((DefaultConstructorMarker) null);

    /* renamed from: e  reason: collision with root package name */
    private final Fragment f65363e;

    /* renamed from: f  reason: collision with root package name */
    private final Lazy f65364f;

    /* renamed from: g  reason: collision with root package name */
    private final Lazy f65365g = LazyKt.b(new c());

    /* renamed from: h  reason: collision with root package name */
    private String f65366h = "0";
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public final boolean f65367i;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public final int f65368j;
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public ShortTVHeaderViewAdapter f65369k;

    /* renamed from: l  reason: collision with root package name */
    private xr.b f65370l;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b implements xr.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ShortTvFavoriteProvider f65371a;

        b(ShortTvFavoriteProvider shortTvFavoriteProvider) {
            this.f65371a = shortTvFavoriteProvider;
        }

        public void a(int i11, long j11, View view) {
            int i12;
            Subject subject;
            List<Object> data;
            List<Object> data2;
            ShortTVHeaderViewAdapter D = this.f65371a.f65369k;
            if (D == null || (data2 = D.getData()) == null) {
                i12 = 0;
            } else {
                i12 = data2.size();
            }
            if (i12 > i11) {
                ShortTVHeaderViewAdapter D2 = this.f65371a.f65369k;
                if (D2 == null || (data = D2.getData()) == null) {
                    subject = null;
                } else {
                    subject = (Subject) data.get(i11);
                }
                Subject subject2 = subject;
                if (subject2 != null) {
                    this.f65371a.M().a("minitv_explore", subject2, i11, Long.valueOf(j11), this.f65371a.L());
                }
            }
        }
    }

    /* compiled from: source */
    public static final class c extends RecyclerView.l {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ShortTvFavoriteProvider f65372a;

        c(ShortTvFavoriteProvider shortTvFavoriteProvider) {
            this.f65372a = shortTvFavoriteProvider;
        }

        public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.y yVar) {
            Intrinsics.h(rect, "outRect");
            Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            Intrinsics.h(recyclerView, "parent");
            Intrinsics.h(yVar, "state");
            super.getItemOffsets(rect, view, recyclerView, yVar);
            int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
            RecyclerView.Adapter adapter = recyclerView.getAdapter();
            if (adapter == null) {
                return;
            }
            if (childAdapterPosition == 0) {
                if (this.f65372a.f65367i) {
                    rect.right = this.f65372a.f65368j * 2;
                } else {
                    rect.left = this.f65372a.f65368j * 2;
                }
            } else if (childAdapterPosition == adapter.getItemCount() - 1) {
                rect.right = this.f65372a.f65368j;
                rect.left = this.f65372a.f65368j;
            } else if (this.f65372a.f65367i) {
                rect.right = this.f65372a.f65368j;
            } else {
                rect.left = this.f65372a.f65368j;
            }
        }
    }

    /* compiled from: source */
    static final class d implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f65373a;

        d(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f65373a = function1;
        }

        public final Function a() {
            return this.f65373a;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof c0) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.c(a(), ((FunctionAdapter) obj).a());
        }

        public final int hashCode() {
            return a().hashCode();
        }

        public final /* synthetic */ void onChanged(Object obj) {
            this.f65373a.invoke(obj);
        }
    }

    public ShortTvFavoriteProvider(Fragment fragment) {
        Intrinsics.h(fragment, "fragment");
        this.f65363e = fragment;
        ShortTvFavoriteProvider$special$$inlined$viewModels$default$1 shortTvFavoriteProvider$special$$inlined$viewModels$default$1 = new ShortTvFavoriteProvider$special$$inlined$viewModels$default$1(fragment);
        this.f65364f = FragmentViewModelLazyKt.a(fragment, Reflection.b(ShortTvViewModel.class), new ShortTvFavoriteProvider$special$$inlined$viewModels$default$2(shortTvFavoriteProvider$special$$inlined$viewModels$default$1), new ShortTvFavoriteProvider$special$$inlined$viewModels$default$3(shortTvFavoriteProvider$special$$inlined$viewModels$default$1, fragment));
        this.f65367i = TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) != 1 ? false : true;
        this.f65368j = a0.a(8.0f);
    }

    /* access modifiers changed from: private */
    public static final Unit I(ShortTvFavoriteProvider shortTvFavoriteProvider, ShortTVRespData shortTVRespData) {
        String str;
        if (shortTVRespData == null) {
            return Unit.f74408a;
        }
        Pager pager = shortTVRespData.getPager();
        if (pager == null || (str = pager.getNextPage()) == null) {
            str = "0";
        }
        shortTvFavoriteProvider.f65366h = str;
        shortTvFavoriteProvider.Q(shortTVRespData.getItems());
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void J(ShortTvFavoriteProvider shortTvFavoriteProvider, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, "<unused var>");
        Object item = baseQuickAdapter.getItem(i11);
        if (item instanceof Subject) {
            Subject subject = (Subject) item;
            shortTvFavoriteProvider.M().c("minitv_explore", subject, i11, shortTvFavoriteProvider.L());
            shortTvFavoriteProvider.O(subject);
        }
    }

    /* access modifiers changed from: private */
    public static final void K(BaseViewHolder baseViewHolder, View view) {
        a.C0299a.g(lg.a.f27369a, "Click view all", false, 2, (Object) null);
        Navigator.x(TheRouter.c(ls.a.f75642a.c()), baseViewHolder.itemView.getContext(), (bg.c) null, 2, (Object) null);
    }

    /* access modifiers changed from: private */
    public final String L() {
        return "collection";
    }

    /* access modifiers changed from: private */
    public final ss.a M() {
        return (ss.a) this.f65365g.getValue();
    }

    private final ShortTvViewModel N() {
        return (ShortTvViewModel) this.f65364f.getValue();
    }

    private final void O(Subject subject) {
        ns.a aVar = ns.a.f76053a;
        Context k11 = k();
        Intrinsics.f(k11, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        ns.a.b(aVar, (FragmentActivity) k11, "minitv_explore", subject.getOps(), "download_subject", false, subject, (String) null, (Boolean) null, PsExtractor.AUDIO_STREAM, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final ss.a P() {
        return new ss.a();
    }

    private final void Q(List list) {
        Integer num;
        ShortTVHeaderViewAdapter shortTVHeaderViewAdapter;
        a.C0299a aVar = lg.a.f27369a;
        if (list != null) {
            num = Integer.valueOf(list.size());
        } else {
            num = null;
        }
        a.C0299a.f(aVar, "ShortTvFavorite", "updateList, size:" + num, false, 4, (Object) null);
        Collection collection = list;
        if (collection != null && !collection.isEmpty() && (shortTVHeaderViewAdapter = this.f65369k) != null) {
            shortTVHeaderViewAdapter.n1(collection);
        }
    }

    /* renamed from: H */
    public void b(BaseViewHolder baseViewHolder, OperateItem operateItem) {
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(operateItem, WebConstants.FIELD_ITEM);
        ((TextView) baseViewHolder.getView(R$id.tv_title)).setText(Utils.a().getString(R$string.short_tv_my_list));
        N().c0().j(this.f65363e, new d(new d(this)));
        this.f65370l = new xr.b(0.6f, new b(this), false, 4, (DefaultConstructorMarker) null);
        ShortTVHeaderViewAdapter shortTVHeaderViewAdapter = new ShortTVHeaderViewAdapter((xr.b) null, 1, (DefaultConstructorMarker) null);
        shortTVHeaderViewAdapter.w1(new e(this));
        this.f65369k = shortTVHeaderViewAdapter;
        RecyclerView recyclerView = (RecyclerView) baseViewHolder.getView(R$id.recycler_view);
        recyclerView.setLayoutManager(new NpaLinearLayoutManager(recyclerView.getContext(), 0, false));
        recyclerView.addItemDecoration(new c(this));
        recyclerView.setAdapter(this.f65369k);
        xr.b bVar = this.f65370l;
        Intrinsics.e(bVar);
        recyclerView.addOnScrollListener(bVar);
        ((TextView) baseViewHolder.getView(R$id.tv_view_all)).setOnClickListener(new f(baseViewHolder));
    }

    public int l() {
        return ShortTvItemType.FAVORITE.ordinal();
    }

    public int m() {
        return R$layout.short_tv_layout_favorite;
    }
}
