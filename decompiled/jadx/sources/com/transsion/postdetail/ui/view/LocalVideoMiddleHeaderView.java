package com.transsion.postdetail.ui.view;

import android.content.Context;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.b0;
import androidx.lifecycle.v0;
import androidx.lifecycle.y0;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.y;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.android.material.imageview.ShapeableImageView;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mbridge.msdk.MBridgeConstans;
import com.noober.background.view.BLLinearLayout;
import com.noober.background.view.BLTextView;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.view.layoutmanager.NpaLinearLayoutManager;
import com.transsion.ad.strategy.d;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.db.download.VipInfo;
import com.transsion.baseui.R$drawable;
import com.transsion.memberapi.IMemberApi;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.postdetail.R$layout;
import com.transsion.postdetail.viewmodel.LocalVideoDetailViewModel;
import com.transsion.wrapperad.view.cardpage.NativeCardPageAdHelper;
import com.transsion.wrapperad.view.cardpage.NativeCardPageView;
import com.transsnet.downloader.DownloadManagerApi;
import ej.f;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import so.c0;
import zm.e;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u001b\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0005\u0010\tB#\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0005\u0010\fJ\u0017\u0010\u000f\u001a\n \u000e*\u0004\u0018\u00010\r0\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0015\u0010\u0013J\u000f\u0010\u0016\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0016\u0010\u0013J\u001f\u0010\u001a\u001a\u00020\u00112\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u0018H\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\nH\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\u00112\b\u0010$\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b%\u0010!J)\u0010*\u001a\u00020\u00112\b\u0010$\u001a\u0004\u0018\u00010\u00182\b\u0010'\u001a\u0004\u0018\u00010&2\u0006\u0010)\u001a\u00020(¢\u0006\u0004\b*\u0010+J#\u0010.\u001a\u00020\u00112\u0014\u0010-\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0018\u0012\u0004\u0012\u00020\u00110,¢\u0006\u0004\b.\u0010/J\u001b\u00101\u001a\u00020\u00112\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u001100¢\u0006\u0004\b1\u00102J\u0017\u00104\u001a\u0004\u0018\u00010\u00182\u0006\u00103\u001a\u00020\r¢\u0006\u0004\b4\u00105J\r\u00106\u001a\u00020\u0011¢\u0006\u0004\b6\u0010\u0013J\u000f\u00107\u001a\u00020\u0011H\u0016¢\u0006\u0004\b7\u0010\u0013J\r\u00108\u001a\u00020\u0011¢\u0006\u0004\b8\u0010\u0013R\u0014\u0010<\u001a\u0002098\u0002X\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010?\u001a\u00020\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u001b\u0010E\u001a\u00020@8BX\u0002¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010DR\u0018\u0010I\u001a\u0004\u0018\u00010F8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bG\u0010HR&\u0010L\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0018\u0012\u0004\u0012\u00020\u0011\u0018\u00010,8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u001e\u0010O\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u0001008\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u0018\u0010R\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u0016\u0010T\u001a\u00020\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bS\u0010>R\u001b\u0010Y\u001a\u00020U8BX\u0002¢\u0006\f\n\u0004\bV\u0010B\u001a\u0004\bW\u0010XR\u0018\u0010]\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b[\u0010\\R\u001a\u0010a\u001a\u00020\n8\u0006XD¢\u0006\f\n\u0004\b^\u0010>\u001a\u0004\b_\u0010`R\u001a\u0010d\u001a\u00020\n8\u0006XD¢\u0006\f\n\u0004\bb\u0010>\u001a\u0004\bc\u0010`R\u001a\u0010g\u001a\u00020\n8\u0006XD¢\u0006\f\n\u0004\be\u0010>\u001a\u0004\bf\u0010`¨\u0006h"}, d2 = {"Lcom/transsion/postdetail/ui/view/LocalVideoMiddleHeaderView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lzm/e;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "kotlin.jvm.PlatformType", "getClassTag", "()Ljava/lang/String;", "", "z", "()V", "r", "y", "w", "", "Lcom/transsion/baselib/db/download/DownloadBean;", "list", "H", "(Ljava/util/List;)V", "bean", "position", "E", "(Lcom/transsion/baselib/db/download/DownloadBean;I)V", "F", "(Lcom/transsion/baselib/db/download/DownloadBean;)V", "G", "(I)V", "downloadBean", "updateDownloadBean", "Lcom/transsion/wrapperad/view/cardpage/NativeCardPageView;", "nativeSlideshowView", "Landroidx/lifecycle/LifecycleCoroutineScope;", "scope", "init", "(Lcom/transsion/baselib/db/download/DownloadBean;Lcom/transsion/wrapperad/view/cardpage/NativeCardPageView;Landroidx/lifecycle/LifecycleCoroutineScope;)V", "Lkotlin/Function1;", "callback", "setItemClickCallback", "(Lkotlin/jvm/functions/Function1;)V", "Lkotlin/Function0;", "setAllListClickCallback", "(Lkotlin/jvm/functions/Function0;)V", "resourceId", "getDownloadBean", "(Ljava/lang/String;)Lcom/transsion/baselib/db/download/DownloadBean;", "destroy", "onMemberStateChange", "destroyAdHelper", "Lso/c0;", "a", "Lso/c0;", "viewBinding", "b", "I", "scrollOffset", "Lcom/transsion/postdetail/viewmodel/LocalVideoDetailViewModel;", "c", "Lkotlin/Lazy;", "getViewModel", "()Lcom/transsion/postdetail/viewmodel/LocalVideoDetailViewModel;", "viewModel", "Lcom/transsion/postdetail/ui/adapter/c;", "d", "Lcom/transsion/postdetail/ui/adapter/c;", "seriesAdapter", "e", "Lkotlin/jvm/functions/Function1;", "itemClickCallback", "f", "Lkotlin/jvm/functions/Function0;", "showAllCallback", "g", "Lcom/transsion/baselib/db/download/DownloadBean;", "mDownloadBean", "h", "refreshTime", "Landroid/os/Handler;", "i", "getMHandler", "()Landroid/os/Handler;", "mHandler", "Lcom/transsion/wrapperad/view/cardpage/NativeCardPageAdHelper;", "j", "Lcom/transsion/wrapperad/view/cardpage/NativeCardPageAdHelper;", "adHelper", "k", "getMaxStep", "()I", "maxStep", "l", "getStep", "step", "m", "getDefault", "default", "PostDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class LocalVideoMiddleHeaderView extends ConstraintLayout implements e {

    /* renamed from: a  reason: collision with root package name */
    private final c0 f58827a;

    /* renamed from: b  reason: collision with root package name */
    private final int f58828b;

    /* renamed from: c  reason: collision with root package name */
    private final Lazy f58829c;

    /* renamed from: d  reason: collision with root package name */
    private com.transsion.postdetail.ui.adapter.c f58830d;

    /* renamed from: e  reason: collision with root package name */
    private Function1 f58831e;

    /* renamed from: f  reason: collision with root package name */
    private Function0 f58832f;

    /* renamed from: g  reason: collision with root package name */
    private DownloadBean f58833g;

    /* renamed from: h  reason: collision with root package name */
    private int f58834h;

    /* renamed from: i  reason: collision with root package name */
    private final Lazy f58835i;

    /* renamed from: j  reason: collision with root package name */
    private NativeCardPageAdHelper f58836j;

    /* renamed from: k  reason: collision with root package name */
    private final int f58837k;

    /* renamed from: l  reason: collision with root package name */
    private final int f58838l;

    /* renamed from: m  reason: collision with root package name */
    private final int f58839m;

    /* compiled from: source */
    public static final class a extends DiffUtil.e {
        a() {
        }

        /* renamed from: a */
        public boolean areContentsTheSame(DownloadBean downloadBean, DownloadBean downloadBean2) {
            Intrinsics.h(downloadBean, "oldItem");
            Intrinsics.h(downloadBean2, "newItem");
            if (!Intrinsics.c(downloadBean.getResourceId(), downloadBean2.getResourceId()) || downloadBean.getStatus() != downloadBean2.getStatus() || downloadBean.getProgress() != downloadBean2.getProgress() || !Intrinsics.c(downloadBean.getUpdateTimeStamp(), downloadBean2.getUpdateTimeStamp())) {
                return false;
            }
            return true;
        }

        /* renamed from: b */
        public boolean areItemsTheSame(DownloadBean downloadBean, DownloadBean downloadBean2) {
            Intrinsics.h(downloadBean, "oldItem");
            Intrinsics.h(downloadBean2, "newItem");
            return Intrinsics.c(downloadBean.getResourceId(), downloadBean2.getResourceId());
        }
    }

    /* compiled from: source */
    public static final class b extends RecyclerView.l {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f58840a;

        b(int i11) {
            this.f58840a = i11;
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
                if (jg.c.f()) {
                    rect.right = 0;
                    rect.left = this.f58840a;
                    return;
                }
                rect.left = 0;
                rect.right = this.f58840a;
            } else if (childAdapterPosition != adapter.getItemCount() - 1) {
                int i11 = this.f58840a;
                rect.right = i11;
                rect.left = i11;
            } else if (jg.c.f()) {
                int i12 = this.f58840a;
                rect.right = i12;
                rect.left = i12 * 3;
            } else {
                int i13 = this.f58840a;
                rect.left = i13;
                rect.right = i13 * 3;
            }
        }
    }

    /* compiled from: source */
    static final class c implements androidx.lifecycle.c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f58841a;

        c(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f58841a = function1;
        }

        public final Function a() {
            return this.f58841a;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof androidx.lifecycle.c0) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.c(a(), ((FunctionAdapter) obj).a());
        }

        public final int hashCode() {
            return a().hashCode();
        }

        public final /* synthetic */ void onChanged(Object obj) {
            this.f58841a.invoke(obj);
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public LocalVideoMiddleHeaderView(Context context) {
        this(context, (AttributeSet) null);
        Intrinsics.h(context, "context");
    }

    /* access modifiers changed from: private */
    public static final Unit A(LocalVideoMiddleHeaderView localVideoMiddleHeaderView, List list) {
        String str;
        localVideoMiddleHeaderView.H(list);
        Collection collection = list;
        if (collection == null || collection.isEmpty()) {
            AppCompatTextView appCompatTextView = localVideoMiddleHeaderView.f58827a.f63299i;
            Intrinsics.g(appCompatTextView, "tvEpTitle");
            jg.c.g(appCompatTextView);
            RecyclerView recyclerView = localVideoMiddleHeaderView.f58827a.f63298h;
            Intrinsics.g(recyclerView, "recyclerViewEp");
            jg.c.g(recyclerView);
            AppCompatTextView appCompatTextView2 = localVideoMiddleHeaderView.f58827a.f63294d;
            Intrinsics.g(appCompatTextView2, "innerTvName");
            jg.c.g(appCompatTextView2);
            AppCompatTextView appCompatTextView3 = localVideoMiddleHeaderView.f58827a.f63293c;
            Intrinsics.g(appCompatTextView3, "innerTvInfo");
            jg.c.g(appCompatTextView3);
            AppCompatImageView appCompatImageView = localVideoMiddleHeaderView.f58827a.f63292b;
            Intrinsics.g(appCompatImageView, "innerIcon");
            jg.c.g(appCompatImageView);
            return Unit.f74408a;
        }
        DownloadBean downloadBean = localVideoMiddleHeaderView.f58833g;
        String str2 = null;
        if (downloadBean != null) {
            str = downloadBean.getUploadBy();
        } else {
            str = null;
        }
        if (str == null || str.length() == 0) {
            AppCompatTextView appCompatTextView4 = localVideoMiddleHeaderView.f58827a.f63294d;
            Intrinsics.g(appCompatTextView4, "innerTvName");
            jg.c.g(appCompatTextView4);
            AppCompatTextView appCompatTextView5 = localVideoMiddleHeaderView.f58827a.f63293c;
            Intrinsics.g(appCompatTextView5, "innerTvInfo");
            jg.c.g(appCompatTextView5);
        } else {
            AppCompatTextView appCompatTextView6 = localVideoMiddleHeaderView.f58827a.f63294d;
            Intrinsics.g(appCompatTextView6, "innerTvName");
            jg.c.k(appCompatTextView6);
            AppCompatTextView appCompatTextView7 = localVideoMiddleHeaderView.f58827a.f63293c;
            Intrinsics.g(appCompatTextView7, "innerTvInfo");
            jg.c.k(appCompatTextView7);
            AppCompatTextView appCompatTextView8 = localVideoMiddleHeaderView.f58827a.f63294d;
            DownloadBean downloadBean2 = localVideoMiddleHeaderView.f58833g;
            if (downloadBean2 != null) {
                str2 = downloadBean2.getUploadBy();
            }
            appCompatTextView8.setText(str2);
        }
        AppCompatImageView appCompatImageView2 = localVideoMiddleHeaderView.f58827a.f63292b;
        Intrinsics.g(appCompatImageView2, "innerIcon");
        jg.c.k(appCompatImageView2);
        AppCompatTextView appCompatTextView9 = localVideoMiddleHeaderView.f58827a.f63299i;
        Intrinsics.g(appCompatTextView9, "tvEpTitle");
        jg.c.k(appCompatTextView9);
        RecyclerView recyclerView2 = localVideoMiddleHeaderView.f58827a.f63298h;
        Intrinsics.g(recyclerView2, "recyclerViewEp");
        jg.c.k(recyclerView2);
        if (list.size() > 3) {
            BLTextView bLTextView = localVideoMiddleHeaderView.f58827a.f63300j;
            Intrinsics.g(bLTextView, "tvMore");
            jg.c.k(bLTextView);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit B(LocalVideoMiddleHeaderView localVideoMiddleHeaderView, DownloadBean downloadBean) {
        com.transsion.postdetail.ui.adapter.c cVar;
        List<Object> data;
        List<Object> data2;
        String str;
        int i11 = 0;
        if (downloadBean != null) {
            downloadBean.setPlaying(false);
        }
        com.transsion.postdetail.ui.adapter.c cVar2 = localVideoMiddleHeaderView.f58830d;
        int i12 = -1;
        if (cVar2 != null && (data2 = cVar2.getData()) != null) {
            Iterator<Object> it = data2.iterator();
            int i13 = 0;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                String resourceId = ((DownloadBean) it.next()).getResourceId();
                if (downloadBean != null) {
                    str = downloadBean.getResourceId();
                } else {
                    str = null;
                }
                if (Intrinsics.c(resourceId, str)) {
                    i12 = i13;
                    break;
                }
                i13++;
            }
        }
        if (i12 >= 0) {
            com.transsion.postdetail.ui.adapter.c cVar3 = localVideoMiddleHeaderView.f58830d;
            if (!(cVar3 == null || (data = cVar3.getData()) == null)) {
                i11 = data.size();
            }
            if (i12 < i11 && (cVar = localVideoMiddleHeaderView.f58830d) != null) {
                cVar.notifyItemChanged(i12, Boolean.FALSE);
            }
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit C(LocalVideoMiddleHeaderView localVideoMiddleHeaderView, DownloadBean downloadBean) {
        com.transsion.postdetail.ui.adapter.c cVar;
        List<Object> data;
        List<Object> data2;
        String str;
        if (downloadBean != null) {
            downloadBean.setPlaying(true);
        }
        com.transsion.postdetail.ui.adapter.c cVar2 = localVideoMiddleHeaderView.f58830d;
        int i11 = -1;
        int i12 = 0;
        if (cVar2 != null && (data2 = cVar2.getData()) != null) {
            Iterator<Object> it = data2.iterator();
            int i13 = 0;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                String resourceId = ((DownloadBean) it.next()).getResourceId();
                if (downloadBean != null) {
                    str = downloadBean.getResourceId();
                } else {
                    str = null;
                }
                if (Intrinsics.c(resourceId, str)) {
                    i11 = i13;
                    break;
                }
                i13++;
            }
        }
        if (i11 >= 0) {
            com.transsion.postdetail.ui.adapter.c cVar3 = localVideoMiddleHeaderView.f58830d;
            if (!(cVar3 == null || (data = cVar3.getData()) == null)) {
                i12 = data.size();
            }
            if (i11 < i12 && (cVar = localVideoMiddleHeaderView.f58830d) != null) {
                cVar.notifyItemChanged(i11, Boolean.TRUE);
            }
        }
        Intrinsics.e(downloadBean);
        localVideoMiddleHeaderView.F(downloadBean);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Handler D() {
        return new Handler(Looper.getMainLooper());
    }

    private final void E(DownloadBean downloadBean, int i11) {
        Function1 function1 = this.f58831e;
        if (function1 != null) {
            function1.invoke(downloadBean);
        }
    }

    private final void F(DownloadBean downloadBean) {
        List<Object> data;
        List<Object> data2;
        com.transsion.postdetail.ui.adapter.c cVar = this.f58830d;
        int i11 = -1;
        int i12 = 0;
        if (cVar != null && (data2 = cVar.getData()) != null) {
            Iterator<Object> it = data2.iterator();
            int i13 = 0;
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (Intrinsics.c(((DownloadBean) it.next()).getResourceId(), downloadBean.getResourceId())) {
                    i11 = i13;
                    break;
                } else {
                    i13++;
                }
            }
        }
        if (i11 > 0) {
            com.transsion.postdetail.ui.adapter.c cVar2 = this.f58830d;
            if (!(cVar2 == null || (data = cVar2.getData()) == null)) {
                i12 = data.size();
            }
            if (i11 < i12) {
                G(i11);
            }
        }
    }

    private final void G(int i11) {
        if (i11 >= 0) {
            try {
                this.f58827a.f63298h.scrollToPosition(i11);
                RecyclerView.m layoutManager = this.f58827a.f63298h.getLayoutManager();
                if (layoutManager instanceof LinearLayoutManager) {
                    LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
                    int i12 = this.f58828b;
                    if (i12 <= 0) {
                        i12 = 0;
                    }
                    linearLayoutManager.scrollToPositionWithOffset(i11, i12);
                }
            } catch (Throwable unused) {
            }
        }
    }

    private final void H(List list) {
        com.transsion.postdetail.ui.adapter.c cVar = this.f58830d;
        if (cVar != null) {
            cVar.n1(list);
        }
        DownloadBean downloadBean = this.f58833g;
        if (downloadBean != null) {
            F(downloadBean);
        }
    }

    /* access modifiers changed from: private */
    public static final LocalVideoDetailViewModel I(LocalVideoMiddleHeaderView localVideoMiddleHeaderView) {
        Context context = localVideoMiddleHeaderView.getContext();
        Intrinsics.f(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        return (LocalVideoDetailViewModel) new v0((y0) (FragmentActivity) context, (v0.c) new v0.d()).a(LocalVideoDetailViewModel.class);
    }

    private final String getClassTag() {
        return LocalVideoMiddleHeaderView.class.getSimpleName();
    }

    private final Handler getMHandler() {
        return (Handler) this.f58835i.getValue();
    }

    private final LocalVideoDetailViewModel getViewModel() {
        return (LocalVideoDetailViewModel) this.f58829c.getValue();
    }

    private final void r() {
        this.f58827a.f63300j.setOnClickListener(new z(this));
        this.f58827a.f63296f.setOnClickListener(new a0(this));
        this.f58827a.f63297g.setOnClickListener(new b0(this));
        this.f58827a.f63292b.setOnClickListener(new c0(this));
    }

    /* access modifiers changed from: private */
    public static final void s(LocalVideoMiddleHeaderView localVideoMiddleHeaderView, View view) {
        int i11;
        String str;
        Navigator c11 = TheRouter.c("/movie/detail");
        DownloadBean downloadBean = localVideoMiddleHeaderView.f58833g;
        if (downloadBean != null) {
            i11 = downloadBean.getSubjectType();
        } else {
            i11 = SubjectType.MOVIE.getValue();
        }
        Navigator F = c11.F("subject_type", i11);
        DownloadBean downloadBean2 = localVideoMiddleHeaderView.f58833g;
        if (downloadBean2 != null) {
            str = downloadBean2.getSubjectId();
        } else {
            str = null;
        }
        Navigator.x(F.K("id", str).z("autoPlay", true), localVideoMiddleHeaderView.getContext(), (bg.c) null, 2, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final void t(LocalVideoMiddleHeaderView localVideoMiddleHeaderView, View view) {
        Subject subject;
        String str;
        String str2;
        int i11;
        LocalVideoMiddleHeaderView localVideoMiddleHeaderView2 = localVideoMiddleHeaderView;
        DownloadBean downloadBean = localVideoMiddleHeaderView2.f58833g;
        if (downloadBean != null) {
            DownloadManagerApi a11 = DownloadManagerApi.f2153j.a();
            Context context = localVideoMiddleHeaderView.getContext();
            Intrinsics.f(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            FragmentActivity fragmentActivity = (FragmentActivity) context;
            Subject subject2 = (Subject) localVideoMiddleHeaderView.getViewModel().g().f();
            if (subject2 == null) {
                subject = xn.a.a(downloadBean);
            } else {
                subject = subject2;
            }
            DownloadBean downloadBean2 = localVideoMiddleHeaderView2.f58833g;
            if (downloadBean2 != null) {
                str = downloadBean2.getOps();
            } else {
                str = null;
            }
            String str3 = str;
            DownloadBean downloadBean3 = localVideoMiddleHeaderView2.f58833g;
            if (downloadBean3 == null || (str2 = downloadBean3.getSourceUrl()) == null) {
                str2 = "";
            }
            String str4 = str2;
            DownloadBean downloadBean4 = (DownloadBean) localVideoMiddleHeaderView.getViewModel().e().f();
            if (downloadBean4 != null) {
                i11 = downloadBean4.getSe();
            } else {
                i11 = 0;
            }
            DownloadManagerApi.N(a11, fragmentActivity, subject, "local_video_detail_middle", (String) null, str3, str4, (String) null, (String) null, (String) null, false, i11, false, 968, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public static final void u(LocalVideoMiddleHeaderView localVideoMiddleHeaderView, View view) {
        String str;
        Navigator K = TheRouter.c("/profile/user_center_labels_feedback").K("feedback_from_page", "SUBJECT_PLAY");
        DownloadBean downloadBean = localVideoMiddleHeaderView.f58833g;
        if (downloadBean != null) {
            str = downloadBean.getSubjectId();
        } else {
            str = null;
        }
        Navigator.x(K.K("subject_id", str), localVideoMiddleHeaderView.getContext(), (bg.c) null, 2, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final void v(LocalVideoMiddleHeaderView localVideoMiddleHeaderView, View view) {
        Function0 function0 = localVideoMiddleHeaderView.f58832f;
        if (function0 != null) {
            function0.invoke();
        }
    }

    private final void w() {
        com.transsion.postdetail.ui.adapter.c cVar = new com.transsion.postdetail.ui.adapter.c(new ArrayList(), false, 2, (DefaultConstructorMarker) null);
        cVar.w1(new d0(this));
        cVar.R0(new a());
        this.f58830d = cVar;
        RecyclerView recyclerView = this.f58827a.f63298h;
        int b11 = dk.a.b(4);
        recyclerView.setLayoutManager(new NpaLinearLayoutManager(recyclerView.getContext(), 0, false));
        recyclerView.setAdapter(this.f58830d);
        recyclerView.addItemDecoration(new b(b11));
    }

    /* access modifiers changed from: private */
    public static final void x(LocalVideoMiddleHeaderView localVideoMiddleHeaderView, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        if (!com.transsion.baseui.util.c.f52699a.a(view.getId(), 2000) && !baseQuickAdapter.getData().isEmpty()) {
            Object obj = baseQuickAdapter.getData().get(i11);
            Intrinsics.f(obj, "null cannot be cast to non-null type com.transsion.baselib.db.download.DownloadBean");
            localVideoMiddleHeaderView.E((DownloadBean) obj, i11);
        }
    }

    private final void y() {
        String cover;
        String str;
        setPadding(0, 0, 0, dk.a.b(16));
        DownloadBean downloadBean = this.f58833g;
        if (downloadBean == null || !downloadBean.isInnerSubjectRes()) {
            BLLinearLayout bLLinearLayout = this.f58827a.f63296f;
            Intrinsics.g(bLLinearLayout, "llDetail");
            jg.c.g(bLLinearLayout);
            BLLinearLayout bLLinearLayout2 = this.f58827a.f63297g;
            Intrinsics.g(bLLinearLayout2, "llDownload");
            jg.c.g(bLLinearLayout2);
        } else {
            DownloadBean downloadBean2 = this.f58833g;
            if (!(downloadBean2 == null || (cover = downloadBean2.getCover()) == null || Intrinsics.c(this.f58827a.f63295e.getTag(), cover))) {
                this.f58827a.f63295e.setTag(cover);
                f.a aVar = f.f61182a;
                Context context = getContext();
                Intrinsics.g(context, "getContext(...)");
                f.b g11 = aVar.m(context).g(cover);
                DownloadBean downloadBean3 = this.f58833g;
                if (downloadBean3 == null || (str = downloadBean3.getThumbnail()) == null) {
                    str = "";
                }
                f.b l11 = g11.l(str);
                ShapeableImageView shapeableImageView = this.f58827a.f63295e;
                Intrinsics.g(shapeableImageView, "ivCover");
                l11.d(shapeableImageView);
            }
        }
        DownloadBean downloadBean4 = this.f58833g;
        if (downloadBean4 == null || !downloadBean4.isSeries()) {
            AppCompatTextView appCompatTextView = this.f58827a.f63299i;
            Intrinsics.g(appCompatTextView, "tvEpTitle");
            jg.c.g(appCompatTextView);
            RecyclerView recyclerView = this.f58827a.f63298h;
            Intrinsics.g(recyclerView, "recyclerViewEp");
            jg.c.g(recyclerView);
            AppCompatTextView appCompatTextView2 = this.f58827a.f63294d;
            Intrinsics.g(appCompatTextView2, "innerTvName");
            jg.c.g(appCompatTextView2);
            AppCompatTextView appCompatTextView3 = this.f58827a.f63293c;
            Intrinsics.g(appCompatTextView3, "innerTvInfo");
            jg.c.g(appCompatTextView3);
            AppCompatImageView appCompatImageView = this.f58827a.f63292b;
            Intrinsics.g(appCompatImageView, "innerIcon");
            jg.c.g(appCompatImageView);
        }
        w();
    }

    private final void z() {
        b0 i11 = getViewModel().i();
        Context context = getContext();
        Intrinsics.f(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        i11.j((FragmentActivity) context, new c(new w(this)));
        b0 f11 = getViewModel().f();
        Context context2 = getContext();
        Intrinsics.f(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        f11.j((FragmentActivity) context2, new c(new x(this)));
        b0 e11 = getViewModel().e();
        Context context3 = getContext();
        Intrinsics.f(context3, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        e11.j((FragmentActivity) context3, new c(new y(this)));
    }

    public final void destroy() {
        getMHandler().removeCallbacksAndMessages((Object) null);
        destroyAdHelper();
        IMemberApi iMemberApi = (IMemberApi) TheRouter.d(IMemberApi.class, new Object[0]);
        if (iMemberApi != null) {
            iMemberApi.t(this);
        }
    }

    public final void destroyAdHelper() {
        NativeCardPageAdHelper nativeCardPageAdHelper = this.f58836j;
        if (nativeCardPageAdHelper != null) {
            nativeCardPageAdHelper.x();
        }
        this.f58836j = null;
    }

    public final int getDefault() {
        return this.f58839m;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v0, resolved type: com.transsion.baselib.db.download.DownloadBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v1, resolved type: com.transsion.baselib.db.download.DownloadBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v1, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v0, resolved type: com.transsion.baselib.db.download.DownloadBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v3, resolved type: com.transsion.baselib.db.download.DownloadBean} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.transsion.baselib.db.download.DownloadBean getDownloadBean(java.lang.String r5) {
        /*
            r4 = this;
            java.lang.String r0 = "resourceId"
            kotlin.jvm.internal.Intrinsics.h(r5, r0)
            com.transsion.postdetail.ui.adapter.c r0 = r4.f58830d
            r1 = 0
            if (r0 == 0) goto L_0x0030
            java.util.List r0 = r0.getData()
            if (r0 == 0) goto L_0x0030
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        L_0x0016:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x002e
            java.lang.Object r2 = r0.next()
            r3 = r2
            com.transsion.baselib.db.download.DownloadBean r3 = (com.transsion.baselib.db.download.DownloadBean) r3
            java.lang.String r3 = r3.getResourceId()
            boolean r3 = kotlin.jvm.internal.Intrinsics.c(r3, r5)
            if (r3 == 0) goto L_0x0016
            r1 = r2
        L_0x002e:
            com.transsion.baselib.db.download.DownloadBean r1 = (com.transsion.baselib.db.download.DownloadBean) r1
        L_0x0030:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.postdetail.ui.view.LocalVideoMiddleHeaderView.getDownloadBean(java.lang.String):com.transsion.baselib.db.download.DownloadBean");
    }

    public final int getMaxStep() {
        return this.f58837k;
    }

    public final int getStep() {
        return this.f58838l;
    }

    public final void init(DownloadBean downloadBean, NativeCardPageView nativeCardPageView, LifecycleCoroutineScope lifecycleCoroutineScope) {
        VipInfo vipInfo;
        Integer requireMemberType;
        NativeCardPageAdHelper G;
        String str;
        Intrinsics.h(lifecycleCoroutineScope, "scope");
        this.f58833g = downloadBean;
        NativeCardPageAdHelper nativeCardPageAdHelper = new NativeCardPageAdHelper(lifecycleCoroutineScope);
        this.f58836j = nativeCardPageAdHelper;
        if (!(nativeCardPageView == null || (G = nativeCardPageAdHelper.G("MediaPlayerMidDescScene")) == null)) {
            d dVar = d.f51589a;
            DownloadBean downloadBean2 = this.f58833g;
            if (downloadBean2 != null) {
                str = downloadBean2.getGenre();
            } else {
                str = null;
            }
            NativeCardPageAdHelper F = G.F(dVar.a(str));
            if (F != null) {
                F.u(nativeCardPageView);
            }
        }
        y();
        z();
        r();
        if (downloadBean != null && (vipInfo = downloadBean.getVipInfo()) != null && (requireMemberType = vipInfo.getRequireMemberType()) != null && requireMemberType.intValue() == 1) {
            this.f58827a.f63297g.setBackgroundResource(R$drawable.p_v2_bg_info_icon);
        }
    }

    public void onMemberStateChange() {
        IMemberApi iMemberApi = (IMemberApi) TheRouter.d(IMemberApi.class, new Object[0]);
        if (iMemberApi != null && iMemberApi.g()) {
            destroyAdHelper();
        }
    }

    public final void setAllListClickCallback(Function0<Unit> function0) {
        Intrinsics.h(function0, "callback");
        this.f58832f = function0;
    }

    public final void setItemClickCallback(Function1<? super DownloadBean, Unit> function1) {
        Intrinsics.h(function1, "callback");
        this.f58831e = function1;
    }

    public final void updateDownloadBean(DownloadBean downloadBean) {
        this.f58833g = downloadBean;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public LocalVideoMiddleHeaderView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.h(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public LocalVideoMiddleHeaderView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        JsonElement jsonElement;
        Intrinsics.h(context, "context");
        this.f58828b = (y.e() / 2) - a0.a(80.0f);
        this.f58829c = LazyKt.b(new u(this));
        int i12 = 15;
        this.f58834h = 15;
        this.f58835i = LazyKt.b(new v());
        View.inflate(getContext(), R$layout.layout_local_video_middle_header, this);
        c0 a11 = c0.a(this);
        Intrinsics.g(a11, "bind(...)");
        this.f58827a = a11;
        JsonObject b11 = com.transsion.ad.scene.d.f51562a.b("MediaPlayerMidDescScene");
        if (!(b11 == null || (jsonElement = b11.get("refreshTime")) == null)) {
            i12 = jsonElement.getAsInt();
        }
        this.f58834h = i12;
        IMemberApi iMemberApi = (IMemberApi) TheRouter.d(IMemberApi.class, new Object[0]);
        if (iMemberApi != null) {
            iMemberApi.E(this);
        }
        this.f58837k = 128;
        this.f58838l = 2;
        this.f58839m = 1;
    }
}
