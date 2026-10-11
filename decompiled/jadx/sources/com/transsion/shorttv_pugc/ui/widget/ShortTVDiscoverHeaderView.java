package com.transsion.shorttv_pugc.ui.widget;

import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import com.transsion.shorttv.R$layout;
import com.transsion.shorttv_pugc.base.widget.NpaLinearLayoutManager;
import com.transsion.shorttv_pugc.bean.AppointSubject;
import com.transsion.shorttv_pugc.bean.OperateItem;
import com.transsion.shorttv_pugc.bean.PlayListItem;
import com.transsion.shorttv_pugc.bean.Subject;
import com.transsion.shorttv_pugc.ui.activity.ShortTvListActivity;
import com.transsion.shorttv_pugc.ui.adapter.ShortTVHeaderViewAdapter;
import com.transsion.web.api.WebConstants;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import ms.f;

@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0010B1\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0011B;\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000f\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0015J\u0017\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u0013¢\u0006\u0004\b\u001f\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010$R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010(\u001a\u00020\b8\u0002X\u0004¢\u0006\u0006\n\u0004\b'\u0010&R\u0014\u0010)\u001a\u00020\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010$R\u0014\u0010,\u001a\u00020*8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010+R\u0018\u00100\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0018\u00104\u001a\u0004\u0018\u0001018\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u00108\u001a\u0002058\u0002X\u0004¢\u0006\u0006\n\u0004\b6\u00107¨\u00069"}, d2 = {"Lcom/transsion/shorttv_pugc/ui/widget/ShortTVDiscoverHeaderView;", "Landroid/widget/LinearLayout;", "", "pageName", "Lcom/transsion/shorttv_pugc/bean/OperateItem;", "item", "", "tabId", "", "isTablet", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Ljava/lang/String;Lcom/transsion/shorttv_pugc/bean/OperateItem;IZLandroid/content/Context;Landroid/util/AttributeSet;I)V", "(Ljava/lang/String;Lcom/transsion/shorttv_pugc/bean/OperateItem;IZLandroid/content/Context;)V", "(Ljava/lang/String;Lcom/transsion/shorttv_pugc/bean/OperateItem;IZLandroid/content/Context;Landroid/util/AttributeSet;)V", "", "c", "()V", "f", "Lcom/transsion/shorttv_pugc/bean/Subject;", "subject", "g", "(Lcom/transsion/shorttv_pugc/bean/Subject;)V", "getItemOptType", "()Ljava/lang/String;", "updateData", "(Lcom/transsion/shorttv_pugc/bean/OperateItem;)V", "clearExposureCache", "a", "Ljava/lang/String;", "b", "Lcom/transsion/shorttv_pugc/bean/OperateItem;", "I", "d", "Z", "e", "isRTL", "dp8", "Lms/f;", "Lms/f;", "viewBinding", "Lcom/transsion/shorttv_pugc/ui/adapter/ShortTVHeaderViewAdapter;", "h", "Lcom/transsion/shorttv_pugc/ui/adapter/ShortTVHeaderViewAdapter;", "headerAdapter", "Lbt/b;", "i", "Lbt/b;", "exposureHelper", "Lut/b;", "j", "Lut/b;", "recReport", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class ShortTVDiscoverHeaderView extends LinearLayout {

    /* renamed from: a  reason: collision with root package name */
    private final String f66495a;

    /* renamed from: b  reason: collision with root package name */
    private final OperateItem f66496b;

    /* renamed from: c  reason: collision with root package name */
    private final int f66497c;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f66498d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public final boolean f66499e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public final int f66500f;

    /* renamed from: g  reason: collision with root package name */
    private final f f66501g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public ShortTVHeaderViewAdapter f66502h;

    /* renamed from: i  reason: collision with root package name */
    private bt.b f66503i;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public final ut.b f66504j;

    /* compiled from: source */
    public static final class a implements bt.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ShortTVDiscoverHeaderView f66505a;

        a(ShortTVDiscoverHeaderView shortTVDiscoverHeaderView) {
            this.f66505a = shortTVDiscoverHeaderView;
        }

        public void a(int i11, long j11, View view) {
            int i12;
            Subject subject;
            List<Object> data;
            List<Object> data2;
            ShortTVHeaderViewAdapter access$getHeaderAdapter$p = this.f66505a.f66502h;
            if (access$getHeaderAdapter$p == null || (data2 = access$getHeaderAdapter$p.getData()) == null) {
                i12 = 0;
            } else {
                i12 = data2.size();
            }
            if (i12 > i11) {
                ShortTVHeaderViewAdapter access$getHeaderAdapter$p2 = this.f66505a.f66502h;
                if (access$getHeaderAdapter$p2 == null || (data = access$getHeaderAdapter$p2.getData()) == null) {
                    subject = null;
                } else {
                    subject = (Subject) data.get(i11);
                }
                Subject subject2 = subject;
                if (subject2 != null) {
                    this.f66505a.f66504j.a("minitv_explore", subject2, i11, j11, this.f66505a.getItemOptType());
                }
            }
        }
    }

    /* compiled from: source */
    public static final class b extends RecyclerView.l {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ShortTVDiscoverHeaderView f66506a;

        b(ShortTVDiscoverHeaderView shortTVDiscoverHeaderView) {
            this.f66506a = shortTVDiscoverHeaderView;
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
                if (this.f66506a.f66499e) {
                    rect.right = this.f66506a.f66500f * 2;
                } else {
                    rect.left = this.f66506a.f66500f * 2;
                }
            } else if (childAdapterPosition == adapter.getItemCount() - 1) {
                rect.right = this.f66506a.f66500f;
                rect.left = this.f66506a.f66500f;
            } else if (this.f66506a.f66499e) {
                rect.right = this.f66506a.f66500f;
            } else {
                rect.left = this.f66506a.f66500f;
            }
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ShortTVDiscoverHeaderView(String str, OperateItem operateItem, int i11, boolean z10, Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        Intrinsics.h(str, "pageName");
        Intrinsics.h(operateItem, WebConstants.FIELD_ITEM);
        Intrinsics.h(context, "context");
        this.f66495a = str;
        this.f66496b = operateItem;
        this.f66497c = i11;
        this.f66498d = z10;
        this.f66499e = TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1;
        this.f66500f = a0.a(8.0f);
        this.f66504j = new ut.b();
        View.inflate(context, R$layout.pugc_short_tv_layout_discover_header, this);
        f a11 = f.a(this);
        Intrinsics.g(a11, "bind(...)");
        this.f66501g = a11;
        setOrientation(1);
        c();
        f();
    }

    private final void c() {
        this.f66503i = new bt.b(0.6f, new a(this), false, 4, (DefaultConstructorMarker) null);
        this.f66501g.f75772d.setOnClickListener(new b(this));
        ShortTVHeaderViewAdapter shortTVHeaderViewAdapter = new ShortTVHeaderViewAdapter(this.f66503i);
        shortTVHeaderViewAdapter.w1(new c(this));
        this.f66502h = shortTVHeaderViewAdapter;
        RecyclerView recyclerView = this.f66501g.f75770b;
        recyclerView.setLayoutManager(new NpaLinearLayoutManager(recyclerView.getContext(), 0, false));
        recyclerView.addItemDecoration(new b(this));
        recyclerView.setAdapter(this.f66502h);
        bt.b bVar = this.f66503i;
        Intrinsics.e(bVar);
        recyclerView.addOnScrollListener(bVar);
    }

    /* access modifiers changed from: private */
    public static final void d(ShortTVDiscoverHeaderView shortTVDiscoverHeaderView, View view) {
        a.C0299a.g(lg.a.f27369a, "Click view all", false, 2, (Object) null);
        String deepLink = shortTVDiscoverHeaderView.f66496b.getDeepLink();
        if (deepLink == null) {
            PlayListItem playListData = shortTVDiscoverHeaderView.f66496b.getPlayListData();
            if (playListData != null) {
                deepLink = playListData.getDeepLink();
            } else {
                deepLink = null;
            }
        }
        if (deepLink != null) {
            ht.b.d(deepLink, (String) null, 1, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public static final void e(ShortTVDiscoverHeaderView shortTVDiscoverHeaderView, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, "<unused var>");
        Object item = baseQuickAdapter.getItem(i11);
        if (item instanceof Subject) {
            Subject subject = (Subject) item;
            shortTVDiscoverHeaderView.f66504j.b("minitv_explore", subject, i11, shortTVDiscoverHeaderView.getItemOptType());
            shortTVDiscoverHeaderView.g(subject);
        }
    }

    private final void f() {
        this.f66501g.f75771c.setText(this.f66496b.getTitle());
        updateData(this.f66496b);
    }

    private final void g(Subject subject) {
        Context context = getContext();
        if (context != null) {
            String itemOptType = getItemOptType();
            if (Intrinsics.c(itemOptType, "new_release") || Intrinsics.c(itemOptType, "playlist")) {
                qt.a.b(qt.a.f76776a, (FragmentActivity) context, "minitv_explore", subject.getOps(), "download_subject", false, subject, (String) null, (Boolean) null, PsExtractor.AUDIO_STREAM, (Object) null);
                return;
            }
            String subjectId = subject.getSubjectId();
            if (subjectId != null) {
                ShortTvListActivity.a.b(ShortTvListActivity.f66199p, context, subjectId, (Integer) null, 0, false, 28, (Object) null);
            }
        }
    }

    /* access modifiers changed from: private */
    public final String getItemOptType() {
        return "playlist";
    }

    public final void clearExposureCache() {
        bt.b bVar = this.f66503i;
        if (bVar != null) {
            bVar.e();
        }
    }

    public final void updateData(OperateItem operateItem) {
        ShortTVHeaderViewAdapter shortTVHeaderViewAdapter;
        Intrinsics.h(operateItem, WebConstants.FIELD_ITEM);
        List<AppointSubject> subjects = operateItem.getSubjects();
        if (!(subjects == null || (shortTVHeaderViewAdapter = this.f66502h) == null)) {
            shortTVHeaderViewAdapter.n1(subjects);
        }
        this.f66501g.f75771c.setText(operateItem.getTitle());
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
}
