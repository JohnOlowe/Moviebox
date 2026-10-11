/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.fragment;

import android.content.Context;
import android.os.BaseBundle;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.u;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$m;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.therouter.router.Navigator;
import com.tn.lib.view.layoutmanager.NpaLinearLayoutManager;
import com.transsion.baseui.activity.k;
import com.transsion.baseui.fragment.PageStatusFragment;
import com.transsion.baseui.util.c;
import com.transsion.moviedetailapi.bean.Pager;
import com.transsion.ugcvideodetail.adapter.f;
import com.transsion.ugcvideodetail.api.bean.UGCContent;
import com.transsion.ugcvideodetail.api.bean.UGCContentList;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoDetailParams;
import com.transsion.ugcvideodetail.fragment.UGCVideoDetailBaseFragment;
import com.transsion.ugcvideodetail.fragment.UGCVideoDetailForYouFragment$a;
import com.transsion.ugcvideodetail.fragment.UGCVideoDetailForYouFragment$b;
import com.transsion.ugcvideodetail.fragment.UGCVideoDetailForYouFragment$c;
import com.transsion.ugcvideodetail.fragment.UGCVideoDetailForYouFragment$special$$inlined$activityViewModels$default$1;
import com.transsion.ugcvideodetail.fragment.UGCVideoDetailForYouFragment$special$$inlined$activityViewModels$default$2;
import com.transsion.ugcvideodetail.fragment.n0;
import com.transsion.ugcvideodetail.fragment.o0;
import com.transsion.ugcvideodetail.fragment.p0;
import com.transsion.ugcvideodetail.fragment.q0;
import com.transsion.ugcvideodetail.hepler.h;
import com.transsion.ugcvideodetail.viewmodel.UGCVideoDetailViewModel;
import ix.a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import lg.a$a;
import p6.d;
import qv.e;
import sj.b;

