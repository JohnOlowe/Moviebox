package com.transsion.shorttv_pugc.ui.adapter.provider;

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
import com.transsion.shorttv_pugc.base.widget.NpaLinearLayoutManager;
import com.transsion.shorttv_pugc.bean.OperateItem;
import com.transsion.shorttv_pugc.bean.Pager;
import com.transsion.shorttv_pugc.bean.ShortTVRespData;
import com.transsion.shorttv_pugc.bean.ShortTvItemType;
import com.transsion.shorttv_pugc.bean.Subject;
import com.transsion.shorttv_pugc.ui.adapter.ShortTVHeaderViewAdapter;
import com.transsion.shorttv_pugc.viewmodel.ShortTvViewModel;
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
    public static final a f66257m = new a((DefaultConstructorMarker) null);

    /* renamed from: e  reason: collision with root package name */
    private final Fragment f66258e;

    /* renamed from: f  reason: collision with root package name */
    private final Lazy f66259f;

    /* renamed from: g  reason: collision with root package name */
    private final Lazy f66260g = LazyKt.b(new d());

    /* renamed from: h  reason: collision with root package name */
    private String f66261h = "0";
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public final boolean f66262i;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public final int f66263j;
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public ShortTVHeaderViewAdapter f66264k;

    /* renamed from: l  reason: collision with root package name */
    private bt.b f66265l;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b implements bt.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ShortTvFavoriteProvider f66266a;

        b(ShortTvFavoriteProvider shortTvFavoriteProvider) {
            this.f66266a = shortTvFavoriteProvider;
        }

        public void a(int i11, long j11, View view) {
            int i12;
            Subject subject;
            List<Object> data;
            List<Object> data2;
            ShortTVHeaderViewAdapter D = this.f66266a.f66264k;
            if (D == null || (data2 = D.getData()) == null) {
                i12 = 0;
            } else {
                i12 = data2.size();
            }
            if (i12 > i11) {
                ShortTVHeaderViewAdapter D2 = this.f66266a.f66264k;
                if (D2 == null || (data = D2.getData()) == null) {
                    subject = null;
                } else {
                    subject = (Subject) data.get(i11);
                }
                Subject subject2 = subject;
                if (subject2 != null) {
                    this.f66266a.M().a("minitv_explore", subject2, i11, j11, this.f66266a.L());
                }
            }
        }
    }

    /* compiled from: source */
    public static final class c extends RecyclerView.l {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ShortTvFavoriteProvider f66267a;

        c(ShortTvFavoriteProvider shortTvFavoriteProvider) {
            this.f66267a = shortTvFavoriteProvider;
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
                if (this.f66267a.f66262i) {
                    rect.right = this.f66267a.f66263j * 2;
                } else {
                    rect.left = this.f66267a.f66263j * 2;
                }
            } else if (childAdapterPosition == adapter.getItemCount() - 1) {
                rect.right = this.f66267a.f66263j;
                rect.left = this.f66267a.f66263j;
            } else if (this.f66267a.f66262i) {
                rect.right = this.f66267a.f66263j;
            } else {
                rect.left = this.f66267a.f66263j;
            }
        }
    }

    /* compiled from: source */
    static final class d implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f66268a;

        d(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f66268a = function1;
        }

        public final Function a() {
            return this.f66268a;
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
            this.f66268a.invoke(obj);
        }
    }

    public ShortTvFavoriteProvider(Fragment fragment) {
        Intrinsics.h(fragment, "fragment");
        this.f66258e = fragment;
        ShortTvFavoriteProvider$special$$inlined$viewModels$default$1 shortTvFavoriteProvider$special$$inlined$viewModels$default$1 = new ShortTvFavoriteProvider$special$$inlined$viewModels$default$1(fragment);
        this.f66259f = FragmentViewModelLazyKt.a(fragment, Reflection.b(ShortTvViewModel.class), new ShortTvFavoriteProvider$special$$inlined$viewModels$default$2(shortTvFavoriteProvider$special$$inlined$viewModels$default$1), new ShortTvFavoriteProvider$special$$inlined$viewModels$default$3(shortTvFavoriteProvider$special$$inlined$viewModels$default$1, fragment));
        this.f66262i = TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) != 1 ? false : true;
        this.f66263j = a0.a(8.0f);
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
        shortTvFavoriteProvider.f66261h = str;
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
            shortTvFavoriteProvider.M().b("minitv_explore", subject, i11, shortTvFavoriteProvider.L());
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
    public final ut.b M() {
        return (ut.b) this.f66260g.getValue();
    }

    private final ShortTvViewModel N() {
        return (ShortTvViewModel) this.f66259f.getValue();
    }

    private final void O(Subject subject) {
        qt.a aVar = qt.a.f76776a;
        Context k11 = k();
        Intrinsics.f(k11, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        qt.a.b(aVar, (FragmentActivity) k11, "minitv_explore", subject.getOps(), "download_subject", false, subject, (String) null, (Boolean) null, PsExtractor.AUDIO_STREAM, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final ut.b P() {
        return new ut.b();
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
        if (collection != null && !collection.isEmpty() && (shortTVHeaderViewAdapter = this.f66264k) != null) {
            shortTVHeaderViewAdapter.n1(collection);
        }
    }

    /* renamed from: H */
    public void b(BaseViewHolder baseViewHolder, OperateItem operateItem) {
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(operateItem, WebConstants.FIELD_ITEM);
        ((TextView) baseViewHolder.getView(R$id.tv_title)).setText(Utils.a().getString(R$string.short_tv_my_list));
        N().x().j(this.f66258e, new d(new a(this)));
        this.f66265l = new bt.b(0.6f, new b(this), false, 4, (DefaultConstructorMarker) null);
        ShortTVHeaderViewAdapter shortTVHeaderViewAdapter = new ShortTVHeaderViewAdapter((bt.b) null, 1, (DefaultConstructorMarker) null);
        shortTVHeaderViewAdapter.w1(new b(this));
        this.f66264k = shortTVHeaderViewAdapter;
        RecyclerView recyclerView = (RecyclerView) baseViewHolder.getView(R$id.recycler_view);
        recyclerView.setLayoutManager(new NpaLinearLayoutManager(recyclerView.getContext(), 0, false));
        recyclerView.addItemDecoration(new c(this));
        recyclerView.setAdapter(this.f66264k);
        bt.b bVar = this.f66265l;
        Intrinsics.e(bVar);
        recyclerView.addOnScrollListener(bVar);
        ((TextView) baseViewHolder.getView(R$id.tv_view_all)).setOnClickListener(new c(baseViewHolder));
    }

    public int l() {
        return ShortTvItemType.FAVORITE.ordinal();
    }

    public int m() {
        return R$layout.pugc_short_tv_layout_favorite;
    }
}
