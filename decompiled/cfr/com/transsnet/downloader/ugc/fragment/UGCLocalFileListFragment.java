/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.ugc.fragment;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import androidx.activity.result.a;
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
import com.transsnet.downloader.ugc.adapter.c;
import com.transsnet.downloader.ugc.adapter.c$b;
import com.transsnet.downloader.ugc.adapter.c$d;
import com.transsnet.downloader.ugc.fragment.UGCLocalFileListFragment$a;
import com.transsnet.downloader.ugc.fragment.UGCLocalFileListFragment$b;
import com.transsnet.downloader.ugc.fragment.UGCLocalFileListFragment$deleteItem$1;
import com.transsnet.downloader.ugc.fragment.UGCLocalFileListFragment$special$$inlined$activityViewModels$default$1;
import com.transsnet.downloader.ugc.fragment.UGCLocalFileListFragment$special$$inlined$activityViewModels$default$2;
import com.transsnet.downloader.ugc.fragment.UGCStaggeredListBaseFragment;
import com.transsnet.downloader.ugc.fragment.g0;
import com.transsnet.downloader.ugc.fragment.h0;
import com.transsnet.downloader.ugc.fragment.i0;
import com.transsnet.downloader.ugc.fragment.j0;
import com.transsnet.downloader.ugc.fragment.k0;
import com.transsnet.downloader.ugc.fragment.l0;
import com.transsnet.downloader.ugc.fragment.m0;
import com.transsnet.downloader.viewmodel.LocalFileViewModel;
import com.transsnet.downloader.viewmodel.a0;
import f.h;
import hj.b;
import java.util.ArrayList;
import java.util.Iterator;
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
import kotlinx.coroutines.y0;

