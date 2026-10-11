/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import androidx.activity.result.a;
import androidx.activity.result.b;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.b0;
import androidx.lifecycle.v;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import com.blankj.utilcode.util.Utils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.view.StateView;
import com.tn.lib.widget.R$mipmap;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.helper.e;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsnet.downloader.R$string;
import com.transsnet.downloader.dialog.DownloadConfirmDialog;
import com.transsnet.downloader.dialog.DownloadConfirmDialog$a;
import com.transsnet.downloader.dialog.DownloadMoreDialog;
import com.transsnet.downloader.dialog.DownloadMoreDialog$a;
import com.transsnet.downloader.fragment.DownloadListBaseFragment;
import com.transsnet.downloader.fragment.DownloadedBaseFragment;
import com.transsnet.downloader.fragment.LocalFileListFragment$a;
import com.transsnet.downloader.fragment.LocalFileListFragment$b;
import com.transsnet.downloader.fragment.LocalFileListFragment$deleteItem$1;
import com.transsnet.downloader.fragment.LocalFileListFragment$special$$inlined$activityViewModels$default$1;
import com.transsnet.downloader.fragment.LocalFileListFragment$special$$inlined$activityViewModels$default$2;
import com.transsnet.downloader.fragment.a7;
import com.transsnet.downloader.fragment.b7;
import com.transsnet.downloader.fragment.c7;
import com.transsnet.downloader.fragment.x6;
import com.transsnet.downloader.fragment.y6;
import com.transsnet.downloader.fragment.z6;
import com.transsnet.downloader.viewmodel.LocalFileViewModel;
import com.transsnet.downloader.viewmodel.a0;
import f.h;
import java.util.List;
import java.util.Map;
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

