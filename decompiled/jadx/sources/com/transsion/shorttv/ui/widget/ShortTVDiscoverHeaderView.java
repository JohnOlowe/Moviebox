package com.transsion.shorttv.ui.widget;

import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import com.transsion.shorttv.R$layout;
import com.transsion.shorttv.base.widget.NpaLinearLayoutManager;
import com.transsion.shorttv.bean.AppointSubject;
import com.transsion.shorttv.bean.OperateItem;
import com.transsion.shorttv.bean.PlayListItem;
import com.transsion.shorttv.bean.Subject;
import com.transsion.shorttv.ui.activity.ShortTvListActivity;
import com.transsion.shorttv.ui.adapter.ShortTVHeaderViewAdapter;
import com.transsion.web.api.WebConstants;
import ds.c;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import ms.h0;

@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0010B1\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0011B;\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000f\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0015J\u0017\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u0013¢\u0006\u0004\b\u001f\u0010\u0015J\u000f\u0010 \u001a\u00020\u0013H\u0014¢\u0006\u0004\b \u0010\u0015J\u000f\u0010!\u001a\u00020\u0013H\u0014¢\u0006\u0004\b!\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010&R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010*\u001a\u00020\b8\u0002X\u0004¢\u0006\u0006\n\u0004\b)\u0010(R\u0014\u0010+\u001a\u00020\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010&R\u0014\u0010.\u001a\u00020,8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010-R\u0018\u00102\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0018\u00106\u001a\u0004\u0018\u0001038\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u0010:\u001a\u0002078\u0002X\u0004¢\u0006\u0006\n\u0004\b8\u00109¨\u0006;"}, d2 = {"Lcom/transsion/shorttv/ui/widget/ShortTVDiscoverHeaderView;", "Landroid/widget/LinearLayout;", "", "pageName", "Lcom/transsion/shorttv/bean/OperateItem;", "item", "", "tabId", "", "isTablet", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Ljava/lang/String;Lcom/transsion/shorttv/bean/OperateItem;IZLandroid/content/Context;Landroid/util/AttributeSet;I)V", "(Ljava/lang/String;Lcom/transsion/shorttv/bean/OperateItem;IZLandroid/content/Context;)V", "(Ljava/lang/String;Lcom/transsion/shorttv/bean/OperateItem;IZLandroid/content/Context;Landroid/util/AttributeSet;)V", "", "c", "()V", "f", "Lcom/transsion/shorttv/bean/Subject;", "subject", "g", "(Lcom/transsion/shorttv/bean/Subject;)V", "getItemOptType", "()Ljava/lang/String;", "updateData", "(Lcom/transsion/shorttv/bean/OperateItem;)V", "clearExposureCache", "onDetachedFromWindow", "onAttachedToWindow", "a", "Ljava/lang/String;", "b", "Lcom/transsion/shorttv/bean/OperateItem;", "I", "d", "Z", "e", "isRTL", "dp8", "Lms/h0;", "Lms/h0;", "viewBinding", "Lcom/transsion/shorttv/ui/adapter/ShortTVHeaderViewAdapter;", "h", "Lcom/transsion/shorttv/ui/adapter/ShortTVHeaderViewAdapter;", "headerAdapter", "Lxr/b;", "i", "Lxr/b;", "exposureHelper", "Lss/a;", "j", "Lss/a;", "recReport", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class ShortTVDiscoverHeaderView extends LinearLayout {

    /* renamed from: a  reason: collision with root package name */
    private final String f65646a;

    /* renamed from: b  reason: collision with root package name */
    private final OperateItem f65647b;

    /* renamed from: c  reason: collision with root package name */
    private final int f65648c;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f65649d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public final boolean f65650e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public final int f65651f;

    /* renamed from: g  reason: collision with root package name */
    private final h0 f65652g;

    /* renamed from: h  reason: collision with root package name */
    private ShortTVHeaderViewAdapter f65653h;

    /* renamed from: i  reason: collision with root package name */
    private xr.b f65654i;

    /* renamed from: j  reason: collision with root package name */
    private final ss.a f65655j;

    /* compiled from: source */
    public static final class b extends RecyclerView.l {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ShortTVDiscoverHeaderView f65656a;

        b(ShortTVDiscoverHeaderView shortTVDiscoverHeaderView) {
            this.f65656a = shortTVDiscoverHeaderView;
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
                if (this.f65656a.f65650e) {
                    rect.right = this.f65656a.f65651f * 2;
                } else {
                    rect.left = this.f65656a.f65651f * 2;
                }
            } else if (childAdapterPosition == adapter.getItemCount() - 1) {
                rect.right = this.f65656a.f65651f;
                rect.left = this.f65656a.f65651f;
            } else if (this.f65656a.f65650e) {
                rect.right = this.f65656a.f65651f;
            } else {
                rect.left = this.f65656a.f65651f;
            }
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ShortTVDiscoverHeaderView(String str, OperateItem operateItem, int i11, boolean z10, Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        Intrinsics.h(str, "pageName");
        Intrinsics.h(operateItem, WebConstants.FIELD_ITEM);
        Intrinsics.h(context, "context");
        this.f65646a = str;
        this.f65647b = operateItem;
        this.f65648c = i11;
        this.f65649d = z10;
        this.f65650e = TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1;
        this.f65651f = a0.a(8.0f);
        this.f65655j = new ss.a();
        View.inflate(context, R$layout.short_tv_layout_discover_header, this);
        h0 a11 = h0.a(this);
        Intrinsics.g(a11, "bind(...)");
        this.f65652g = a11;
        setOrientation(1);
        c();
        f();
    }

    private final void c() {
        this.f65654i = new xr.b(0.6f, new a(), false, 4, (DefaultConstructorMarker) null);
        this.f65652g.f75792d.setOnClickListener(new e(this));
        ShortTVHeaderViewAdapter shortTVHeaderViewAdapter = new ShortTVHeaderViewAdapter(this.f65654i);
        shortTVHeaderViewAdapter.w1(new f(this));
        this.f65653h = shortTVHeaderViewAdapter;
        RecyclerView recyclerView = this.f65652g.f75790b;
        recyclerView.setLayoutManager(new NpaLinearLayoutManager(recyclerView.getContext(), 0, false));
        recyclerView.addItemDecoration(new b(this));
        recyclerView.setAdapter(this.f65653h);
        xr.b bVar = this.f65654i;
        Intrinsics.e(bVar);
        recyclerView.addOnScrollListener(bVar);
        AppCompatTextView appCompatTextView = this.f65652g.f75792d;
        Intrinsics.g(appCompatTextView, "tvViewAll");
        yr.b.c(appCompatTextView);
    }

    /* access modifiers changed from: private */
    public static final void d(ShortTVDiscoverHeaderView shortTVDiscoverHeaderView, View view) {
        a.C0299a.g(lg.a.f27369a, "Click view all", false, 2, (Object) null);
        String deepLink = shortTVDiscoverHeaderView.f65647b.getDeepLink();
        if (deepLink == null) {
            PlayListItem playListData = shortTVDiscoverHeaderView.f65647b.getPlayListData();
            if (playListData != null) {
                deepLink = playListData.getDeepLink();
            } else {
                deepLink = null;
            }
        }
        if (deepLink != null) {
            c.f(deepLink, (String) null, 1, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public static final void e(ShortTVDiscoverHeaderView shortTVDiscoverHeaderView, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, "<unused var>");
        Object item = baseQuickAdapter.getItem(i11);
        if (item instanceof Subject) {
            Subject subject = (Subject) item;
            shortTVDiscoverHeaderView.f65655j.c("minitv_explore", subject, i11, shortTVDiscoverHeaderView.getItemOptType());
            shortTVDiscoverHeaderView.g(subject);
        }
    }

    private final void f() {
        this.f65652g.f75791c.setText(this.f65647b.getTitle());
        updateData(this.f65647b);
    }

    private final void g(Subject subject) {
        Context context = getContext();
        if (context != null) {
            String itemOptType = getItemOptType();
            if (Intrinsics.c(itemOptType, "new_release") || Intrinsics.c(itemOptType, "playlist")) {
                ns.a.b(ns.a.f76053a, (FragmentActivity) context, "minitv_explore", subject.getOps(), "download_subject", false, subject, (String) null, (Boolean) null, PsExtractor.AUDIO_STREAM, (Object) null);
                return;
            }
            String subjectId = subject.getSubjectId();
            if (subjectId != null) {
                ShortTvListActivity.a.b(ShortTvListActivity.f65305o, context, subjectId, (Integer) null, 0, false, subject.getOps(), 28, (Object) null);
            }
        }
    }

    private final String getItemOptType() {
        return "playlist";
    }

    public final void clearExposureCache() {
        xr.b bVar = this.f65654i;
        if (bVar != null) {
            bVar.e();
        }
    }

    /* access modifiers changed from: protected */
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        String title = this.f65647b.getTitle();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("2---onAttachedToWindow title:");
        sb2.append(title);
    }

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        xr.b bVar = this.f65654i;
        if (bVar != null) {
            bVar.e();
        }
        String title = this.f65647b.getTitle();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("onDetachedFromWindow title:");
        sb2.append(title);
    }

    public final void updateData(OperateItem operateItem) {
        ShortTVHeaderViewAdapter shortTVHeaderViewAdapter;
        Intrinsics.h(operateItem, WebConstants.FIELD_ITEM);
        List<AppointSubject> subjects = operateItem.getSubjects();
        if (!(subjects == null || (shortTVHeaderViewAdapter = this.f65653h) == null)) {
            shortTVHeaderViewAdapter.n1(subjects);
        }
        this.f65652g.f75791c.setText(operateItem.getTitle());
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public ShortTVDiscoverHeaderView(String str, OperateItem operateItem, int i11, boolean z10, Context context) {
        this(str, operateItem, i11, z10, context, (AttributeSet) null);
        Intrinsics.h(str, "pageName");
        Intrinsics.h(operateItem, WebConstants.FIELD_ITEM);
        Intrinsics.h(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public ShortTVDiscoverHeaderView(String str, OperateItem operateItem, int i11, boolean z10, Context context, AttributeSet attributeSet) {
        this(str, operateItem, i11, z10, context, attributeSet, 0);
        Intrinsics.h(str, "pageName");
        Intrinsics.h(operateItem, WebConstants.FIELD_ITEM);
        Intrinsics.h(context, "context");
    }

    /* compiled from: source */
    public static final class a implements xr.a {
        a() {
        }

        public void a(int i11, long j11, View view) {
        }
    }
}
