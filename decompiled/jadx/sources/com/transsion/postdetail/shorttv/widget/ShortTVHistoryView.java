package com.transsion.postdetail.shorttv.widget;

import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.c0;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.cloud.tmc.kernel.minicover.NativeComponentConstants;
import com.mbridge.msdk.MBridgeConstans;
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
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import lg.a;
import so.k0;

@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 >2\u00020\u0001:\u0001!B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fB)\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\u0010B3\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000e\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0014J\u001f\u0010\u0019\u001a\u00020\u00122\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\u0012¢\u0006\u0004\b \u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010%R\u0014\u0010)\u001a\u00020&8\u0002X\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010+\u001a\u00020\f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010*R\u0014\u0010/\u001a\u00020,8\u0002X\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u001b\u00104\u001a\u0002008BX\u0002¢\u0006\f\n\u0004\b\u001c\u00101\u001a\u0004\b2\u00103R\u0018\u00107\u001a\u0004\u0018\u0001058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0019\u00106R\u0018\u0010;\u001a\u0004\u0018\u0001088\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010=\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b<\u0010$¨\u0006?"}, d2 = {"Lcom/transsion/postdetail/shorttv/widget/ShortTVHistoryView;", "Landroid/widget/LinearLayout;", "Landroidx/fragment/app/Fragment;", "fragment", "", "type", "Lcom/transsion/postdetail/shorttv/j;", "recReport", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroidx/fragment/app/Fragment;Ljava/lang/String;Lcom/transsion/postdetail/shorttv/j;Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroidx/fragment/app/Fragment;Ljava/lang/String;Lcom/transsion/postdetail/shorttv/j;Landroid/content/Context;)V", "(Landroidx/fragment/app/Fragment;Ljava/lang/String;Lcom/transsion/postdetail/shorttv/j;Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "c", "()V", "e", "", "Lcom/transsion/moviedetailapi/bean/Subject;", "list", "h", "(Ljava/util/List;)V", "subject", "g", "(Lcom/transsion/moviedetailapi/bean/Subject;)V", "getItemOptType", "()Ljava/lang/String;", "clearExposureCache", "a", "Landroidx/fragment/app/Fragment;", "b", "Ljava/lang/String;", "Lcom/transsion/postdetail/shorttv/j;", "", "d", "Z", "isRTL", "I", "dp8", "Lso/k0;", "f", "Lso/k0;", "viewBinding", "Lcom/transsion/postdetail/shorttv/viewmodel/ShortTVContentViewModel;", "Lkotlin/Lazy;", "getViewModel", "()Lcom/transsion/postdetail/shorttv/viewmodel/ShortTVContentViewModel;", "viewModel", "Lcom/transsion/postdetail/shorttv/adapter/ShortTVHeaderViewAdapter;", "Lcom/transsion/postdetail/shorttv/adapter/ShortTVHeaderViewAdapter;", "headerAdapter", "Lsj/b;", "i", "Lsj/b;", "exposureHelper", "j", "nextPage", "Companion", "PostDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class ShortTVHistoryView extends LinearLayout {
    public static final a Companion = new a((DefaultConstructorMarker) null);
    public static final String TYPE_HISTORY = "history";

    /* renamed from: a  reason: collision with root package name */
    private final Fragment f58154a;

    /* renamed from: b  reason: collision with root package name */
    private final String f58155b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public final j f58156c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public final boolean f58157d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public final int f58158e;

    /* renamed from: f  reason: collision with root package name */
    private final k0 f58159f;

    /* renamed from: g  reason: collision with root package name */
    private final Lazy f58160g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public ShortTVHeaderViewAdapter f58161h;

    /* renamed from: i  reason: collision with root package name */
    private sj.b f58162i;

    /* renamed from: j  reason: collision with root package name */
    private String f58163j;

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
        final /* synthetic */ ShortTVHistoryView f58164a;

        b(ShortTVHistoryView shortTVHistoryView) {
            this.f58164a = shortTVHistoryView;
        }

        public void a(int i11, long j11, View view) {
            int i12;
            Subject subject;
            List<Object> data;
            List<Object> data2;
            ShortTVHeaderViewAdapter access$getHeaderAdapter$p = this.f58164a.f58161h;
            if (access$getHeaderAdapter$p == null || (data2 = access$getHeaderAdapter$p.getData()) == null) {
                i12 = 0;
            } else {
                i12 = data2.size();
            }
            if (i12 > i11) {
                ShortTVHeaderViewAdapter access$getHeaderAdapter$p2 = this.f58164a.f58161h;
                if (access$getHeaderAdapter$p2 == null || (data = access$getHeaderAdapter$p2.getData()) == null) {
                    subject = null;
                } else {
                    subject = (Subject) data.get(i11);
                }
                Subject subject2 = subject;
                if (subject2 != null) {
                    this.f58164a.f58156c.a("minitv_explore", subject2, i11, j11, this.f58164a.getItemOptType());
                }
            }
        }
    }

    /* compiled from: source */
    public static final class c extends RecyclerView.l {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ShortTVHistoryView f58165a;

        c(ShortTVHistoryView shortTVHistoryView) {
            this.f58165a = shortTVHistoryView;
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
                if (this.f58165a.f58157d) {
                    rect.right = this.f58165a.f58158e * 2;
                } else {
                    rect.left = this.f58165a.f58158e * 2;
                }
            } else if (childAdapterPosition == adapter.getItemCount() - 1) {
                rect.right = this.f58165a.f58158e;
                rect.left = this.f58165a.f58158e;
            } else if (this.f58165a.f58157d) {
                rect.right = this.f58165a.f58158e;
            } else {
                rect.left = this.f58165a.f58158e;
            }
        }
    }

    /* compiled from: source */
    static final class d implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f58166a;

        d(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f58166a = function1;
        }

        public final Function a() {
            return this.f58166a;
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
            this.f58166a.invoke(obj);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ShortTVHistoryView(Fragment fragment, String str, j jVar, Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.h(fragment, "fragment");
        Intrinsics.h(str, NativeComponentConstants.KEY_COMPONENT_TYPE);
        Intrinsics.h(jVar, "recReport");
        Intrinsics.h(context, "context");
        this.f58154a = fragment;
        this.f58155b = str;
        this.f58156c = jVar;
        this.f58157d = TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1;
        this.f58158e = a0.a(8.0f);
        ShortTVHistoryView$special$$inlined$viewModels$default$1 shortTVHistoryView$special$$inlined$viewModels$default$1 = new ShortTVHistoryView$special$$inlined$viewModels$default$1(fragment);
        this.f58160g = FragmentViewModelLazyKt.a(fragment, Reflection.b(ShortTVContentViewModel.class), new ShortTVHistoryView$special$$inlined$viewModels$default$2(shortTVHistoryView$special$$inlined$viewModels$default$1), new ShortTVHistoryView$special$$inlined$viewModels$default$3(shortTVHistoryView$special$$inlined$viewModels$default$1, fragment));
        this.f58163j = "0";
        View.inflate(context, R$layout.layout_short_tv_history, this);
        k0 a11 = k0.a(this);
        Intrinsics.g(a11, "bind(...)");
        this.f58159f = a11;
        setOrientation(1);
        c();
        e();
    }

    private final void c() {
        this.f58162i = new sj.b(0.6f, new b(this), false, 4, (DefaultConstructorMarker) null);
        ShortTVHeaderViewAdapter shortTVHeaderViewAdapter = new ShortTVHeaderViewAdapter((sj.b) null, 1, (DefaultConstructorMarker) null);
        shortTVHeaderViewAdapter.w1(new i(this));
        this.f58161h = shortTVHeaderViewAdapter;
        RecyclerView recyclerView = this.f58159f.f63410b;
        recyclerView.setLayoutManager(new NpaLinearLayoutManager(recyclerView.getContext(), 0, false));
        recyclerView.addItemDecoration(new c(this));
        recyclerView.setAdapter(this.f58161h);
        sj.b bVar = this.f58162i;
        Intrinsics.e(bVar);
        recyclerView.addOnScrollListener(bVar);
    }

    /* access modifiers changed from: private */
    public static final void d(ShortTVHistoryView shortTVHistoryView, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, "<unused var>");
        Object item = baseQuickAdapter.getItem(i11);
        if (item instanceof Subject) {
            Subject subject = (Subject) item;
            shortTVHistoryView.f58156c.b("minitv_explore", subject, i11, shortTVHistoryView.getItemOptType());
            shortTVHistoryView.g(subject);
        }
    }

    private final void e() {
        if (Intrinsics.c(this.f58155b, TYPE_HISTORY)) {
            TnTextView tnTextView = this.f58159f.f63412d;
            Intrinsics.g(tnTextView, "tvTitleTrending");
            tnTextView.setVisibility(8);
            this.f58159f.f63411c.setText(getContext().getString(R$string.short_tv_history_title));
            this.f58159f.f63411c.setTextWithString(getContext().getString(R$string.short_tv_history_title));
            getViewModel().i().j(this.f58154a, new d(new j(this)));
        }
    }

    /* access modifiers changed from: private */
    public static final Unit f(ShortTVHistoryView shortTVHistoryView, ShortTVRespData shortTVRespData) {
        String str;
        if (shortTVRespData == null) {
            return Unit.f74408a;
        }
        Pager pager = shortTVRespData.getPager();
        if (pager == null || (str = pager.getNextPage()) == null) {
            str = "0";
        }
        shortTVHistoryView.f58163j = str;
        shortTVHistoryView.h(shortTVRespData.getItems());
        return Unit.f74408a;
    }

    private final void g(Subject subject) {
        Context context = getContext();
        if (context != null && Intrinsics.c(getItemOptType(), "new_release")) {
            DownloadManagerApi.e0(DownloadManagerApi.f2153j.a(), (FragmentActivity) context, "minitv_explore", "", subject.getOps(), "download_subject", false, subject, (String) null, (Boolean) null, 384, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public final String getItemOptType() {
        if (Intrinsics.c(this.f58155b, TYPE_HISTORY)) {
            return "continue_watching";
        }
        return "new_release";
    }

    private final ShortTVContentViewModel getViewModel() {
        return (ShortTVContentViewModel) this.f58160g.getValue();
    }

    private final void h(List list) {
        Integer num;
        ShortTVHeaderViewAdapter shortTVHeaderViewAdapter;
        a.C0299a aVar = lg.a.f27369a;
        String str = this.f58155b;
        if (list != null) {
            num = Integer.valueOf(list.size());
        } else {
            num = null;
        }
        a.C0299a.f(aVar, "ShortTVHistoryView", "updateList, type:" + str + "，size:" + num, false, 4, (Object) null);
        Collection collection = list;
        if (collection == null || collection.isEmpty()) {
            List list2 = (List) getViewModel().j().f();
            if (list2 != null && (!list2.isEmpty()) && (shortTVHeaderViewAdapter = this.f58161h) != null) {
                shortTVHeaderViewAdapter.n1(list2);
                return;
            }
            return;
        }
        ShortTVHeaderViewAdapter shortTVHeaderViewAdapter2 = this.f58161h;
        if (shortTVHeaderViewAdapter2 != null) {
            shortTVHeaderViewAdapter2.n1(collection);
        }
    }

    public final void clearExposureCache() {
        sj.b bVar = this.f58162i;
        if (bVar != null) {
            bVar.f();
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public ShortTVHistoryView(Fragment fragment, String str, j jVar, Context context) {
        this(fragment, str, jVar, context, (AttributeSet) null);
        Intrinsics.h(fragment, "fragment");
        Intrinsics.h(str, NativeComponentConstants.KEY_COMPONENT_TYPE);
        Intrinsics.h(jVar, "recReport");
        Intrinsics.h(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public ShortTVHistoryView(Fragment fragment, String str, j jVar, Context context, AttributeSet attributeSet) {
        this(fragment, str, jVar, context, attributeSet, 0);
        Intrinsics.h(fragment, "fragment");
        Intrinsics.h(str, NativeComponentConstants.KEY_COMPONENT_TYPE);
        Intrinsics.h(jVar, "recReport");
        Intrinsics.h(context, "context");
    }
}
