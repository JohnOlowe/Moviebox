/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.ugc.fragment;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.DiffUtil$e;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$m;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.blankj.utilcode.util.a;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.view.StateView;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baseui.activity.k;
import com.transsion.baseui.fragment.PageStatusFragment;
import com.transsion.baseui.util.c;
import com.transsion.moviedetailapi.bean.Pager;
import com.transsion.ugcvideodetail.api.bean.UGCContent;
import com.transsion.ugcvideodetail.api.bean.UGCContentList;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsnet.downloader.R$id;
import com.transsnet.downloader.R$string;
import com.transsnet.downloader.ugc.activity.UGCMyDownloadsActivity;
import com.transsnet.downloader.ugc.adapter.UGCDownloadStaggeredAdapter;
import com.transsnet.downloader.ugc.adapter.c$b;
import com.transsnet.downloader.ugc.adapter.c$c;
import com.transsnet.downloader.ugc.adapter.c$e;
import com.transsnet.downloader.ugc.adapter.c$f;
import com.transsnet.downloader.ugc.fragment.UGCDownloadingListFragment;
import com.transsnet.downloader.ugc.fragment.UGCStaggeredListBaseFragment$a;
import com.transsnet.downloader.ugc.fragment.UGCStaggeredListBaseFragment$b;
import com.transsnet.downloader.ugc.fragment.UGCStaggeredListBaseFragment$c;
import com.transsnet.downloader.ugc.fragment.UGCStaggeredListBaseFragment$d;
import com.transsnet.downloader.ugc.fragment.UGCStaggeredListBaseFragment$special$$inlined$activityViewModels$default$2;
import com.transsnet.downloader.ugc.fragment.UGCStaggeredListBaseFragment$special$$inlined$activityViewModels$default$3;
import com.transsnet.downloader.ugc.fragment.UGCStaggeredListBaseFragment$special$$inlined$viewModels$default$3;
import com.transsnet.downloader.ugc.fragment.p0;
import com.transsnet.downloader.ugc.fragment.q0;
import com.transsnet.downloader.ugc.fragment.r0;
import com.transsnet.downloader.ugc.fragment.s0;
import com.transsnet.downloader.ugc.fragment.t0;
import com.transsnet.downloader.ugc.fragment.u0;
import com.transsnet.downloader.ugc.fragment.v0;
import com.transsnet.downloader.ugc.fragment.w0;
import com.transsnet.downloader.ugc.fragment.x0;
import com.transsnet.downloader.ugc.util.UGCDownloadOpenUtil;
import com.transsnet.downloader.ugc.viewmodel.UGCForYouViewModel;
import com.transsnet.downloader.ugc.widget.SafeStaggeredGridLayoutManager;
import com.transsnet.downloader.ugc.widget.UGCForyouLoadMoreView;
import com.transsnet.downloader.viewmodel.DownloadViewModel;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.flow.event.sync.event.DownloadRefreshEvent;
import com.transsnet.flow.event.sync.event.LocalVideoEvent;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.coroutines.a2;
import kotlinx.coroutines.y0;
import lg.a$a;
import nh.m;
import p6.b;
import p6.d;
import p6.e;
import py.n0;
import r6.f;

