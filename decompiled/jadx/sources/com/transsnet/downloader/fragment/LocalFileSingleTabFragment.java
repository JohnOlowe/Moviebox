package com.transsnet.downloader.fragment;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.v;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.mbridge.msdk.MBridgeConstans;
import com.tn.lib.view.TitleLayout;
import com.tn.lib.view.layoutmanager.NpaLinearLayoutManager;
import com.transsnet.downloader.R$id;
import com.transsnet.downloader.R$string;
import com.transsnet.downloader.bean.HistoricalPlayRecordMultipleEntity;
import java.util.Locale;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import py.s;
import r6.f;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0001\u001aB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\u0003J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\nJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0014\u001a\u00020\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0018\u001a\u00020\u00158\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u001b"}, d2 = {"Lcom/transsnet/downloader/fragment/LocalFileSingleTabFragment;", "Lcom/transsnet/downloader/fragment/LocalFileBaseFragment;", "<init>", "()V", "", "receiveArguments", "initViewData", "initViewModel", "", "getEmptyDescText", "()Ljava/lang/String;", "", "T0", "()Z", "getPageName", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "k", "Ljava/lang/String;", "tabName", "", "l", "I", "tabIndex", "m", "a", "Downloader_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Deprecated
/* compiled from: source */
public final class LocalFileSingleTabFragment extends LocalFileBaseFragment {

    /* renamed from: m  reason: collision with root package name */
    public static final a f71147m = new a((DefaultConstructorMarker) null);

    /* renamed from: k  reason: collision with root package name */
    private String f71148k = "";

    /* renamed from: l  reason: collision with root package name */
    private int f71149l;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b extends RecyclerView.l {
        b() {
        }

        public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.y yVar) {
            Intrinsics.h(rect, "outRect");
            Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            Intrinsics.h(recyclerView, "parent");
            Intrinsics.h(yVar, "state");
            super.getItemOffsets(rect, view, recyclerView, yVar);
            int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
            if (recyclerView.getAdapter() != null && childAdapterPosition == 0) {
                rect.top = a0.a(12.0f);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void p1(LocalFileSingleTabFragment localFileSingleTabFragment, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        localFileSingleTabFragment.V0(baseQuickAdapter, view, i11);
    }

    /* access modifiers changed from: private */
    public static final void q1(LocalFileSingleTabFragment localFileSingleTabFragment, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        HistoricalPlayRecordMultipleEntity historicalPlayRecordMultipleEntity;
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        Object obj = baseQuickAdapter.getData().get(i11);
        if (obj instanceof HistoricalPlayRecordMultipleEntity) {
            historicalPlayRecordMultipleEntity = (HistoricalPlayRecordMultipleEntity) obj;
        } else {
            historicalPlayRecordMultipleEntity = null;
        }
        localFileSingleTabFragment.Y0(historicalPlayRecordMultipleEntity, i11, localFileSingleTabFragment.f71149l);
    }

    public boolean T0() {
        return true;
    }

    public String getEmptyDescText() {
        String string = getString(R$string.download_no_local_file_tips_2);
        Intrinsics.g(string, "getString(...)");
        return string;
    }

    public String getPageName() {
        String lowerCase = this.f71148k.toLowerCase(Locale.ROOT);
        Intrinsics.g(lowerCase, "toLowerCase(...)");
        return "file_manager_tab_" + lowerCase;
    }

    public void initViewData() {
        RecyclerView recyclerView;
        f h02;
        TitleLayout titleLayout;
        s sVar = (s) getMViewBinding();
        if (!(sVar == null || (titleLayout = sVar.f76625d) == null)) {
            titleLayout.setVisibility(8);
        }
        com.transsnet.downloader.adapter.a F0 = F0();
        if (!(F0 == null || (h02 = F0.h0()) == null)) {
            h02.z(false);
        }
        s sVar2 = (s) getMViewBinding();
        if (sVar2 != null && (recyclerView = sVar2.f76623b) != null) {
            recyclerView.setLayoutManager(new NpaLinearLayoutManager(requireContext()));
            com.transsnet.downloader.adapter.a aVar = new com.transsnet.downloader.adapter.a(T0());
            aVar.w1(new d7(this));
            aVar.l(R$id.ivTopRightCornerPoint);
            aVar.s1(new e7(this));
            b1(aVar);
            recyclerView.setAdapter(F0());
            recyclerView.addItemDecoration(new b());
        }
    }

    public void initViewModel() {
        t1 unused = k.d(v.a(this), (CoroutineContext) null, (CoroutineStart) null, new LocalFileSingleTabFragment$initViewModel$1(this, (Continuation<? super LocalFileSingleTabFragment$initViewModel$1>) null), 3, (Object) null);
    }

    public hj.b newLogViewConfig() {
        return new hj.b(getPageName(), false, 2, (DefaultConstructorMarker) null);
    }

    public void receiveArguments() {
        String str;
        int i11;
        super.receiveArguments();
        Bundle arguments = getArguments();
        if (arguments == null || (str = arguments.getString("extra_download_out_file_tab_name")) == null) {
            str = "";
        }
        this.f71148k = str;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            i11 = arguments2.getInt("extra_position");
        } else {
            i11 = 0;
        }
        this.f71149l = i11;
    }
}
