/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.audio.fragment;

import android.app.Application;
import android.content.Context;
import android.os.BaseBundle;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$m;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout$j;
import ao.e;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.view.layoutmanager.NpaLinearLayoutManager;
import com.transsion.audio.adapter.SubjectListAdapter;
import com.transsion.audio.adapter.SubjectListAdapter$a;
import com.transsion.audio.fragment.AudioBottomSheetFragment;
import com.transsion.audio.fragment.SubjectListFragment$a;
import com.transsion.audio.fragment.SubjectListFragment$b;
import com.transsion.audio.fragment.SubjectListFragment$initView$1$3;
import com.transsion.audio.fragment.SubjectListFragment$onCompletion$1;
import com.transsion.audio.fragment.SubjectListFragment$onPlayError$1;
import com.transsion.audio.fragment.SubjectListFragment$onPrepare$1;
import com.transsion.audio.fragment.SubjectListFragment$onProgress$1;
import com.transsion.audio.fragment.SubjectListFragment$special$$inlined$viewModels$default$1;
import com.transsion.audio.fragment.SubjectListFragment$special$$inlined$viewModels$default$2;
import com.transsion.audio.fragment.SubjectListFragment$special$$inlined$viewModels$default$3;
import com.transsion.audio.fragment.h;
import com.transsion.audio.fragment.i;
import com.transsion.audio.fragment.j;
import com.transsion.audio.fragment.k;
import com.transsion.audio.fragment.l;
import com.transsion.audio.fragment.m;
import com.transsion.audio.fragment.n;
import com.transsion.audio.fragment.o;
import com.transsion.audio.viewmodel.HistoryListManager;
import com.transsion.audio.viewmodel.SubjectListViewModel;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.AppDatabase$g1;
import com.transsion.baselib.db.audio.AudioBean;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.moviedetailapi.DownloadItem;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.MediaType;
import com.transsion.moviedetailapi.bean.Pager;
import com.transsion.player.orplayer.PlayError;
import com.transsion.player.orplayer.f;
import com.transsion.room.api.IAudioApi;
import com.transsnet.downloader.bean.DownloadListBean;
import ej.f$a;
import ej.f$b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import jj.a;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import lg.a$a;
import mo.c;
import mo.d;
import uh.b;
import uh.b$a;