public final class UGCVideoDetailForYouFragment
extends PageStatusFragment
implements a {
    public static final UGCVideoDetailForYouFragment$a j;
    private final Lazy a;
    private f b;
    private b c;
    private UGCVideoDetailParams d;
    private String e;
    private String f;
    private String g;
    private String h;
    private long i;

    static {
        UGCVideoDetailForYouFragment$a uGCVideoDetailForYouFragment$a;
        j = uGCVideoDetailForYouFragment$a = new UGCVideoDetailForYouFragment$a(null);
    }

    public UGCVideoDetailForYouFragment() {
        Object object = Reflection.b(UGCVideoDetailViewModel.class);
        UGCVideoDetailForYouFragment$special$$inlined$activityViewModels$default$1 uGCVideoDetailForYouFragment$special$$inlined$activityViewModels$default$1 = new UGCVideoDetailForYouFragment$special$$inlined$activityViewModels$default$1(this);
        UGCVideoDetailForYouFragment$special$$inlined$activityViewModels$default$2 uGCVideoDetailForYouFragment$special$$inlined$activityViewModels$default$2 = new UGCVideoDetailForYouFragment$special$$inlined$activityViewModels$default$2(this);
        this.a = object = FragmentViewModelLazyKt.a(this, (KClass)object, uGCVideoDetailForYouFragment$special$$inlined$activityViewModels$default$1, uGCVideoDetailForYouFragment$special$$inlined$activityViewModels$default$2);
    }

    private final void A0(UGCVideo uGCVideo, int n8) {
        String string2;
        Fragment fragment = this.getParentFragment();
        boolean bl = fragment instanceof UGCVideoDetailBaseFragment;
        String string3 = null;
        fragment = bl ? (UGCVideoDetailBaseFragment)fragment : null;
        if (fragment != null) {
            string2 = ((UGCVideoDetailBaseFragment)fragment).C0();
        } else {
            bl = false;
            string2 = null;
        }
        q0 q02 = new q0(this, string2);
        pv.b.a(uGCVideo, q02);
        String string4 = this.e;
        if (string4 != null) {
            h h9 = com.transsion.ugcvideodetail.hepler.h.a;
            String string5 = this.t0();
            String string6 = fragment != null ? (string2 = ((UGCVideoDetailBaseFragment)fragment).C0()) : null;
            String string7 = fragment != null ? (string2 = ((UGCVideoDetailBaseFragment)fragment).A0()) : null;
            if (fragment != null) {
                string3 = ((UGCVideoDetailBaseFragment)fragment).z0();
            }
            h9.c(string4, uGCVideo, n8, string5, string6, string7, string3);
        }
    }

    private static final Navigator B0(UGCVideoDetailForYouFragment object, String string2, Navigator navigator) {
        Intrinsics.h(navigator, "navigator");
        object = ((UGCVideoDetailForYouFragment)object).t0();
        return navigator.K("parent_video_id", (String)object).K("parent_track_id", string2);
    }

    private final void C0() {
        UGCVideoDetailViewModel uGCVideoDetailViewModel = this.s0();
        String string2 = this.t0();
        String string3 = this.g;
        uGCVideoDetailViewModel.U(true, string2, string3);
    }

    private final void D0(List list2, boolean bl) {
        boolean bl2;
        boolean bl3 = list2.isEmpty();
        if (bl3) {
            this.v0();
            return;
        }
        Object object = this.b;
        if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null && (bl3 = object.isEmpty()) == (bl2 = true)) {
            this.E0(list2);
        } else {
            this.q0(list2);
        }
        this.F0(bl);
    }

    private final void E0(List collection) {
        f f9 = this.b;
        if (f9 != null) {
            collection = collection;
            f9.n1(collection);
        }
        this.showContentView();
    }

    private final void F0(boolean bl) {
        if (bl) {
            Object object = this.b;
            if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
                ((r6.f)object).s();
            }
        } else {
            Object object = this.b;
            if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
                ((r6.f)object).t(false);
            }
        }
    }

    private final void initExposureHelper() {
        b b9;
        UGCVideoDetailForYouFragment$b uGCVideoDetailForYouFragment$b = new UGCVideoDetailForYouFragment$b(this);
        int n8 = 4;
        float f9 = 0.6f;
        Object object = b9;
        b9 = new b(f9, uGCVideoDetailForYouFragment$b, false, n8, null);
        int n9 = 2;
        b9.n(n9);
        object = (e)this.getMViewBinding();
        if (object != null && (object = ((e)object).b) != null) {
            ((RecyclerView)object).addOnScrollListener(b9);
        }
        this.c = b9;
    }

    public static /* synthetic */ void j0(UGCVideoDetailForYouFragment uGCVideoDetailForYouFragment) {
        UGCVideoDetailForYouFragment.x0(uGCVideoDetailForYouFragment);
    }

    public static /* synthetic */ Unit k0(UGCVideoDetailForYouFragment uGCVideoDetailForYouFragment, UGCContentList uGCContentList) {
        return UGCVideoDetailForYouFragment.y0(uGCVideoDetailForYouFragment, uGCContentList);
    }

    public static /* synthetic */ void l0(UGCVideoDetailForYouFragment uGCVideoDetailForYouFragment, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        UGCVideoDetailForYouFragment.w0(uGCVideoDetailForYouFragment, baseQuickAdapter, view, n8);
    }

    public static /* synthetic */ Navigator m0(UGCVideoDetailForYouFragment uGCVideoDetailForYouFragment, String string2, Navigator navigator) {
        return UGCVideoDetailForYouFragment.B0(uGCVideoDetailForYouFragment, string2, navigator);
    }

    public static final /* synthetic */ f n0(UGCVideoDetailForYouFragment uGCVideoDetailForYouFragment) {
        return uGCVideoDetailForYouFragment.b;
    }

    public static final /* synthetic */ String o0(UGCVideoDetailForYouFragment uGCVideoDetailForYouFragment) {
        return uGCVideoDetailForYouFragment.e;
    }

    public static final /* synthetic */ String p0(UGCVideoDetailForYouFragment uGCVideoDetailForYouFragment) {
        return uGCVideoDetailForYouFragment.t0();
    }

    private final void q0(List collection) {
        f f9 = this.b;
        if (f9 != null) {
            collection = collection;
            f9.q(collection);
        }
    }

    private final void r0() {
        long l8 = this.i;
        long l9 = 0L;
        long l10 = l8 - l9;
        long l11 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (l11 > 0) {
            l8 = System.currentTimeMillis();
            l9 = this.i;
            l8 -= l9;
            Object object = this.getLogViewConfig();
            if (object != null && (object = ((hj.b)object).g()) != null) {
                String string2 = "load_duration";
                String string3 = String.valueOf(l8);
                string3 = ((HashMap)object).put(string2, string3);
            }
        }
    }

    private final UGCVideoDetailViewModel s0() {
        return (UGCVideoDetailViewModel)this.a.getValue();
    }

    private final String t0() {
        Object object = this.d;
        object = object != null ? ((UGCVideoDetailParams)object).getUgcVideoId() : null;
        return object;
    }

    private final void v0() {
        boolean bl;
        boolean bl2;
        Object object = this.b;
        if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null && (bl2 = object.isEmpty()) == (bl = true)) {
            this.showContentView();
            object = this.b;
            if (object != null) {
                View view = this.getEmptyView(false);
                ((BaseQuickAdapter)object).Y0(view);
            }
        }
        if ((object = this.b) != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
            ((r6.f)object).t(false);
        }
    }

    private static final void w0(UGCVideoDetailForYouFragment uGCVideoDetailForYouFragment, BaseQuickAdapter object, View view, int n8) {
        Intrinsics.h(object, "adapter");
        Intrinsics.h(view, "view");
        c c9 = com.transsion.baseui.util.c.a;
        int n9 = view.getId();
        long l8 = 2000L;
        n9 = c9.a(n9, l8) ? 1 : 0;
        if (n9 != 0) {
            return;
        }
        n9 = (object = ((BaseQuickAdapter)object).getItem(n8)) instanceof UGCVideo;
        if ((object = n9 != 0 ? (UGCVideo)object : null) == null) {
            return;
        }
        uGCVideoDetailForYouFragment.A0((UGCVideo)object, n8);
    }

    private static final void x0(UGCVideoDetailForYouFragment uGCVideoDetailForYouFragment) {
        uGCVideoDetailForYouFragment.z0();
    }

    private static final Unit y0(UGCVideoDetailForYouFragment uGCVideoDetailForYouFragment, UGCContentList object) {
        boolean bl;
        ArrayList<UGCVideo> arrayList;
        uGCVideoDetailForYouFragment.r0();
        Iterator iterator = uGCVideoDetailForYouFragment.getLogViewConfig();
        boolean bl2 = true;
        if (iterator != null) {
            ((hj.b)((Object)iterator)).k(bl2);
        }
        if (object != null && (iterator = ((UGCContentList)object).getItems()) != null) {
            boolean bl3;
            iterator = (Iterable)((Object)iterator);
            arrayList = new ArrayList<UGCVideo>();
            iterator = iterator.iterator();
            while (bl3 = iterator.hasNext()) {
                UGCVideo uGCVideo = ((UGCContent)iterator.next()).getVideo();
                if (uGCVideo == null) continue;
                arrayList.add(uGCVideo);
            }
        } else {
            arrayList = new ArrayList<UGCVideo>();
        }
        iterator = CollectionsKt.U0(arrayList);
        if (object != null && (object = ((UGCContentList)object).getPager()) != null) {
            object = ((Pager)object).getNextPage();
        } else {
            bl = false;
            object = null;
        }
        if (object != null && (bl = object.length())) {
            bl = false;
            object = null;
        } else {
            bl = bl2;
        }
        uGCVideoDetailForYouFragment.D0((List)((Object)iterator), bl ^= bl2);
        return Unit.a;
    }

    private final void z0() {
        UGCVideoDetailViewModel uGCVideoDetailViewModel = this.s0();
        String string2 = this.t0();
        String string3 = this.g;
        uGCVideoDetailViewModel.U(false, string2, string3);
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initListener() {
    }

    public void initViewData() {
        String string2;
        Object object;
        this.initExposureHelper();
        Object object2 = new f();
        Object object3 = new o0(this);
        ((BaseQuickAdapter)object2).w1((d)object3);
        object3 = ((BaseQuickAdapter)object2).h0();
        int n8 = 1;
        ((r6.f)object3).z(n8 != 0);
        ((BaseQuickAdapter)object2).h0().y(n8 != 0);
        object3 = ((BaseQuickAdapter)object2).h0();
        n8 = 2;
        ((r6.f)object3).E(n8);
        object3 = ((BaseQuickAdapter)object2).h0();
        Object object4 = new p0(this);
        ((r6.f)object3).D((p6.f)object4);
        this.b = object2;
        object2 = (e)this.getMViewBinding();
        if (object2 != null && (object2 = ((e)object2).b) != null) {
            object4 = ((View)object2).getContext();
            object3 = new NpaLinearLayoutManager((Context)object4);
            ((RecyclerView)object2).setLayoutManager((RecyclerView$m)object3);
            object3 = this.b;
            ((RecyclerView)object2).setAdapter((RecyclerView$Adapter)object3);
        }
        if ((object2 = this.getLogViewConfig()) != null && (object2 = ((hj.b)object2).g()) != null) {
            object3 = "page_tab_name";
            object4 = "foryou";
            object2 = (String)((HashMap)object2).put(object3, object4);
        }
        object2 = this.getLogViewConfig();
        object3 = null;
        if (object2 != null && (object2 = ((hj.b)object2).g()) != null) {
            object4 = this.d;
            if (object4 != null) {
                object4 = ((UGCVideoDetailParams)object4).getOps();
            } else {
                n8 = 0;
                object4 = null;
            }
            object = "ops";
            object2 = (String)((HashMap)object2).put(object, object4);
        }
        object2 = this.getLogViewConfig();
        object4 = "";
        if (object2 != null && (object2 = ((hj.b)object2).g()) != null) {
            object = this.t0();
            if (object == null) {
                object = object4;
            }
            string2 = "content_id";
            object2 = (String)((HashMap)object2).put(string2, object);
        }
        if ((object2 = this.getLogViewConfig()) != null && (object2 = ((hj.b)object2).g()) != null) {
            object = this.d;
            if (object == null || (object = ((UGCVideoDetailParams)object).getCollectionId()) == null) {
                object = object4;
            }
            string2 = "belong_to_collection_id";
            object2 = (String)((HashMap)object2).put(string2, object);
        }
        if ((object2 = this.getLogViewConfig()) != null && (object2 = ((hj.b)object2).g()) != null) {
            object = this.d;
            if (object != null && (object = ((UGCVideoDetailParams)object).getSubjectId()) != null) {
                object4 = object;
            }
            object = "refer_subject_id";
            object2 = (String)((HashMap)object2).put(object, object4);
        }
        if ((object2 = this.getLogViewConfig()) != null && (object2 = ((hj.b)object2).g()) != null) {
            object4 = "content_type";
            object = "ugc_video";
            object2 = (String)((HashMap)object2).put(object4, object);
        }
        if ((object2 = this.h) != null && (object4 = this.getLogViewConfig()) != null && (object4 = ((hj.b)object4).g()) != null) {
            object = "from_opt_id";
            object2 = (String)((HashMap)object4).put(object, object2);
        }
        if ((n8 = (object2 = this.getParentFragment()) instanceof UGCVideoDetailBaseFragment) != 0) {
            object3 = object2;
            object3 = (UGCVideoDetailBaseFragment)object2;
        }
        if (object3 != null) {
            object2 = this.getLogViewConfig();
            if (object2 != null && (object2 = ((hj.b)object2).g()) != null) {
                object4 = "track_id";
                object = ((UGCVideoDetailBaseFragment)object3).C0();
                object2 = (String)((HashMap)object2).put(object4, object);
            }
            if ((object2 = ((UGCVideoDetailBaseFragment)object3).A0()) != null && (object4 = this.getLogViewConfig()) != null && (object4 = ((hj.b)object4).g()) != null) {
                object = "parent_track_id";
                object2 = (String)((HashMap)object4).put(object, object2);
            }
            if ((object2 = ((UGCVideoDetailBaseFragment)object3).z0()) != null && (object3 = this.getLogViewConfig()) != null && (object3 = ((hj.b)object3).g()) != null) {
                object4 = "parent_content_id";
                object2 = (String)((HashMap)object3).put(object4, object2);
            }
        }
        this.C0();
    }

    public void initViewModel() {
        LiveData liveData = this.s0().I();
        u u8 = this.getViewLifecycleOwner();
        n0 n02 = new n0(this);
        UGCVideoDetailForYouFragment$c uGCVideoDetailForYouFragment$c = new UGCVideoDetailForYouFragment$c(n02);
        liveData.j(u8, uGCVideoDetailForYouFragment$c);
    }

    public boolean isShowPageStateLayoutTitle() {
        return false;
    }

    public hj.b newLogViewConfig() {
        String string2 = this.e;
        if (string2 == null) {
            string2 = "/ugc_video/detail";
        }
        hj.b b9 = new hj.b(string2, false, 2, null);
        return b9;
    }

    public void onHiddenChanged(boolean bl) {
        super.onHiddenChanged(bl);
        boolean bl2 = this.isResumed();
        if (bl2) {
            if (bl) {
                b b9 = this.c;
                if (b9 != null) {
                    b9.f();
                }
                this.logPause();
            } else {
                this.logResume();
            }
        }
        k.h(null, this, bl, null, 9, null);
    }

    public void onPause() {
        super.onPause();
        b b9 = this.c;
        if (b9 != null) {
            b9.f();
        }
    }

    public void onScreenChange(boolean bl) {
        Object object = this.b;
        if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
            boolean bl2 = bl ^ true;
            ((r6.f)object).y(bl2);
            a$a a$a = lg.a.a;
            boolean bl3 = bl ^ true;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("onScreenChange: fullscreen=");
            stringBuilder.append(bl);
            String string2 = ", isAutoLoadMore=";
            stringBuilder.append(string2);
            stringBuilder.append(bl3);
            String string3 = stringBuilder.toString();
            int n8 = 4;
            String string4 = "UGCVideoDetailForYouFragment";
            a$a.f(a$a, string4, string3, false, n8, null);
        }
    }

    public void receiveArguments() {
        boolean bl;
        String string2;
        long l8;
        this.i = l8 = System.currentTimeMillis();
        Object object = this.getArguments();
        String string3 = null;
        if (object != null) {
            string2 = "video_params";
            object = ((Bundle)object).getSerializable(string2);
        } else {
            bl = false;
            object = null;
        }
        boolean bl2 = object instanceof UGCVideoDetailParams;
        if (bl2) {
            object = (UGCVideoDetailParams)object;
        } else {
            bl = false;
            object = null;
        }
        this.d = object;
        object = this.getArguments();
        if (object != null) {
            string2 = "page_name";
            object = ((BaseBundle)object).getString(string2);
        } else {
            bl = false;
            object = null;
        }
        this.e = (String)object;
        object = this.getArguments();
        if (object == null || (object = ((BaseBundle)object).getString(string2 = "type")) == null) {
            object = "TYPE_ONLINE";
        }
        this.f = object;
        object = this.getArguments();
        if (object != null) {
            string2 = "from_opt_id";
            object = ((BaseBundle)object).getString(string2);
        } else {
            bl = false;
            object = null;
        }
        this.h = (String)object;
        object = this.f;
        string2 = "TYPE_LOCAL_OUT";
        bl = Intrinsics.c(object, string2);
        if (bl) {
            object = this.getArguments();
            if (object != null) {
                string3 = ((BaseBundle)object).getString("content_name");
            }
            this.g = string3;
        }
    }

    public void retryLoadData() {
    }

    public e u0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = qv.e.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }
}