public final class LocalFileListFragment
extends DownloadedBaseFragment {
    public static final LocalFileListFragment$a o;
    private final Lazy k;
    private boolean l;
    private View m;
    private final b n;

    static {
        LocalFileListFragment$a localFileListFragment$a;
        o = localFileListFragment$a = new LocalFileListFragment$a(null);
    }

    public LocalFileListFragment() {
        Object object = Reflection.b(LocalFileViewModel.class);
        Object object2 = new LocalFileListFragment$special$$inlined$activityViewModels$default$1(this);
        LocalFileListFragment$special$$inlined$activityViewModels$default$2 localFileListFragment$special$$inlined$activityViewModels$default$2 = new LocalFileListFragment$special$$inlined$activityViewModels$default$2(this);
        this.k = object = FragmentViewModelLazyKt.a(this, (KClass)object, (Function0)object2, localFileListFragment$special$$inlined$activityViewModels$default$2);
        object = new h();
        object2 = new x6(this);
        object = this.registerForActivityResult((f.a)object, (a)object2);
        Intrinsics.g(object, "registerForActivityResult(...)");
        this.n = object;
    }

    public static /* synthetic */ Unit i1(LocalFileListFragment localFileListFragment) {
        return LocalFileListFragment.q1(localFileListFragment);
    }

    public static /* synthetic */ Unit j1(DownloadMoreDialog downloadMoreDialog, DownloadBean downloadBean, LocalFileListFragment localFileListFragment, int n8, String string2, String string3) {
        return LocalFileListFragment.u1(downloadMoreDialog, downloadBean, localFileListFragment, n8, string2, string3);
    }

    public static /* synthetic */ void k1(LocalFileListFragment localFileListFragment, Map map2) {
        LocalFileListFragment.w1(localFileListFragment, map2);
    }

    public static /* synthetic */ Unit l1(LocalFileListFragment localFileListFragment, DownloadBean downloadBean, boolean bl) {
        return LocalFileListFragment.v1(localFileListFragment, downloadBean, bl);
    }

    private final void loadData() {
        LocalFileViewModel.k(this.r1(), false, 1, null);
    }

    public static /* synthetic */ Unit m1(LocalFileListFragment localFileListFragment, DownloadBean downloadBean) {
        return LocalFileListFragment.t1(localFileListFragment, downloadBean);
    }

    public static /* synthetic */ Unit n1(LocalFileListFragment localFileListFragment, List list2) {
        return LocalFileListFragment.s1(localFileListFragment, list2);
    }

    public static final /* synthetic */ void o1(LocalFileListFragment localFileListFragment) {
        localFileListFragment.loadData();
    }

    private final void p1(DownloadBean downloadBean) {
        LifecycleCoroutineScope lifecycleCoroutineScope = v.a(this);
        i0 i02 = y0.b();
        LocalFileListFragment$deleteItem$1 localFileListFragment$deleteItem$1 = new LocalFileListFragment$deleteItem$1(downloadBean, this, null);
        i.d(lifecycleCoroutineScope, i02, null, localFileListFragment$deleteItem$1, 2, null);
    }

    private static final Unit q1(LocalFileListFragment object) {
        boolean bl;
        String[] stringArray = ((Fragment)object).getActivity();
        if (stringArray != null && !(bl = stringArray.isFinishing()) && !(bl = stringArray.isDestroyed())) {
            a0 a02 = a0.a;
            boolean bl2 = a02.p((Activity)stringArray);
            if (bl2) {
                ((LocalFileListFragment)object).l = bl2 = true;
                a02.x();
            } else {
                object = ((LocalFileListFragment)object).n;
                stringArray = e.a.a();
                ((b)object).a(stringArray);
            }
            return Unit.a;
        }
        return Unit.a;
    }

    private final LocalFileViewModel r1() {
        return (LocalFileViewModel)this.k.getValue();
    }

    private static final Unit s1(LocalFileListFragment localFileListFragment, List list2) {
        localFileListFragment.D0(list2);
        return Unit.a;
    }

    private static final Unit t1(LocalFileListFragment object, DownloadBean downloadBean) {
        Object object2 = ((DownloadListBaseFragment)object).r0();
        if (object2 != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null) {
            int n8;
            block4: {
                boolean bl;
                object2 = object2.iterator();
                n8 = 0;
                while (bl = object2.hasNext()) {
                    String string2;
                    String string3 = ((DownloadBean)object2.next()).getResourceId();
                    bl = Intrinsics.c(string3, string2 = downloadBean.getResourceId());
                    if (!bl) {
                        ++n8;
                        continue;
                    }
                    break block4;
                }
                n8 = -1;
            }
            if (n8 >= 0 && (object = ((DownloadListBaseFragment)object).r0()) != null) {
                ((RecyclerView$Adapter)object).notifyItemChanged(n8);
            }
            return Unit.a;
        }
        return Unit.a;
    }

    private static final Unit u1(DownloadMoreDialog object, DownloadBean object2, LocalFileListFragment localFileListFragment, int n8, String string2, String object3) {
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
                object4 = new c7(localFileListFragment, (DownloadBean)object2);
                ((DownloadConfirmDialog)object).s0((Function1)object4);
                object2 = "confirm_Dialog";
                ((BaseDialog)object).l0(localFileListFragment, (String)object2);
            }
        }
        return Unit.a;
    }

    private static final Unit v1(LocalFileListFragment localFileListFragment, DownloadBean downloadBean, boolean bl) {
        if (bl) {
            localFileListFragment.p1(downloadBean);
        }
        return Unit.a;
    }

    private static final void w1(LocalFileListFragment localFileListFragment, Map object) {
        Intrinsics.h(object, "result");
        object = e.a;
        Context context = localFileListFragment.requireContext();
        boolean bl = ((e)object).c(context);
        if (bl) {
            localFileListFragment.loadData();
        }
    }

    public void X0(DownloadBean downloadBean, View object, int n8) {
        Intrinsics.h(downloadBean, "bean");
        Intrinsics.h(object, "view");
        object = DownloadMoreDialog.h;
        Object[] objectArray = Utils.a();
        int n9 = R$string.download_transfer_tips;
        objectArray = objectArray.getString(n9);
        Object object2 = new Pair(objectArray, "transfer_file_2_mb");
        objectArray = new Pair[]{object2};
        object2 = CollectionsKt.q(objectArray);
        object = ((DownloadMoreDialog$a)object).a((List)object2);
        object2 = new b7((DownloadMoreDialog)object, downloadBean, this);
        ((DownloadMoreDialog)object).t0((Function3)object2);
        ((BaseDialog)object).l0(this, "DownloadMoreDialog");
    }

    public View getEmptyView(boolean bl) {
        Object object = a0.a;
        bl = ((a0)object).a();
        if (bl) {
            object = this.R0();
            if (object == null) {
                bl = false;
                object = super.getEmptyView(false);
                this.f1((View)object);
            }
            object = this.R0();
            Intrinsics.e(object);
            return object;
        }
        object = this.m;
        if (object == null) {
            Object object2 = this.requireContext();
            String string2 = "requireContext(...)";
            Intrinsics.g(object2, string2);
            object = new StateView((Context)object2);
            int n8 = R$mipmap.ic_no_permission;
            ((StateView)object).updateNoContentResId(n8);
            object2 = Utils.a();
            int n9 = R$string.download_file_permission_tips;
            String string3 = ((Context)object2).getString(n9);
            String string4 = "getString(...)";
            Intrinsics.g(string3, string4);
            int n10 = 6;
            String string5 = "";
            object2 = object;
            ((StateView)object).showData(4, n10, false, string5, string3);
            object2 = Utils.a();
            n9 = R$string.download_no_permission_btn;
            object2 = ((Context)object2).getString(n9);
            Intrinsics.g(object2, string4);
            ((StateView)object).setReTryTxt((String)object2);
            object2 = new a7(this);
            ((StateView)object).retry((Function0)object2);
            this.m = object;
        }
        object = this.m;
        Intrinsics.e(object);
        return object;
    }

    public String getPageName() {
        return "file_manager_tab_local_files";
    }

    public void initViewModel() {
        super.initViewModel();
        b0 b02 = this.r1().i();
        Function1 function1 = new y6(this);
        LocalFileListFragment$b localFileListFragment$b = new LocalFileListFragment$b(function1);
        b02.j(this, localFileListFragment$b);
        b02 = this.r1().e();
        function1 = new z6(this);
        localFileListFragment$b = new LocalFileListFragment$b(function1);
        b02.j(this, localFileListFragment$b);
    }

    public void onStart() {
        super.onStart();
        boolean bl = this.l;
        if (bl) {
            bl = false;
            this.l = false;
            this.loadData();
        }
    }
}

