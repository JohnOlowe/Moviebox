package com.transsion.postdetail.shorttv.widget;

import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.c0;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.cloud.tmc.kernel.minicover.NativeComponentConstants;
import com.mbridge.msdk.MBridgeConstans;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.view.HorizontalRecyclerview2;
import com.tn.lib.view.layoutmanager.NpaLinearLayoutManager;
import com.tn.lib.widget.TnTextView;
import com.transsion.moviedetailapi.bean.Pager;
import com.transsion.moviedetailapi.bean.ShortTVRespData;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.postdetail.R$layout;
import com.transsion.postdetail.R$string;
import com.transsion.postdetail.shorttv.adapter.ShortTVHeaderViewAdapter;
import com.transsion.postdetail.shorttv.j;
import com.transsion.postdetail.shorttv.viewmodel.ShortTVContentViewModel;
import com.transsnet.downloader.DownloadManagerApi;
import com.transsnet.loginapi.ILoginApi;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import lg.a;
import so.i0;

@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 D2\u00020\u0001:\u0001!B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fB)\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\u0010B3\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000e\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0014J\u001f\u0010\u0019\u001a\u00020\u00122\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\u0012¢\u0006\u0004\b \u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010*\u001a\u00020'8\u0002X\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010,\u001a\u00020\f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010+R\u0014\u00100\u001a\u00020-8\u0002X\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u001b\u00106\u001a\u0002018BX\u0002¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u0018\u00109\u001a\u0004\u0018\u0001078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0015\u00108R\u0018\u0010=\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0016\u0010?\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b>\u0010$R\u001d\u0010C\u001a\u0004\u0018\u00010@8BX\u0002¢\u0006\f\n\u0004\b\u001c\u00103\u001a\u0004\bA\u0010B¨\u0006E"}, d2 = {"Lcom/transsion/postdetail/shorttv/widget/ShortTVCollectionView;", "Landroid/widget/LinearLayout;", "Landroidx/fragment/app/Fragment;", "fragment", "", "type", "Lcom/transsion/postdetail/shorttv/j;", "recReport", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroidx/fragment/app/Fragment;Ljava/lang/String;Lcom/transsion/postdetail/shorttv/j;Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroidx/fragment/app/Fragment;Ljava/lang/String;Lcom/transsion/postdetail/shorttv/j;Landroid/content/Context;)V", "(Landroidx/fragment/app/Fragment;Ljava/lang/String;Lcom/transsion/postdetail/shorttv/j;Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "e", "()V", "h", "", "Lcom/transsion/moviedetailapi/bean/Subject;", "list", "l", "(Ljava/util/List;)V", "subject", "k", "(Lcom/transsion/moviedetailapi/bean/Subject;)V", "getItemOptType", "()Ljava/lang/String;", "clearExposureCache", "a", "Landroidx/fragment/app/Fragment;", "b", "Ljava/lang/String;", "c", "Lcom/transsion/postdetail/shorttv/j;", "", "d", "Z", "isRTL", "I", "dp8", "Lso/i0;", "f", "Lso/i0;", "viewBinding", "Lcom/transsion/postdetail/shorttv/viewmodel/ShortTVContentViewModel;", "g", "Lkotlin/Lazy;", "getViewModel", "()Lcom/transsion/postdetail/shorttv/viewmodel/ShortTVContentViewModel;", "viewModel", "Lcom/transsion/postdetail/shorttv/adapter/ShortTVHeaderViewAdapter;", "Lcom/transsion/postdetail/shorttv/adapter/ShortTVHeaderViewAdapter;", "headerAdapter", "Lsj/b;", "i", "Lsj/b;", "exposureHelper", "j", "nextPage", "Lcom/transsnet/loginapi/ILoginApi;", "getLoginApi", "()Lcom/transsnet/loginapi/ILoginApi;", "loginApi", "Companion", "PostDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class ShortTVCollectionView extends LinearLayout {
    public static final a Companion = new a((DefaultConstructorMarker) null);
    public static final String TYPE_COLLECTION = "collection";

    /* renamed from: a  reason: collision with root package name */
    private final Fragment f58130a;

    /* renamed from: b  reason: collision with root package name */
    private final String f58131b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public final j f58132c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public final boolean f58133d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public final int f58134e;

    /* renamed from: f  reason: collision with root package name */
    private final i0 f58135f;

    /* renamed from: g  reason: collision with root package name */
    private final Lazy f58136g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public ShortTVHeaderViewAdapter f58137h;

    /* renamed from: i  reason: collision with root package name */
    private sj.b f58138i;

    /* renamed from: j  reason: collision with root package name */
    private String f58139j;

    /* renamed from: k  reason: collision with root package name */
    private final Lazy f58140k;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b implements sj.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ShortTVCollectionView f58141a;

        b(ShortTVCollectionView shortTVCollectionView) {
            this.f58141a = shortTVCollectionView;
        }

        public void a(int i11, long j11, View view) {
            int i12;
            Subject subject;
            List<Object> data;
            List<Object> data2;
            ShortTVHeaderViewAdapter access$getHeaderAdapter$p = this.f58141a.f58137h;
            if (access$getHeaderAdapter$p == null || (data2 = access$getHeaderAdapter$p.getData()) == null) {
                i12 = 0;
            } else {
                i12 = data2.size();
            }
            if (i12 > i11) {
                ShortTVHeaderViewAdapter access$getHeaderAdapter$p2 = this.f58141a.f58137h;
                if (access$getHeaderAdapter$p2 == null || (data = access$getHeaderAdapter$p2.getData()) == null) {
                    subject = null;
                } else {
                    subject = (Subject) data.get(i11);
                }
                Subject subject2 = subject;
                if (subject2 != null) {
                    this.f58141a.f58132c.a("minitv_explore", subject2, i11, j11, this.f58141a.getItemOptType());
                }
            }
        }
    }

    /* compiled from: source */
    public static final class c extends RecyclerView.l {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ShortTVCollectionView f58142a;

        c(ShortTVCollectionView shortTVCollectionView) {
            this.f58142a = shortTVCollectionView;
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
                if (this.f58142a.f58133d) {
                    rect.right = this.f58142a.f58134e * 2;
                } else {
                    rect.left = this.f58142a.f58134e * 2;
                }
            } else if (childAdapterPosition == adapter.getItemCount() - 1) {
                rect.right = this.f58142a.f58134e;
                rect.left = this.f58142a.f58134e;
            } else if (this.f58142a.f58133d) {
                rect.right = this.f58142a.f58134e;
            } else {
                rect.left = this.f58142a.f58134e;
            }
        }
    }

    /* compiled from: source */
    static final class d implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f58143a;

        d(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f58143a = function1;
        }

        public final Function a() {
            return this.f58143a;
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
            this.f58143a.invoke(obj);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ShortTVCollectionView(Fragment fragment, String str, j jVar, Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.h(fragment, "fragment");
        Intrinsics.h(str, NativeComponentConstants.KEY_COMPONENT_TYPE);
        Intrinsics.h(jVar, "recReport");
        Intrinsics.h(context, "context");
        this.f58130a = fragment;
        this.f58131b = str;
        this.f58132c = jVar;
        this.f58133d = TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1;
        this.f58134e = a0.a(8.0f);
        ShortTVCollectionView$special$$inlined$viewModels$default$1 shortTVCollectionView$special$$inlined$viewModels$default$1 = new ShortTVCollectionView$special$$inlined$viewModels$default$1(fragment);
        this.f58136g = FragmentViewModelLazyKt.a(fragment, Reflection.b(ShortTVContentViewModel.class), new ShortTVCollectionView$special$$inlined$viewModels$default$2(shortTVCollectionView$special$$inlined$viewModels$default$1), new ShortTVCollectionView$special$$inlined$viewModels$default$3(shortTVCollectionView$special$$inlined$viewModels$default$1, fragment));
        this.f58139j = "0";
        this.f58140k = LazyKt.b(new a());
        View.inflate(context, R$layout.layout_short_tv_collection, this);
        i0 a11 = i0.a(this);
        Intrinsics.g(a11, "bind(...)");
        this.f58135f = a11;
        setOrientation(1);
        e();
        h();
    }

    private final void e() {
        this.f58138i = new sj.b(0.6f, new b(this), false, 4, (DefaultConstructorMarker) null);
        ShortTVHeaderViewAdapter shortTVHeaderViewAdapter = new ShortTVHeaderViewAdapter((sj.b) null, 1, (DefaultConstructorMarker) null);
        shortTVHeaderViewAdapter.w1(new c(this));
        this.f58137h = shortTVHeaderViewAdapter;
        HorizontalRecyclerview2 horizontalRecyclerview2 = this.f58135f.f63386b;
        horizontalRecyclerview2.setLayoutManager(new NpaLinearLayoutManager(horizontalRecyclerview2.getContext(), 0, false));
        horizontalRecyclerview2.addItemDecoration(new c(this));
        horizontalRecyclerview2.setAdapter(this.f58137h);
        sj.b bVar = this.f58138i;
        Intrinsics.e(bVar);
        horizontalRecyclerview2.addOnScrollListener(bVar);
        this.f58135f.f63389e.setOnClickListener(new d(this));
    }

    /* access modifiers changed from: private */
    public static final void f(ShortTVCollectionView shortTVCollectionView, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, "<unused var>");
        Object item = baseQuickAdapter.getItem(i11);
        if (item instanceof Subject) {
            Subject subject = (Subject) item;
            shortTVCollectionView.f58132c.b("minitv_explore", subject, i11, shortTVCollectionView.getItemOptType());
            shortTVCollectionView.k(subject);
        }
    }

    /* access modifiers changed from: private */
    public static final void g(ShortTVCollectionView shortTVCollectionView, View view) {
        a.C0299a.g(lg.a.f27369a, "Click view all", false, 2, (Object) null);
        Navigator.x(TheRouter.c("/shorts/favorite"), shortTVCollectionView.getContext(), (bg.c) null, 2, (Object) null);
    }

    /* access modifiers changed from: private */
    public final String getItemOptType() {
        if (Intrinsics.c(this.f58131b, "collection")) {
            return "collection";
        }
        return "continue_watching";
    }

    private final ILoginApi getLoginApi() {
        return (ILoginApi) this.f58140k.getValue();
    }

    private final ShortTVContentViewModel getViewModel() {
        return (ShortTVContentViewModel) this.f58136g.getValue();
    }

    private final void h() {
        String str;
        if (Intrinsics.c(this.f58131b, "collection")) {
            TnTextView tnTextView = this.f58135f.f63388d;
            Intrinsics.g(tnTextView, "tvTitleTrending");
            tnTextView.setVisibility(8);
            AppCompatTextView appCompatTextView = this.f58135f.f63387c;
            Context context = getContext();
            if (context != null) {
                str = context.getString(R$string.short_tv_my_list);
            } else {
                str = null;
            }
            appCompatTextView.setText(str);
            getViewModel().h().j(this.f58130a, new d(new b(this)));
        }
    }

    /* access modifiers changed from: private */
    public static final Unit i(ShortTVCollectionView shortTVCollectionView, ShortTVRespData shortTVRespData) {
        String str;
        if (shortTVRespData == null) {
            return Unit.f74408a;
        }
        Pager pager = shortTVRespData.getPager();
        if (pager == null || (str = pager.getNextPage()) == null) {
            str = "0";
        }
        shortTVCollectionView.f58139j = str;
        shortTVCollectionView.l(shortTVRespData.getItems());
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final ILoginApi j() {
        return (ILoginApi) TheRouter.d(ILoginApi.class, new Object[0]);
    }

    private final void k(Subject subject) {
        Context context = getContext();
        if (context != null && Intrinsics.c(getItemOptType(), "collection")) {
            DownloadManagerApi.e0(DownloadManagerApi.f2153j.a(), (FragmentActivity) context, "minitv_explore", "", subject.getOps(), "download_subject", false, subject, (String) null, (Boolean) null, 384, (Object) null);
        }
    }

    private final void l(List list) {
        Integer num;
        ShortTVHeaderViewAdapter shortTVHeaderViewAdapter;
        a.C0299a aVar = lg.a.f27369a;
        String str = this.f58131b;
        if (list != null) {
            num = Integer.valueOf(list.size());
        } else {
            num = null;
        }
        a.C0299a.f(aVar, "ShortTVCollectionView", "updateList, type:" + str + "，size:" + num, false, 4, (Object) null);
        Collection collection = list;
        if (collection != null && !collection.isEmpty() && (shortTVHeaderViewAdapter = this.f58137h) != null) {
            shortTVHeaderViewAdapter.n1(collection);
        }
    }

    public final void clearExposureCache() {
        sj.b bVar = this.f58138i;
        if (bVar != null) {
            bVar.f();
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public ShortTVCollectionView(Fragment fragment, String str, j jVar, Context context) {
        this(fragment, str, jVar, context, (AttributeSet) null);
        Intrinsics.h(fragment, "fragment");
        Intrinsics.h(str, NativeComponentConstants.KEY_COMPONENT_TYPE);
        Intrinsics.h(jVar, "recReport");
        Intrinsics.h(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public ShortTVCollectionView(Fragment fragment, String str, j jVar, Context context, AttributeSet attributeSet) {
        this(fragment, str, jVar, context, attributeSet, 0);
        Intrinsics.h(fragment, "fragment");
        Intrinsics.h(str, NativeComponentConstants.KEY_COMPONENT_TYPE);
        Intrinsics.h(jVar, "recReport");
        Intrinsics.h(context, "context");
    }
}
