package com.transsnet.downloader.fragment.ad;

import android.graphics.Rect;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.lifecycle.v;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.a0;
import com.hisavana.common.bean.TAdNativeInfo;
import com.mbridge.msdk.MBridgeConstans;
import com.transsion.ad.bidding.icon.BiddingIconAdManager;
import com.transsion.ad.bidding.icon.BiddingWrapperIconBean;
import com.transsion.baseui.fragment.LazyFragment;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import py.t;

@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\u0004J\u0017\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0013\u0010\u0004J\u000f\u0010\u0014\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0014\u0010\u0004J\u000f\u0010\u0015\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0015\u0010\u0004J\u000f\u0010\u0016\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0016\u0010\u0004J\u000f\u0010\u0017\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0017\u0010\u0004J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001b\u0010\u0004J\r\u0010\u001c\u001a\u00020\u0005¢\u0006\u0004\b\u001c\u0010\u0004R\u0016\u0010 \u001a\u00020\u001d8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020\"0!8\u0002X\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010)\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010-\u001a\u00020*8\u0002X\u0004¢\u0006\u0006\n\u0004\b+\u0010,¨\u0006."}, d2 = {"Lcom/transsnet/downloader/fragment/ad/AppDownloadAdFragment;", "Lcom/transsion/baseui/fragment/LazyFragment;", "Lpy/t;", "<init>", "()V", "", "q0", "onDestroy", "Landroid/view/LayoutInflater;", "inflater", "p0", "(Landroid/view/LayoutInflater;)Lpy/t;", "", "isAudioShowNoNetworkLayout", "()Z", "isMonitorNetworkState", "", "getPageStateLayoutTitle", "()Ljava/lang/String;", "initViewData", "initViewModel", "initListener", "retryLoadData", "lazyLoadData", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "loadDefaultData", "o0", "Lcom/transsion/ad/bidding/icon/BiddingIconAdManager;", "a", "Lcom/transsion/ad/bidding/icon/BiddingIconAdManager;", "adManager", "", "Lcom/transsion/ad/bidding/icon/BiddingWrapperIconBean;", "b", "Ljava/util/List;", "iconList", "Lcom/transsnet/downloader/fragment/ad/a;", "c", "Lcom/transsnet/downloader/fragment/ad/a;", "mAppDownloadAdapter", "Ldi/a;", "d", "Ldi/a;", "listener", "Downloader_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class AppDownloadAdFragment extends LazyFragment<t> {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public BiddingIconAdManager f71193a = new BiddingIconAdManager();
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final List f71194b = new ArrayList();
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public a f71195c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public final di.a f71196d = new b(this);

    /* compiled from: source */
    public static final class a extends RecyclerView.l {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ boolean f71197a;

        a(boolean z10) {
            this.f71197a = z10;
        }

        public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.y yVar) {
            Intrinsics.h(rect, "outRect");
            Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            Intrinsics.h(recyclerView, "parent");
            Intrinsics.h(yVar, "state");
            super.getItemOffsets(rect, view, recyclerView, yVar);
            int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
            RecyclerView.Adapter adapter = recyclerView.getAdapter();
            if (adapter != null) {
                boolean z10 = this.f71197a;
                if (childAdapterPosition == 0) {
                    if (z10) {
                        rect.right = a0.a(12.0f);
                        rect.left = a0.a(8.0f);
                    } else {
                        rect.left = a0.a(12.0f);
                        rect.right = a0.a(8.0f);
                    }
                    rect.bottom = a0.a(12.0f);
                } else if (childAdapterPosition == adapter.getItemCount() - 1) {
                    if (z10) {
                        rect.left = a0.a(12.0f);
                    } else {
                        rect.right = a0.a(12.0f);
                    }
                    rect.bottom = a0.a(12.0f);
                } else {
                    if (z10) {
                        rect.left = a0.a(8.0f);
                    } else {
                        rect.right = a0.a(8.0f);
                    }
                    rect.bottom = a0.a(12.0f);
                }
            }
        }
    }

    /* compiled from: source */
    public static final class b extends di.a {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ AppDownloadAdFragment f71198d;

        b(AppDownloadAdFragment appDownloadAdFragment) {
            this.f71198d = appDownloadAdFragment;
        }

        public void w(List list) {
            FrameLayout frameLayout;
            AppCompatTextView appCompatTextView;
            super.w(list);
            this.f71198d.f71194b.clear();
            if (list != null && (!list.isEmpty())) {
                this.f71198d.f71194b.addAll(list);
            }
            a n02 = this.f71198d.f71195c;
            if (n02 != null) {
                n02.n1(this.f71198d.f71194b);
            }
            t tVar = (t) this.f71198d.getMViewBinding();
            int i11 = 8;
            if (!(tVar == null || (appCompatTextView = tVar.f76638e) == null)) {
                AppDownloadAdFragment appDownloadAdFragment = this.f71198d;
                if (!appDownloadAdFragment.f71194b.isEmpty()) {
                    appCompatTextView.setVisibility(0);
                    appCompatTextView.setText(String.valueOf(appDownloadAdFragment.f71194b.size()));
                } else {
                    appCompatTextView.setVisibility(8);
                }
            }
            t tVar2 = (t) this.f71198d.getMViewBinding();
            if (tVar2 != null && (frameLayout = tVar2.f76636c) != null) {
                if (!this.f71198d.f71194b.isEmpty()) {
                    i11 = 0;
                }
                frameLayout.setVisibility(i11);
            }
        }
    }

    private final void q0() {
        RecyclerView recyclerView;
        t tVar = (t) getMViewBinding();
        if (tVar != null && (recyclerView = tVar.f76635b) != null) {
            a aVar = new a(this.f71193a);
            this.f71195c = aVar;
            recyclerView.setAdapter(aVar);
            boolean z10 = false;
            recyclerView.setLayoutManager(new LinearLayoutManager(getActivity(), 0, false));
            if (TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1) {
                z10 = true;
            }
            recyclerView.addItemDecoration(new a(z10));
        }
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initViewData() {
        q0();
    }

    public boolean isAudioShowNoNetworkLayout() {
        return false;
    }

    public boolean isMonitorNetworkState() {
        return false;
    }

    public void loadDefaultData() {
        super.loadDefaultData();
        t1 unused = k.d(v.a(this), (CoroutineContext) null, (CoroutineStart) null, new AppDownloadAdFragment$loadDefaultData$1(this, (Continuation<? super AppDownloadAdFragment$loadDefaultData$1>) null), 3, (Object) null);
    }

    public hj.b newLogViewConfig() {
        return new hj.b("AppDownloadAdFragment", false, 2, (DefaultConstructorMarker) null);
    }

    public final void o0() {
        if (this.f71194b.isEmpty()) {
            loadDefaultData();
        }
    }

    public void onDestroy() {
        List<Object> data;
        TAdNativeInfo nativeInfo;
        super.onDestroy();
        this.f71193a.I();
        a aVar = this.f71195c;
        if (aVar != null && (data = aVar.getData()) != null) {
            Iterator it = data.iterator();
            while (it.hasNext()) {
                BiddingWrapperIconBean biddingWrapperIconBean = (BiddingWrapperIconBean) it.next();
                if (biddingWrapperIconBean.getType() == 2 && (nativeInfo = biddingWrapperIconBean.getNativeInfo()) != null) {
                    nativeInfo.release();
                }
            }
        }
    }

    /* renamed from: p0 */
    public t getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        t c11 = t.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public void initListener() {
    }

    public void initViewModel() {
    }

    public void lazyLoadData() {
    }

    public void retryLoadData() {
    }
}
