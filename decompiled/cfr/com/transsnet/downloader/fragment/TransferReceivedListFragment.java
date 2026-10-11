/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.b0;
import androidx.lifecycle.v;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$m;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.blankj.utilcode.util.Utils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.view.layoutmanager.NpaLinearLayoutManager;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.baseui.fragment.PageStatusFragment;
import com.transsnet.downloader.R$id;
import com.transsnet.downloader.R$string;
import com.transsnet.downloader.adapter.a;
import com.transsnet.downloader.bean.HistoricalPlayRecordBean;
import com.transsnet.downloader.bean.HistoricalPlayRecordMultipleEntity;
import com.transsnet.downloader.dialog.DownloadConfirmDialog;
import com.transsnet.downloader.dialog.DownloadConfirmDialog$a;
import com.transsnet.downloader.dialog.DownloadMoreDialog;
import com.transsnet.downloader.dialog.DownloadMoreDialog$a;
import com.transsnet.downloader.fragment.AllHistoricalPlayRecordFragment;
import com.transsnet.downloader.fragment.LocalFileBaseFragment;
import com.transsnet.downloader.fragment.TransferReceivedListFragment$a;
import com.transsnet.downloader.fragment.TransferReceivedListFragment$b;
import com.transsnet.downloader.fragment.TransferReceivedListFragment$c;
import com.transsnet.downloader.fragment.TransferReceivedListFragment$deleteItem$1;
import com.transsnet.downloader.fragment.s7;
import com.transsnet.downloader.fragment.t7;
import com.transsnet.downloader.fragment.u7;
import com.transsnet.downloader.fragment.v7;
import com.transsnet.downloader.fragment.w7;
import hj.b;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.y0;
import p6.d;
import py.s;
import r6.f;