public final class UGCLocalFileListFragment
extends UGCStaggeredListBaseFragment {
    public static final UGCLocalFileListFragment$a q;
    private final Lazy l;
    private boolean m;
    private View n;
    private View o;
    private final androidx.activity.result.b p;

    static {
        UGCLocalFileListFragment$a uGCLocalFileListFragment$a;
        q = uGCLocalFileListFragment$a = new UGCLocalFileListFragment$a(null);
    }

    public UGCLocalFileListFragment() {
        Object object = Reflection.b(LocalFileViewModel.class);
        Object object2 = new UGCLocalFileListFragment$special$$inlined$activityViewModels$default$1(this);
        UGCLocalFileListFragment$special$$inlined$activityViewModels$default$2 uGCLocalFileListFragment$special$$inlined$activityViewModels$default$2 = new UGCLocalFileListFragment$special$$inlined$activityViewModels$default$2(this);
        this.l = object = FragmentViewModelLazyKt.a(this, (KClass)object, (Function0)object2, uGCLocalFileListFragment$special$$inlined$activityViewModels$default$2);
        object = new h();
        object2 = new k0(this);
        object = this.registerForActivityResult((f.a)object, (a)object2);
        Intrinsics.g(object, "registerForActivityResult(...)");
        this.p = object;
    }

    private static final void A1(UGCLocalFileListFragment uGCLocalFileListFragment, Map object) {
        Intrinsics.h(object, "result");
        object = e.a;
        Context context = uGCLocalFileListFragment.requireContext();
        boolean bl = ((e)object).c(context);
        if (bl) {
            uGCLocalFileListFragment.loadData();
        }
    }

    private final void B1(List list2) {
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

    public static /* synthetic */ Unit k1(UGCLocalFileListFragment uGCLocalFileListFragment, DownloadBean downloadBean) {
        return UGCLocalFileListFragment.x1(uGCLocalFileListFragment, downloadBean);
    }

    public static /* synthetic */ Unit l1(UGCLocalFileListFragment uGCLocalFileListFragment, DownloadBean downloadBean, boolean bl) {
        return UGCLocalFileListFragment.z1(uGCLocalFileListFragment, downloadBean, bl);
    }

    private final void loadData() {
        LocalFileViewModel.k(this.v1(), false, 1, null);
    }

    public static /* synthetic */ void m1(UGCLocalFileListFragment uGCLocalFileListFragment, Map map2) {
        UGCLocalFileListFragment.A1(uGCLocalFileListFragment, map2);
    }

    public static /* synthetic */ Unit n1(UGCLocalFileListFragment uGCLocalFileListFragment) {
        return UGCLocalFileListFragment.t1(uGCLocalFileListFragment);
    }

    public static /* synthetic */ Unit o1(UGCLocalFileListFragment uGCLocalFileListFragment) {
        return UGCLocalFileListFragment.u1(uGCLocalFileListFragment);
    }

    public static /* synthetic */ Unit p1(UGCLocalFileListFragment uGCLocalFileListFragment, List list2) {
        return UGCLocalFileListFragment.w1(uGCLocalFileListFragment, list2);
    }

    public static /* synthetic */ Unit q1(DownloadMoreDialog downloadMoreDialog, DownloadBean downloadBean, UGCLocalFileListFragment uGCLocalFileListFragment, int n8, String string2, String string3) {
        return UGCLocalFileListFragment.y1(downloadMoreDialog, downloadBean, uGCLocalFileListFragment, n8, string2, string3);
    }

    public static final /* synthetic */ void r1(UGCLocalFileListFragment uGCLocalFileListFragment) {
        uGCLocalFileListFragment.loadData();
    }

    private final void s1(DownloadBean downloadBean) {
        LifecycleCoroutineScope lifecycleCoroutineScope = v.a(this);
        kotlinx.coroutines.i0 i02 = y0.b();
        UGCLocalFileListFragment$deleteItem$1 uGCLocalFileListFragment$deleteItem$1 = new UGCLocalFileListFragment$deleteItem$1(downloadBean, this, null);
        i.d(lifecycleCoroutineScope, i02, null, uGCLocalFileListFragment$deleteItem$1, 2, null);
    }

    private static final Unit t1(UGCLocalFileListFragment object) {
        Navigator navigator = TheRouter.c("/home/movieFilter");
        int n8 = 2;
        navigator = navigator.F("tabId", n8);
        object = ((Fragment)object).requireContext();
        Navigator.x(navigator, (Context)object, null, n8, null);
        return Unit.a;
    }

    private static final Unit u1(UGCLocalFileListFragment object) {
        boolean bl;
        String[] stringArray = ((Fragment)object).getActivity();
        if (stringArray != null && !(bl = stringArray.isFinishing()) && !(bl = stringArray.isDestroyed())) {
            a0 a02 = a0.a;
            boolean bl2 = a02.p((Activity)stringArray);
            if (bl2) {
                ((UGCLocalFileListFragment)object).m = bl2 = true;
                a02.x();
            } else {
                object = ((UGCLocalFileListFragment)object).p;
                stringArray = e.a.a();
                ((androidx.activity.result.b)object).a(stringArray);
            }
            return Unit.a;
        }
        return Unit.a;
    }

    private final LocalFileViewModel v1() {
        return (LocalFileViewModel)this.l.getValue();
    }

    private static final Unit w1(UGCLocalFileListFragment uGCLocalFileListFragment, List list2) {
        uGCLocalFileListFragment.B1(list2);
        return Unit.a;
    }

    private static final Unit x1(UGCLocalFileListFragment object, DownloadBean downloadBean) {
        Iterator iterator = ((UGCStaggeredListBaseFragment)object).D0();
        int n8 = -1;
        if (iterator != null && (iterator = ((BaseQuickAdapter)((Object)iterator)).getData()) != null) {
            boolean bl;
            iterator = iterator.iterator();
            int n9 = 0;
            while (bl = iterator.hasNext()) {
                String string2;
                Object object2 = (c)iterator.next();
                boolean bl2 = object2 instanceof c$b;
                if (bl2 && (bl = Intrinsics.c(object2 = ((c$b)object2).b().getResourceId(), string2 = downloadBean.getResourceId()))) {
                    n8 = n9;
                    break;
                }
                ++n9;
            }
        }
        if (n8 >= 0 && (object = ((UGCStaggeredListBaseFragment)object).D0()) != null) {
            ((RecyclerView$Adapter)object).notifyItemChanged(n8);
        }
        return Unit.a;
    }

    private static final Unit y1(DownloadMoreDialog object, DownloadBean object2, UGCLocalFileListFragment uGCLocalFileListFragment, int n8, String string2, String object3) {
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
                object4 = new m0(uGCLocalFileListFragment, (DownloadBean)object2);
                ((DownloadConfirmDialog)object).s0((Function1)object4);
                object2 = "confirm_Dialog";
                ((BaseDialog)object).l0(uGCLocalFileListFragment, (String)object2);
            }
        }
        return Unit.a;
    }

    private static final Unit z1(UGCLocalFileListFragment uGCLocalFileListFragment, DownloadBean downloadBean, boolean bl) {
        if (bl) {
            uGCLocalFileListFragment.s1(downloadBean);
        }
        return Unit.a;
    }

    public String E0() {
        CharSequence charSequence;
        String string2 = this.C0();
        boolean bl = Intrinsics.c(string2, charSequence = "ugc_sub");
        string2 = bl ? "/download/ugc_my_downloaded" : "/download/ugc_downloaded";
        charSequence = new StringBuilder();
        ((StringBuilder)charSequence).append(string2);
        ((StringBuilder)charSequence).append("_local_files");
        return ((StringBuilder)charSequence).toString();
    }

    public void S0(DownloadBean downloadBean, View object, int n8) {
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
        object2 = new l0((DownloadMoreDialog)object, downloadBean, this);
        ((DownloadMoreDialog)object).t0((Function3)object2);
        ((BaseDialog)object).l0(this, "DownloadMoreDialog");
    }

    public View getEmptyView(boolean bl) {
        Object object = a0.a;
        bl = ((a0)object).a();
        Object object2 = "requireContext(...)";
        String string2 = "getString(...)";
        if (bl) {
            object = this.o;
            if (object == null) {
                Object object3 = this.requireContext();
                Intrinsics.g(object3, (String)object2);
                object = new StateView((Context)object3);
                object2 = ((View)object).getContext();
                int n8 = R$string.download_no_historical_tips;
                String string3 = ((Context)object2).getString(n8);
                Intrinsics.g(string3, string2);
                int n9 = 4;
                int n10 = 6;
                String string4 = "";
                object3 = object;
                ((StateView)object).showData(n9, n10, false, string4, string3);
                object2 = ((View)object).getContext();
                n8 = R$string.download_empty_find_free_source;
                object2 = ((Context)object2).getString(n8);
                Intrinsics.g(object2, string2);
                ((StateView)object).setReTryTxt((String)object2);
                object2 = new i0(this);
                ((StateView)object).retry((Function0)object2);
                this.o = object;
            }
            object = this.o;
            Intrinsics.e(object);
            return object;
        }
        object = this.n;
        if (object == null) {
            Object object4 = this.requireContext();
            Intrinsics.g(object4, (String)object2);
            object = new StateView((Context)object4);
            int n11 = R$mipmap.ic_no_permission;
            ((StateView)object).updateNoContentResId(n11);
            object2 = Utils.a();
            int n12 = R$string.download_file_permission_tips;
            String string5 = ((Context)object2).getString(n12);
            Intrinsics.g(string5, string2);
            int n13 = 4;
            int n14 = 6;
            String string6 = "";
            object4 = object;
            ((StateView)object).showData(n13, n14, false, string6, string5);
            object2 = Utils.a();
            n12 = R$string.download_no_permission_btn;
            object2 = ((Context)object2).getString(n12);
            Intrinsics.g(object2, string2);
            ((StateView)object).setReTryTxt((String)object2);
            object2 = new j0(this);
            ((StateView)object).retry((Function0)object2);
            this.n = object;
        }
        object = this.n;
        Intrinsics.e(object);
        return object;
    }

    public void initListener() {
        super.initListener();
    }

    public void initViewModel() {
        super.initViewModel();
        b0 b02 = this.v1().i();
        Function1 function1 = new g0(this);
        UGCLocalFileListFragment$b uGCLocalFileListFragment$b = new UGCLocalFileListFragment$b(function1);
        b02.j(this, uGCLocalFileListFragment$b);
        b02 = this.v1().e();
        function1 = new h0(this);
        uGCLocalFileListFragment$b = new UGCLocalFileListFragment$b(function1);
        b02.j(this, uGCLocalFileListFragment$b);
    }

    public void onStart() {
        super.onStart();
        boolean bl = this.m;
        if (bl) {
            bl = false;
            this.m = false;
            this.loadData();
        }
    }
}

