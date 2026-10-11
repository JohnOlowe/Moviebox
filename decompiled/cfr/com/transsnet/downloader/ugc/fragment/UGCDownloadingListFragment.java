/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.ugc.fragment;

import android.app.Application;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import androidx.lifecycle.Lifecycle$State;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.n;
import com.blankj.utilcode.util.w;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baseui.R$string;
import com.transsnet.downloader.adapter.u0$b;
import com.transsnet.downloader.manager.DownloadEsHelper;
import com.transsnet.downloader.manager.g;
import com.transsnet.downloader.manager.g$a;
import com.transsnet.downloader.manager.p;
import com.transsnet.downloader.manager.p$a;
import com.transsnet.downloader.popup.PopupManager;
import com.transsnet.downloader.ugc.adapter.c;
import com.transsnet.downloader.ugc.adapter.c$c;
import com.transsnet.downloader.ugc.adapter.c$d;
import com.transsnet.downloader.ugc.fragment.UGCDownloadingListFragment$a;
import com.transsnet.downloader.ugc.fragment.UGCDownloadingListFragment$b;
import com.transsnet.downloader.ugc.fragment.UGCDownloadingListFragment$c;
import com.transsnet.downloader.ugc.fragment.UGCDownloadingListFragment$d;
import com.transsnet.downloader.ugc.fragment.UGCStaggeredListBaseFragment;
import com.transsnet.downloader.ugc.fragment.a0;
import com.transsnet.downloader.ugc.fragment.b0;
import com.transsnet.downloader.ugc.fragment.c0;
import com.transsnet.downloader.ugc.fragment.d0;
import com.transsnet.downloader.ugc.fragment.e0;
import com.transsnet.downloader.ugc.util.UGCDownloadOpenUtil;
import com.transsnet.downloader.viewmodel.DownloadViewModel;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.a2;
import kotlinx.coroutines.y0;
import lg.a$a;
import my.a;
import uh.b;
import uh.b$a;

