package com.transsion.shorttv.ui.widget;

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
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.shorttv.R$layout;
import com.transsion.shorttv.R$string;
import com.transsion.shorttv.base.widget.HorizontalRecyclerview2;
import com.transsion.shorttv.base.widget.NpaLinearLayoutManager;
import com.transsion.shorttv.base.widget.TnTextView;
import com.transsion.shorttv.bean.Pager;
import com.transsion.shorttv.bean.ShortTVRespData;
import com.transsion.shorttv.bean.Subject;
import com.transsion.shorttv.ui.activity.ShortTvListActivity;
import com.transsion.shorttv.ui.adapter.ShortTVHeaderViewAdapter;
import com.transsion.shorttv.viewmodel.ShortTvViewModel;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import lg.a;
import ms.i0;

@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 >2\u00020\u0001:\u0001!B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fB)\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\u0010B3\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000e\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0014J\u001f\u0010\u0019\u001a\u00020\u00122\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\u0012¢\u0006\u0004\b \u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010)\u001a\u00020'8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010(R\u0014\u0010,\u001a\u00020\f8\u0002X\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u00100\u001a\u00020-8\u0002X\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u001b\u00105\u001a\u0002018BX\u0002¢\u0006\f\n\u0004\b\u0015\u00102\u001a\u0004\b3\u00104R\u0018\u00109\u001a\u0004\u0018\u0001068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0018\u0010<\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010;R\u0016\u0010=\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010$¨\u0006?"}, d2 = {"Lcom/transsion/shorttv/ui/widget/ShortTVFavoriteView;", "Landroid/widget/LinearLayout;", "Landroidx/fragment/app/Fragment;", "fragment", "", "type", "Lss/a;", "recReport", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroidx/fragment/app/Fragment;Ljava/lang/String;Lss/a;Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroidx/fragment/app/Fragment;Ljava/lang/String;Lss/a;Landroid/content/Context;)V", "(Landroidx/fragment/app/Fragment;Ljava/lang/String;Lss/a;Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "d", "()V", "g", "", "Lcom/transsion/shorttv/bean/Subject;", "list", "j", "(Ljava/util/List;)V", "subject", "i", "(Lcom/transsion/shorttv/bean/Subject;)V", "getItemOptType", "()Ljava/lang/String;", "clearExposureCache", "a", "Landroidx/fragment/app/Fragment;", "b", "Ljava/lang/String;", "c", "Lss/a;", "", "Z", "isRTL", "e", "I", "dp8", "Lms/i0;", "f", "Lms/i0;", "viewBinding", "Lcom/transsion/shorttv/viewmodel/ShortTvViewModel;", "Lkotlin/Lazy;", "getViewModel", "()Lcom/transsion/shorttv/viewmodel/ShortTvViewModel;", "viewModel", "Lcom/transsion/shorttv/ui/adapter/ShortTVHeaderViewAdapter;", "h", "Lcom/transsion/shorttv/ui/adapter/ShortTVHeaderViewAdapter;", "headerAdapter", "Lxr/b;", "Lxr/b;", "exposureHelper", "nextPage", "Companion", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class ShortTVFavoriteView extends LinearLayout {
    public static final a Companion = new a((DefaultConstructorMarker) null);
    public static final String TYPE_COLLECTION = "collection";

    /* renamed from: a  reason: collision with root package name */
    private final Fragment f65657a;

    /* renamed from: b  reason: collision with root package name */
    private final String f65658b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public final ss.a f65659c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public final boolean f65660d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public final int f65661e;

    /* renamed from: f  reason: collision with root package name */
    private final i0 f65662f;

    /* renamed from: g  reason: collision with root package name */
    private final Lazy f65663g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public ShortTVHeaderViewAdapter f65664h;

    /* renamed from: i  reason: collision with root package name */
    private xr.b f65665i;

    /* renamed from: j  reason: collision with root package name */
    private String f65666j;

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
        final /* synthetic */ ShortTVFavoriteView f65667a;

        b(ShortTVFavoriteView shortTVFavoriteView) {
            this.f65667a = shortTVFavoriteView;
        }

        public void a(int i11, long j11, View view) {
            int i12;
            Subject subject;
            List<Object> data;
            List<Object> data2;
            ShortTVHeaderViewAdapter access$getHeaderAdapter$p = this.f65667a.f65664h;
            if (access$getHeaderAdapter$p == null || (data2 = access$getHeaderAdapter$p.getData()) == null) {
                i12 = 0;
            } else {
                i12 = data2.size();
            }
            if (i12 > i11) {
                ShortTVHeaderViewAdapter access$getHeaderAdapter$p2 = this.f65667a.f65664h;
                if (access$getHeaderAdapter$p2 == null || (data = access$getHeaderAdapter$p2.getData()) == null) {
                    subject = null;
                } else {
                    subject = (Subject) data.get(i11);
                }
                Subject subject2 = subject;
                if (subject2 != null) {
                    this.f65667a.f65659c.a("minitv_explore", subject2, i11, Long.valueOf(j11), this.f65667a.getItemOptType());
                }
            }
        }
    }

    /* compiled from: source */
    public static final class c extends RecyclerView.l {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ShortTVFavoriteView f65668a;

        c(ShortTVFavoriteView shortTVFavoriteView) {
            this.f65668a = shortTVFavoriteView;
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
                if (this.f65668a.f65660d) {
                    rect.right = this.f65668a.f65661e * 2;
                } else {
                    rect.left = this.f65668a.f65661e * 2;
                }
            } else if (childAdapterPosition == adapter.getItemCount() - 1) {
                rect.right = this.f65668a.f65661e;
                rect.left = this.f65668a.f65661e;
            } else if (this.f65668a.f65660d) {
                rect.right = this.f65668a.f65661e;
            } else {
                rect.left = this.f65668a.f65661e;
            }
        }
    }

    /* compiled from: source */
    static final class d implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f65669a;

        d(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f65669a = function1;
        }

        public final Function a() {
            return this.f65669a;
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
            this.f65669a.invoke(obj);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ShortTVFavoriteView(Fragment fragment, String str, ss.a aVar, Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.h(fragment, "fragment");
        Intrinsics.h(str, NativeComponentConstants.KEY_COMPONENT_TYPE);
        Intrinsics.h(aVar, "recReport");
        Intrinsics.h(context, "context");
        this.f65657a = fragment;
        this.f65658b = str;
        this.f65659c = aVar;
        this.f65660d = TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1;
        this.f65661e = a0.a(8.0f);
        ShortTVFavoriteView$special$$inlined$viewModels$default$1 shortTVFavoriteView$special$$inlined$viewModels$default$1 = new ShortTVFavoriteView$special$$inlined$viewModels$default$1(fragment);
        this.f65663g = FragmentViewModelLazyKt.a(fragment, Reflection.b(ShortTvViewModel.class), new ShortTVFavoriteView$special$$inlined$viewModels$default$2(shortTVFavoriteView$special$$inlined$viewModels$default$1), new ShortTVFavoriteView$special$$inlined$viewModels$default$3(shortTVFavoriteView$special$$inlined$viewModels$default$1, fragment));
        this.f65666j = "0";
        View.inflate(context, R$layout.short_tv_layout_favorite, this);
        i0 a11 = i0.a(this);
        Intrinsics.g(a11, "bind(...)");
        this.f65662f = a11;
        setOrientation(1);
        d();
        g();
    }

    private final void d() {
        this.f65665i = new xr.b(0.6f, new b(this), false, 4, (DefaultConstructorMarker) null);
        ShortTVHeaderViewAdapter shortTVHeaderViewAdapter = new ShortTVHeaderViewAdapter((xr.b) null, 1, (DefaultConstructorMarker) null);
        shortTVHeaderViewAdapter.w1(new h(this));
        this.f65664h = shortTVHeaderViewAdapter;
        HorizontalRecyclerview2 horizontalRecyclerview2 = this.f65662f.f75797b;
        horizontalRecyclerview2.setLayoutManager(new NpaLinearLayoutManager(horizontalRecyclerview2.getContext(), 0, false));
        horizontalRecyclerview2.addItemDecoration(new c(this));
        horizontalRecyclerview2.setAdapter(this.f65664h);
        xr.b bVar = this.f65665i;
        Intrinsics.e(bVar);
        horizontalRecyclerview2.addOnScrollListener(bVar);
        this.f65662f.f75800e.setOnClickListener(new i(this));
    }

    /* access modifiers changed from: private */
    public static final void e(ShortTVFavoriteView shortTVFavoriteView, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, "<unused var>");
        Object item = baseQuickAdapter.getItem(i11);
        if (item instanceof Subject) {
            Subject subject = (Subject) item;
            shortTVFavoriteView.f65659c.c("minitv_explore", subject, i11, shortTVFavoriteView.getItemOptType());
            shortTVFavoriteView.i(subject);
        }
    }

    /* access modifiers changed from: private */
    public static final void f(ShortTVFavoriteView shortTVFavoriteView, View view) {
        String str;
        List<Object> data;
        Subject subject;
        ShortTVHeaderViewAdapter shortTVHeaderViewAdapter = shortTVFavoriteView.f65664h;
        if (shortTVHeaderViewAdapter == null || (data = shortTVHeaderViewAdapter.getData()) == null || (subject = (Subject) CollectionsKt.k0(data)) == null) {
            str = null;
        } else {
            str = subject.getOps();
        }
        a.C0299a.g(lg.a.f27369a, "Click view all", false, 2, (Object) null);
        Navigator.x(TheRouter.c(ls.a.f75642a.c()).K("ops", str), shortTVFavoriteView.getContext(), (bg.c) null, 2, (Object) null);
    }

    private final void g() {
        String str;
        if (Intrinsics.c(this.f65658b, "collection")) {
            TnTextView tnTextView = this.f65662f.f75799d;
            Intrinsics.g(tnTextView, "tvTitleTrending");
            tnTextView.setVisibility(8);
            AppCompatTextView appCompatTextView = this.f65662f.f75798c;
            Context context = getContext();
            if (context != null) {
                str = context.getString(R$string.short_tv_my_list);
            } else {
                str = null;
            }
            appCompatTextView.setText(str);
            getViewModel().c0().j(this.f65657a, new d(new g(this)));
        }
    }

    /* access modifiers changed from: private */
    public final String getItemOptType() {
        if (Intrinsics.c(this.f65658b, "collection")) {
            return "collection";
        }
        return "continue_watching";
    }

    private final ShortTvViewModel getViewModel() {
        return (ShortTvViewModel) this.f65663g.getValue();
    }

    /* access modifiers changed from: private */
    public static final Unit h(ShortTVFavoriteView shortTVFavoriteView, ShortTVRespData shortTVRespData) {
        String str;
        if (shortTVRespData == null) {
            return Unit.f74408a;
        }
        Pager pager = shortTVRespData.getPager();
        if (pager == null || (str = pager.getNextPage()) == null) {
            str = "0";
        }
        shortTVFavoriteView.f65666j = str;
        shortTVFavoriteView.j(shortTVRespData.getItems());
        return Unit.f74408a;
    }

    private final void i(Subject subject) {
        Context context = getContext();
        if (context == null) {
            return;
        }
        if (Intrinsics.c(getItemOptType(), "collection")) {
            ns.a.b(ns.a.f76053a, (FragmentActivity) context, "minitv_explore", subject.getOps(), "download_subject", false, subject, (String) null, (Boolean) null, PsExtractor.AUDIO_STREAM, (Object) null);
            return;
        }
        String subjectId = subject.getSubjectId();
        if (subjectId != null) {
            ShortTvListActivity.a.b(ShortTvListActivity.f65305o, context, subjectId, (Integer) null, 0, false, subject.getOps(), 28, (Object) null);
        }
    }

    private final void j(List list) {
        Integer num;
        ShortTVHeaderViewAdapter shortTVHeaderViewAdapter;
        a.C0299a aVar = lg.a.f27369a;
        String str = this.f65658b;
        if (list != null) {
            num = Integer.valueOf(list.size());
        } else {
            num = null;
        }
        a.C0299a.f(aVar, "ShortTVCollectionView", "updateList, type:" + str + "，size:" + num, false, 4, (Object) null);
        Collection collection = list;
        if (collection != null && !collection.isEmpty() && (shortTVHeaderViewAdapter = this.f65664h) != null) {
            shortTVHeaderViewAdapter.n1(collection);
        }
    }

    public final void clearExposureCache() {
        xr.b bVar = this.f65665i;
        if (bVar != null) {
            bVar.e();
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public ShortTVFavoriteView(Fragment fragment, String str, ss.a aVar, Context context) {
        this(fragment, str, aVar, context, (AttributeSet) null);
        Intrinsics.h(fragment, "fragment");
        Intrinsics.h(str, NativeComponentConstants.KEY_COMPONENT_TYPE);
        Intrinsics.h(aVar, "recReport");
        Intrinsics.h(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public ShortTVFavoriteView(Fragment fragment, String str, ss.a aVar, Context context, AttributeSet attributeSet) {
        this(fragment, str, aVar, context, attributeSet, 0);
        Intrinsics.h(fragment, "fragment");
        Intrinsics.h(str, NativeComponentConstants.KEY_COMPONENT_TYPE);
        Intrinsics.h(aVar, "recReport");
        Intrinsics.h(context, "context");
    }
}
