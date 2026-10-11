/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.ugc.fragment;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.b0;
import androidx.lifecycle.v;
import com.blankj.utilcode.util.Utils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.view.StateView;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsnet.downloader.R$string;
import com.transsnet.downloader.dialog.DownloadConfirmDialog;
import com.transsnet.downloader.dialog.DownloadConfirmDialog$a;
import com.transsnet.downloader.dialog.DownloadMoreDialog;
import com.transsnet.downloader.dialog.DownloadMoreDialog$a;
import com.transsnet.downloader.ugc.adapter.c$b;
import com.transsnet.downloader.ugc.adapter.c$d;
import com.transsnet.downloader.ugc.fragment.UGCStaggeredListBaseFragment;
import com.transsnet.downloader.ugc.fragment.UGCTransferReceivedFragment$a;
import com.transsnet.downloader.ugc.fragment.UGCTransferReceivedFragment$b;
import com.transsnet.downloader.ugc.fragment.UGCTransferReceivedFragment$deleteItem$1;
import com.transsnet.downloader.ugc.fragment.UGCTransferReceivedFragment$special$$inlined$activityViewModels$default$1;
import com.transsnet.downloader.ugc.fragment.UGCTransferReceivedFragment$special$$inlined$activityViewModels$default$2;
import com.transsnet.downloader.ugc.fragment.a1;
import com.transsnet.downloader.ugc.fragment.b1;
import com.transsnet.downloader.ugc.fragment.c1;
import com.transsnet.downloader.ugc.fragment.z0;
import com.transsnet.downloader.viewmodel.TransferReceivedViewModel;
import hj.b;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.coroutines.i;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.y0;

