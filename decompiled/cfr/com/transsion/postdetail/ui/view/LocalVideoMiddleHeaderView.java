/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.view;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.v0;
import androidx.lifecycle.v0$c;
import androidx.lifecycle.v0$d;
import androidx.lifecycle.y0;
import androidx.recyclerview.widget.DiffUtil$e;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$m;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.view.layoutmanager.NpaLinearLayoutManager;
import com.transsion.ad.scene.d;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.db.download.VipInfo;
import com.transsion.baseui.R$drawable;
import com.transsion.memberapi.IMemberApi;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.postdetail.R$layout;
import com.transsion.postdetail.ui.adapter.c;
import com.transsion.postdetail.ui.view.LocalVideoMiddleHeaderView$a;
import com.transsion.postdetail.ui.view.LocalVideoMiddleHeaderView$b;
import com.transsion.postdetail.ui.view.LocalVideoMiddleHeaderView$c;
import com.transsion.postdetail.ui.view.a0;
import com.transsion.postdetail.ui.view.b0;
import com.transsion.postdetail.ui.view.c0;
import com.transsion.postdetail.ui.view.d0;
import com.transsion.postdetail.ui.view.u;
import com.transsion.postdetail.ui.view.w;
import com.transsion.postdetail.ui.view.x;
import com.transsion.postdetail.ui.view.y;
import com.transsion.postdetail.ui.view.z;
import com.transsion.postdetail.viewmodel.LocalVideoDetailViewModel;
import com.transsion.wrapperad.view.cardpage.NativeCardPageAdHelper;
import com.transsion.wrapperad.view.cardpage.NativeCardPageView;
import com.transsnet.downloader.DownloadManagerApi;
import ej.f;
import ej.f$a;
import ej.f$b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import xn.a;
import zm.e;

