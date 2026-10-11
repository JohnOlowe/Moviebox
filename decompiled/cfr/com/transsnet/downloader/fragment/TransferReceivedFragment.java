/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.b0;
import androidx.lifecycle.v;
import com.blankj.utilcode.util.Utils;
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
import com.transsnet.downloader.fragment.DownloadedBaseFragment;
import com.transsnet.downloader.fragment.TransferReceivedFragment$a;
import com.transsnet.downloader.fragment.TransferReceivedFragment$b;
import com.transsnet.downloader.fragment.TransferReceivedFragment$deleteItem$1;
import com.transsnet.downloader.fragment.TransferReceivedFragment$special$$inlined$activityViewModels$default$1;
import com.transsnet.downloader.fragment.TransferReceivedFragment$special$$inlined$activityViewModels$default$2;
import com.transsnet.downloader.fragment.o7;
import com.transsnet.downloader.fragment.p7;
import com.transsnet.downloader.fragment.q7;
import com.transsnet.downloader.fragment.r7;
import com.transsnet.downloader.viewmodel.TransferReceivedViewModel;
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

public final class TransferReceivedFragment
extends DownloadedBaseFragment {
    public static final TransferReceivedFragment$a l;
    private final Lazy k;

    static {
        TransferReceivedFragment$a transferReceivedFragment$a;
        l = transferReceivedFragment$a = new TransferReceivedFragment$a(null);
    }

    public TransferReceivedFragment() {
        Object object = Reflection.b(TransferReceivedViewModel.class);
        TransferReceivedFragment$special$$inlined$activityViewModels$default$1 transferReceivedFragment$special$$inlined$activityViewModels$default$1 = new TransferReceivedFragment$special$$inlined$activityViewModels$default$1(this);
        TransferReceivedFragment$special$$inlined$activityViewModels$default$2 transferReceivedFragment$special$$inlined$activityViewModels$default$2 = new TransferReceivedFragment$special$$inlined$activityViewModels$default$2(this);
        this.k = object = FragmentViewModelLazyKt.a(this, (KClass)object, transferReceivedFragment$special$$inlined$activityViewModels$default$1, transferReceivedFragment$special$$inlined$activityViewModels$default$2);
    }

    public static /* synthetic */ Unit i1(TransferReceivedFragment transferReceivedFragment) {
        return TransferReceivedFragment.o1(transferReceivedFragment);
    }

    public static /* synthetic */ Unit j1(TransferReceivedFragment transferReceivedFragment, List list2) {
        return TransferReceivedFragment.q1(transferReceivedFragment, list2);
    }

    public static /* synthetic */ Unit k1(TransferReceivedFragment transferReceivedFragment, DownloadBean downloadBean, boolean bl) {
        return TransferReceivedFragment.s1(transferReceivedFragment, downloadBean, bl);
    }

    public static /* synthetic */ Unit l1(DownloadMoreDialog downloadMoreDialog, DownloadBean downloadBean, TransferReceivedFragment transferReceivedFragment, int n8, String string2, String string3) {
        return TransferReceivedFragment.r1(downloadMoreDialog, downloadBean, transferReceivedFragment, n8, string2, string3);
    }

    private final void loadData() {
        TransferReceivedViewModel.i(this.p1(), false, 1, null);
    }

    public static final /* synthetic */ void m1(TransferReceivedFragment transferReceivedFragment) {
        transferReceivedFragment.loadData();
    }

    private final void n1(DownloadBean downloadBean) {
        LifecycleCoroutineScope lifecycleCoroutineScope = v.a(this);
        i0 i02 = y0.b();
        TransferReceivedFragment$deleteItem$1 transferReceivedFragment$deleteItem$1 = new TransferReceivedFragment$deleteItem$1(downloadBean, this, null);
        i.d(lifecycleCoroutineScope, i02, null, transferReceivedFragment$deleteItem$1, 2, null);
    }

    private static final Unit o1(TransferReceivedFragment object) {
        Navigator navigator = TheRouter.c("/download/transfer");
        object = ((Fragment)object).requireContext();
        Navigator.x(navigator, (Context)object, null, 2, null);
        return Unit.a;
    }

    private final TransferReceivedViewModel p1() {
        return (TransferReceivedViewModel)this.k.getValue();
    }

    private static final Unit q1(TransferReceivedFragment transferReceivedFragment, List list2) {
        transferReceivedFragment.D0(list2);
        return Unit.a;
    }

    private static final Unit r1(DownloadMoreDialog object, DownloadBean object2, TransferReceivedFragment transferReceivedFragment, int n8, String string2, String object3) {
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
                object4 = new r7(transferReceivedFragment, (DownloadBean)object2);
                ((DownloadConfirmDialog)object).s0((Function1)object4);
                object2 = "confirm_Dialog";
                ((BaseDialog)object).l0(transferReceivedFragment, (String)object2);
            }
        }
        return Unit.a;
    }

    private static final Unit s1(TransferReceivedFragment transferReceivedFragment, DownloadBean downloadBean, boolean bl) {
        if (bl) {
            transferReceivedFragment.n1(downloadBean);
        }
        return Unit.a;
    }

    public void X0(DownloadBean downloadBean, View object, int n8) {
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
        object3 = new q7((DownloadMoreDialog)object, downloadBean, this);
        ((DownloadMoreDialog)object).t0((Function3)object3);
        ((BaseDialog)object).l0(this, "DownloadMoreDialog");
    }

    public View getEmptyView(boolean bl) {
        View view = this.R0();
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
            object = new p7(this);
            ((StateView)view).retry((Function0)object);
            this.f1(view);
        }
        view = this.R0();
        Intrinsics.e(view);
        return view;
    }

    public String getPageName() {
        return "file_manager_tab_received";
    }

    public void initViewModel() {
        super.initViewModel();
        b0 b02 = this.p1().j();
        o7 o72 = new o7(this);
        TransferReceivedFragment$b transferReceivedFragment$b = new TransferReceivedFragment$b(o72);
        b02.j(this, transferReceivedFragment$b);
    }
}