public final class UGCDownloadingListFragment
extends UGCStaggeredListBaseFragment {
    public static final UGCDownloadingListFragment$a o;
    private final Lazy l;
    private final Lazy m;
    private final UGCDownloadingListFragment$b n;

    static {
        UGCDownloadingListFragment$a uGCDownloadingListFragment$a;
        o = uGCDownloadingListFragment$a = new UGCDownloadingListFragment$a(null);
    }

    public UGCDownloadingListFragment() {
        Object object = new b0();
        this.l = object = LazyKt.b((Function0)object);
        object = new c0();
        this.m = object = LazyKt.b((Function0)object);
        this.n = object = new UGCDownloadingListFragment$b(this);
    }

    private final Handler getMHandler() {
        return (Handler)this.l.getValue();
    }

    public static /* synthetic */ Handler k1() {
        return UGCDownloadingListFragment.mHandler_delegate$lambda$0();
    }

    public static /* synthetic */ Unit l1(UGCDownloadingListFragment uGCDownloadingListFragment, a a9) {
        return UGCDownloadingListFragment.t1(uGCDownloadingListFragment, a9);
    }

    public static /* synthetic */ boolean m1(c c9) {
        return UGCDownloadingListFragment.x1(c9);
    }

    private static final Handler mHandler_delegate$lambda$0() {
        Looper looper = Looper.getMainLooper();
        Handler handler = new Handler(looper);
        return handler;
    }

    public static /* synthetic */ Unit n1(UGCDownloadingListFragment uGCDownloadingListFragment, List list2) {
        return UGCDownloadingListFragment.u1(uGCDownloadingListFragment, list2);
    }

    public static /* synthetic */ g o1() {
        return UGCDownloadingListFragment.q1();
    }

    public static final /* synthetic */ Handler p1(UGCDownloadingListFragment uGCDownloadingListFragment) {
        return uGCDownloadingListFragment.getMHandler();
    }

    private static final g q1() {
        p$a p$a = p.a;
        Application application = Utils.a();
        return p$a.a(application);
    }

    private final g r1() {
        return (g)this.m.getValue();
    }

    private final void s1() {
        a0 a02 = new a0(this);
        FlowEventBus flowEventBus = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
        String string2 = a.class.getName();
        Intrinsics.g(string2, "getName(...)");
        Lifecycle$State lifecycle$State = Lifecycle$State.CREATED;
        a2 a22 = y0.c().d();
        flowEventBus.observeEvent(this, string2, lifecycle$State, a22, false, a02);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static final Unit t1(UGCDownloadingListFragment object, a a9) {
        String string2 = "it";
        Intrinsics.h(a9, string2);
        try {
            object = ((UGCStaggeredListBaseFragment)object).x0();
        }
        catch (Throwable throwable) {
            return Unit.a;
        }
        ((DownloadViewModel)object).P();
        return Unit.a;
    }

    private static final Unit u1(UGCDownloadingListFragment uGCDownloadingListFragment, List list2) {
        uGCDownloadingListFragment.w1(list2);
        return Unit.a;
    }

    private final boolean v1(DownloadBean object) {
        long l8;
        int n8;
        Object object2 = ((DownloadBean)object).getRootPath();
        if (object2 != null && (n8 = object2.length()) != 0) {
            try {
                object2 = ((DownloadBean)object).getRootPath();
            }
            catch (Throwable throwable) {
                return false;
            }
            l8 = com.blankj.utilcode.util.n.j((String)object2);
        } else {
            l8 = w.a();
        }
        object2 = ((DownloadBean)object).getSize();
        long l9 = object2 != null ? (Long)object2 : 0L;
        long l10 = ((DownloadBean)object).getProgress();
        long l11 = (l9 -= l10) - l8;
        long l12 = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
        if (l12 >= 0) {
            object = b.a;
            n8 = R$string.insufficient_storage_available;
            ((b$a)object).d(n8);
            return true;
        }
        return false;
    }

    /*
     * Enabled aggressive block sorting
     */
    private final void w1(List list2) {
        int n8;
        Object object;
        int n9;
        Object object2 = this.D0();
        if (object2 == null || (object2 = ((BaseQuickAdapter)object2).getData()) == null || (object2 = CollectionsKt.U0((Collection)object2)) == null) {
            object2 = new Object();
        }
        Object object3 = new e0();
        CollectionsKt.I(object2, (Function1)object3);
        object3 = new ArrayList();
        Object object4 = list2;
        object4 = list2;
        if (object4 != null && (n9 = object4.isEmpty()) == 0) {
            object4 = this.C0();
            n8 = Intrinsics.c(object4, object = "ugc_home");
            if (n8 != 0) {
                n9 = list2.size();
                if (n9 <= (n8 = 3)) {
                    object4 = list2;
                    object4 = ((Iterable)list2).iterator();
                    while ((n8 = (int)(object4.hasNext() ? 1 : 0)) != 0) {
                        object = (DownloadBean)object4.next();
                        c$c c$c = new c$c((DownloadBean)object);
                        object3.add(c$c);
                    }
                } else {
                    boolean bl;
                    int n10;
                    object4 = list2;
                    object4 = list2;
                    Object object5 = CollectionsKt.K0(object4, n8);
                    Object object6 = (DownloadBean)CollectionsKt.l0((List)(object4 = CollectionsKt.d0(object4, n8)), 0);
                    if (object6 != null) {
                        object6 = ((DownloadBean)object6).getCover();
                    } else {
                        n10 = 0;
                        object6 = null;
                    }
                    Object object7 = object6;
                    long l8 = 0L;
                    Long l9 = l8;
                    char c9 = (char)-1;
                    long l10 = 0L;
                    long l11 = 0L;
                    long l12 = 0L;
                    long l13 = 0L;
                    long l14 = 0L;
                    long l15 = 0L;
                    long l16 = 0L;
                    int n11 = -32;
                    int n12 = -1;
                    object6 = object;
                    object = new DownloadBean("moreBean", "moreBean", "", (String)object7, l9, null, null, null, null, null, l10, 0, 0, 0, l11, l12, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, null, null, null, l13, 0, 0, null, null, l14, null, null, l15, 0, l16, null, 0, null, null, false, false, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, n11, n12, c9, null);
                    ((DownloadBean)object).setMore(true);
                    n10 = object4.size();
                    ((DownloadBean)object).setCount(n10);
                    ((DownloadBean)object).getSeriesList().clear();
                    object6 = ((DownloadBean)object).getSeriesList();
                    object4 = (Iterable)object4;
                    int n13 = 2;
                    object4 = CollectionsKt.K0((Iterable)object4, n13);
                    object6.addAll(object4);
                    a$a a$a = lg.a.a;
                    String string2 = this.getTAG();
                    int n14 = 4;
                    object7 = null;
                    String string3 = "updateDownloadingList: hasMore:true, modeArg:MODE_UGC_HOME";
                    a$a.f(a$a, string2, string3, false, n14, null);
                    object5 = (Iterable)object5;
                    object4 = object5.iterator();
                    while (bl = object4.hasNext()) {
                        object5 = (DownloadBean)object4.next();
                        object6 = new c$c((DownloadBean)object5);
                        object3.add(object6);
                    }
                    object4 = new c$c((DownloadBean)object);
                    object3.add(object4);
                }
            } else {
                object = "ugc_sub";
                n9 = Intrinsics.c(object4, object) ? 1 : 0;
                if (n9 != 0) {
                    object = lg.a.a;
                    Object object8 = this.getTAG();
                    int n15 = 4;
                    Object var36_34 = null;
                    String string4 = "updateDownloadingList,  modeArg:MODE_UGC_SUB";
                    boolean bl = false;
                    Object var33_30 = null;
                    a$a.f((a$a)object, (String)object8, string4, false, n15, null);
                    object4 = list2;
                    object4 = ((Iterable)list2).iterator();
                    while ((n8 = (int)(object4.hasNext() ? 1 : 0)) != 0) {
                        object = (DownloadBean)object4.next();
                        object8 = new c$c((DownloadBean)object);
                        object3.add(object8);
                    }
                }
            }
        }
        object4 = this;
        this.a1((List)object2);
        n8 = object3.isEmpty();
        if (n8 != 0 && (n8 = object2.isEmpty()) != 0) {
            object = c$d.a;
            object2.add(object);
        }
        object2.addAll(0, object3);
        object3 = this.D0();
        if (object3 != null) {
            object2 = (Collection)object2;
            ((BaseQuickAdapter)object3).n1((Collection)object2);
        }
        this.b1();
    }

    private static final boolean x1(c c9) {
        Intrinsics.h(c9, "it");
        return c9 instanceof c$c;
    }

    public String E0() {
        String string2;
        String string3 = this.C0();
        boolean bl = Intrinsics.c(string3, string2 = "ugc_sub");
        string3 = bl ? "/download/ugc_my_downloading" : "/download/ugc_downloading";
        return string3;
    }

    protected void R0(DownloadBean object, View object2, int n8) {
        int n9;
        Intrinsics.h(object, "bean");
        Intrinsics.h(object2, "view");
        object2 = DownloadEsHelper.m.a();
        String string2 = ((DownloadBean)object).getResourceId();
        if (string2 == null) {
            string2 = ((DownloadBean)object).getUrl();
        }
        if ((object2 = ((DownloadEsHelper)object2).q(string2)) != null) {
            object = object2;
        }
        int n10 = ((DownloadBean)object).getStatus();
        n8 = 1;
        if (n10 != n8 && n10 != (n8 = 2) && n10 != (n9 = 3)) {
            n10 = this.v1((DownloadBean)object) ? 1 : 0;
            if (n10 == 0) {
                object2 = this.r1();
                n9 = 0;
                g$a.a((g)object2, (DownloadBean)object, false, n8, null);
            }
        } else {
            object2 = this.r1();
            object2.G((DownloadBean)object);
        }
    }

    public void S0(DownloadBean object, View view, int n8) {
        Intrinsics.h(object, "item");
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
        ((PopupManager)object2).J(view, 2);
        object = new UGCDownloadingListFragment$c();
        ((PopupManager)object2).B((u0$b)object);
    }

    protected void Y0(DownloadBean object, View view, int n8) {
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
        object2 = UGCDownloadOpenUtil.a;
        string2 = this.getPageName();
        ((UGCDownloadOpenUtil)object2).r(view, string2, n8, (DownloadBean)object);
    }

    public void initListener() {
        super.initListener();
        g g9 = this.r1();
        UGCDownloadingListFragment$b uGCDownloadingListFragment$b = this.n;
        g9.e(uGCDownloadingListFragment$b);
        this.s1();
    }

    public void initViewModel() {
        super.initViewModel();
        androidx.lifecycle.b0 b02 = this.x0().Q();
        d0 d02 = new d0(this);
        UGCDownloadingListFragment$d uGCDownloadingListFragment$d = new UGCDownloadingListFragment$d(d02);
        b02.j(this, uGCDownloadingListFragment$d);
    }

    public void onDestroy() {
        super.onDestroy();
        this.getMHandler().removeCallbacksAndMessages(null);
        g g9 = this.r1();
        UGCDownloadingListFragment$b uGCDownloadingListFragment$b = this.n;
        g9.x(uGCDownloadingListFragment$b);
    }
}