public final class SubjectListFragment
extends BaseFragment
implements f {
    public static final SubjectListFragment$a q;
    private static final String r;
    private String a;
    private SubjectListAdapter b;
    private String c;
    private String d;
    private String e;
    private AudioBottomSheetFragment f;
    private int g;
    private int h;
    private int i;
    private int j;
    private int k;
    private final Lazy l;
    private final Lazy m;
    private final Lazy n;
    private String o;
    private AtomicBoolean p;

    static {
        SubjectListFragment$a subjectListFragment$a;
        q = subjectListFragment$a = new SubjectListFragment$a(null);
        r = "SubjectListFragment";
    }

    public SubjectListFragment() {
        int n8;
        Object object = "";
        this.a = object;
        this.c = object;
        this.d = object;
        this.e = object;
        this.h = n8 = 1;
        this.i = 8;
        this.j = n8;
        this.k = n8;
        Object object2 = new SubjectListFragment$special$$inlined$viewModels$default$1(this);
        KClass kClass = Reflection.b(SubjectListViewModel.class);
        SubjectListFragment$special$$inlined$viewModels$default$2 subjectListFragment$special$$inlined$viewModels$default$2 = new SubjectListFragment$special$$inlined$viewModels$default$2((Function0)object2);
        SubjectListFragment$special$$inlined$viewModels$default$3 subjectListFragment$special$$inlined$viewModels$default$3 = new SubjectListFragment$special$$inlined$viewModels$default$3((Function0)object2, this);
        this.l = object2 = FragmentViewModelLazyKt.a(this, kClass, subjectListFragment$special$$inlined$viewModels$default$2, subjectListFragment$special$$inlined$viewModels$default$3);
        object2 = new m();
        this.m = object2 = LazyKt.b((Function0)object2);
        object2 = new n();
        this.n = object2 = LazyKt.b((Function0)object2);
        this.o = object;
        this.p = object = new AtomicBoolean(false);
    }

    private static final Unit A0(SubjectListFragment subjectListFragment, DownloadListBean downloadListBean) {
        subjectListFragment.I0(downloadListBean);
        return Unit.a;
    }

    private static final void B0(SubjectListFragment subjectListFragment) {
        subjectListFragment.loadMore();
    }

    private static final void C0(BaseQuickAdapter object, View object2, int n8) {
        Intrinsics.h(object, "adapter");
        String string2 = "view";
        Intrinsics.h(object2, string2);
        object = ((BaseQuickAdapter)object).getItem(n8);
        boolean bl = object instanceof DownloadItem;
        if (bl) {
            object2 = ((DownloadItem)(object = (DownloadItem)object)).getPostId();
            bl = TextUtils.isEmpty((CharSequence)object2);
            if (bl) {
                uh.b.a.e("This page is unavailable");
                return;
            }
            object2 = TheRouter.c("/post/detail");
            string2 = "audio_list";
            object2 = ((Navigator)object2).K("page_from", string2);
            object = ((DownloadItem)object).getPostId();
            object = ((Navigator)object2).K("id", (String)object);
            object2 = MediaType.AUDIO.getValue();
            String string3 = "media_type";
            object = ((Navigator)object).K(string3, (String)object2);
            object2 = "video_load_more";
            n8 = 1;
            object = ((Navigator)object).z((String)object2, n8 != 0);
            ak.k.p((Navigator)object);
        }
    }

    private static final void D0(SubjectListFragment subjectListFragment) {
        subjectListFragment.u0();
    }

    private final void E0(boolean bl, int n8, int n9) {
        SubjectListViewModel subjectListViewModel = this.w0();
        String string2 = this.c;
        String string3 = String.valueOf(n8);
        SubjectListViewModel.h(subjectListViewModel, bl, string2, string3, n9, 0, 0, 0, 48, null);
    }

    static /* synthetic */ void F0(SubjectListFragment subjectListFragment, boolean bl, int n8, int n9, int n10, Object object) {
        if ((n10 &= 4) != 0) {
            n9 = 8;
        }
        subjectListFragment.E0(bl, n8, n9);
    }

    private static final IAudioApi G0() {
        Object[] objectArray = new Object[]{};
        return (IAudioApi)TheRouter.d(IAudioApi.class, objectArray);
    }

    private final void H0(DownloadItem object, AudioBean object2) {
        Object object3;
        Object object4 = this.b;
        if (object4 != null && (object4 = ((BaseQuickAdapter)object4).getData()) != null) {
            boolean bl;
            object4 = ((Iterable)object4).iterator();
            int n8 = 0;
            while (bl = object4.hasNext()) {
                object3 = object4.next();
                int n9 = n8 + 1;
                if (n8 < 0) {
                    CollectionsKt.u();
                }
                if ((bl = Intrinsics.c(object, object3 = (DownloadItem)object3)) && (object3 = this.b) != null) {
                    ((RecyclerView$Adapter)object3).notifyItemChanged(n8, object);
                }
                n8 = n9;
            }
        }
        long l8 = (object2 = ((AudioBean)object2).getReadProcess()) != null ? (Long)object2 : 0L;
        String string2 = ((DownloadItem)object).getUrl();
        if ((object = ((DownloadItem)object).getUrl()) == null) {
            object = "";
        }
        object3 = object2;
        object2 = new e(string2, (String)object, 0, null, null, 28, null);
        this.onProgress(l8, (e)object2);
    }

    /*
     * WARNING - void declaration
     */
    private final void I0(DownloadListBean object) {
        Object object2;
        int n9;
        Object object3;
        Object object4;
        if (object == null || (object4 = ((DownloadListBean)object).getCover()) == null || (object4 = ((Cover)object4).getUrl()) == null) {
            object4 = "";
        }
        object3 = (object3 = (bj.c)this.getMViewBinding()) != null ? ((bj.c)object3).c : null;
        Object object5 = this.getContext();
        if (object5 != null && (n9 = TextUtils.isEmpty((CharSequence)object4)) == 0 && object3 != null) {
            object2 = ej.f.a;
            object5 = ((f$a)object2).m((Context)object5);
            object4 = ((f$b)object5).g((String)object4);
            ((f$b)object4).d((ImageView)object3);
        }
        if ((object4 = (bj.c)this.getMViewBinding()) != null && (object4 = ((bj.c)object4).d) != null) {
            object3 = new o(this, (DownloadListBean)object);
            ((View)object4).setOnClickListener((View.OnClickListener)object3);
        }
        if ((object4 = (bj.c)this.getMViewBinding()) != null && (object4 = ((bj.c)object4).g) != null) {
            object3 = object != null ? ((DownloadListBean)object).getSubjectTitle() : null;
            ((TextView)object4).setText((CharSequence)object3);
        }
        if (object != null) {
            object4 = ((DownloadListBean)object).getItems();
        } else {
            boolean n8 = false;
            object4 = null;
        }
        object3 = null;
        int n8 = 1;
        if (object4 != null && (n9 = object4.isEmpty()) == 0) {
            object2 = this.b;
            if (object2 != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null && (n9 = object2.isEmpty()) == n8) {
                object = this.b;
                if (object != null) {
                    object4 = (Collection)object4;
                    ((BaseQuickAdapter)object).n1((Collection)object4);
                }
            } else {
                boolean bl;
                boolean bl2;
                object2 = this.b;
                if (object2 == null || (object2 = ((BaseQuickAdapter)object2).getData()) == null) {
                    object2 = CollectionsKt.l();
                }
                object4 = (Iterable)object4;
                ArrayList arrayList = new ArrayList();
                object4 = object4.iterator();
                while (bl2 = object4.hasNext()) {
                    Object e9;
                    Object object6 = e9 = object4.next();
                    object6 = (DownloadItem)e9;
                    boolean bl3 = object2.contains(object6);
                    if (bl3) continue;
                    arrayList.add(e9);
                }
                boolean bl4 = ((DownloadListBean)object).getLoadMore();
                if (bl4) {
                    int n10;
                    void var7_11;
                    object4 = this.b;
                    if (object4 != null) {
                        ((BaseQuickAdapter)object4).q(arrayList);
                    }
                    if ((object4 = ((DownloadListBean)object).getPager()) != null && (object4 = ((Pager)object4).getNextPage()) != null) {
                        int n11 = Integer.parseInt((String)object4);
                    } else {
                        int n12 = n8;
                    }
                    this.j = var7_11;
                    object4 = this.b;
                    if (object4 != null && (object4 = ((BaseQuickAdapter)object4).h0()) != null && (n10 = ((r6.f)object4).r()) == n8 && (object4 = this.b) != null && (object4 = ((BaseQuickAdapter)object4).h0()) != null) {
                        ((r6.f)object4).s();
                    }
                } else {
                    int n13;
                    int n14;
                    object4 = this.b;
                    if (object4 != null) {
                        ((BaseQuickAdapter)object4).o(0, arrayList);
                    }
                    if ((object4 = (bj.c)this.getMViewBinding()) != null && (object4 = ((bj.c)object4).e) != null) {
                        n9 = arrayList.size() - n8;
                        ((RecyclerView)object4).scrollToPosition(n9);
                    }
                    if ((object4 = (bj.c)this.getMViewBinding()) != null && (object4 = ((bj.c)object4).f) != null && (n14 = ((SwipeRefreshLayout)object4).isRefreshing()) == n8 && (object4 = (bj.c)this.getMViewBinding()) != null && (object4 = ((bj.c)object4).f) != null) {
                        ((SwipeRefreshLayout)object4).setRefreshing(false);
                    }
                    this.k = n13 = this.k - n8;
                }
                if ((object = ((DownloadListBean)object).getPager()) != null) {
                    object = ((Pager)object).getHasMore();
                    object4 = Boolean.FALSE;
                    bl = Intrinsics.c(object, object4);
                } else {
                    bl = false;
                    object = null;
                }
                if (bl && (object = this.b) != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
                    r6.f.u((r6.f)object, false, n8, null);
                }
            }
            return;
        }
        object = this.b;
        if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
            r6.f.u((r6.f)object, false, n8, null);
        }
    }

    private static final void J0(SubjectListFragment subjectListFragment, DownloadListBean object, View object2) {
        int n8;
        object2 = subjectListFragment.c;
        if (object != null) {
            n8 = ((DownloadListBean)object).getSubjectType();
        } else {
            object = SubjectType.MOVIE;
            n8 = ((SubjectType)((Object)object)).getValue();
        }
        subjectListFragment.y0((String)object2, n8);
    }

    public static /* synthetic */ Unit a0(SubjectListFragment subjectListFragment, DownloadListBean downloadListBean) {
        return SubjectListFragment.z0(subjectListFragment, downloadListBean);
    }

    public static /* synthetic */ void b0(BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        SubjectListFragment.C0(baseQuickAdapter, view, n8);
    }

    public static /* synthetic */ void c0(SubjectListFragment subjectListFragment, DownloadListBean downloadListBean, View view) {
        SubjectListFragment.J0(subjectListFragment, downloadListBean, view);
    }

    public static /* synthetic */ Unit d0(SubjectListFragment subjectListFragment, DownloadListBean downloadListBean) {
        return SubjectListFragment.A0(subjectListFragment, downloadListBean);
    }

    public static /* synthetic */ void e0(SubjectListFragment subjectListFragment) {
        SubjectListFragment.D0(subjectListFragment);
    }

    public static /* synthetic */ void f0(SubjectListFragment subjectListFragment) {
        SubjectListFragment.B0(subjectListFragment);
    }

    public static /* synthetic */ a g0() {
        return SubjectListFragment.t0();
    }

    private final IAudioApi getMAudioApi() {
        return (IAudioApi)this.n.getValue();
    }

    public static /* synthetic */ IAudioApi h0() {
        return SubjectListFragment.G0();
    }

    public static final /* synthetic */ a i0(SubjectListFragment subjectListFragment) {
        return subjectListFragment.v0();
    }

    public static final /* synthetic */ String j0(SubjectListFragment subjectListFragment) {
        return subjectListFragment.d;
    }

    public static final /* synthetic */ SubjectListAdapter k0(SubjectListFragment subjectListFragment) {
        return subjectListFragment.b;
    }

    public static final /* synthetic */ AtomicBoolean l0(SubjectListFragment subjectListFragment) {
        return subjectListFragment.p;
    }

    private final void loadMore() {
        int n8 = this.j;
        SubjectListFragment.F0(this, true, n8, 0, 4, null);
    }

    public static final /* synthetic */ String m0(SubjectListFragment subjectListFragment) {
        return subjectListFragment.o;
    }

    public static final /* synthetic */ String n0(SubjectListFragment subjectListFragment) {
        return subjectListFragment.a;
    }

    public static final /* synthetic */ String o0(SubjectListFragment subjectListFragment) {
        return subjectListFragment.c;
    }

    public static final /* synthetic */ String p0(SubjectListFragment subjectListFragment) {
        return subjectListFragment.e;
    }

    public static final /* synthetic */ String q0() {
        return r;
    }

    public static final /* synthetic */ void r0(SubjectListFragment subjectListFragment, DownloadItem downloadItem, AudioBean audioBean) {
        subjectListFragment.H0(downloadItem, audioBean);
    }

    public static final /* synthetic */ void s0(SubjectListFragment subjectListFragment, String string2) {
        subjectListFragment.o = string2;
    }

    private static final a t0() {
        Application application = Utils.a();
        AppDatabase$g1 appDatabase$g1 = AppDatabase.p;
        Intrinsics.e(application);
        return appDatabase$g1.b(application).o1();
    }

    private final void u0() {
        int n8 = this.h;
        int n9 = 1;
        if (n8 < n9) {
            return;
        }
        int n10 = this.k;
        SubjectListFragment.F0(this, false, n10, 0, 4, null);
    }

    private final a v0() {
        return (a)this.m.getValue();
    }

    private final SubjectListViewModel w0() {
        return (SubjectListViewModel)this.l.getValue();
    }

    private final void y0(String string2, int n8) {
        ak.k.p(TheRouter.c("/movie/detail").F("subject_type", n8).K("id", string2));
    }

    private static final Unit z0(SubjectListFragment object, DownloadListBean serializable) {
        if (serializable != null) {
            boolean bl;
            int n8;
            int n9;
            Object object2 = ((DownloadListBean)serializable).getTotalEpisode();
            if (object2 != null) {
                n9 = (Integer)object2;
            } else {
                n9 = 0;
                object2 = null;
            }
            ((SubjectListFragment)object).g = n9;
            object2 = ((DownloadListBean)serializable).getCover();
            if (object2 != null) {
                object2 = ((Cover)object2).getUrl();
            } else {
                n9 = 0;
                object2 = null;
            }
            ((SubjectListFragment)object).a = object2;
            ((SubjectListFragment)object).d = object2 = ((DownloadListBean)serializable).getGroupId();
            ((SubjectListFragment)object).e = object2 = ((DownloadListBean)serializable).getSubjectTitle();
            ((SubjectListFragment)object).I0((DownloadListBean)serializable);
            object2 = ((DownloadListBean)serializable).getPosition();
            int n10 = 1;
            if (object2 != null) {
                n9 = (Integer)object2;
                n8 = ((SubjectListFragment)object).i;
                n9 = n9 / n8 + n10;
            } else {
                n9 = n10;
            }
            ((SubjectListFragment)object).h = n9;
            ((SubjectListFragment)object).k = n8 = n9 + -1;
            ((SubjectListFragment)object).j = n8 = n9 + 1;
            if (n9 < n10 && (object2 = (bj.c)((BaseFragment)object).getMViewBinding()) != null && (object2 = ((bj.c)object2).f) != null) {
                ((SwipeRefreshLayout)object2).setEnabled(false);
            }
            if ((serializable = ((DownloadListBean)serializable).getPager()) != null) {
                serializable = ((Pager)serializable).getHasMore();
                object2 = Boolean.FALSE;
                bl = Intrinsics.c(serializable, object2);
            } else {
                bl = false;
                serializable = null;
            }
            if (bl && (object = ((SubjectListFragment)object).b) != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
                r6.f.u((r6.f)object, false, n10, null);
            }
        }
        return Unit.a;
    }

    public void canNonSubscriberPlay(boolean bl, int n8, int n9, d d9) {
        com.transsion.player.orplayer.f$a.a(this, bl, n8, n9, d9);
    }

    public void initData(View object, Bundle object2) {
        Intrinsics.h(object, "view");
        super.initData((View)object, (Bundle)object2);
        object = HistoryListManager.e.b().v();
        object2 = new k(this);
        SubjectListFragment$b subjectListFragment$b = new SubjectListFragment$b((Function1)object2);
        ((LiveData)object).j(this, subjectListFragment$b);
        object = this.w0().f();
        object2 = new l(this);
        subjectListFragment$b = new SubjectListFragment$b((Function1)object2);
        ((LiveData)object).j(this, subjectListFragment$b);
        object = this.getArguments();
        if (object != null) {
            object2 = "subjectId";
            object = ((BaseBundle)object).getString((String)object2);
        } else {
            object = null;
        }
        this.c = object;
    }

    public void initPlayer() {
        com.transsion.player.orplayer.f$a.b(this);
    }

    public void initView(View object, Bundle object2) {
        Object object3;
        int n8;
        float f9;
        Intrinsics.h(object, "view");
        object = this.getParentFragment();
        object2 = "null cannot be cast to non-null type com.transsion.audio.fragment.AudioBottomSheetFragment";
        Intrinsics.f(object, (String)object2);
        this.f = object = (AudioBottomSheetFragment)object;
        object = (bj.c)this.getMViewBinding();
        if (object != null && (object = ((bj.c)object).f) != null && (object = ((View)object).getLayoutParams()) != null) {
            int n9;
            object2 = this.f;
            if (object2 != null) {
                n9 = ((AudioBottomSheetFragment)object2).D0();
                f9 = 104.0f;
                n8 = a0.a(f9);
                n9 -= n8;
            } else {
                n9 = 0;
                object2 = null;
            }
            ((ViewGroup.LayoutParams)object).height = n9;
        }
        if ((object = (bj.c)this.getMViewBinding()) != null && (object = ((bj.c)object).e) != null) {
            object3 = this.getContext();
            object2 = new NpaLinearLayoutManager((Context)object3);
            ((RecyclerView)object).setLayoutManager((RecyclerView$m)object2);
        }
        object2 = new ArrayList();
        object = new SubjectListAdapter((List)object2);
        object2 = ((BaseQuickAdapter)object).h0();
        n8 = 1;
        f9 = Float.MIN_VALUE;
        ((r6.f)object2).z(n8 != 0);
        object2 = ((BaseQuickAdapter)object).h0();
        object3 = new h(this);
        ((r6.f)object2).D((p6.f)object3);
        object2 = new i();
        ((BaseQuickAdapter)object).w1((p6.d)object2);
        object2 = new SubjectListFragment$initView$1$3(this);
        ((SubjectListAdapter)object).J1((SubjectListAdapter$a)object2);
        this.b = object;
        object = (bj.c)this.getMViewBinding();
        if (object != null && (object = ((bj.c)object).f) != null) {
            object2 = new j(this);
            ((SwipeRefreshLayout)object).setOnRefreshListener((SwipeRefreshLayout$j)object2);
        }
        if ((object = (bj.c)this.getMViewBinding()) != null && (object = ((bj.c)object).e) != null) {
            object2 = this.b;
            ((RecyclerView)object).setAdapter((RecyclerView$Adapter)object2);
        }
    }

    public void lazyLoadData() {
    }

    public void onAliyunDecodeErrorChangeSoftwareDecoder(e e9) {
        com.transsion.player.orplayer.f$a.c(this, e9);
    }

    public void onBufferedPosition(long l8, e e9) {
        com.transsion.player.orplayer.f$a.d(this, l8, e9);
    }

    public void onCompletion(e e9) {
        com.transsion.player.orplayer.f$a.e(this, e9);
        SubjectListFragment$onCompletion$1 subjectListFragment$onCompletion$1 = new SubjectListFragment$onCompletion$1(e9, this, null);
        kotlinx.coroutines.i.f(null, subjectListFragment$onCompletion$1, 1, null);
    }

    public void onFocusChange(boolean bl) {
        com.transsion.player.orplayer.f$a.g(this, bl);
    }

    public void onIsPlayingChanged(boolean bl) {
        com.transsion.player.orplayer.f$a.h(this, bl);
    }

    public void onLoadingBegin(e e9) {
        com.transsion.player.orplayer.f$a.i(this, e9);
    }

    public void onLoadingEnd(e e9) {
        com.transsion.player.orplayer.f$a.k(this, e9);
    }

    public void onLoadingProgress(int n8, float f9, e e9) {
        com.transsion.player.orplayer.f$a.m(this, n8, f9, e9);
    }

    public void onLoopingStart() {
        com.transsion.player.orplayer.f$a.o(this);
    }

    public void onMediaItemTransition(String string2) {
        com.transsion.player.orplayer.f$a.p(this, string2);
    }

    public void onPause() {
        super.onPause();
        IAudioApi iAudioApi = this.getMAudioApi();
        if (iAudioApi != null) {
            iAudioApi.removePlayerListener(this);
        }
    }

    public void onPlayError(PlayError object, e object2) {
        Intrinsics.h(object, "errorInfo");
        com.transsion.player.orplayer.f$a.q(this, (PlayError)object, (e)object2);
        object2 = uh.b.a;
        object = String.valueOf(((PlayError)object).getErrorMessage());
        ((b$a)object2).e((CharSequence)object);
        object = new SubjectListFragment$onPlayError$1(this, null);
        kotlinx.coroutines.i.f(null, (Function2)object, 1, null);
    }

    public void onPlayerRelease(e e9) {
        com.transsion.player.orplayer.f$a.t(this, e9);
    }

    public void onPlayerReset() {
        com.transsion.player.orplayer.f$a.v(this);
    }

    public void onPrepare(e e9) {
        com.transsion.player.orplayer.f$a.w(this, e9);
        Object object = lg.a.a;
        String string2 = r;
        String string3 = this.o;
        String string4 = e9 != null ? e9.k() : null;
        boolean bl = TextUtils.equals(string3, string4);
        int n8 = 1;
        bl ^= n8;
        string4 = this.o;
        String string5 = e9 != null ? e9.k() : null;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("onPrepare  ");
        stringBuilder.append(bl);
        stringBuilder.append("  previousUrl ");
        stringBuilder.append(string4);
        stringBuilder.append(" url ");
        stringBuilder.append(string5);
        string3 = stringBuilder.toString();
        a$a.f((a$a)object, string2, string3, false, 4, null);
        object = new SubjectListFragment$onPrepare$1(e9, this, null);
        kotlinx.coroutines.i.f(null, (Function2)object, n8, null);
    }

    public void onProgress(long l8, e e9) {
        com.transsion.player.orplayer.f$a.y(this, l8, e9);
        SubjectListFragment$onProgress$1 subjectListFragment$onProgress$1 = new SubjectListFragment$onProgress$1(e9, this, l8, null);
        kotlinx.coroutines.i.f(null, subjectListFragment$onProgress$1, 1, null);
    }

    public void onRenderFirstFrame() {
        com.transsion.player.orplayer.f$a.A(this);
    }

    public void onResume() {
        super.onResume();
        IAudioApi iAudioApi = this.getMAudioApi();
        if (iAudioApi != null) {
            iAudioApi.addPlayerListener(this);
        }
    }

    public void onSetDataSource() {
        com.transsion.player.orplayer.f$a.B(this);
    }

    public void onTracksAudioBitrateChange(int n8) {
        com.transsion.player.orplayer.f$a.C(this, n8);
    }

    public void onTracksChange(c c9) {
        com.transsion.player.orplayer.f$a.D(this, c9);
    }

    public void onTracksVideoBitrateChange(int n8) {
        com.transsion.player.orplayer.f$a.E(this, n8);
    }

    public void onVideoPause(e e9) {
        com.transsion.player.orplayer.f$a.F(this, e9);
    }

    public void onVideoSizeChanged(int n8, int n9) {
        com.transsion.player.orplayer.f$a.H(this, n8, n9);
    }

    public void onVideoStart(e e9) {
        com.transsion.player.orplayer.f$a.I(this, e9);
    }

    public void setOnSeekCompleteListener() {
        com.transsion.player.orplayer.f$a.K(this);
    }

    public bj.c x0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = bj.c.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }
}

