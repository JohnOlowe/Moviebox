/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.ugc.fragment;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.b0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.DownloadManagerApi;
import com.transsnet.downloader.DownloadManagerApi$a;
import com.transsnet.downloader.adapter.u0$b;
import com.transsnet.downloader.api.DownloadPageType;
import com.transsnet.downloader.manager.DownloadEsHelper;
import com.transsnet.downloader.popup.PopupManager;
import com.transsnet.downloader.ugc.adapter.c$a;
import com.transsnet.downloader.ugc.adapter.c$b;
import com.transsnet.downloader.ugc.adapter.c$d;
import com.transsnet.downloader.ugc.fragment.UGCCollectionDownloadedListFragment$a;
import com.transsnet.downloader.ugc.fragment.UGCCollectionDownloadedListFragment$b;
import com.transsnet.downloader.ugc.fragment.UGCCollectionDownloadedListFragment$c;
import com.transsnet.downloader.ugc.fragment.UGCStaggeredListBaseFragment;
import com.transsnet.downloader.ugc.fragment.a;
import com.transsnet.downloader.ugc.fragment.b;
import com.transsnet.downloader.ugc.fragment.c;
import com.transsnet.downloader.ugc.fragment.d;
import com.transsnet.downloader.viewmodel.DownloadViewModel;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.a2;
import kotlinx.coroutines.y0;
import my.g;

