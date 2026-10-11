package com.transsion.postdetail.shorttv.widget;

import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import bg.c;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.mbridge.msdk.MBridgeConstans;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.view.layoutmanager.NpaLinearLayoutManager;
import com.tn.lib.widget.TnTextView;
import com.transsion.moviedetailapi.bean.PlayListDeepLink;
import com.transsion.moviedetailapi.bean.PlayListItemBean;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.postdetail.R$layout;
import com.transsion.postdetail.shorttv.adapter.ShortTVHeaderViewAdapter;
import com.transsion.postdetail.shorttv.j;
import com.transsnet.downloader.DownloadManagerApi;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lg.a;
import so.j0;

@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bB\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\fB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\n\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001b\u001a\u00020\u000e2\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u000e¢\u0006\u0004\b\u001d\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0014\u0010%\u001a\u00020\"8\u0002X\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010'\u001a\u00020\b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010&R\u0014\u0010+\u001a\u00020(8\u0002X\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0018\u0010/\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u00102\u001a\u0004\u0018\u0001008\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0011\u00101R\u0014\u00105\u001a\u0002038\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0014\u00104¨\u00066"}, d2 = {"Lcom/transsion/postdetail/shorttv/widget/ShortTVDiscoverHeaderView;", "Landroid/widget/LinearLayout;", "Lcom/transsion/moviedetailapi/bean/PlayListItemBean;", "playListBean", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Lcom/transsion/moviedetailapi/bean/PlayListItemBean;Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Lcom/transsion/moviedetailapi/bean/PlayListItemBean;Landroid/content/Context;)V", "(Lcom/transsion/moviedetailapi/bean/PlayListItemBean;Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "c", "()V", "f", "Lcom/transsion/moviedetailapi/bean/Subject;", "subject", "g", "(Lcom/transsion/moviedetailapi/bean/Subject;)V", "", "getItemOptType", "()Ljava/lang/String;", "", "list", "updateList", "(Ljava/util/List;)V", "clearExposureCache", "a", "Lcom/transsion/moviedetailapi/bean/PlayListItemBean;", "getPlayListBean", "()Lcom/transsion/moviedetailapi/bean/PlayListItemBean;", "", "b", "Z", "isRTL", "I", "dp8", "Lso/j0;", "d", "Lso/j0;", "viewBinding", "Lcom/transsion/postdetail/shorttv/adapter/ShortTVHeaderViewAdapter;", "e", "Lcom/transsion/postdetail/shorttv/adapter/ShortTVHeaderViewAdapter;", "headerAdapter", "Lsj/b;", "Lsj/b;", "exposureHelper", "Lcom/transsion/postdetail/shorttv/j;", "Lcom/transsion/postdetail/shorttv/j;", "recReport", "PostDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class ShortTVDiscoverHeaderView extends LinearLayout {

    /* renamed from: a  reason: collision with root package name */
    private final PlayListItemBean f58144a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final boolean f58145b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public final int f58146c;

    /* renamed from: d  reason: collision with root package name */
    private final j0 f58147d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public ShortTVHeaderViewAdapter f58148e;

    /* renamed from: f  reason: collision with root package name */
    private sj.b f58149f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public final j f58150g;

    /* compiled from: source */
    public static final class a implements sj.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ShortTVDiscoverHeaderView f58151a;

        a(ShortTVDiscoverHeaderView shortTVDiscoverHeaderView) {
            this.f58151a = shortTVDiscoverHeaderView;
        }

        public void a(int i11, long j11, View view) {
            int i12;
            Subject subject;
            List<Object> data;
            List<Object> data2;
            ShortTVHeaderViewAdapter access$getHeaderAdapter$p = this.f58151a.f58148e;
            if (access$getHeaderAdapter$p == null || (data2 = access$getHeaderAdapter$p.getData()) == null) {
                i12 = 0;
            } else {
                i12 = data2.size();
            }
            if (i12 > i11) {
                ShortTVHeaderViewAdapter access$getHeaderAdapter$p2 = this.f58151a.f58148e;
                if (access$getHeaderAdapter$p2 == null || (data = access$getHeaderAdapter$p2.getData()) == null) {
                    subject = null;
                } else {
                    subject = (Subject) data.get(i11);
                }
                Subject subject2 = subject;
                if (subject2 != null) {
                    this.f58151a.f58150g.a("minitv_explore", subject2, i11, j11, this.f58151a.getItemOptType());
                }
            }
        }
    }

    /* compiled from: source */
    public static final class b extends RecyclerView.l {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ShortTVDiscoverHeaderView f58152a;

        b(ShortTVDiscoverHeaderView shortTVDiscoverHeaderView) {
            this.f58152a = shortTVDiscoverHeaderView;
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
                if (this.f58152a.f58145b) {
                    rect.right = this.f58152a.f58146c * 2;
                } else {
                    rect.left = this.f58152a.f58146c * 2;
                }
            } else if (childAdapterPosition == adapter.getItemCount() - 1) {
                rect.right = this.f58152a.f58146c;
                rect.left = this.f58152a.f58146c;
            } else if (this.f58152a.f58145b) {
                rect.right = this.f58152a.f58146c;
            } else {
                rect.left = this.f58152a.f58146c;
            }
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ShortTVDiscoverHeaderView(PlayListItemBean playListItemBean, Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.h(playListItemBean, "playListBean");
        Intrinsics.h(context, "context");
        this.f58144a = playListItemBean;
        this.f58145b = TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1;
        this.f58146c = a0.a(8.0f);
        this.f58150g = new j();
        View.inflate(context, R$layout.layout_short_tv_discover_header, this);
        j0 a11 = j0.a(this);
        Intrinsics.g(a11, "bind(...)");
        this.f58147d = a11;
        setOrientation(1);
        c();
        f();
    }

    private final void c() {
        this.f58149f = new sj.b(0.6f, new a(this), false, 4, (DefaultConstructorMarker) null);
        this.f58147d.f63401e.setOnClickListener(new e(this));
        ShortTVHeaderViewAdapter shortTVHeaderViewAdapter = new ShortTVHeaderViewAdapter(this.f58149f);
        shortTVHeaderViewAdapter.w1(new f(this));
        this.f58148e = shortTVHeaderViewAdapter;
        RecyclerView recyclerView = this.f58147d.f63398b;
        recyclerView.setLayoutManager(new NpaLinearLayoutManager(recyclerView.getContext(), 0, false));
        recyclerView.addItemDecoration(new b(this));
        recyclerView.setAdapter(this.f58148e);
        sj.b bVar = this.f58149f;
        Intrinsics.e(bVar);
        recyclerView.addOnScrollListener(bVar);
    }

    /* access modifiers changed from: private */
    public static final void d(ShortTVDiscoverHeaderView shortTVDiscoverHeaderView, View view) {
        a.C0299a aVar = lg.a.f27369a;
        a.C0299a.g(aVar, "Click view all", false, 2, (Object) null);
        PlayListDeepLink a11 = PlayListDeepLink.Companion.a(shortTVDiscoverHeaderView.f58144a.getDeepLink());
        if (a11 != null) {
            Navigator.x(TheRouter.c("/home/playlist").K("label", a11.getLabel()).K("category", a11.getCategory()).K("recType", a11.getRecType()).K("topIds", (String) null), shortTVDiscoverHeaderView.getContext(), (c) null, 2, (Object) null);
            return;
        }
        String title = shortTVDiscoverHeaderView.f58144a.getTitle();
        String deepLink = shortTVDiscoverHeaderView.f58144a.getDeepLink();
        a.C0299a.m(aVar, "Invalid deeplink for " + title + ", " + deepLink, false, 2, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final void e(ShortTVDiscoverHeaderView shortTVDiscoverHeaderView, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, "<unused var>");
        Object item = baseQuickAdapter.getItem(i11);
        if (item instanceof Subject) {
            Subject subject = (Subject) item;
            shortTVDiscoverHeaderView.f58150g.b("minitv_explore", subject, i11, shortTVDiscoverHeaderView.getItemOptType());
            shortTVDiscoverHeaderView.g(subject);
        }
    }

    private final void f() {
        if (this.f58144a.isLastOne()) {
            TnTextView tnTextView = this.f58147d.f63400d;
            Intrinsics.g(tnTextView, "tvTitleTrending");
            tnTextView.setVisibility(0);
        }
        this.f58147d.f63399c.setText(this.f58144a.getTitle());
        updateList(this.f58144a.getSubjects());
    }

    private final void g(Subject subject) {
        Context context = getContext();
        if (context != null) {
            String itemOptType = getItemOptType();
            if (Intrinsics.c(itemOptType, "new_release") || Intrinsics.c(itemOptType, "playlist")) {
                DownloadManagerApi.e0(DownloadManagerApi.f2153j.a(), (FragmentActivity) context, "minitv_explore", "", subject.getOps(), "download_subject", false, subject, (String) null, (Boolean) null, 384, (Object) null);
            }
        }
    }

    /* access modifiers changed from: private */
    public final String getItemOptType() {
        if (Intrinsics.c(this.f58144a.getId(), "10000000000")) {
            return "new_release";
        }
        return "playlist";
    }

    public final void clearExposureCache() {
        sj.b bVar = this.f58149f;
        if (bVar != null) {
            bVar.f();
        }
    }

    public final PlayListItemBean getPlayListBean() {
        return this.f58144a;
    }

    public final void updateList(List<? extends Subject> list) {
        ShortTVHeaderViewAdapter shortTVHeaderViewAdapter;
        Collection collection = list;
        if (collection != null && !collection.isEmpty() && (shortTVHeaderViewAdapter = this.f58148e) != null) {
            shortTVHeaderViewAdapter.n1(collection);
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public ShortTVDiscoverHeaderView(PlayListItemBean playListItemBean, Context context) {
        this(playListItemBean, context, (AttributeSet) null);
        Intrinsics.h(playListItemBean, "playListBean");
        Intrinsics.h(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public ShortTVDiscoverHeaderView(PlayListItemBean playListItemBean, Context context, AttributeSet attributeSet) {
        this(playListItemBean, context, attributeSet, 0);
        Intrinsics.h(playListItemBean, "playListBean");
        Intrinsics.h(context, "context");
    }
}