public final class UGCTransferReceivedFragment
extends UGCStaggeredListBaseFragment {
    public static final UGCTransferReceivedFragment$a n;
    private final Lazy l;
    private View m;

    static {
        UGCTransferReceivedFragment$a uGCTransferReceivedFragment$a;
        n = uGCTransferReceivedFragment$a = new UGCTransferReceivedFragment$a(null);
    }

    public UGCTransferReceivedFragment() {
        Object object = Reflection.b(TransferReceivedViewModel.class);
        UGCTransferReceivedFragment$special$$inlined$activityViewModels$default$1 uGCTransferReceivedFragment$special$$inlined$activityViewModels$default$1 = new UGCTransferReceivedFragment$special$$inlined$activityViewModels$default$1(this);
        UGCTransferReceivedFragment$special$$inlined$activityViewModels$default$2 uGCTransferReceivedFragment$special$$inlined$activityViewModels$default$2 = new UGCTransferReceivedFragment$special$$inlined$activityViewModels$default$2(this);
        this.l = object = FragmentViewModelLazyKt.a(this, (KClass)object, uGCTransferReceivedFragment$special$$inlined$activityViewModels$default$1, uGCTransferReceivedFragment$special$$inlined$activityViewModels$default$2);
    }

    public static /* synthetic */ Unit k1(UGCTransferReceivedFragment uGCTransferReceivedFragment) {
        return UGCTransferReceivedFragment.q1(uGCTransferReceivedFragment);
    }

    public static /* synthetic */ Unit l1(UGCTransferReceivedFragment uGCTransferReceivedFragment, DownloadBean downloadBean, boolean bl) {
        return UGCTransferReceivedFragment.u1(uGCTransferReceivedFragment, downloadBean, bl);
    }

    private final void loadData() {
        TransferReceivedViewModel.i(this.r1(), false, 1, null);
    }

    public static /* synthetic */ Unit m1(DownloadMoreDialog downloadMoreDialog, DownloadBean downloadBean, UGCTransferReceivedFragment uGCTransferReceivedFragment, int n8, String string2, String string3) {
        return UGCTransferReceivedFragment.t1(downloadMoreDialog, downloadBean, uGCTransferReceivedFragment, n8, string2, string3);
    }

    public static /* synthetic */ Unit n1(UGCTransferReceivedFragment uGCTransferReceivedFragment, List list2) {
        return UGCTransferReceivedFragment.s1(uGCTransferReceivedFragment, list2);
    }

    public static final /* synthetic */ void o1(UGCTransferReceivedFragment uGCTransferReceivedFragment) {
        uGCTransferReceivedFragment.loadData();
    }

    private final void p1(DownloadBean downloadBean) {
        LifecycleCoroutineScope lifecycleCoroutineScope = v.a(this);
        i0 i02 = y0.b();
        UGCTransferReceivedFragment$deleteItem$1 uGCTransferReceivedFragment$deleteItem$1 = new UGCTransferReceivedFragment$deleteItem$1(downloadBean, this, null);
        i.d(lifecycleCoroutineScope, i02, null, uGCTransferReceivedFragment$deleteItem$1, 2, null);
    }

    private static final Unit q1(UGCTransferReceivedFragment object) {
        Navigator navigator = TheRouter.c("/download/transfer");
        object = ((Fragment)object).requireContext();
        Navigator.x(navigator, (Context)object, null, 2, null);
        return Unit.a;
    }

    private final TransferReceivedViewModel r1() {
        return (TransferReceivedViewModel)this.l.getValue();
    }

    private static final Unit s1(UGCTransferReceivedFragment uGCTransferReceivedFragment, List list2) {
        uGCTransferReceivedFragment.v1(list2);
        return Unit.a;
    }

    private static final Unit t1(DownloadMoreDialog object, DownloadBean object2, UGCTransferReceivedFragment uGCTransferReceivedFragment, int n8, String string2, String object3) {
        Intrinsics.h(string2, "<unused var>");
        Object object4 = "transfer_file_2_mb";
        n8 = Intrinsics.c(object3, object4) ? 1 : 0;
        string2 = null;
        if (n8 != 0) {
            object2 = TheRouter.c("/download/transfer");
            object = ((Fragment)object).requireContext();
            int n9 = 2;
            Navigator.x((Navigator)object2, (Context)object, null, n9, null);
        } else {
            object = "delete";
            boolean bl = Intrinsics.c(object3, object);
            if (bl) {
                object = DownloadConfirmDialog.i;
                object4 = Utils.a();
                int n10 = R$string.cancel;
                object4 = ((Context)object4).getString(n10);
                object3 = Utils.a();
                int n11 = R$string.delete;
                object3 = ((Context)object3).getString(n11);
                Object object5 = Utils.a();
                int n12 = R$string.download_delete_tips;
                String string3 = ((DownloadBean)object2).getTitleName();
                int n13 = 1;
                Object[] objectArray = new Object[n13];
                objectArray[0] = string3;
                object5 = ((Context)object5).getString(n12, objectArray);
                object = ((DownloadConfirmDialog$a)object).a((String)object4, (String)object3, (String)object5, null);
                object4 = new c1(uGCTransferReceivedFragment, (DownloadBean)object2);
                ((DownloadConfirmDialog)object).s0((Function1)object4);
                object2 = "confirm_Dialog";
                ((BaseDialog)object).l0(uGCTransferReceivedFragment, (String)object2);
            }
        }
        return Unit.a;
    }

    private static final Unit u1(UGCTransferReceivedFragment uGCTransferReceivedFragment, DownloadBean downloadBean, boolean bl) {
        if (bl) {
            uGCTransferReceivedFragment.p1(downloadBean);
        }
        return Unit.a;
    }

    private final void v1(List list2) {
        boolean bl;
        int n8;
        ArrayList<Object> arrayList = new ArrayList<Object>();
        Object object = list2;
        object = list2;
        if (object != null && (n8 = object.isEmpty()) == 0) {
            Object object2;
            object = this.C0();
            int n9 = Intrinsics.c(object, object2 = "ugc_home");
            if (n9 != 0) {
                n8 = list2.size();
                if (n8 > (n9 = 3)) {
                    n8 = 0;
                    object = null;
                    list2 = list2.subList(0, n9);
                }
            } else {
                object2 = "ugc_sub";
                Intrinsics.c(object, object2);
            }
            list2 = ((Iterable)list2).iterator();
            while ((n8 = (int)(list2.hasNext() ? 1 : 0)) != 0) {
                object = (DownloadBean)list2.next();
                object2 = new c$b((DownloadBean)object);
                arrayList.add(object2);
            }
        } else {
            list2 = c$d.a;
            arrayList.add(list2);
        }
        this.a1(arrayList);
        list2 = this.D0();
        if (list2 != null) {
            ((BaseQuickAdapter)((Object)list2)).n1(arrayList);
        }
        list2 = this.getLogViewConfig();
        boolean bl2 = true;
        if (list2 == null || (bl = ((b)((Object)list2)).i()) != bl2) {
            this.u0();
            list2 = this.getLogViewConfig();
            if (list2 != null) {
                ((b)((Object)list2)).k(bl2);
            }
        }
        this.b1();
    }

    public String E0() {
        CharSequence charSequence;
        String string2 = this.C0();
        boolean bl = Intrinsics.c(string2, charSequence = "ugc_sub");
        string2 = bl ? "/download/ugc_my_downloaded" : "/download/ugc_downloaded";
        charSequence = new StringBuilder();
        ((StringBuilder)charSequence).append(string2);
        ((StringBuilder)charSequence).append("_received");
        return ((StringBuilder)charSequence).toString();
    }

    public void S0(DownloadBean downloadBean, View object, int n8) {
        Intrinsics.h(downloadBean, "bean");
        Intrinsics.h(object, "view");
        object = DownloadMoreDialog.h;
        Object object2 = Utils.a();
        int n9 = R$string.download_transfer_tips;
        object2 = ((Context)object2).getString(n9);
        Object object3 = new Pair(object2, "transfer_file_2_mb");
        Object[] objectArray = Utils.a();
        int n10 = R$string.delete;
        objectArray = objectArray.getString(n10);
        object2 = new Pair(objectArray, "delete");
        objectArray = new Pair[]{object3, object2};
        object3 = CollectionsKt.q(objectArray);
        object = ((DownloadMoreDialog$a)object).a((List)object3);
        object3 = new b1((DownloadMoreDialog)object, downloadBean, this);
        ((DownloadMoreDialog)object).t0((Function3)object3);
        ((BaseDialog)object).l0(this, "DownloadMoreDialog");
    }

    public View getEmptyView(boolean bl) {
        View view = this.m;
        if (view == null) {
            Object object = this.requireContext();
            String string2 = "requireContext(...)";
            Intrinsics.g(object, string2);
            view = new StateView((Context)object);
            object = Utils.a();
            int n8 = R$string.download_transfer_received_empty_tips;
            String string3 = ((Context)object).getString(n8);
            String string4 = "getString(...)";
            Intrinsics.g(string3, string4);
            int n9 = 6;
            String string5 = "";
            object = view;
            ((StateView)view).showData(4, n9, false, string5, string3);
            object = Utils.a();
            n8 = R$string.download_empty_transfer_tips;
            object = ((Context)object).getString(n8);
            Intrinsics.g(object, string4);
            ((StateView)view).setReTryTxt((String)object);
            object = new a1(this);
            ((StateView)view).retry((Function0)object);
            this.m = view;
        }
        view = this.m;
        Intrinsics.e(view);
        return view;
    }

    public void initListener() {
        super.initListener();
    }

    public void initViewModel() {
        super.initViewModel();
        b0 b02 = this.r1().j();
        z0 z02 = new z0(this);
        UGCTransferReceivedFragment$b uGCTransferReceivedFragment$b = new UGCTransferReceivedFragment$b(z02);
        b02.j(this, uGCTransferReceivedFragment$b);
    }
}