public abstract class UGCStaggeredListBaseFragment
extends PageStatusFragment {
    private final String a;
    private UGCDownloadStaggeredAdapter b;
    private final Lazy c;
    private final Lazy d;
    private final Lazy e;
    private sj.b f;
    private final Set g;
    private long h;
    private String i;
    private boolean j;
    private boolean k;

    public UGCStaggeredListBaseFragment() {
        LinkedHashSet linkedHashSet = this.getClass().getSimpleName();
        Object object = new StringBuilder();
        ((StringBuilder)object).append("UGCStaggered_");
        ((StringBuilder)object).append((String)((Object)linkedHashSet));
        linkedHashSet = ((StringBuilder)object).toString();
        this.a = linkedHashSet;
        linkedHashSet = Reflection.b(DownloadViewModel.class);
        super(this);
        Lambda lambda = new UGCStaggeredListBaseFragment$special$$inlined$activityViewModels$default$2(this);
        linkedHashSet = FragmentViewModelLazyKt.a(this, (KClass)((Object)linkedHashSet), (Function0)object, lambda);
        this.c = linkedHashSet;
        linkedHashSet = new LinkedHashSet(this);
        object = Reflection.b(UGCForYouViewModel.class);
        super((Function0)((Object)linkedHashSet));
        UGCStaggeredListBaseFragment$special$$inlined$viewModels$default$3 uGCStaggeredListBaseFragment$special$$inlined$viewModels$default$3 = new UGCStaggeredListBaseFragment$special$$inlined$viewModels$default$3((Function0)((Object)linkedHashSet), this);
        linkedHashSet = FragmentViewModelLazyKt.a(this, (KClass)object, lambda, uGCStaggeredListBaseFragment$special$$inlined$viewModels$default$3);
        this.d = linkedHashSet;
        linkedHashSet = Reflection.b(com.transsnet.downloader.ugc.viewmodel.b.class);
        object = new UGCStaggeredListBaseFragment$special$$inlined$activityViewModels$default$3(this);
        super(this);
        linkedHashSet = FragmentViewModelLazyKt.a(this, (KClass)((Object)linkedHashSet), (Function0)object, lambda);
        this.e = linkedHashSet;
        this.g = linkedHashSet = new LinkedHashSet();
        this.i = "ugc_home";
    }

    private final void G0() {
        Function1 function1 = new r0(this);
        AppScopeVMlProvider appScopeVMlProvider = AppScopeVMlProvider.INSTANCE;
        Class<FlowEventBus> clazz = FlowEventBus.class;
        FlowEventBus flowEventBus = (FlowEventBus)appScopeVMlProvider.getApplicationScopeViewModel(clazz);
        String string2 = LocalVideoEvent.class.getName();
        String string3 = "getName(...)";
        Intrinsics.g(string2, string3);
        Lifecycle$State lifecycle$State = Lifecycle$State.CREATED;
        a2 a22 = y0.c().d();
        flowEventBus.observeEvent(this, string2, lifecycle$State, a22, false, function1);
        function1 = new s0(this);
        flowEventBus = (FlowEventBus)appScopeVMlProvider.getApplicationScopeViewModel(clazz);
        string2 = DownloadRefreshEvent.class.getName();
        Intrinsics.g(string2, string3);
        a22 = y0.c().d();
        flowEventBus.observeEvent(this, string2, lifecycle$State, a22, false, function1);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static final Unit H0(UGCStaggeredListBaseFragment var0, LocalVideoEvent var1_1) {
        block19: {
            block20: {
                block21: {
                    block18: {
                        var2_3 = "value";
                        Intrinsics.h(var1_1, (String)var2_3);
                        try {
                            var3_4 = lg.a.a;
                            var4_5 = var0.a;
                            var2_3 = var1_1.getResourceId();
                            var5_6 = var1_1.getReadProgress();
                            var7_7 = (int)var1_1.isSeries();
                            var8_8 = new StringBuilder();
                            var9_9 = "LocalVideoEvent resourceId:";
                            var8_8.append(var9_9);
                            var8_8.append((String)var2_3);
                            var2_3 = ", readProgress:";
                            var8_8.append((String)var2_3);
                            var8_8.append(var5_6);
                            var2_3 = ", isSeries:";
                            var8_8.append((String)var2_3);
                            var8_8.append((boolean)var7_7);
                            var10_10 = var8_8.toString();
                            var7_7 = 4;
                            var8_8 = null;
                            var11_11 = false;
                            var12_12 = null;
                            a$a.f((a$a)var3_4, (String)var4_5, (String)var10_10, false, var7_7, null);
                            var2_3 = var0.b;
                            var13_13 = -1;
                            var14_14 = 0;
                            var4_5 = null;
                            if (var2_3 == null || (var2_3 = var2_3.getData()) == null) ** GOTO lbl73
                            var2_3 = var2_3.iterator();
                            var15_15 = 0;
                            var10_10 = null;
lbl39:
                            // 2 sources

                            while (var11_11 = var2_3.hasNext()) {
                                var12_12 = var2_3.next();
                                break block18;
                            }
                            ** GOTO lbl73
                        }
                        catch (Throwable var1_2) {
                            var10_10 = var1_2;
                            break block19;
                        }
                    }
                    var7_7 = (var12_12 = (com.transsnet.downloader.ugc.adapter.c)var12_12) instanceof c$c;
                    if (var7_7 == 0) break block21;
                    {
                        var12_12 = (c$c)var12_12;
                        var12_12 = var12_12.b();
                        var12_12 = var12_12.getResourceId();
                        var16_16 = var1_1.getResourceId();
                        var11_11 = Intrinsics.c(var12_12, var16_16);
                        ** GOTO lbl66
                    }
                }
                var7_7 = var12_12 instanceof c$b;
                if (var7_7 == 0) ** GOTO lbl64
                {
                    block24: {
                        block23: {
                            block22: {
                                var12_12 = (c$b)var12_12;
                                var12_12 = var12_12.b();
                                var12_12 = var12_12.getResourceId();
                                var16_16 = var1_1.getResourceId();
                                var11_11 = Intrinsics.c(var12_12, var16_16);
                                break block22;
lbl64:
                                // 1 sources

                                var11_11 = false;
                                var12_12 = null;
                            }
                            if (!var11_11) break block23;
                            var13_13 = var15_15;
                            break block24;
                        }
                        ++var15_15;
                        ** GOTO lbl39
                    }
                    if (var13_13 < 0) return Unit.a;
                    var2_3 = var0.b;
                    if (var2_3 != null) {
                        var14_14 = var2_3.getItemCount();
                    }
                    if (var13_13 >= var14_14) return Unit.a;
                    var2_3 = var0.b;
                    if (var2_3 != null) {
                        var2_3 = var2_3.getItem(var13_13);
                        var2_3 = (com.transsnet.downloader.ugc.adapter.c)var2_3;
                        break block20;
                    }
                    var2_3 = null;
                }
            }
            var14_14 = var2_3 instanceof c$c;
            var5_6 = 0L;
            if (var14_14 != 0) {
                var4_5 = var2_3;
                {
                    var4_5 = (c$c)var2_3;
                    var4_5 = var4_5.b();
                    var17_17 = var1_1.getReadProgress();
                    cfr_temp_0 = var17_17 - var5_6;
                    var7_7 = cfr_temp_0 == 0L ? 0 : (cfr_temp_0 < 0L ? -1 : 1);
                    if (var7_7 >= 0) {
                        var17_17 = var1_1.getReadProgress();
                        var4_5.setReadProgress(var17_17);
                    }
                    if ((var15_15 = (int)((cfr_temp_1 = (var17_17 = var1_1.getDuration()) - var5_6) == 0L ? 0 : (cfr_temp_1 < 0L ? -1 : 1))) >= 0) {
                        var5_6 = var1_1.getDuration();
                        var10_10 = var5_6;
                        var4_5.setDuration((Long)var10_10);
                    }
                    var2_3 = (c$c)var2_3;
                    var2_3 = var2_3.a((DownloadBean)var4_5);
                    var10_10 = var0.b;
                    if (var10_10 != null && (var10_10 = var10_10.getData()) != null) {
                        var2_3 = var10_10.set(var13_13, var2_3);
                        var2_3 = (com.transsnet.downloader.ugc.adapter.c)var2_3;
                    }
                    if (var19_19 = var1_1.getRefreshItemAll()) {
                        var1_1 = var0.b;
                        if (var1_1 == null) return Unit.a;
                        var1_1.notifyItemChanged(var13_13);
                        return Unit.a;
                    }
                    var1_1 = var0.b;
                    if (var1_1 == null) return Unit.a;
                    var1_1.notifyItemChanged(var13_13, var4_5);
                    return Unit.a;
                }
            }
            var14_14 = var2_3 instanceof c$b;
            if (var14_14 == 0) return Unit.a;
            var4_5 = var2_3;
            {
                var4_5 = (c$b)var2_3;
                var4_5 = var4_5.b();
                var17_18 = var1_1.getReadProgress();
                var7_7 = var17_18 == var5_6 ? 0 : (var17_18 < var5_6 ? -1 : 1);
                if (var7_7 >= 0) {
                    var17_18 = var1_1.getReadProgress();
                    var4_5.setReadProgress(var17_18);
                }
                if ((var15_15 = (int)((cfr_temp_2 = (var17_18 = var1_1.getDuration()) - var5_6) == 0L ? 0 : (cfr_temp_2 < 0L ? -1 : 1))) >= 0) {
                    var5_6 = var1_1.getDuration();
                    var10_10 = var5_6;
                    var4_5.setDuration((Long)var10_10);
                }
                var2_3 = (c$b)var2_3;
                var2_3 = var2_3.a((DownloadBean)var4_5);
                var10_10 = var0.b;
                if (var10_10 != null && (var10_10 = var10_10.getData()) != null) {
                    var2_3 = var10_10.set(var13_13, var2_3);
                    var2_3 = (com.transsnet.downloader.ugc.adapter.c)var2_3;
                }
                if (var19_20 = var1_1.getRefreshItemAll()) {
                    var1_1 = var0.b;
                    if (var1_1 == null) return Unit.a;
                    var1_1.notifyItemChanged(var13_13);
                    return Unit.a;
                }
                var1_1 = var0.b;
                if (var1_1 == null) return Unit.a;
                var1_1.notifyItemChanged(var13_13, var4_5);
                return Unit.a;
            }
        }
        var2_3 = lg.a.a;
        var3_4 = var0.a;
        var7_7 = 8;
        var8_8 = null;
        var4_5 = "LocalVideoEvent error";
        var11_11 = false;
        var12_12 = null;
        a$a.k((a$a)var2_3, (String)var3_4, (String)var4_5, var1_2, false, var7_7, null);
        return Unit.a;
    }

    /*
     * Exception decompiling
     */
    private static final Unit I0(UGCStaggeredListBaseFragment var0, DownloadRefreshEvent var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Back jump on a try block [egrp 13[TRYBLOCK] [13 : 181->186)] java.lang.Throwable
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.insertExceptionBlocks(Op02WithProcessedDataAndRefs.java:2283)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:415)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    private static final View L0(UGCStaggeredListBaseFragment uGCStaggeredListBaseFragment) {
        return uGCStaggeredListBaseFragment.getEmptyView(false);
    }

    private static final void M0(UGCStaggeredListBaseFragment uGCStaggeredListBaseFragment, BaseQuickAdapter object, View view, int n8) {
        Intrinsics.h(object, "adapter");
        Intrinsics.h(view, "view");
        c c9 = com.transsion.baseui.util.c.a;
        int n9 = view.getId();
        long l8 = 1000L;
        boolean bl = c9.a(n9, l8);
        if (bl) {
            return;
        }
        object = ((BaseQuickAdapter)object).getItem(n8);
        Intrinsics.f(object, "null cannot be cast to non-null type com.transsnet.downloader.ugc.adapter.UGCDownloadStaggeredItem");
        object = (com.transsnet.downloader.ugc.adapter.c)object;
        uGCStaggeredListBaseFragment.U0((com.transsnet.downloader.ugc.adapter.c)object, view, n8);
    }

    private static final void N0(UGCStaggeredListBaseFragment uGCStaggeredListBaseFragment, BaseQuickAdapter object, View view, int n8) {
        Intrinsics.h(object, "adapter");
        Intrinsics.h(view, "view");
        c c9 = com.transsion.baseui.util.c.a;
        int n9 = view.getId();
        long l8 = 1000L;
        boolean bl = c9.a(n9, l8);
        if (bl) {
            return;
        }
        object = ((BaseQuickAdapter)object).getItem(n8);
        Intrinsics.f(object, "null cannot be cast to non-null type com.transsnet.downloader.ugc.adapter.UGCDownloadStaggeredItem");
        object = (com.transsnet.downloader.ugc.adapter.c)object;
        uGCStaggeredListBaseFragment.T0((com.transsnet.downloader.ugc.adapter.c)object, view, n8);
    }

    private static final boolean O0(UGCStaggeredListBaseFragment uGCStaggeredListBaseFragment, BaseQuickAdapter object, View view, int n8) {
        Intrinsics.h(object, "adapter");
        Intrinsics.h(view, "view");
        object = ((BaseQuickAdapter)object).getItem(n8);
        Intrinsics.f(object, "null cannot be cast to non-null type com.transsnet.downloader.ugc.adapter.UGCDownloadStaggeredItem");
        object = (com.transsnet.downloader.ugc.adapter.c)object;
        uGCStaggeredListBaseFragment.V0((com.transsnet.downloader.ugc.adapter.c)object, view, n8);
        return false;
    }

    /*
     * Enabled aggressive block sorting
     */
    private static final Unit P0(UGCStaggeredListBaseFragment uGCStaggeredListBaseFragment, UGCContentList object) {
        Object object2;
        Object object3;
        ArrayList<Object> arrayList;
        Object object4 = uGCStaggeredListBaseFragment.getLogViewConfig();
        boolean bl = true;
        if (object4 != null) {
            ((hj.b)object4).k(bl);
        }
        if (object != null && (object4 = ((UGCContentList)object).getItems()) != null) {
            boolean bl2;
            object4 = (Iterable)object4;
            arrayList = new ArrayList<Object>();
            object4 = object4.iterator();
            while (bl2 = object4.hasNext()) {
                object3 = ((UGCContent)object4.next()).getVideo();
                if (object3 == null) continue;
                arrayList.add(object3);
            }
        } else {
            arrayList = CollectionsKt.l();
        }
        ArrayList<Object> arrayList2 = arrayList;
        if (object != null && (object4 = ((UGCContentList)object).getPager()) != null && (object4 = ((Pager)object4).getHasMore()) != null) {
            bl = (Boolean)object4;
        }
        boolean bl3 = bl;
        object = object != null && (object = ((UGCContentList)object).getPager()) != null ? ((Pager)object).getNextPage() : null;
        object4 = uGCStaggeredListBaseFragment.z0();
        bl = uGCStaggeredListBaseFragment.j;
        if (bl && (object2 = uGCStaggeredListBaseFragment.B0().h().f()) != null) {
            object2 = uGCStaggeredListBaseFragment.A0();
            bl = ((com.transsnet.downloader.ugc.viewmodel.b)object2).d((String)object4);
            if (!bl) {
                object2 = uGCStaggeredListBaseFragment.A0();
                ((com.transsnet.downloader.ugc.viewmodel.b)object2).g((String)object4, arrayList2, (String)object, bl3);
            } else {
                object2 = uGCStaggeredListBaseFragment.A0();
                ((com.transsnet.downloader.ugc.viewmodel.b)object2).f((String)object4, arrayList2, (String)object, bl3);
            }
        }
        object3 = uGCStaggeredListBaseFragment;
        UGCStaggeredListBaseFragment.i1(uGCStaggeredListBaseFragment, bl3, arrayList2, false, 4, null);
        return Unit.a;
    }

    private static final void f1(UGCStaggeredListBaseFragment object, UGCDownloadStaggeredAdapter object2) {
        boolean n8 = ((UGCStaggeredListBaseFragment)object).k;
        if (n8) {
            a$a a$a = lg.a.a;
            String string2 = ((UGCStaggeredListBaseFragment)object).a;
            a$a.f(a$a, string2, "foryou loadmore--- isLoadingForYou, skip", false, 4, null);
            return;
        }
        Object object3 = m.a;
        boolean bl = ((m)object3).e();
        Object var3_7 = null;
        int n9 = 1;
        if (bl) {
            int n10;
            int n11;
            object2 = ((UGCStaggeredListBaseFragment)object).A0();
            object3 = super.z0();
            if ((object2 = ((com.transsnet.downloader.ugc.viewmodel.b)object2).b((String)object3)) != null && (n11 = object2.length()) > 0 && ((object3 = ((UGCStaggeredListBaseFragment)object).B0().i()) == null || (n10 = object3.length()) == 0)) {
                object3 = ((UGCStaggeredListBaseFragment)object).B0();
                ((UGCForYouViewModel)object3).k((String)object2);
            }
            ((UGCStaggeredListBaseFragment)object).k = n9;
            object = ((UGCStaggeredListBaseFragment)object).B0();
            ((UGCForYouViewModel)object).g(false);
        } else {
            object = ((BaseQuickAdapter)object2).h0();
            object2 = null;
            r6.f.u((f)object, false, n9, null);
        }
    }

    public static /* synthetic */ void i1(UGCStaggeredListBaseFragment object, boolean bl, List list2, boolean bl2, int n8, Object object2) {
        if (object2 == null) {
            if ((n8 &= 4) != 0) {
                bl2 = false;
            }
            ((UGCStaggeredListBaseFragment)object).h1(bl, list2, bl2);
            return;
        }
        object = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateForYouList");
        throw object;
    }

    private final void initExposureHelper() {
        Object object = this.f;
        if (object != null) {
            return;
        }
        UGCStaggeredListBaseFragment$c uGCStaggeredListBaseFragment$c = new UGCStaggeredListBaseFragment$c(this);
        int n8 = 4;
        float f9 = 0.6f;
        sj.b b9 = object;
        object = new sj.b(f9, uGCStaggeredListBaseFragment$c, false, n8, null);
        int n9 = 2;
        ((sj.b)object).n(n9);
        this.f = object;
        object = (n0)this.getMViewBinding();
        if (object != null && (object = ((n0)object).b) != null) {
            b9 = this.f;
            Intrinsics.e(b9);
            ((RecyclerView)object).addOnScrollListener(b9);
        }
    }

    public static /* synthetic */ Unit j0(UGCStaggeredListBaseFragment uGCStaggeredListBaseFragment) {
        return UGCStaggeredListBaseFragment.y0(uGCStaggeredListBaseFragment);
    }

    private static final boolean j1(com.transsnet.downloader.ugc.adapter.c c9) {
        boolean bl;
        String string2 = "it";
        Intrinsics.h(c9, string2);
        boolean bl2 = c9 instanceof c$e;
        if (!bl2 && !(bl = c9 instanceof c$f)) {
            bl = false;
            c9 = null;
        } else {
            bl = true;
        }
        return bl;
    }

    public static /* synthetic */ boolean k0(com.transsnet.downloader.ugc.adapter.c c9) {
        return UGCStaggeredListBaseFragment.j1(c9);
    }

    public static /* synthetic */ void l0(UGCStaggeredListBaseFragment uGCStaggeredListBaseFragment, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        UGCStaggeredListBaseFragment.N0(uGCStaggeredListBaseFragment, baseQuickAdapter, view, n8);
    }

    public static /* synthetic */ Unit m0(UGCStaggeredListBaseFragment uGCStaggeredListBaseFragment, UGCContentList uGCContentList) {
        return UGCStaggeredListBaseFragment.P0(uGCStaggeredListBaseFragment, uGCContentList);
    }

    public static /* synthetic */ void n0(UGCStaggeredListBaseFragment uGCStaggeredListBaseFragment, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        UGCStaggeredListBaseFragment.M0(uGCStaggeredListBaseFragment, baseQuickAdapter, view, n8);
    }

    public static /* synthetic */ Unit o0(UGCStaggeredListBaseFragment uGCStaggeredListBaseFragment, DownloadRefreshEvent downloadRefreshEvent) {
        return UGCStaggeredListBaseFragment.I0(uGCStaggeredListBaseFragment, downloadRefreshEvent);
    }

    public static /* synthetic */ View p0(UGCStaggeredListBaseFragment uGCStaggeredListBaseFragment) {
        return UGCStaggeredListBaseFragment.L0(uGCStaggeredListBaseFragment);
    }

    public static /* synthetic */ void q0(UGCStaggeredListBaseFragment uGCStaggeredListBaseFragment, UGCDownloadStaggeredAdapter uGCDownloadStaggeredAdapter) {
        UGCStaggeredListBaseFragment.f1(uGCStaggeredListBaseFragment, uGCDownloadStaggeredAdapter);
    }

    public static /* synthetic */ boolean r0(UGCStaggeredListBaseFragment uGCStaggeredListBaseFragment, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        return UGCStaggeredListBaseFragment.O0(uGCStaggeredListBaseFragment, baseQuickAdapter, view, n8);
    }

    public static /* synthetic */ Unit s0(UGCStaggeredListBaseFragment uGCStaggeredListBaseFragment, LocalVideoEvent localVideoEvent) {
        return UGCStaggeredListBaseFragment.H0(uGCStaggeredListBaseFragment, localVideoEvent);
    }

    public static final /* synthetic */ Set t0(UGCStaggeredListBaseFragment uGCStaggeredListBaseFragment) {
        return uGCStaggeredListBaseFragment.g;
    }

    private static final Unit y0(UGCStaggeredListBaseFragment object) {
        Navigator navigator = TheRouter.c("/main/tab").K("bottomTab", "HOME");
        object = ((Fragment)object).requireContext();
        Navigator.x(navigator, (Context)object, null, 2, null);
        return Unit.a;
    }

    private final String z0() {
        return this.E0();
    }

    protected final com.transsnet.downloader.ugc.viewmodel.b A0() {
        return (com.transsnet.downloader.ugc.viewmodel.b)this.e.getValue();
    }

    protected final UGCForYouViewModel B0() {
        return (UGCForYouViewModel)this.d.getValue();
    }

    protected final String C0() {
        return this.i;
    }

    protected final UGCDownloadStaggeredAdapter D0() {
        return this.b;
    }

    public abstract String E0();

    public n0 F0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = n0.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    protected void J0() {
        Object object = (n0)this.getMViewBinding();
        if (object != null && (object = ((n0)object).b) != null) {
            int n8 = 1;
            int n9 = 2;
            Object object2 = new SafeStaggeredGridLayoutManager(n9, n8);
            ((StaggeredGridLayoutManager)object2).f0(n9);
            ((RecyclerView)object).setLayoutManager((RecyclerView$m)object2);
            object2 = this.b;
            ((RecyclerView)object).setAdapter((RecyclerView$Adapter)object2);
            object2 = this.w0();
            ((RecyclerView)object).addItemDecoration((RecyclerView$l)object2);
        }
    }

    protected void K0() {
        Object object = new u0(this);
        UGCDownloadStaggeredAdapter uGCDownloadStaggeredAdapter = new UGCDownloadStaggeredAdapter((Function0)object);
        object = this.v0();
        uGCDownloadStaggeredAdapter.R0((DiffUtil$e)object);
        object = new v0(this);
        uGCDownloadStaggeredAdapter.w1((d)object);
        int n8 = this instanceof UGCDownloadingListFragment;
        if (n8 != 0) {
            n8 = R$id.iv_more;
            int n9 = R$id.iv_cover;
            object = new int[]{n8, n9};
            uGCDownloadStaggeredAdapter.l((int[])object);
        } else {
            n8 = R$id.iv_more;
            object = new int[]{n8};
            uGCDownloadStaggeredAdapter.l((int[])object);
        }
        object = new w0(this);
        uGCDownloadStaggeredAdapter.s1((b)object);
        object = new x0(this);
        uGCDownloadStaggeredAdapter.y1((e)object);
        this.d1(uGCDownloadStaggeredAdapter);
        this.b = uGCDownloadStaggeredAdapter;
    }

    protected void Q0(DownloadBean downloadBean, View view, int n8) {
        Intrinsics.h(downloadBean, "bean");
        String string2 = "view";
        Intrinsics.h(view, string2);
        int n9 = downloadBean.getStatus();
        int n10 = 14;
        if (n9 == n10) {
            return;
        }
        n9 = downloadBean.getStatus();
        if (n9 == (n10 = 10)) {
            this.W0(downloadBean, n8);
            return;
        }
        this.Y0(downloadBean, view, n8);
    }

    protected void R0(DownloadBean downloadBean, View view, int n8) {
        Intrinsics.h(downloadBean, "bean");
        Intrinsics.h(view, "view");
    }

    public abstract void S0(DownloadBean var1, View var2, int var3);

    protected void T0(com.transsnet.downloader.ugc.adapter.c object, View view, int n8) {
        Intrinsics.h(object, "item");
        String string2 = "view";
        Intrinsics.h(view, string2);
        int n9 = object instanceof c$c;
        if (n9 != 0) {
            int n10;
            n9 = view.getId();
            if (n9 == (n10 = R$id.iv_more)) {
                object = ((c$c)object).b();
                this.S0((DownloadBean)object, view, n8);
            } else {
                n10 = R$id.iv_cover;
                if (n9 == n10) {
                    object = ((c$c)object).b();
                    this.Y0((DownloadBean)object, view, n8);
                }
            }
        } else {
            n9 = object instanceof c$b;
            if (n9 != 0) {
                int n11;
                n9 = view.getId();
                if (n9 == (n11 = R$id.iv_more)) {
                    object = ((c$b)object).b();
                    this.S0((DownloadBean)object, view, n8);
                } else {
                    n11 = R$id.iv_cover;
                    if (n9 == n11) {
                        object = ((c$b)object).b();
                        this.Y0((DownloadBean)object, view, n8);
                    }
                }
            }
        }
    }

    protected void U0(com.transsnet.downloader.ugc.adapter.c object, View view, int n8) {
        Intrinsics.h(object, "item");
        Object object2 = "view";
        Intrinsics.h(view, (String)object2);
        boolean bl = object instanceof c$c;
        if (bl) {
            object2 = ((c$c)(object = (c$c)object)).b();
            bl = ((DownloadBean)object2).isMore();
            if (bl) {
                this.Z0();
            } else {
                object = ((c$c)object).b();
                this.R0((DownloadBean)object, view, n8);
            }
        } else {
            bl = object instanceof c$b;
            if (bl) {
                object = ((c$b)object).b();
                this.Q0((DownloadBean)object, view, n8);
            } else {
                boolean bl2 = object instanceof c$e;
                if (bl2) {
                    object = ((c$e)object).a();
                    this.X0((UGCVideo)object, n8);
                }
            }
        }
    }

    protected void V0(com.transsnet.downloader.ugc.adapter.c object, View view, int n8) {
        Intrinsics.h(object, "item");
        Intrinsics.h(view, "view");
        c c9 = com.transsion.baseui.util.c.a;
        int n9 = view.getId();
        long l8 = 1000L;
        boolean bl = c9.a(n9, l8);
        if (bl) {
            return;
        }
        bl = object instanceof c$c;
        if (bl) {
            object = ((c$c)object).b();
            this.S0((DownloadBean)object, view, n8);
        } else {
            bl = object instanceof c$b;
            if (bl) {
                object = ((c$b)object).b();
                this.S0((DownloadBean)object, view, n8);
            }
        }
    }

    protected void W0(DownloadBean object, int n8) {
        int n9;
        Intrinsics.h(object, "bean");
        Object object2 = this.getView();
        object2 = object2 != null ? ((View)object2).getContext() : null;
        boolean bl = object2 instanceof AppCompatActivity;
        object2 = bl ? (AppCompatActivity)object2 : null;
        if (object2 == null) {
            return;
        }
        Navigator navigator = TheRouter.c("/download/ugc_collection_list");
        Object object3 = ((DownloadBean)object).getUgcVideoCollectionId();
        String string2 = "Collection";
        String string3 = "name";
        if (object3 != null && (n9 = object3.length()) != 0) {
            object3 = ((DownloadBean)object).getUgcVideoCollectionName();
            if (object3 != null) {
                string2 = object3;
            }
            object3 = navigator.K(string3, string2);
            string2 = "collection_id";
            object = ((DownloadBean)object).getUgcVideoCollectionId();
            ((Navigator)object3).K(string2, (String)object);
        } else {
            object3 = ((DownloadBean)object).getSubjectName();
            if (object3 != null) {
                string2 = object3;
            }
            object3 = navigator.K(string3, string2);
            string2 = "subject_id";
            object = ((DownloadBean)object).getSubjectId();
            ((Navigator)object3).K(string2, (String)object);
        }
        Navigator.x(navigator.F("parent_position", n8), (Context)object2, null, 2, null);
    }

    protected void X0(UGCVideo uGCVideo, int n8) {
        int n9;
        Intrinsics.h(uGCVideo, "video");
        Object object = uGCVideo.getUgcVideoId();
        if (object != null && (n9 = object.length()) != 0) {
            n9 = 1;
            pv.b.b(uGCVideo, null, n9, null);
            object = com.transsnet.downloader.ugc.util.e.a;
            String string2 = this.getPageName();
            ((com.transsnet.downloader.ugc.util.e)object).b(string2, uGCVideo, n8);
        }
    }

    protected void Y0(DownloadBean downloadBean, View view, int n8) {
        Intrinsics.h(downloadBean, "bean");
        Intrinsics.h(view, "view");
        UGCDownloadOpenUtil uGCDownloadOpenUtil = UGCDownloadOpenUtil.a;
        String string2 = this.getPageName();
        uGCDownloadOpenUtil.r(view, string2, n8, downloadBean);
    }

    protected void Z0() {
        Activity activity = com.blankj.utilcode.util.a.b();
        boolean bl = activity instanceof AppCompatActivity;
        activity = bl ? (AppCompatActivity)activity : null;
        if (activity == null) {
            return;
        }
        Navigator.x(TheRouter.c("/download/ugc_my_downloads"), activity, null, 2, null);
    }

    protected final void a1(List list2) {
        Intrinsics.h(list2, "currentList");
        Object object = this.i;
        ArrayList<Object> arrayList = "ugc_home";
        boolean bl = Intrinsics.c(object, arrayList);
        if (bl) {
            boolean bl2;
            Object object2;
            Object object3;
            boolean bl3;
            boolean bl4;
            Object object4;
            Object object5;
            boolean bl5;
            object = list2;
            object = list2;
            arrayList = new ArrayList<Object>();
            object = object.iterator();
            while (bl5 = object.hasNext()) {
                object4 = object5 = object.next();
                object4 = (com.transsnet.downloader.ugc.adapter.c)object5;
                bl4 = object4 instanceof c$e;
                if (!bl4 && !(bl3 = object4 instanceof c$f)) continue;
                arrayList.add(object5);
            }
            object = new ArrayList();
            object5 = arrayList.iterator();
            while (bl3 = object5.hasNext()) {
                object4 = object5.next();
                bl4 = object4 instanceof c$e;
                if (!bl4) continue;
                object.add(object4);
            }
            object5 = new ArrayList();
            object = object.iterator();
            while (bl3 = object.hasNext()) {
                object4 = ((c$e)object.next()).a().getUgcVideoId();
                if (object4 == null) continue;
                object5.add(object4);
            }
            object = CollectionsKt.W0((Iterable)object5);
            object5 = this.b;
            if (object5 != null && (object5 = ((BaseQuickAdapter)object5).getData()) != null) {
                object5 = (Iterable)object5;
                object4 = new ArrayList();
                object5 = object5.iterator();
                while (bl4 = object5.hasNext()) {
                    object3 = object5.next();
                    object2 = object3;
                    object2 = (com.transsnet.downloader.ugc.adapter.c)object3;
                    boolean bl6 = object2 instanceof c$e;
                    if (!bl6 && !(bl2 = object2 instanceof c$f)) continue;
                    object4.add(object3);
                }
            } else {
                object4 = CollectionsKt.l();
            }
            object4 = (Iterable)object4;
            object5 = object4.iterator();
            block4: while (bl3 = object5.hasNext()) {
                object4 = (com.transsnet.downloader.ugc.adapter.c)object5.next();
                bl4 = object4 instanceof c$f;
                if (bl4) {
                    bl4 = arrayList.isEmpty();
                    if (!bl4) {
                        object3 = arrayList.iterator();
                        while (bl2 = object3.hasNext()) {
                            object2 = (com.transsnet.downloader.ugc.adapter.c)object3.next();
                            bl2 = object2 instanceof c$f;
                            if (!bl2) continue;
                            continue block4;
                        }
                    }
                    list2.add(object4);
                    continue;
                }
                bl4 = object4 instanceof c$e;
                if (!bl4) continue;
                object3 = object4;
                object3 = ((c$e)object4).a().getUgcVideoId();
                if (object3 == null || (bl4 = object.contains(object3))) continue;
                list2.add(object4);
            }
        }
    }

    protected final void b1() {
        Object object = this.i;
        Object object2 = "ugc_home";
        boolean bl = Intrinsics.c(object, object2);
        if (!bl) {
            return;
        }
        object = this.z0();
        object2 = this.A0();
        boolean n8 = ((com.transsnet.downloader.ugc.viewmodel.b)object2).d((String)object);
        boolean bl2 = true;
        if (n8) {
            a$a a$a = lg.a.a;
            String string2 = this.a;
            int n9 = this.A0().c((String)object).size();
            CharSequence charSequence = new StringBuilder();
            charSequence.append("requestForYouIfNeeded: use cached data, cacheKey=");
            charSequence.append((String)object);
            charSequence.append(", size=");
            charSequence.append(n9);
            charSequence = charSequence.toString();
            a$a.f(a$a, string2, (String)charSequence, false, 4, null);
            object2 = this.A0().c((String)object);
            bl = this.A0().e((String)object);
            this.h1(bl, (List)object2, bl2);
            this.j = bl2;
            return;
        }
        bl = this.j;
        if (!bl && (object = this.B0().h().f()) == null && (bl = ((m)(object = m.a)).e())) {
            this.j = bl2;
            this.k = bl2;
            object = this.B0();
            ((UGCForYouViewModel)object).g(bl2);
        }
    }

    protected final void c1(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.i = string2;
    }

    protected void d1(UGCDownloadStaggeredAdapter uGCDownloadStaggeredAdapter) {
        Intrinsics.h(uGCDownloadStaggeredAdapter, "adapter");
    }

    protected void e1() {
        UGCDownloadStaggeredAdapter uGCDownloadStaggeredAdapter = this.b;
        if (uGCDownloadStaggeredAdapter != null) {
            f f9 = uGCDownloadStaggeredAdapter.h0();
            int n8 = 1;
            f9.z(n8 != 0);
            uGCDownloadStaggeredAdapter.h0().y(n8 != 0);
            f9 = uGCDownloadStaggeredAdapter.h0();
            n8 = 3;
            f9.E(n8);
            f9 = uGCDownloadStaggeredAdapter.h0();
            Object object = new UGCForyouLoadMoreView();
            f9.C((q6.a)object);
            f9 = uGCDownloadStaggeredAdapter.h0();
            object = new t0(this, uGCDownloadStaggeredAdapter);
            f9.D((p6.f)object);
        }
    }

    protected final boolean g1(int n8, long l8) {
        DownloadBean downloadBean = null;
        if (n8 >= 0) {
            boolean bl;
            int n9;
            Object object = this.b;
            if (object != null) {
                n9 = ((BaseQuickAdapter)object).getItemCount();
            } else {
                n9 = 0;
                object = null;
            }
            if (n8 < n9 && (object = this.b) != null && (object = (com.transsnet.downloader.ugc.adapter.c)((BaseQuickAdapter)object).getItem(n8)) != null && (bl = object instanceof c$b)) {
                object = (c$b)object;
                downloadBean = ((c$b)object).b();
                downloadBean.setReadProgress(l8);
                Object object2 = ((c$b)object).a(downloadBean);
                Object object3 = this.b;
                if (object3 != null && (object3 = ((BaseQuickAdapter)object3).getData()) != null) {
                    object2 = (com.transsnet.downloader.ugc.adapter.c)object3.set(n8, object2);
                }
                if ((object2 = this.b) != null) {
                    ((RecyclerView$Adapter)object2).notifyItemChanged(n8, downloadBean);
                }
                return true;
            }
        }
        return false;
    }

    public View getEmptyView(boolean bl) {
        Object object = this.requireContext();
        Intrinsics.g(object, "requireContext(...)");
        StateView stateView = new StateView((Context)object);
        object = stateView.getContext();
        int n8 = R$string.download_no_historical_tips;
        String string2 = ((Context)object).getString(n8);
        String string3 = "getString(...)";
        Intrinsics.g(string2, string3);
        object = stateView;
        stateView.showData(4, 6, false, "", string2);
        object = stateView.getContext();
        n8 = R$string.download_empty_find_free_source;
        object = ((Context)object).getString(n8);
        Intrinsics.g(object, string3);
        stateView.setReTryTxt((String)object);
        object = new p0(this);
        stateView.retry((Function0)object);
        return stateView;
    }

    public final String getPageName() {
        String string2 = this.i;
        String string3 = "ugc_home";
        boolean bl = Intrinsics.c(string2, string3);
        string2 = bl ? "/download/ugc_download" : "/download/ugc_my_download";
        return string2;
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    protected final String getTAG() {
        return this.a;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    protected void h1(boolean var1_1, List var2_2, boolean var3_3) {
        var4_4 = this;
        var5_5 = var1_1;
        this.k = false;
        var6_6 = this.i;
        var7_7 = "ugc_home";
        var8_8 = Intrinsics.c(var6_6, var7_7);
        if (!var8_8) {
            return;
        }
        var6_6 = this.b;
        if (var6_6 == null || (var6_6 = var6_6.getData()) == null || (var6_6 = CollectionsKt.U0((Collection)var6_6)) == null) {
            var6_6 = new ArrayList();
        }
        if (var3_3) {
            var7_7 = new Object();
            CollectionsKt.I(var6_6, var7_7);
        }
        var7_7 = var6_6;
        var7_7 = (Iterable)var6_6;
        var9_9 = var7_7 instanceof Collection;
        var10_10 = 1;
        if (var9_9 == 0) ** GOTO lbl-1000
        var11_11 = var7_7;
        var11_11 = (Collection)var7_7;
        var9_9 = var11_11.isEmpty();
        if (var9_9 != 0) {
            while (true) {
                var9_9 = 0;
                var11_11 = null;
                break;
            }
        } else lbl-1000:
        // 2 sources

        {
            var11_11 = var7_7.iterator();
            do {
                if (!(var12_12 = var11_11.hasNext())) ** continue;
            } while (!(var14_14 = (var13_13 = (com.transsnet.downloader.ugc.adapter.c)var11_11.next()) instanceof c$e) && !(var12_12 = var13_13 instanceof c$f));
            var9_9 = var10_10;
        }
        var13_13 = var2_2;
        var13_13 = var2_2;
        var14_14 = false;
        if (var13_13 != null && !(var12_12 = var13_13.isEmpty())) {
            if (var9_9 == 0) {
                var7_7 = c$f.a;
                var6_6.add(var7_7);
                var7_7 = var2_2;
                var7_7 = ((Iterable)var2_2).iterator();
                while ((var9_9 = var7_7.hasNext()) != 0) {
                    var11_11 = (UGCVideo)var7_7.next();
                    var13_13 = new c$e((UGCVideo)var11_11);
                    var6_6.add(var13_13);
                }
                var7_7 = var4_4.g;
                var7_7.clear();
            } else {
                var11_11 = new ArrayList();
                var7_7 = var7_7.iterator();
                while (var12_12 = var7_7.hasNext()) {
                    var13_13 = var7_7.next();
                    var15_15 = var13_13 instanceof c$e;
                    if (var15_15 == 0) continue;
                    var11_11.add(var13_13);
                }
                var7_7 = new Object();
                var11_11 = var11_11.iterator();
                while (var12_12 = var11_11.hasNext()) {
                    var13_13 = ((c$e)var11_11.next()).a().getUgcVideoId();
                    if (var13_13 == null) continue;
                    var7_7.add(var13_13);
                }
                var7_7 = CollectionsKt.W0(var7_7);
                var11_11 = var2_2;
                var11_11 = var2_2;
                var13_13 = new ArrayList();
                var11_11 = var11_11.iterator();
                while ((var15_15 = var11_11.hasNext()) != 0) {
                    var16_16 /* !! */  = var11_11.next();
                    var17_18 = var16_16 /* !! */ ;
                    var17_18 = ((UGCVideo)var16_16 /* !! */ ).getUgcVideoId();
                    if (var17_18 == null || (var18_20 = var7_7.contains(var17_18))) continue;
                    var13_13.add(var16_16 /* !! */ );
                }
                var19_21 = var13_13.isEmpty();
                if (var19_21) {
                    var16_16 /* !! */  = lg.a.a;
                    var17_18 = var4_4.a;
                    var20_22 = 4;
                    var21_24 = "updateForYouList: \u6240\u6709\u89c6\u9891\u90fd\u5df2\u5b58\u5728\uff0c\u8df3\u8fc7\u6dfb\u52a0";
                    a$a.z(var16_16 /* !! */ , var17_18, var21_24, false, var20_22, null);
                } else {
                    var22_27 = lg.a.a;
                    var7_7 = var4_4.a;
                    var9_9 = var13_13.size();
                    var15_15 = var2_2.size();
                    var17_18 = new StringBuilder();
                    var21_25 = "updateForYouList: \u8fc7\u6ee4\u540e\u65b0\u589e ";
                    var17_18.append(var21_25);
                    var17_18.append(var9_9);
                    var17_18.append(" \u4e2a\u89c6\u9891\uff08\u539f\u59cb ");
                    var17_18.append(var15_15);
                    var11_11 = " \u4e2a\uff09";
                    var17_18.append((String)var11_11);
                    var23_28 = var17_18.toString();
                    var24_29 = 4;
                    a$a.f(var22_27, (String)var7_7, var23_28, false, var24_29, null);
                    var7_7 = var13_13.iterator();
                    while ((var9_9 = (int)var7_7.hasNext()) != 0) {
                        var11_11 = (UGCVideo)var7_7.next();
                        var13_13 = new c$e((UGCVideo)var11_11);
                        var6_6.add(var13_13);
                    }
                }
            }
            var7_7 = var4_4.b;
            if (var7_7 != null) {
                var6_6 = (Collection)var6_6;
                var7_7.n1((Collection)var6_6);
            }
            if (var5_5) {
                var25_30 = var4_4.b;
                if (var25_30 != null && (var25_30 = var25_30.h0()) != null) {
                    var25_30.s();
                }
            } else {
                var25_31 = var4_4.b;
                if (var25_31 != null && (var25_31 = var25_31.h0()) != null) {
                    r6.f.u((f)var25_31, false, var10_10, null);
                }
            }
            return;
        }
        var16_17 = lg.a.a;
        var17_19 = var4_4.a;
        var6_6 = new StringBuilder();
        var6_6.append("foryou list is empty\uff0chasExistingForYou:");
        var6_6.append((boolean)var9_9);
        var7_7 = ", hasMore:";
        var6_6.append((String)var7_7);
        var6_6.append(var5_5);
        var21_26 = var6_6.toString();
        var20_23 = 4;
        a$a.z(var16_17, var17_19, var21_26, false, var20_23, null);
        if (var5_5) {
            var25_32 = var4_4.b;
            if (var25_32 != null && (var25_32 = var25_32.h0()) != null) {
                var25_32.v();
            }
        } else {
            var25_33 = var4_4.b;
            if (var25_33 != null && (var25_33 = var25_33.h0()) != null) {
                r6.f.u((f)var25_33, false, var10_10, null);
            }
        }
    }

    public void initListener() {
        this.G0();
    }

    public void initViewData() {
        String string2;
        Object object = this.getLogViewConfig();
        if (object != null && (object = ((hj.b)object).g()) != null) {
            string2 = "page_tab_name";
            String string3 = this.E0();
            object = ((HashMap)object).put(string2, string3);
        }
        this.K0();
        this.J0();
        object = this.i;
        string2 = "ugc_home";
        boolean bl = Intrinsics.c(object, string2);
        if (bl) {
            this.e1();
            this.initExposureHelper();
        }
    }

    public void initViewModel() {
        Object object = this.i;
        Object object2 = "ugc_home";
        boolean bl = Intrinsics.c(object, object2);
        if (bl) {
            object = this.B0().h();
            object2 = new q0(this);
            UGCStaggeredListBaseFragment$d uGCStaggeredListBaseFragment$d = new UGCStaggeredListBaseFragment$d((Function1)object2);
            ((LiveData)object).j(this, uGCStaggeredListBaseFragment$d);
        }
    }

    public boolean isAudioShowNoNetworkLayout() {
        return false;
    }

    public hj.b newLogViewConfig() {
        String string2 = this.getPageName();
        hj.b b9 = new hj.b(string2, false, 2, null);
        return b9;
    }

    public void onCreate(Bundle object) {
        long l8;
        super.onCreate((Bundle)object);
        this.h = l8 = System.currentTimeMillis();
        object = this.getActivity();
        boolean bl = object instanceof UGCMyDownloadsActivity;
        object = bl ? "ugc_sub" : "ugc_home";
        this.i = object;
    }

    public void onDestroyView() {
        super.onDestroyView();
        sj.b b9 = this.f;
        if (b9 != null) {
            b9.f();
        }
        this.f = null;
        this.g.clear();
    }

    public void onHiddenChanged(boolean bl) {
        super.onHiddenChanged(bl);
        boolean bl2 = this.isResumed();
        if (bl2) {
            if (bl) {
                this.logPause();
                sj.b b9 = this.f;
                if (b9 != null) {
                    b9.f();
                }
            } else {
                this.logResume();
            }
        }
        com.transsion.baseui.activity.k.h(null, this, bl, null, 9, null);
    }

    public void retryLoadData() {
    }

    protected final void u0() {
        long l8 = this.h;
        long l9 = 0L;
        long l10 = l8 - l9;
        long l11 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (l11 > 0) {
            l8 = System.currentTimeMillis();
            l9 = this.h;
            l8 -= l9;
            Object object = this.getLogViewConfig();
            if (object != null && (object = ((hj.b)object).g()) != null) {
                String string2 = "load_duration";
                String string3 = String.valueOf(l8);
                string3 = ((HashMap)object).put(string2, string3);
            }
        }
    }

    protected DiffUtil$e v0() {
        UGCStaggeredListBaseFragment$a uGCStaggeredListBaseFragment$a = new UGCStaggeredListBaseFragment$a();
        return uGCStaggeredListBaseFragment$a;
    }

    protected RecyclerView$l w0() {
        UGCStaggeredListBaseFragment$b uGCStaggeredListBaseFragment$b = new UGCStaggeredListBaseFragment$b();
        return uGCStaggeredListBaseFragment$b;
    }

    protected final DownloadViewModel x0() {
        return (DownloadViewModel)this.c.getValue();
    }
}