public final class LocalVideoMiddleHeaderView
extends ConstraintLayout
implements e {
    private final so.c0 a;
    private final int b;
    private final Lazy c;
    private c d;
    private Function1 e;
    private Function0 f;
    private DownloadBean g;
    private int h;
    private final Lazy i;
    private NativeCardPageAdHelper j;
    private final int k;
    private final int l;
    private final int m;

    public LocalVideoMiddleHeaderView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null);
    }

    public LocalVideoMiddleHeaderView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0);
    }

    public LocalVideoMiddleHeaderView(Context object, AttributeSet attributeSet, int n8) {
        Intrinsics.h(object, "context");
        super((Context)object, attributeSet, n8);
        int n9 = com.blankj.utilcode.util.y.e();
        int n10 = 2;
        n9 /= n10;
        float f9 = 80.0f;
        n8 = com.blankj.utilcode.util.a0.a(f9);
        this.b = n9 -= n8;
        object = new u(this);
        this.c = object = LazyKt.b((Function0)object);
        this.h = n9 = 15;
        Class<IMemberApi> clazz = new Class<IMemberApi>();
        clazz = LazyKt.b((Function0)((Object)clazz));
        this.i = clazz;
        clazz = this.getContext();
        int n11 = R$layout.layout_local_video_middle_header;
        View.inflate((Context)((Object)clazz), n11, this);
        clazz = so.c0.a(this);
        Intrinsics.g(clazz, "bind(...)");
        this.a = clazz;
        clazz = com.transsion.ad.scene.d.a;
        String string2 = "MediaPlayerMidDescScene";
        clazz = ((d)((Object)clazz)).b(string2);
        if (clazz != null && (clazz = ((JsonObject)((Object)clazz)).get(string2 = "refreshTime")) != null) {
            n9 = ((JsonElement)((Object)clazz)).getAsInt();
        }
        this.h = n9;
        n9 = 0;
        object = new Object[]{};
        clazz = IMemberApi.class;
        if ((object = (IMemberApi)TheRouter.d(clazz, (Object[])object)) != null) {
            object.E(this);
        }
        this.k = 128;
        this.l = n10;
        this.m = 1;
    }

    private static final Unit A(LocalVideoMiddleHeaderView view, List object) {
        int n8;
        view.H((List)object);
        Object object2 = object;
        object2 = (Collection)object;
        String string2 = "innerIcon";
        String string3 = "recyclerViewEp";
        String string4 = "tvEpTitle";
        Object object3 = "innerTvInfo";
        String string5 = "innerTvName";
        if (object2 != null && (n8 = object2.isEmpty()) == 0) {
            object2 = view.g;
            String string6 = null;
            if (object2 != null) {
                object2 = ((DownloadBean)object2).getUploadBy();
            } else {
                n8 = 0;
                object2 = null;
            }
            if (object2 != null && (n8 = object2.length()) != 0) {
                object2 = view.a.d;
                Intrinsics.g(object2, string5);
                jg.c.k((View)object2);
                object2 = view.a.c;
                Intrinsics.g(object2, (String)object3);
                jg.c.k((View)object2);
                object2 = view.a.d;
                object3 = view.g;
                if (object3 != null) {
                    string6 = ((DownloadBean)object3).getUploadBy();
                }
                ((TextView)object2).setText(string6);
            } else {
                object2 = view.a.d;
                Intrinsics.g(object2, string5);
                jg.c.g((View)object2);
                object2 = view.a.c;
                Intrinsics.g(object2, (String)object3);
                jg.c.g((View)object2);
            }
            object2 = view.a.b;
            Intrinsics.g(object2, string2);
            jg.c.k((View)object2);
            object2 = view.a.i;
            Intrinsics.g(object2, string4);
            jg.c.k((View)object2);
            object2 = view.a.h;
            Intrinsics.g(object2, string3);
            jg.c.k((View)object2);
            int n9 = object.size();
            n8 = 3;
            if (n9 > n8) {
                view = view.a.j;
                object = "tvMore";
                Intrinsics.g(view, (String)object);
                jg.c.k(view);
            }
            return Unit.a;
        }
        object = view.a.i;
        Intrinsics.g(object, string4);
        jg.c.g((View)object);
        object = view.a.h;
        Intrinsics.g(object, string3);
        jg.c.g((View)object);
        object = view.a.d;
        Intrinsics.g(object, string5);
        jg.c.g((View)object);
        object = view.a.c;
        Intrinsics.g(object, (String)object3);
        jg.c.g((View)object);
        view = view.a.b;
        Intrinsics.g(view, string2);
        jg.c.g(view);
        return Unit.a;
    }

    private static final Unit B(LocalVideoMiddleHeaderView object, DownloadBean object2) {
        int n8 = 0;
        if (object2 != null) {
            ((DownloadBean)object2).setPlaying(false);
        }
        Iterator iterator = ((LocalVideoMiddleHeaderView)object).d;
        int n9 = -1;
        if (iterator != null && (iterator = ((BaseQuickAdapter)((Object)iterator)).getData()) != null) {
            boolean bl;
            iterator = iterator.iterator();
            int n10 = 0;
            while (bl = iterator.hasNext()) {
                String string2;
                String string3 = ((DownloadBean)iterator.next()).getResourceId();
                bl = Intrinsics.c(string3, string2 = object2 != null ? ((DownloadBean)object2).getResourceId() : null);
                if (bl) {
                    n9 = n10;
                    break;
                }
                ++n10;
            }
        }
        if (n9 >= 0) {
            object2 = ((LocalVideoMiddleHeaderView)object).d;
            if (object2 != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null) {
                n8 = object2.size();
            }
            if (n9 < n8 && (object = ((LocalVideoMiddleHeaderView)object).d) != null) {
                object2 = Boolean.FALSE;
                ((RecyclerView$Adapter)object).notifyItemChanged(n9, object2);
            }
        }
        return Unit.a;
    }

    private static final Unit C(LocalVideoMiddleHeaderView localVideoMiddleHeaderView, DownloadBean downloadBean) {
        if (downloadBean != null) {
            boolean bl = true;
            downloadBean.setPlaying(bl);
        }
        Object object = localVideoMiddleHeaderView.d;
        int n8 = -1;
        int n9 = 0;
        Boolean bl = null;
        if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null) {
            boolean bl2;
            object = object.iterator();
            int n10 = 0;
            while (bl2 = object.hasNext()) {
                String string2;
                String string3 = ((DownloadBean)object.next()).getResourceId();
                bl2 = Intrinsics.c(string3, string2 = downloadBean != null ? downloadBean.getResourceId() : null);
                if (bl2) {
                    n8 = n10;
                    break;
                }
                ++n10;
            }
        }
        if (n8 >= 0) {
            object = localVideoMiddleHeaderView.d;
            if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null) {
                n9 = object.size();
            }
            if (n8 < n9 && (object = localVideoMiddleHeaderView.d) != null) {
                bl = Boolean.TRUE;
                ((RecyclerView$Adapter)object).notifyItemChanged(n8, bl);
            }
        }
        Intrinsics.e(downloadBean);
        localVideoMiddleHeaderView.F(downloadBean);
        return Unit.a;
    }

    private static final Handler D() {
        Looper looper = Looper.getMainLooper();
        Handler handler = new Handler(looper);
        return handler;
    }

    private final void E(DownloadBean downloadBean, int n8) {
        Function1 function1 = this.e;
        if (function1 != null) {
            function1.invoke(downloadBean);
        }
    }

    private final void F(DownloadBean object) {
        Iterator iterator = this.d;
        int n8 = -1;
        int n9 = 0;
        if (iterator != null && (iterator = ((BaseQuickAdapter)((Object)iterator)).getData()) != null) {
            boolean bl;
            iterator = iterator.iterator();
            int n10 = 0;
            while (bl = iterator.hasNext()) {
                String string2;
                String string3 = ((DownloadBean)iterator.next()).getResourceId();
                bl = Intrinsics.c(string3, string2 = ((DownloadBean)object).getResourceId());
                if (bl) {
                    n8 = n10;
                    break;
                }
                ++n10;
            }
        }
        if (n8 > 0) {
            object = this.d;
            if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null) {
                n9 = object.size();
            }
            if (n8 < n9) {
                this.G(n8);
            }
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void G(int n8) {
        Object object;
        if (n8 < 0) {
            return;
        }
        try {
            object = this.a;
            object = ((so.c0)object).h;
            ((RecyclerView)object).scrollToPosition(n8);
            object = this.a;
            object = ((so.c0)object).h;
            object = ((RecyclerView)object).getLayoutManager();
        }
        catch (Throwable throwable) {
            return;
        }
        int n9 = object instanceof LinearLayoutManager;
        if (n9 == 0) return;
        {
            object = (LinearLayoutManager)object;
            n9 = this.b;
            if (n9 <= 0) {
                n9 = 0;
            }
            ((LinearLayoutManager)object).scrollToPositionWithOffset(n8, n9);
            return;
        }
    }

    private final void H(List object) {
        c c9 = this.d;
        if (c9 != null) {
            object = (Collection)object;
            c9.n1((Collection)object);
        }
        if ((object = this.g) != null) {
            this.F((DownloadBean)object);
        }
    }

    private static final LocalVideoDetailViewModel I(LocalVideoMiddleHeaderView object) {
        object = ((View)object).getContext();
        Intrinsics.f(object, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        object = (FragmentActivity)object;
        v0$d v0$d = new v0$d();
        v0 v02 = new v0((y0)object, (v0$c)v0$d);
        return (LocalVideoDetailViewModel)v02.a(LocalVideoDetailViewModel.class);
    }

    private final String getClassTag() {
        return LocalVideoMiddleHeaderView.class.getSimpleName();
    }

    private final Handler getMHandler() {
        return (Handler)this.i.getValue();
    }

    private final LocalVideoDetailViewModel getViewModel() {
        return (LocalVideoDetailViewModel)this.c.getValue();
    }

    public static /* synthetic */ void h(LocalVideoMiddleHeaderView localVideoMiddleHeaderView, View view) {
        LocalVideoMiddleHeaderView.v(localVideoMiddleHeaderView, view);
    }

    public static /* synthetic */ void i(LocalVideoMiddleHeaderView localVideoMiddleHeaderView, View view) {
        LocalVideoMiddleHeaderView.u(localVideoMiddleHeaderView, view);
    }

    public static /* synthetic */ Handler j() {
        return LocalVideoMiddleHeaderView.D();
    }

    public static /* synthetic */ Unit k(LocalVideoMiddleHeaderView localVideoMiddleHeaderView, DownloadBean downloadBean) {
        return LocalVideoMiddleHeaderView.B(localVideoMiddleHeaderView, downloadBean);
    }

    public static /* synthetic */ Unit l(LocalVideoMiddleHeaderView localVideoMiddleHeaderView, List list2) {
        return LocalVideoMiddleHeaderView.A(localVideoMiddleHeaderView, list2);
    }

    public static /* synthetic */ void m(LocalVideoMiddleHeaderView localVideoMiddleHeaderView, View view) {
        LocalVideoMiddleHeaderView.t(localVideoMiddleHeaderView, view);
    }

    public static /* synthetic */ void n(LocalVideoMiddleHeaderView localVideoMiddleHeaderView, View view) {
        LocalVideoMiddleHeaderView.s(localVideoMiddleHeaderView, view);
    }

    public static /* synthetic */ Unit o(LocalVideoMiddleHeaderView localVideoMiddleHeaderView, DownloadBean downloadBean) {
        return LocalVideoMiddleHeaderView.C(localVideoMiddleHeaderView, downloadBean);
    }

    public static /* synthetic */ void p(LocalVideoMiddleHeaderView localVideoMiddleHeaderView, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        LocalVideoMiddleHeaderView.x(localVideoMiddleHeaderView, baseQuickAdapter, view, n8);
    }

    public static /* synthetic */ LocalVideoDetailViewModel q(LocalVideoMiddleHeaderView localVideoMiddleHeaderView) {
        return LocalVideoMiddleHeaderView.I(localVideoMiddleHeaderView);
    }

    private final void r() {
        View view = this.a.j;
        View.OnClickListener onClickListener = new z(this);
        view.setOnClickListener(onClickListener);
        view = this.a.f;
        onClickListener = new a0(this);
        view.setOnClickListener(onClickListener);
        view = this.a.g;
        onClickListener = new b0(this);
        view.setOnClickListener(onClickListener);
        view = this.a.b;
        onClickListener = new c0(this);
        view.setOnClickListener(onClickListener);
    }

    private static final void s(LocalVideoMiddleHeaderView object, View object2) {
        int n8;
        object2 = TheRouter.c("/movie/detail");
        Object object3 = ((LocalVideoMiddleHeaderView)object).g;
        if (object3 != null) {
            n8 = ((DownloadBean)object3).getSubjectType();
        } else {
            object3 = SubjectType.MOVIE;
            n8 = ((SubjectType)((Object)object3)).getValue();
        }
        object2 = ((Navigator)object2).F("subject_type", n8);
        object3 = ((LocalVideoMiddleHeaderView)object).g;
        if (object3 != null) {
            object3 = ((DownloadBean)object3).getSubjectId();
        } else {
            n8 = 0;
            object3 = null;
        }
        object2 = ((Navigator)object2).K("id", (String)object3).z("autoPlay", true);
        object = ((View)object).getContext();
        Navigator.x((Navigator)object2, (Context)object, null, 2, null);
    }

    /*
     * Enabled aggressive block sorting
     */
    private static final void t(LocalVideoMiddleHeaderView localVideoMiddleHeaderView, View view) {
        Object object = localVideoMiddleHeaderView;
        Object object2 = localVideoMiddleHeaderView.g;
        if (object2 != null) {
            int n8;
            DownloadManagerApi downloadManagerApi = DownloadManagerApi.j.a();
            Object object3 = localVideoMiddleHeaderView.getContext();
            Intrinsics.f(object3, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            Context context = object3;
            context = (FragmentActivity)object3;
            object3 = (Subject)localVideoMiddleHeaderView.getViewModel().g().f();
            Object object4 = object3 == null ? (object2 = xn.a.a((DownloadBean)object2)) : object3;
            object2 = ((LocalVideoMiddleHeaderView)object).g;
            object2 = object2 != null ? ((DownloadBean)object2).getOps() : null;
            Object object5 = object2;
            object2 = ((LocalVideoMiddleHeaderView)object).g;
            if (object2 == null || (object2 = ((DownloadBean)object2).getSourceUrl()) == null) {
                object2 = "";
            }
            Object object6 = object2;
            object = (DownloadBean)localVideoMiddleHeaderView.getViewModel().e().f();
            if (object != null) {
                n8 = ((DownloadBean)object).getSe();
            } else {
                n8 = 0;
                object = null;
            }
            int n9 = 968;
            String string2 = "local_video_detail_middle";
            DownloadManagerApi.N(downloadManagerApi, (FragmentActivity)context, (Subject)object4, string2, null, (String)object5, (String)object6, null, null, null, false, n8, false, n9, null);
        }
    }

    private static final void u(LocalVideoMiddleHeaderView object, View object2) {
        object2 = TheRouter.c("/profile/user_center_labels_feedback").K("feedback_from_page", "SUBJECT_PLAY");
        Object object3 = ((LocalVideoMiddleHeaderView)object).g;
        object3 = object3 != null ? ((DownloadBean)object3).getSubjectId() : null;
        object2 = ((Navigator)object2).K("subject_id", (String)object3);
        object = ((View)object).getContext();
        Navigator.x((Navigator)object2, (Context)object, null, 2, null);
    }

    private static final void v(LocalVideoMiddleHeaderView object, View view) {
        object = ((LocalVideoMiddleHeaderView)object).f;
        if (object != null) {
            object.invoke();
        }
    }

    private final void w() {
        Object object = new ArrayList();
        Object object2 = new c((List)object, false, 2, null);
        object = new d0(this);
        ((BaseQuickAdapter)object2).w1((p6.d)object);
        object = new LocalVideoMiddleHeaderView$a();
        ((BaseQuickAdapter)object2).R0((DiffUtil$e)object);
        this.d = object2;
        object2 = this.a.h;
        int n8 = dk.a.b(4);
        Context context = ((View)object2).getContext();
        Object object3 = new NpaLinearLayoutManager(context, 0, false);
        ((RecyclerView)object2).setLayoutManager((RecyclerView$m)object3);
        object3 = this.d;
        ((RecyclerView)object2).setAdapter((RecyclerView$Adapter)object3);
        object3 = new LocalVideoMiddleHeaderView$b(n8);
        ((RecyclerView)object2).addItemDecoration((RecyclerView$l)object3);
    }

    private static final void x(LocalVideoMiddleHeaderView localVideoMiddleHeaderView, BaseQuickAdapter object, View object2, int n8) {
        Intrinsics.h(object, "adapter");
        Intrinsics.h(object2, "view");
        com.transsion.baseui.util.c c9 = com.transsion.baseui.util.c.a;
        int n9 = ((View)object2).getId();
        long l8 = 2000L;
        n9 = c9.a(n9, l8) ? 1 : 0;
        if (n9 != 0) {
            return;
        }
        object2 = ((BaseQuickAdapter)object).getData();
        n9 = object2.isEmpty() ? 1 : 0;
        if (n9 != 0) {
            return;
        }
        object = ((BaseQuickAdapter)object).getData().get(n8);
        Intrinsics.f(object, "null cannot be cast to non-null type com.transsion.baselib.db.download.DownloadBean");
        object = (DownloadBean)object;
        localVideoMiddleHeaderView.E((DownloadBean)object, n8);
    }

    private final void y() {
        int n8 = dk.a.b(16);
        String string2 = null;
        this.setPadding(0, 0, 0, n8);
        Object object = this.g;
        int n9 = 1;
        if (object != null && (n8 = (int)(((DownloadBean)object).isInnerSubjectRes() ? 1 : 0)) == n9) {
            Object object2;
            boolean bl;
            object = this.g;
            if (object != null && (object = ((DownloadBean)object).getCover()) != null && !(bl = Intrinsics.c(object2 = this.a.e.getTag(), object))) {
                this.a.e.setTag(object);
                object2 = ej.f.a;
                Object object3 = this.getContext();
                String string3 = "getContext(...)";
                Intrinsics.g(object3, string3);
                object = ((f$a)object2).m((Context)object3).g((String)object);
                object2 = this.g;
                if (object2 == null || (object2 = ((DownloadBean)object2).getThumbnail()) == null) {
                    object2 = "";
                }
                object = ((f$b)object).l((String)object2);
                object2 = this.a.e;
                object3 = "ivCover";
                Intrinsics.g(object2, (String)object3);
                ((f$b)object).d((ImageView)object2);
            }
        } else {
            object = this.a.f;
            Intrinsics.g(object, "llDetail");
            jg.c.g((View)object);
            object = this.a.g;
            String string4 = "llDownload";
            Intrinsics.g(object, string4);
            jg.c.g((View)object);
        }
        if ((object = this.g) == null || (n8 = (int)(((DownloadBean)object).isSeries() ? 1 : 0)) != n9) {
            object = this.a.i;
            Intrinsics.g(object, "tvEpTitle");
            jg.c.g((View)object);
            object = this.a.h;
            Intrinsics.g(object, "recyclerViewEp");
            jg.c.g((View)object);
            object = this.a.d;
            Intrinsics.g(object, "innerTvName");
            jg.c.g((View)object);
            object = this.a.c;
            Intrinsics.g(object, "innerTvInfo");
            jg.c.g((View)object);
            object = this.a.b;
            string2 = "innerIcon";
            Intrinsics.g(object, string2);
            jg.c.g((View)object);
        }
        this.w();
    }

    private final void z() {
        androidx.lifecycle.b0 b02 = this.getViewModel().i();
        Context context = this.getContext();
        Object object = "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity";
        Intrinsics.f(context, (String)object);
        context = (FragmentActivity)context;
        Object object2 = new w(this);
        LocalVideoMiddleHeaderView$c localVideoMiddleHeaderView$c = new LocalVideoMiddleHeaderView$c((Function1)object2);
        b02.j((androidx.lifecycle.u)((Object)context), localVideoMiddleHeaderView$c);
        b02 = this.getViewModel().f();
        context = this.getContext();
        Intrinsics.f(context, (String)object);
        context = (FragmentActivity)context;
        object2 = new x(this);
        localVideoMiddleHeaderView$c = new LocalVideoMiddleHeaderView$c((Function1)object2);
        b02.j((androidx.lifecycle.u)((Object)context), localVideoMiddleHeaderView$c);
        b02 = this.getViewModel().e();
        context = this.getContext();
        Intrinsics.f(context, (String)object);
        context = (FragmentActivity)context;
        object = new y(this);
        object2 = new LocalVideoMiddleHeaderView$c((Function1)object);
        b02.j((androidx.lifecycle.u)((Object)context), (androidx.lifecycle.c0)object2);
    }

    public final void destroy() {
        this.getMHandler().removeCallbacksAndMessages(null);
        this.destroyAdHelper();
        Object object = new Object[]{};
        Class<IMemberApi> clazz = IMemberApi.class;
        object = (IMemberApi)TheRouter.d(clazz, (Object[])object);
        if (object != null) {
            object.t(this);
        }
    }

    public final void destroyAdHelper() {
        NativeCardPageAdHelper nativeCardPageAdHelper = this.j;
        if (nativeCardPageAdHelper != null) {
            nativeCardPageAdHelper.x();
        }
        this.j = null;
    }

    public final int getDefault() {
        return this.m;
    }

    public final DownloadBean getDownloadBean(String string2) {
        Intrinsics.h(string2, "resourceId");
        Iterator iterator = this.d;
        DownloadBean downloadBean = null;
        if (iterator != null && (iterator = ((BaseQuickAdapter)((Object)iterator)).getData()) != null) {
            boolean bl;
            iterator = ((Iterable)((Object)iterator)).iterator();
            while (bl = iterator.hasNext()) {
                Object t8;
                Object object = t8 = iterator.next();
                object = ((DownloadBean)t8).getResourceId();
                boolean bl2 = Intrinsics.c(object, string2);
                if (!bl2) continue;
                downloadBean = t8;
                break;
            }
            downloadBean = downloadBean;
        }
        return downloadBean;
    }

    public final int getMaxStep() {
        return this.k;
    }

    public final int getStep() {
        return this.l;
    }

    public final void init(DownloadBean object, NativeCardPageView nativeCardPageView, LifecycleCoroutineScope object2) {
        int n8;
        int n9;
        Intrinsics.h(object2, "scope");
        this.g = object;
        Object object3 = new NativeCardPageAdHelper((LifecycleCoroutineScope)object2);
        this.j = object3;
        if (nativeCardPageView != null && (object2 = ((NativeCardPageAdHelper)object3).G("MediaPlayerMidDescScene")) != null) {
            object3 = com.transsion.ad.strategy.d.a;
            Object object4 = this.g;
            object4 = object4 != null ? ((DownloadBean)object4).getGenre() : null;
            if ((object2 = ((NativeCardPageAdHelper)object2).F((Map)(object3 = ((com.transsion.ad.strategy.d)object3).a((String)object4)))) != null) {
                ((NativeCardPageAdHelper)object2).u(nativeCardPageView);
            }
        }
        this.y();
        this.z();
        this.r();
        if (object != null && (object = ((DownloadBean)object).getVipInfo()) != null && (object = ((VipInfo)object).getRequireMemberType()) != null && (n9 = ((Integer)object).intValue()) == (n8 = 1)) {
            object = this.a.g;
            n8 = R$drawable.p_v2_bg_info_icon;
            ((View)object).setBackgroundResource(n8);
        }
    }

    public void onMemberStateChange() {
        boolean bl;
        boolean bl2 = false;
        Object object = new Object[]{};
        Class<IMemberApi> clazz = IMemberApi.class;
        if ((object = (IMemberApi)TheRouter.d(clazz, (Object[])object)) != null && (bl2 = object.g()) == (bl = true)) {
            this.destroyAdHelper();
        }
    }

    public final void setAllListClickCallback(Function0 function0) {
        Intrinsics.h(function0, "callback");
        this.f = function0;
    }

    public final void setItemClickCallback(Function1 function1) {
        Intrinsics.h(function1, "callback");
        this.e = function1;
    }

    public final void updateDownloadBean(DownloadBean downloadBean) {
        this.g = downloadBean;
    }
}