public final class UGCCollectionDownloadedListFragment
extends UGCStaggeredListBaseFragment {
    public static final UGCCollectionDownloadedListFragment$a o;
    private String l;
    private String m;
    private int n = -1;

    static {
        UGCCollectionDownloadedListFragment$a uGCCollectionDownloadedListFragment$a;
        o = uGCCollectionDownloadedListFragment$a = new UGCCollectionDownloadedListFragment$a(null);
    }

    private final void G0() {
        Function1 function1 = new c(this);
        AppScopeVMlProvider appScopeVMlProvider = AppScopeVMlProvider.INSTANCE;
        Class<FlowEventBus> clazz = FlowEventBus.class;
        FlowEventBus flowEventBus = (FlowEventBus)appScopeVMlProvider.getApplicationScopeViewModel(clazz);
        String string2 = my.a.class.getName();
        String string3 = "getName(...)";
        Intrinsics.g(string2, string3);
        Lifecycle$State lifecycle$State = Lifecycle$State.CREATED;
        a2 a22 = y0.c().d();
        flowEventBus.observeEvent(this, string2, lifecycle$State, a22, false, function1);
        function1 = new d(this);
        flowEventBus = (FlowEventBus)appScopeVMlProvider.getApplicationScopeViewModel(clazz);
        string2 = g.class.getName();
        Intrinsics.g(string2, string3);
        a22 = y0.c().d();
        flowEventBus.observeEvent(this, string2, lifecycle$State, a22, false, function1);
    }

    public static /* synthetic */ Unit k1(UGCCollectionDownloadedListFragment uGCCollectionDownloadedListFragment, g g9) {
        return UGCCollectionDownloadedListFragment.q1(uGCCollectionDownloadedListFragment, g9);
    }

    public static /* synthetic */ Unit l1(UGCCollectionDownloadedListFragment uGCCollectionDownloadedListFragment) {
        return UGCCollectionDownloadedListFragment.s1(uGCCollectionDownloadedListFragment);
    }

    private final void loadData() {
        String string2 = this.l;
        if (string2 != null) {
            DownloadViewModel downloadViewModel = this.x0();
            downloadViewModel.m0(string2);
        } else {
            string2 = this.m;
            if (string2 != null) {
                DownloadViewModel downloadViewModel = this.x0();
                downloadViewModel.n0(string2);
            }
        }
    }

    public static /* synthetic */ Unit m1(UGCCollectionDownloadedListFragment uGCCollectionDownloadedListFragment, my.a a9) {
        return UGCCollectionDownloadedListFragment.p1(uGCCollectionDownloadedListFragment, a9);
    }

    public static /* synthetic */ Unit n1(UGCCollectionDownloadedListFragment uGCCollectionDownloadedListFragment, List list2) {
        return UGCCollectionDownloadedListFragment.r1(uGCCollectionDownloadedListFragment, list2);
    }

    public static final /* synthetic */ void o1(UGCCollectionDownloadedListFragment uGCCollectionDownloadedListFragment) {
        uGCCollectionDownloadedListFragment.loadData();
    }

    private static final Unit p1(UGCCollectionDownloadedListFragment uGCCollectionDownloadedListFragment, my.a a9) {
        String string2 = "it";
        Intrinsics.h(a9, string2);
        try {
            uGCCollectionDownloadedListFragment.loadData();
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
        return Unit.a;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static final Unit q1(UGCCollectionDownloadedListFragment var0, g var1_2) {
        block6: {
            block4: {
                block7: {
                    block5: {
                        var2_3 = "event";
                        Intrinsics.h(var1_2, (String)var2_3);
                        try {
                            var2_3 = var0.D0();
                            var3_4 = -1;
                            if (var2_3 == null || (var2_3 = var2_3.getData()) == null) break block4;
                            var2_3 = var2_3.iterator();
                            var4_5 = 0;
lbl9:
                            // 2 sources

                            while (var5_6 = var2_3.hasNext()) {
                                var6_7 = var2_3.next();
                                break block5;
                            }
                            break block4;
                        }
                        catch (Throwable var0_1) {
                            break block6;
                        }
                    }
                    var7_8 = (var6_7 = (com.transsnet.downloader.ugc.adapter.c)var6_7) instanceof c$b;
                    if (!var7_8) break block7;
                    var8_9 = var6_7;
                    var8_9 = (c$b)var6_7;
                    var8_9 = var8_9.b();
                    var7_8 = Intrinsics.c(var8_9 = var8_9.getUgcVideoCollectionId(), var9_10 = var1_2.a());
                    if (!var7_8) break block7;
                    var6_7 = (c$b)var6_7;
                    var6_7 = var6_7.b();
                    var5_6 = Intrinsics.c(var6_7 = var6_7.getUgcVideoId(), var8_9 = var1_2.c());
                    if (!var5_6) break block7;
                    var3_4 = var4_5;
                    break block4;
                }
                ++var4_5;
                ** GOTO lbl9
            }
            if (var3_4 < 0) return Unit.a;
            var10_11 = var1_2.b();
            var0.g1(var3_4, var10_11);
            return Unit.a;
        }
        var0_1.printStackTrace();
        return Unit.a;
    }

    private static final Unit r1(UGCCollectionDownloadedListFragment uGCCollectionDownloadedListFragment, List list2) {
        uGCCollectionDownloadedListFragment.u1(list2);
        return Unit.a;
    }

    private static final Unit s1(UGCCollectionDownloadedListFragment object) {
        Navigator navigator = TheRouter.c("/download/transfer");
        object = ((Fragment)object).requireContext();
        Navigator.x(navigator, (Context)object, null, 2, null);
        return Unit.a;
    }

    private final void t1() {
        boolean bl;
        Object object;
        Object object2 = object = (List)this.x0().I().f();
        object2 = (Collection)object;
        if (object2 == null || (bl = object2.isEmpty())) {
            object = this;
        } else {
            object2 = this.getContext();
            int n8 = object2 instanceof FragmentActivity;
            Object object3 = null;
            Object object4 = n8 != 0 ? (object2 = (FragmentActivity)object2) : null;
            if (object4 == null || (bl = ((Activity)object4).isFinishing()) || (bl = ((Activity)object4).isDestroyed())) {
                object = this;
            } else {
                object = ((Iterable)object).iterator();
                while (bl = object.hasNext()) {
                    int n9;
                    Object object5 = object2 = object.next();
                    object5 = (DownloadBean)object2;
                    n8 = ((DownloadBean)object5).getStatus();
                    if (n8 == (n9 = 14)) continue;
                    object3 = object2;
                    break;
                }
                if ((object3 = (DownloadBean)object3) == null) {
                    return;
                }
                object = this;
                String string2 = this.l;
                if (string2 != null) {
                    object2 = ((DownloadBean)object3).getUgcVideoCollectionName();
                    if (object2 == null) {
                        object2 = "";
                    }
                    Object object6 = object2;
                    String string3 = ((DownloadBean)object3).getUgcVideoType();
                    object2 = DownloadManagerApi.j;
                    DownloadManagerApi downloadManagerApi = ((DownloadManagerApi$a)object2).a();
                    String string4 = ((DownloadBean)object3).getOps();
                    String string5 = ((DownloadBean)object3).getSubjectId();
                    int n10 = 7940;
                    String string6 = "/download/ugc_collection_list";
                    DownloadManagerApi.g0(downloadManagerApi, (FragmentActivity)object4, string2, null, (String)object6, string3, string6, string4, string5, null, null, null, false, null, n10, null);
                }
            }
        }
    }

    private final void u1(List object) {
        boolean bl;
        ArrayList<Object> arrayList = new ArrayList<Object>();
        Object object2 = object;
        object2 = (Collection)object;
        if (object2 != null && !(bl = object2.isEmpty())) {
            object = ((Iterable)object).iterator();
            while (bl = object.hasNext()) {
                com.transsnet.downloader.ugc.adapter.c c9;
                int n8;
                object2 = (DownloadBean)object.next();
                int n9 = ((DownloadBean)object2).getStatus();
                if (n9 == (n8 = 14)) {
                    c9 = new c$a((DownloadBean)object2);
                    arrayList.add(c9);
                    continue;
                }
                c9 = new c$b((DownloadBean)object2);
                arrayList.add(c9);
            }
        } else {
            object = c$d.a;
            arrayList.add(object);
        }
        if ((object = this.D0()) != null) {
            ((BaseQuickAdapter)object).n1(arrayList);
        }
    }

    public String E0() {
        return DownloadPageType.DOWNLOAD.getPageName();
    }

    public void S0(DownloadBean object, View view, int n8) {
        Intrinsics.h(object, "bean");
        Intrinsics.h(view, "view");
        Object object2 = DownloadEsHelper.m.a();
        String string2 = ((DownloadBean)object).getResourceId();
        if (string2 == null) {
            string2 = ((DownloadBean)object).getUrl();
        }
        if ((object2 = ((DownloadEsHelper)object2).q(string2)) != null) {
            object = object2;
        }
        object2 = new PopupManager(n8, (DownloadBean)object);
        ((PopupManager)object2).J(view, 1);
        object = new b(this);
        ((PopupManager)object2).C((Function0)object);
        object = new UGCCollectionDownloadedListFragment$b(this);
        ((PopupManager)object2).B((u0$b)object);
    }

    protected void U0(com.transsnet.downloader.ugc.adapter.c c9, View view, int n8) {
        Intrinsics.h(c9, "item");
        String string2 = "view";
        Intrinsics.h(view, string2);
        boolean bl = c9 instanceof c$a;
        if (bl) {
            this.t1();
        } else {
            super.U0(c9, view, n8);
        }
    }

    public void initViewModel() {
        super.initViewModel();
        b0 b02 = this.x0().I();
        a a9 = new a(this);
        UGCCollectionDownloadedListFragment$c uGCCollectionDownloadedListFragment$c = new UGCCollectionDownloadedListFragment$c(a9);
        b02.j(this, uGCCollectionDownloadedListFragment$c);
        this.G0();
        this.loadData();
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.c1("ugc_sub");
        bundle = this.getArguments();
        if (bundle != null) {
            int n8;
            String string2;
            this.l = string2 = bundle.getString("collection_id");
            this.m = string2 = bundle.getString("subject_id");
            string2 = "extra_parent_position";
            int n9 = -1;
            this.n = n8 = bundle.getInt(string2, n9);
        }
    }
}