public final class TransferReceivedListFragment
extends LocalFileBaseFragment {
    public static final TransferReceivedListFragment$a k;

    static {
        TransferReceivedListFragment$a transferReceivedListFragment$a;
        k = transferReceivedListFragment$a = new TransferReceivedListFragment$a(null);
    }

    public static /* synthetic */ void n1(TransferReceivedListFragment transferReceivedListFragment, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        TransferReceivedListFragment.u1(transferReceivedListFragment, baseQuickAdapter, view, n8);
    }

    public static /* synthetic */ Unit o1(TransferReceivedListFragment transferReceivedListFragment, int n8, HistoricalPlayRecordMultipleEntity historicalPlayRecordMultipleEntity, int n9, String string2, String string3) {
        return TransferReceivedListFragment.w1(transferReceivedListFragment, n8, historicalPlayRecordMultipleEntity, n9, string2, string3);
    }

    public static /* synthetic */ Unit p1(TransferReceivedListFragment transferReceivedListFragment, List list2) {
        return TransferReceivedListFragment.v1(transferReceivedListFragment, list2);
    }

    public static /* synthetic */ void q1(TransferReceivedListFragment transferReceivedListFragment, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        TransferReceivedListFragment.t1(transferReceivedListFragment, baseQuickAdapter, view, n8);
    }

    public static /* synthetic */ Unit r1(TransferReceivedListFragment transferReceivedListFragment, HistoricalPlayRecordMultipleEntity historicalPlayRecordMultipleEntity, int n8, boolean bl) {
        return TransferReceivedListFragment.x1(transferReceivedListFragment, historicalPlayRecordMultipleEntity, n8, bl);
    }

    private final void s1(HistoricalPlayRecordMultipleEntity historicalPlayRecordMultipleEntity, int n8) {
        LifecycleCoroutineScope lifecycleCoroutineScope = v.a(this);
        i0 i02 = y0.b();
        TransferReceivedListFragment$deleteItem$1 transferReceivedListFragment$deleteItem$1 = new TransferReceivedListFragment$deleteItem$1(historicalPlayRecordMultipleEntity, this, null);
        i.d(lifecycleCoroutineScope, i02, null, transferReceivedListFragment$deleteItem$1, 2, null);
    }

    private static final void t1(TransferReceivedListFragment transferReceivedListFragment, BaseQuickAdapter object, View view, int n8) {
        Intrinsics.h(object, "adapter");
        String string2 = "view";
        Intrinsics.h(view, string2);
        object = ((BaseQuickAdapter)object).getData().get(n8);
        boolean bl = object instanceof HistoricalPlayRecordMultipleEntity;
        object = bl ? (HistoricalPlayRecordMultipleEntity)object : null;
        transferReceivedListFragment.y1((HistoricalPlayRecordMultipleEntity)object);
    }

    private static final void u1(TransferReceivedListFragment transferReceivedListFragment, BaseQuickAdapter object, View view, int n8) {
        Intrinsics.h(object, "adapter");
        String string2 = "view";
        Intrinsics.h(view, string2);
        object = ((BaseQuickAdapter)object).getData().get(n8);
        boolean bl = object instanceof HistoricalPlayRecordMultipleEntity;
        object = bl ? (HistoricalPlayRecordMultipleEntity)object : null;
        transferReceivedListFragment.Y0((HistoricalPlayRecordMultipleEntity)object, n8, 2);
    }

    private static final Unit v1(TransferReceivedListFragment object, List collection) {
        boolean bl;
        boolean bl2;
        Object object2 = (s)((PageStatusFragment)object).getMViewBinding();
        if (object2 != null && (object2 = ((s)object2).c) != null && (bl2 = ((SwipeRefreshLayout)object2).isRefreshing()) == (bl = true) && (object2 = (s)((PageStatusFragment)object).getMViewBinding()) != null && (object2 = ((s)object2).c) != null) {
            bl = false;
            ((SwipeRefreshLayout)object2).setRefreshing(false);
        }
        ((PageStatusFragment)object).showContentView();
        collection = collection;
        if (collection != null && !(bl2 = collection.isEmpty())) {
            if ((object = ((AllHistoricalPlayRecordFragment)object).F0()) != null) {
                ((BaseQuickAdapter)object).n1(collection);
            }
        } else {
            object2 = ((AllHistoricalPlayRecordFragment)object).F0();
            if (object2 != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null) {
                object2.clear();
            }
            if ((object2 = ((AllHistoricalPlayRecordFragment)object).F0()) != null) {
                ((BaseQuickAdapter)object2).n1(collection);
            }
            super.z1();
        }
        return Unit.a;
    }

    private static final Unit w1(TransferReceivedListFragment object, int n8, HistoricalPlayRecordMultipleEntity object2, int n9, String object3, String object4) {
        int n10 = 1;
        Object object5 = "<unused var>";
        Intrinsics.h(object3, (String)object5);
        object3 = "transfer_file_2_mb";
        boolean bl = Intrinsics.c(object4, object3);
        if (bl) {
            object2 = ((AllHistoricalPlayRecordFragment)object).E0().J();
            Integer n11 = n10;
            ((b0)object2).q(n11);
            object = ((AllHistoricalPlayRecordFragment)object).E0().j0();
            Integer n12 = n8;
            ((b0)object).q(n12);
        } else {
            Object object6 = "delete";
            n8 = Intrinsics.c(object4, object6) ? 1 : 0;
            if (n8 != 0) {
                Object object7;
                object6 = DownloadConfirmDialog.i;
                object3 = Utils.a();
                int n13 = R$string.cancel;
                object3 = ((Context)object3).getString(n13);
                object4 = Utils.a();
                int n14 = R$string.delete;
                object4 = ((Context)object4).getString(n14);
                object5 = Utils.a();
                int n15 = R$string.download_delete_tips;
                object7 = object2 != null && (object7 = ((HistoricalPlayRecordMultipleEntity)object2).getHistorical()) != null && (object7 = ((HistoricalPlayRecordBean)object7).getVideo()) != null ? ((DownloadBean)object7).getFileName() : null;
                Object object8 = new Object[n10];
                object8[0] = object7;
                object8 = ((Context)object5).getString(n15, object8);
                object6 = ((DownloadConfirmDialog$a)object6).a((String)object3, (String)object4, (String)object8, null);
                object3 = new w7((TransferReceivedListFragment)object, (HistoricalPlayRecordMultipleEntity)object2, n9);
                ((DownloadConfirmDialog)object6).s0((Function1)object3);
                object2 = "confirm_Dialog";
                ((BaseDialog)object6).l0((Fragment)object, (String)object2);
            }
        }
        return Unit.a;
    }

    private static final Unit x1(TransferReceivedListFragment transferReceivedListFragment, HistoricalPlayRecordMultipleEntity historicalPlayRecordMultipleEntity, int n8, boolean bl) {
        if (bl) {
            transferReceivedListFragment.s1(historicalPlayRecordMultipleEntity, n8);
        }
        return Unit.a;
    }

    private final void y1(HistoricalPlayRecordMultipleEntity object) {
        int n8;
        int n9;
        Object object2;
        Object object3 = TheRouter.c("/video/detail");
        if (object != null && (object2 = ((HistoricalPlayRecordMultipleEntity)object).getHistorical()) != null && (object2 = ((HistoricalPlayRecordBean)object2).getVideo()) != null) {
            object2 = ((DownloadBean)object2).getPath();
        } else {
            n9 = 0;
            object2 = null;
        }
        Object object4 = "extra_local_path";
        object3 = ((Navigator)object3).K((String)object4, (String)object2);
        if (object != null && (object2 = ((HistoricalPlayRecordMultipleEntity)object).getHistorical()) != null && (object2 = ((HistoricalPlayRecordBean)object2).getVideo()) != null) {
            object2 = ((DownloadBean)object2).getUrl();
        } else {
            n9 = 0;
            object2 = null;
        }
        object4 = "extra_url";
        object3 = ((Navigator)object3).K((String)object4, (String)object2);
        if (object != null && (object2 = ((HistoricalPlayRecordMultipleEntity)object).getHistorical()) != null && (object2 = ((HistoricalPlayRecordBean)object2).getVideo()) != null) {
            object2 = ((DownloadBean)object2).getResourceId();
        } else {
            n9 = 0;
            object2 = null;
        }
        object4 = "extra_resource_id";
        object3 = ((Navigator)object3).K((String)object4, (String)object2);
        if (object != null && (object2 = ((HistoricalPlayRecordMultipleEntity)object).getHistorical()) != null && (object2 = ((HistoricalPlayRecordBean)object2).getVideo()) != null) {
            object2 = ((DownloadBean)object2).getSubjectId();
        } else {
            n9 = 0;
            object2 = null;
        }
        object4 = "extra_subject_id";
        object3 = ((Navigator)object3).K((String)object4, (String)object2);
        if (object != null && (object2 = ((HistoricalPlayRecordMultipleEntity)object).getHistorical()) != null && (object2 = ((HistoricalPlayRecordBean)object2).getVideo()) != null) {
            object2 = ((DownloadBean)object2).getName();
        } else {
            n9 = 0;
            object2 = null;
        }
        object4 = "extra_name";
        object3 = ((Navigator)object3).K((String)object4, (String)object2);
        if (object != null && (object2 = ((HistoricalPlayRecordMultipleEntity)object).getHistorical()) != null && (object2 = ((HistoricalPlayRecordBean)object2).getVideo()) != null) {
            object2 = ((DownloadBean)object2).getPostId();
        } else {
            n9 = 0;
            object2 = null;
        }
        object3 = ((Navigator)object3).K("extra_post_id", (String)object2);
        object4 = this.getPageName();
        object3 = ((Navigator)object3).K("extra_page_from", (String)object4);
        n9 = 0;
        object2 = null;
        if (object != null && (object4 = ((HistoricalPlayRecordMultipleEntity)object).getHistorical()) != null && (object4 = ((HistoricalPlayRecordBean)object4).getVideo()) != null) {
            n8 = ((DownloadBean)object4).getVideoHeight();
        } else {
            n8 = 0;
            object4 = null;
        }
        String string2 = "extra_height";
        object3 = ((Navigator)object3).F(string2, n8);
        if (object != null && (object = ((HistoricalPlayRecordMultipleEntity)object).getHistorical()) != null && (object = ((HistoricalPlayRecordBean)object).getVideo()) != null) {
            n9 = ((DownloadBean)object).getVideoWidth();
        }
        object = ((Navigator)object3).F("extra_width", n9);
        object3 = this.getActivity();
        Navigator.x((Navigator)object, (Context)object3, null, 2, null);
    }

    private final void z1() {
        a a9 = this.F0();
        if (a9 != null) {
            View view = this.getEmptyView(false);
            a9.Y0(view);
        }
    }

    public void D0() {
        this.G0().S();
    }

    public boolean T0() {
        return true;
    }

    public void Y0(HistoricalPlayRecordMultipleEntity historicalPlayRecordMultipleEntity, int n8, int n9) {
        Object object = DownloadMoreDialog.h;
        Object object2 = Utils.a();
        int n10 = R$string.download_transfer_tips;
        object2 = ((Context)object2).getString(n10);
        Object object3 = new Pair(object2, "transfer_file_2_mb");
        Object[] objectArray = Utils.a();
        int n11 = R$string.delete;
        objectArray = objectArray.getString(n11);
        object2 = new Pair(objectArray, "delete");
        objectArray = new Pair[]{object3, object2};
        object3 = CollectionsKt.q(objectArray);
        object = ((DownloadMoreDialog$a)object).a((List)object3);
        object3 = new v7(this, n9, historicalPlayRecordMultipleEntity);
        ((DownloadMoreDialog)object).t0((Function3)object3);
        ((BaseDialog)object).l0(this, "DownloadMoreDialog");
    }

    public String getEmptyDescText() {
        int n8 = R$string.download_transfer_received_empty_tips;
        String string2 = this.getString(n8);
        Intrinsics.g(string2, "getString(...)");
        return string2;
    }

    public String getPageName() {
        return "file_manager_tab_received";
    }

    public void initViewData() {
        Object object;
        int n8;
        Object object2 = (s)this.getMViewBinding();
        if (object2 != null && (object2 = ((s)object2).d) != null) {
            n8 = 8;
            ((View)object2).setVisibility(n8);
        }
        if ((object2 = this.F0()) != null && (object2 = ((BaseQuickAdapter)object2).h0()) != null) {
            n8 = 0;
            object = null;
            ((f)object2).z(false);
        }
        if ((object2 = (s)this.getMViewBinding()) != null && (object2 = ((s)object2).b) != null) {
            Object object3 = this.requireContext();
            object = new NpaLinearLayoutManager((Context)object3);
            ((RecyclerView)object2).setLayoutManager((RecyclerView$m)object);
            int n9 = this.T0();
            object = new a(n9 != 0);
            object3 = new s7(this);
            ((BaseQuickAdapter)object).w1((d)object3);
            n9 = R$id.ivTopRightCornerPoint;
            object3 = new int[]{n9};
            ((BaseQuickAdapter)object).l((int[])object3);
            object3 = new t7(this);
            ((BaseQuickAdapter)object).s1((p6.b)object3);
            this.b1((a)object);
            object = this.F0();
            ((RecyclerView)object2).setAdapter((RecyclerView$Adapter)object);
            object = new TransferReceivedListFragment$b();
            ((RecyclerView)object2).addItemDecoration((RecyclerView$l)object);
        }
    }

    public void initViewModel() {
        b0 b02 = this.G0().T();
        u7 u72 = new u7(this);
        TransferReceivedListFragment$c transferReceivedListFragment$c = new TransferReceivedListFragment$c(u72);
        b02.j(this, transferReceivedListFragment$c);
    }

    public b newLogViewConfig() {
        String string2 = this.getPageName();
        b b9 = new b(string2, false, 2, null);
        return b9;
    }
}

