/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.widget;

import ak.o;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.u;
import androidx.lifecycle.v0;
import androidx.lifecycle.y0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$m;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.noober.background.drawable.DrawableCreator$Builder;
import com.noober.background.view.BLTextView;
import com.tencent.mmkv.MMKV;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.widget.R$color;
import com.transsion.baselib.report.launch.b;
import com.transsion.baseui.util.TimeUtilKt;
import com.transsion.baseui.util.j;
import com.transsion.baseui.util.m;
import com.transsion.share.bean.PostType;
import com.transsion.share.share.ShareDialogFragment;
import com.transsion.share.share.ShareDialogFragment$a;
import com.transsion.share.share.a;
import com.transsion.ugcvideodetail.R$drawable;
import com.transsion.ugcvideodetail.R$id;
import com.transsion.ugcvideodetail.R$layout;
import com.transsion.ugcvideodetail.R$string;
import com.transsion.ugcvideodetail.adapter.i;
import com.transsion.ugcvideodetail.api.UGCVideoTypeKt;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoBelongToCollection;
import com.transsion.ugcvideodetail.api.bean.UGCVideoCreator;
import com.transsion.ugcvideodetail.api.bean.UGCVideoHashTag;
import com.transsion.ugcvideodetail.api.bean.UGCVideoInteractiveInfo;
import com.transsion.ugcvideodetail.fragment.UGCVideoDetailBaseFragment;
import com.transsion.ugcvideodetail.fragment.UGCVideoDetailFragment;
import com.transsion.ugcvideodetail.fragment.UGCVideoDialogInfoDialogFragment;
import com.transsion.ugcvideodetail.hepler.h;
import com.transsion.ugcvideodetail.viewmodel.UGCVideoDetailViewModel;
import com.transsion.ugcvideodetail.widget.UGCVideoDetailInfoView$a;
import com.transsion.ugcvideodetail.widget.UGCVideoDetailInfoView$b;
import com.transsion.usercenterapi.ReportType;
import com.transsnet.downloader.DownloadManagerApi;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.loginapi.ILoginApi;
import com.transsnet.loginapi.bean.UserInfo;
import ej.f;
import ej.f$a;
import ej.f$b;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import jg.c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.a2;
import lg.a$a;
import ov.d;
import qv.p;
import sv.b0;
import sv.c0;
import sv.d0;
import sv.e0;
import sv.f0;
import sv.g0;
import sv.h0;
import sv.i0;
import sv.j0;
import sv.k0;
import sv.l0;
import sv.m0;
import sv.n0;
import sv.o0;
import sv.p0;
import sv.z;
import uh.b$a;

public final class UGCVideoDetailInfoView
extends ConstraintLayout {
    private final String a;
    private final p b;
    private UGCVideoDetailFragment c;
    private ShareDialogFragment d;
    private UGCVideo e;
    private String f;
    private final Lazy g;
    private final Lazy h;

    public UGCVideoDetailInfoView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null);
    }

    public UGCVideoDetailInfoView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0);
    }

    public UGCVideoDetailInfoView(Context object, AttributeSet object2, int n8) {
        Intrinsics.h(object, "context");
        super((Context)object, (AttributeSet)object2, n8);
        this.a = "ResPostDetailInfoView";
        object2 = new h0(this);
        this.g = object2 = LazyKt.b((Function0)object2);
        object2 = new i0();
        this.h = object2 = LazyKt.b((Function0)object2);
        int n9 = R$layout.layout_ugc_video_detail_info;
        View.inflate((Context)object, n9, this);
        object = p.a(this);
        Intrinsics.g(object, "bind(...)");
        this.b = object;
        this.L();
        this.y();
    }

    private static final void A(UGCVideoDetailInfoView uGCVideoDetailInfoView, UGCVideoDetailBaseFragment object, View view) {
        String string2 = uGCVideoDetailInfoView.f;
        if (string2 != null) {
            String string3;
            h h9 = com.transsion.ugcvideodetail.hepler.h.a;
            UGCVideo uGCVideo = uGCVideoDetailInfoView.e;
            String string4 = object != null ? (string3 = ((UGCVideoDetailBaseFragment)object).C0()) : null;
            String string5 = object != null ? (string3 = ((UGCVideoDetailBaseFragment)object).A0()) : null;
            Object object2 = object != null ? (object = ((UGCVideoDetailBaseFragment)object).z0()) : null;
            int n8 = 392;
            string3 = "more_details";
            com.transsion.ugcvideodetail.hepler.h.b(h9, string2, string3, uGCVideo, null, string4, string5, (String)object2, null, null, n8, null);
        }
        uGCVideoDetailInfoView.W();
    }

    private static final void B(UGCVideoDetailInfoView uGCVideoDetailInfoView, UGCVideoDetailBaseFragment object, View view) {
        Object object2 = com.transsion.baseui.util.c.a;
        int n8 = view.getId();
        long l8 = 500L;
        if ((n8 = (int)(((com.transsion.baseui.util.c)object2).a(n8, l8) ? 1 : 0)) != 0) {
            return;
        }
        String string2 = uGCVideoDetailInfoView.f;
        if (string2 != null) {
            String string3;
            object2 = com.transsion.ugcvideodetail.hepler.h.a;
            UGCVideo uGCVideo = uGCVideoDetailInfoView.e;
            n8 = 0;
            view = null;
            String string4 = object != null ? (string3 = ((UGCVideoDetailBaseFragment)object).C0()) : null;
            String string5 = object != null ? (string3 = ((UGCVideoDetailBaseFragment)object).A0()) : null;
            Object object3 = object != null ? (object = ((UGCVideoDetailBaseFragment)object).z0()) : null;
            int n9 = 392;
            string3 = "like";
            com.transsion.ugcvideodetail.hepler.h.b((h)object2, string2, string3, uGCVideo, null, string4, string5, (String)object3, null, null, n9, null);
        }
        uGCVideoDetailInfoView.S();
    }

    private static final void C(UGCVideoDetailInfoView uGCVideoDetailInfoView, UGCVideoDetailBaseFragment object, View view) {
        Object object2 = com.transsion.baseui.util.c.a;
        int n8 = view.getId();
        long l8 = 500L;
        if ((n8 = (int)(((com.transsion.baseui.util.c)object2).a(n8, l8) ? 1 : 0)) != 0) {
            return;
        }
        String string2 = uGCVideoDetailInfoView.f;
        if (string2 != null) {
            String string3;
            object2 = com.transsion.ugcvideodetail.hepler.h.a;
            UGCVideo uGCVideo = uGCVideoDetailInfoView.e;
            n8 = 0;
            view = null;
            String string4 = object != null ? (string3 = ((UGCVideoDetailBaseFragment)object).C0()) : null;
            String string5 = object != null ? (string3 = ((UGCVideoDetailBaseFragment)object).A0()) : null;
            Object object3 = object != null ? (object = ((UGCVideoDetailBaseFragment)object).z0()) : null;
            int n9 = 392;
            string3 = "favorite";
            com.transsion.ugcvideodetail.hepler.h.b((h)object2, string2, string3, uGCVideo, null, string4, string5, (String)object3, null, null, n9, null);
        }
        uGCVideoDetailInfoView.R();
    }

    private static final void D(UGCVideoDetailInfoView uGCVideoDetailInfoView, UGCVideoDetailBaseFragment object, View view) {
        Object object2 = com.transsion.baseui.util.c.a;
        int n8 = view.getId();
        long l8 = 500L;
        if ((n8 = (int)(((com.transsion.baseui.util.c)object2).a(n8, l8) ? 1 : 0)) != 0) {
            return;
        }
        String string2 = uGCVideoDetailInfoView.f;
        if (string2 != null) {
            String string3;
            object2 = com.transsion.ugcvideodetail.hepler.h.a;
            UGCVideo uGCVideo = uGCVideoDetailInfoView.e;
            n8 = 0;
            view = null;
            String string4 = object != null ? (string3 = ((UGCVideoDetailBaseFragment)object).C0()) : null;
            String string5 = object != null ? (string3 = ((UGCVideoDetailBaseFragment)object).A0()) : null;
            Object object3 = object != null ? (object = ((UGCVideoDetailBaseFragment)object).z0()) : null;
            int n9 = 392;
            string3 = "subscribe";
            com.transsion.ugcvideodetail.hepler.h.b((h)object2, string2, string3, uGCVideo, null, string4, string5, (String)object3, null, null, n9, null);
        }
        uGCVideoDetailInfoView.U();
    }

    private static final void E(UGCVideoDetailInfoView uGCVideoDetailInfoView, UGCVideoDetailBaseFragment object, View view) {
        Object object2 = com.transsion.baseui.util.c.a;
        int n8 = view.getId();
        long l8 = 500L;
        if ((n8 = (int)(((com.transsion.baseui.util.c)object2).a(n8, l8) ? 1 : 0)) != 0) {
            return;
        }
        String string2 = uGCVideoDetailInfoView.f;
        if (string2 != null) {
            String string3;
            object2 = com.transsion.ugcvideodetail.hepler.h.a;
            UGCVideo uGCVideo = uGCVideoDetailInfoView.e;
            n8 = 0;
            view = null;
            String string4 = object != null ? (string3 = ((UGCVideoDetailBaseFragment)object).C0()) : null;
            String string5 = object != null ? (string3 = ((UGCVideoDetailBaseFragment)object).A0()) : null;
            Object object3 = object != null ? (object = ((UGCVideoDetailBaseFragment)object).z0()) : null;
            int n9 = 392;
            string3 = "share";
            com.transsion.ugcvideodetail.hepler.h.b((h)object2, string2, string3, uGCVideo, null, string4, string5, (String)object3, null, null, n9, null);
        }
        uGCVideoDetailInfoView.T();
    }

    private static final void F(UGCVideoDetailInfoView uGCVideoDetailInfoView, UGCVideoDetailBaseFragment object, View view) {
        Object object2 = com.transsion.baseui.util.c.a;
        int n8 = view.getId();
        long l8 = 500L;
        if ((n8 = (int)(((com.transsion.baseui.util.c)object2).a(n8, l8) ? 1 : 0)) != 0) {
            return;
        }
        String string2 = uGCVideoDetailInfoView.f;
        if (string2 != null) {
            String string3;
            object2 = com.transsion.ugcvideodetail.hepler.h.a;
            UGCVideo uGCVideo = uGCVideoDetailInfoView.e;
            n8 = 0;
            view = null;
            String string4 = object != null ? (string3 = ((UGCVideoDetailBaseFragment)object).C0()) : null;
            String string5 = object != null ? (string3 = ((UGCVideoDetailBaseFragment)object).A0()) : null;
            Object object3 = object != null ? (object = ((UGCVideoDetailBaseFragment)object).z0()) : null;
            int n9 = 392;
            string3 = "download";
            com.transsion.ugcvideodetail.hepler.h.b((h)object2, string2, string3, uGCVideo, null, string4, string5, (String)object3, null, null, n9, null);
        }
        uGCVideoDetailInfoView.Q();
    }

    private static final void G(UGCVideoDetailInfoView uGCVideoDetailInfoView, UGCVideoDetailBaseFragment object, View view) {
        Object object2 = com.transsion.baseui.util.c.a;
        int n8 = view.getId();
        long l8 = 500L;
        if ((n8 = (int)(((com.transsion.baseui.util.c)object2).a(n8, l8) ? 1 : 0)) != 0) {
            return;
        }
        String string2 = uGCVideoDetailInfoView.f;
        if (string2 != null) {
            String string3;
            object2 = com.transsion.ugcvideodetail.hepler.h.a;
            UGCVideo uGCVideo = uGCVideoDetailInfoView.e;
            n8 = 0;
            view = null;
            String string4 = object != null ? (string3 = ((UGCVideoDetailBaseFragment)object).C0()) : null;
            String string5 = object != null ? (string3 = ((UGCVideoDetailBaseFragment)object).A0()) : null;
            Object object3 = object != null ? (object = ((UGCVideoDetailBaseFragment)object).z0()) : null;
            int n9 = 392;
            string3 = "download";
            com.transsion.ugcvideodetail.hepler.h.b((h)object2, string2, string3, uGCVideo, null, string4, string5, (String)object3, null, null, n9, null);
        }
        uGCVideoDetailInfoView.Q();
    }

    private static final void H(UGCVideoDetailInfoView uGCVideoDetailInfoView, UGCVideoDetailBaseFragment object, View view) {
        String string2 = uGCVideoDetailInfoView.f;
        if (string2 != null) {
            String string3;
            h h9 = com.transsion.ugcvideodetail.hepler.h.a;
            UGCVideo uGCVideo = uGCVideoDetailInfoView.e;
            String string4 = object != null ? (string3 = ((UGCVideoDetailBaseFragment)object).C0()) : null;
            String string5 = object != null ? (string3 = ((UGCVideoDetailBaseFragment)object).A0()) : null;
            Object object2 = object != null ? (object = ((UGCVideoDetailBaseFragment)object).z0()) : null;
            int n8 = 392;
            string3 = "user";
            com.transsion.ugcvideodetail.hepler.h.b(h9, string2, string3, uGCVideo, null, string4, string5, (String)object2, null, null, n8, null);
        }
        uGCVideoDetailInfoView.V();
    }

    private static final void I(UGCVideoDetailInfoView uGCVideoDetailInfoView, UGCVideoDetailBaseFragment object, View view) {
        String string2 = uGCVideoDetailInfoView.f;
        if (string2 != null) {
            String string3;
            h h9 = com.transsion.ugcvideodetail.hepler.h.a;
            UGCVideo uGCVideo = uGCVideoDetailInfoView.e;
            String string4 = object != null ? (string3 = ((UGCVideoDetailBaseFragment)object).C0()) : null;
            String string5 = object != null ? (string3 = ((UGCVideoDetailBaseFragment)object).A0()) : null;
            Object object2 = object != null ? (object = ((UGCVideoDetailBaseFragment)object).z0()) : null;
            int n8 = 392;
            string3 = "user";
            com.transsion.ugcvideodetail.hepler.h.b(h9, string2, string3, uGCVideo, null, string4, string5, (String)object2, null, null, n8, null);
        }
        uGCVideoDetailInfoView.V();
    }

    private static final void J(UGCVideoDetailInfoView object, UGCVideoDetailBaseFragment object2, View view) {
        String string2 = ((UGCVideoDetailInfoView)object).f;
        if (string2 != null) {
            String string3;
            h h9 = com.transsion.ugcvideodetail.hepler.h.a;
            UGCVideo uGCVideo = ((UGCVideoDetailInfoView)object).e;
            String string4 = object2 != null ? (string3 = ((UGCVideoDetailBaseFragment)object2).C0()) : null;
            String string5 = object2 != null ? (string3 = ((UGCVideoDetailBaseFragment)object2).A0()) : null;
            Object object3 = object2 != null ? (object2 = ((UGCVideoDetailBaseFragment)object2).z0()) : null;
            int n8 = 392;
            string3 = "autoplay_go";
            com.transsion.ugcvideodetail.hepler.h.b(h9, string2, string3, uGCVideo, null, string4, string5, (String)object3, null, null, n8, null);
        }
        object2 = TheRouter.c("/profile/setting");
        object = ((View)object).getContext();
        Navigator.x((Navigator)object2, (Context)object, null, 2, null);
    }

    private static final void K(UGCVideoDetailInfoView view, UGCVideoDetailBaseFragment object, View view2) {
        String string2 = view.f;
        if (string2 != null) {
            String string3;
            h h9 = com.transsion.ugcvideodetail.hepler.h.a;
            UGCVideo uGCVideo = view.e;
            String string4 = object != null ? (string3 = ((UGCVideoDetailBaseFragment)object).C0()) : null;
            String string5 = object != null ? (string3 = ((UGCVideoDetailBaseFragment)object).A0()) : null;
            Object object2 = object != null ? (object = ((UGCVideoDetailBaseFragment)object).z0()) : null;
            int n8 = 392;
            string3 = "autoplay_close";
            com.transsion.ugcvideodetail.hepler.h.b(h9, string2, string3, uGCVideo, null, string4, string5, (String)object2, null, null, n8, null);
        }
        view = view.b.d;
        Intrinsics.g(view, "groupAutoplay");
        jg.c.g(view);
    }

    private final void L() {
        Object object = this.b.l;
        Object object2 = ((View)object).getContext();
        UGCVideoDetailInfoView$b uGCVideoDetailInfoView$b = null;
        Object object3 = new LinearLayoutManager((Context)object2, 0, false);
        ((RecyclerView)object).setLayoutManager((RecyclerView$m)object3);
        int n8 = dk.a.b(12);
        int n9 = dk.a.b(8);
        object3 = new ig.c(n8, n9);
        ((RecyclerView)object).addItemDecoration((RecyclerView$l)object3);
        object = com.transsion.baselib.report.launch.b.a.b();
        object3 = "k_UGC_VIDEO_AUTO_PLAY";
        boolean bl = ((MMKV)object).getBoolean((String)object3, false);
        if (!bl) {
            object = this.b.d;
            object3 = "groupAutoplay";
            Intrinsics.g(object, (String)object3);
            jg.c.k((View)object);
        }
        object = this.getViewModel().R();
        object3 = this.getContext();
        Intrinsics.f(object3, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        object3 = (FragmentActivity)object3;
        object2 = new f0(this);
        uGCVideoDetailInfoView$b = new UGCVideoDetailInfoView$b((Function1)object2);
        ((LiveData)object).j((u)object3, uGCVideoDetailInfoView$b);
        this.O();
    }

    private static final Unit M(UGCVideoDetailInfoView uGCVideoDetailInfoView, Pair object) {
        block8: {
            boolean bl;
            block7: {
                Object object2;
                int n8 = 0;
                Object object3 = null;
                uGCVideoDetailInfoView.Y(false);
                if (object == null) break block7;
                n8 = ((Boolean)((Pair)object).getSecond()).booleanValue();
                uGCVideoDetailInfoView.d0(n8 != 0);
                object3 = uGCVideoDetailInfoView.e;
                if (object3 != null && (object3 = ((UGCVideo)object3).getCreator()) != null) {
                    object2 = (Boolean)((Pair)object).getSecond();
                    ((UGCVideoCreator)object3).setHasSubscribe((Boolean)object2);
                }
                n8 = (n8 = ((Boolean)(object3 = (Boolean)((Pair)object).getSecond())).booleanValue()) != 0 ? com.transsion.baseui.R$string.ugc_video_detail_followed : com.transsion.baseui.R$string.ugc_video_detail_unfollowed;
                m.c(n8);
                object3 = uGCVideoDetailInfoView.e;
                if (object3 != null && (object3 = ((UGCVideo)object3).getCreator()) != null && (object3 = ((UGCVideoCreator)object3).getUid()) != null) {
                    bl = (Boolean)((Pair)object).getSecond();
                    object2 = new d((String)object3, bl);
                    object = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
                    object3 = d.class.getName();
                    String string2 = "getName(...)";
                    Intrinsics.g(object3, string2);
                    long l8 = 0L;
                    ((FlowEventBus)object).postEvent((String)object3, object2, l8);
                    object = Unit.a;
                } else {
                    bl = false;
                    object = null;
                }
                if (object != null) break block8;
            }
            if ((object = uGCVideoDetailInfoView.e) != null && (object = ((UGCVideo)object).getCreator()) != null && (object = ((UGCVideoCreator)object).getHasSubscribe()) != null) {
                bl = (Boolean)object;
                uGCVideoDetailInfoView.d0(bl);
            }
        }
        return Unit.a;
    }

    private static final ILoginApi N() {
        Object[] objectArray = new Object[]{};
        return (ILoginApi)TheRouter.d(ILoginApi.class, objectArray);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void O() {
        Exception exception;
        Exception exception22;
        block3: {
            Object object;
            try {
                object = this.getContext();
            }
            catch (Exception exception22) {
                exception = exception22;
                break block3;
            }
            boolean bl = object instanceof AppCompatActivity;
            if (!bl) return;
            object = (AppCompatActivity)object;
            Context context = object;
            if (object == null) return;
            g0 g02 = new g0(this);
            object = AppScopeVMlProvider.INSTANCE;
            Object object2 = FlowEventBus.class;
            object2 = object = ((AppScopeVMlProvider)object).getApplicationScopeViewModel((Class)object2);
            object2 = (FlowEventBus)object;
            object = d.class;
            String string2 = ((Class)object).getName();
            object = "getName(...)";
            Intrinsics.g(string2, (String)object);
            Lifecycle$State lifecycle$State = Lifecycle$State.CREATED;
            object = kotlinx.coroutines.y0.c();
            a2 a22 = ((a2)object).d();
            boolean bl2 = false;
            ((FlowEventBus)object2).observeEvent((u)((Object)context), string2, lifecycle$State, a22, false, g02);
            return;
        }
        a$a a$a = lg.a.a;
        String string3 = this.a;
        String string4 = exception22.getMessage();
        CharSequence charSequence = new StringBuilder();
        charSequence.append("observeSubscribeEvent init error: ");
        charSequence.append(string4);
        charSequence = charSequence.toString();
        int n8 = 8;
        Object var5_10 = null;
        Object var8_16 = null;
        a$a.k(a$a, string3, (String)charSequence, exception, false, n8, null);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static final Unit P(UGCVideoDetailInfoView object, d object2) {
        Exception exception;
        Exception exception22;
        Object object3;
        block4: {
            boolean bl;
            block3: {
                block2: {
                    object3 = "event";
                    Intrinsics.h(object2, (String)object3);
                    try {
                        object3 = ((UGCVideoDetailInfoView)object).e;
                        if (object3 == null || (object3 = ((UGCVideo)object3).getCreator()) == null) break block2;
                        object3 = ((UGCVideoCreator)object3).getUid();
                        break block3;
                    }
                    catch (Exception exception22) {
                        exception = exception22;
                        break block4;
                    }
                }
                bl = false;
                object3 = null;
            }
            if (object3 == null) return Unit.a;
            String string2 = ((d)object2).a();
            bl = Intrinsics.c(object3, string2);
            if (!bl) return Unit.a;
            bl = ((d)object2).b();
            super.d0(bl);
            object3 = ((UGCVideoDetailInfoView)object).e;
            if (object3 == null) return Unit.a;
            if ((object3 = ((UGCVideo)object3).getCreator()) == null) return Unit.a;
            boolean bl2 = ((d)object2).b();
            object2 = bl2;
            ((UGCVideoCreator)object3).setHasSubscribe((Boolean)object2);
            return Unit.a;
        }
        object3 = lg.a.a;
        String string3 = ((UGCVideoDetailInfoView)object).a;
        object = exception22.getMessage();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("observeSubscribeEvent error: ");
        stringBuilder.append((String)object);
        String string4 = stringBuilder.toString();
        int n8 = 8;
        a$a.k((a$a)object3, string3, string4, exception, false, n8, null);
        return Unit.a;
    }

    private final void Q() {
        Context context;
        UGCVideoDetailInfoView uGCVideoDetailInfoView = this;
        Object object = this.getContext();
        boolean bl = object instanceof FragmentActivity;
        String string2 = null;
        if (bl) {
            object = (FragmentActivity)object;
            context = object;
        } else {
            context = null;
        }
        object = uGCVideoDetailInfoView.e;
        if (object == null) {
            return;
        }
        if (context != null && !(bl = ((Activity)context).isFinishing()) && !(bl = ((Activity)context).isDestroyed())) {
            UGCVideoDetailFragment uGCVideoDetailFragment = uGCVideoDetailInfoView.c;
            boolean bl2 = uGCVideoDetailFragment instanceof UGCVideoDetailBaseFragment;
            if (!bl2) {
                bl = false;
                uGCVideoDetailFragment = null;
            }
            DownloadManagerApi downloadManagerApi = DownloadManagerApi.j.a();
            Object object2 = ((UGCVideo)object).getBelongToCollection();
            object2 = object2 != null ? ((UGCVideoBelongToCollection)object2).getCollectionId() : null;
            String string3 = ((UGCVideo)object).getUgcVideoId();
            Object object3 = ((UGCVideo)object).getBelongToCollection();
            object3 = object3 != null ? ((UGCVideoBelongToCollection)object3).getCollectionName() : null;
            String string4 = ((UGCVideo)object).getCategory();
            String string5 = uGCVideoDetailInfoView.f;
            String string6 = ((UGCVideo)object).getOps();
            String string7 = ((UGCVideo)object).getSubjectId();
            Object object4 = uGCVideoDetailFragment != null ? (object = ((UGCVideoDetailBaseFragment)uGCVideoDetailFragment).C0()) : null;
            Object object5 = uGCVideoDetailFragment != null ? (object = ((UGCVideoDetailBaseFragment)uGCVideoDetailFragment).A0()) : null;
            if (uGCVideoDetailFragment != null) {
                string2 = ((UGCVideoDetailBaseFragment)uGCVideoDetailFragment).z0();
            }
            int n8 = 4096;
            DownloadManagerApi.g0(downloadManagerApi, (FragmentActivity)context, (String)object2, string3, (String)object3, string4, string5, string6, string7, (String)object4, (String)object5, string2, false, null, n8, null);
        }
    }

    /*
     * WARNING - void declaration
     */
    private final void R() {
        void var2_8;
        void var2_5;
        Object object = nh.m.a;
        boolean n8 = ((nh.m)object).e();
        if (!n8) {
            object = uh.b.a;
            int n9 = com.tn.lib.widget.R$string.no_network_toast;
            ((b$a)object).d(n9);
            return;
        }
        object = this.e;
        if (object == null) {
            return;
        }
        String string2 = ((UGCVideo)object).getUgcVideoId();
        if (string2 == null) {
            return;
        }
        if ((object = ((UGCVideo)object).getInteractiveInfo()) != null) {
            object = ((UGCVideoInteractiveInfo)object).getHasFavorite();
            Boolean bl = Boolean.TRUE;
            boolean bl2 = Intrinsics.c(object, bl);
        } else {
            boolean bl = false;
            object = null;
        }
        boolean bl = var2_5 ^ 1;
        if (var2_5 == false) {
            int n10 = R$string.ugc_video_detail_added_to_list;
        } else {
            int n11 = R$string.ugc_video_detail_removed_from_list;
        }
        m.c((int)var2_8);
        this.a0(bl);
        this.getViewModel().l0(string2, bl);
    }

    /*
     * WARNING - void declaration
     */
    private final void S() {
        void var2_8;
        void var2_5;
        Object object = nh.m.a;
        boolean n8 = ((nh.m)object).e();
        if (!n8) {
            object = uh.b.a;
            int n9 = com.tn.lib.widget.R$string.no_network_toast;
            ((b$a)object).d(n9);
            return;
        }
        object = this.e;
        if (object == null) {
            return;
        }
        String string2 = ((UGCVideo)object).getUgcVideoId();
        if (string2 == null) {
            return;
        }
        if ((object = ((UGCVideo)object).getInteractiveInfo()) != null) {
            object = ((UGCVideoInteractiveInfo)object).getHasLike();
            Boolean bl = Boolean.TRUE;
            boolean bl2 = Intrinsics.c(object, bl);
        } else {
            boolean bl = false;
            object = null;
        }
        boolean bl = var2_5 ^ 1;
        if (var2_5 == false) {
            int n10 = R$string.ugc_video_detail_liked;
        } else {
            int n11 = R$string.ugc_video_detail_like_removed;
        }
        m.c((int)var2_8);
        this.c0(bl);
        this.getViewModel().m0(string2, bl);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void T() {
        Exception exception2;
        block10: {
            Object object;
            Object object2;
            int n8;
            UGCVideoDetailInfoView uGCVideoDetailInfoView = this;
            Object object3 = "share";
            Object object4 = nh.m.a;
            int n9 = ((nh.m)object4).e();
            if (n9 == 0) {
                object3 = uh.b.a;
                n9 = com.tn.lib.widget.R$string.no_network_toast;
                ((b$a)object3).d(n9);
                return;
            }
            object4 = this.d;
            if (object4 == null) {
                object4 = this.getLoginApi();
                n8 = 0;
                object2 = null;
                if (object4 != null) {
                    object4 = object4.i();
                } else {
                    n9 = 0;
                    object4 = null;
                }
                object = ShareDialogFragment.s;
                PostType postType = PostType.UGC_VIDEO;
                Object object5 = uGCVideoDetailInfoView.e;
                object5 = object5 != null ? ((UGCVideo)object5).getUgcVideoId() : null;
                Object object6 = object4 != null ? (object4 = ((UserInfo)object4).getUserId()) : null;
                String string2 = ReportType.UFC_VIDEO.getValue();
                object4 = uGCVideoDetailInfoView.e;
                Object object7 = object4 != null ? (object4 = ((UGCVideo)object4).getTitle()) : null;
                object4 = uGCVideoDetailInfoView.e;
                if (object4 != null) {
                    object2 = ((UGCVideo)object4).getOps();
                }
                int n10 = 2048;
                String string3 = "UGCVideoDetail";
                uGCVideoDetailInfoView.d = object4 = ShareDialogFragment$a.b((ShareDialogFragment$a)object, postType, (String)object5, (String)object6, string2, (String)object7, null, false, false, false, string3, (String)object2, null, n10, null);
                if (object4 != null) {
                    object2 = new UGCVideoDetailInfoView$a();
                    ((ShareDialogFragment)object4).G0((a)object2);
                }
            }
            try {
                int n11;
                object4 = uGCVideoDetailInfoView.c;
                if (object4 == null) return;
                n9 = ((Fragment)object4).isAdded() ? 1 : 0;
                if (n9 != (n8 = 1)) return;
                object4 = uGCVideoDetailInfoView.c;
                if (object4 == null) return;
                if ((object4 = ((Fragment)object4).getChildFragmentManager()) == null) return;
                ((FragmentManager)object4).g0();
                object = uGCVideoDetailInfoView.d;
                if (object != null && (n11 = ((Fragment)object).isAdded()) == n8) {
                    return;
                }
            }
            catch (Exception exception2) {
                break block10;
            }
            object2 = ((FragmentManager)object4).k0((String)object3);
            if (object2 != null) {
                return;
            }
            object2 = uGCVideoDetailInfoView.d;
            if (object2 == null) return;
            ((DialogFragment)object2).show((FragmentManager)object4, (String)object3);
            return;
        }
        exception2.printStackTrace();
    }

    private final void U() {
        Object object = nh.m.a;
        boolean bl = ((nh.m)object).e();
        if (!bl) {
            object = uh.b.a;
            int n8 = com.tn.lib.widget.R$string.no_network_toast;
            ((b$a)object).d(n8);
            return;
        }
        object = this.e;
        if (object == null) {
            return;
        }
        if ((object = ((UGCVideo)object).getCreator()) == null) {
            return;
        }
        String string2 = ((UGCVideoCreator)object).getUid();
        if (string2 == null) {
            return;
        }
        object = ((UGCVideoCreator)object).getHasSubscribe();
        Boolean bl2 = Boolean.TRUE;
        bl = Intrinsics.c(object, bl2);
        boolean bl3 = true;
        this.Y(bl3);
        this.getViewModel().n0(string2, bl ^= bl3);
    }

    private final void V() {
        int n8;
        boolean bl;
        Object object = this.getContext();
        boolean bl2 = object instanceof FragmentActivity;
        if (bl2) {
            object = (FragmentActivity)object;
        } else {
            bl = false;
            object = null;
        }
        Object object2 = this.e;
        if (object2 == null) {
            return;
        }
        if (object != null && (n8 = ((Activity)object).isFinishing()) == 0 && !(bl = ((Activity)object).isDestroyed()) && (object = ((UGCVideo)object2).getCreator()) != null && (object = ((UGCVideoCreator)object).getUid()) != null) {
            object2 = TheRouter.c("/profile/user_profile");
            String string2 = "userId";
            object = ((Navigator)object2).K(string2, (String)object);
            object2 = this.getContext();
            n8 = 2;
            Navigator.x((Navigator)object, (Context)object2, null, n8, null);
        }
    }

    private final void W() {
        UGCVideoDetailFragment uGCVideoDetailFragment = this.c;
        if (uGCVideoDetailFragment != null) {
            UGCVideoDialogInfoDialogFragment uGCVideoDialogInfoDialogFragment = UGCVideoDialogInfoDialogFragment.c.a();
            int n8 = R$id.flBottomDialogContainer;
            uGCVideoDialogInfoDialogFragment.n0(uGCVideoDetailFragment, n8);
        }
    }

    private static final void X(UGCVideo uGCVideo, UGCVideoDetailInfoView uGCVideoDetailInfoView, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        Object object;
        Object object2 = uGCVideoDetailInfoView;
        Object object3 = "<unused var>";
        Intrinsics.h(baseQuickAdapter, (String)object3);
        Intrinsics.h(view, (String)object3);
        object3 = uGCVideo.getFilteredHashTags();
        object3 = object3 != null ? (UGCVideoHashTag)CollectionsKt.l0((List)object3, n8) : null;
        Object object4 = ((UGCVideoDetailInfoView)object2).c;
        boolean bl = object4 instanceof UGCVideoDetailBaseFragment;
        if (!bl) {
            object4 = null;
        }
        String string2 = ((UGCVideoDetailInfoView)object2).f;
        if (string2 != null) {
            String string3;
            object = com.transsion.ugcvideodetail.hepler.h.a;
            String string4 = object3 != null ? (string3 = ((UGCVideoHashTag)object3).getTag()) : null;
            String string5 = object4 != null ? (string3 = ((UGCVideoDetailBaseFragment)object4).C0()) : null;
            String string6 = object4 != null ? (string3 = ((UGCVideoDetailBaseFragment)object4).A0()) : null;
            Object object5 = object4 != null ? (object4 = ((UGCVideoDetailBaseFragment)object4).z0()) : null;
            int n9 = 384;
            string3 = "hash_tag";
            com.transsion.ugcvideodetail.hepler.h.b((h)object, string2, string3, uGCVideo, string4, string5, string6, (String)object5, null, null, n9, null);
        }
        if ((object4 = uGCVideo.getFilteredHashTags()) != null) {
            object4 = (Collection)object4;
            object = new ArrayList(object4);
        } else {
            object4 = new ArrayList();
        }
        object3 = TheRouter.c("/home/hashtag").I("titleHashTag", (Parcelable)object3);
        object = uGCVideo.getUgcVideoId();
        object3 = ((Navigator)object3).K("UGCVideoId", (String)object);
        object2 = uGCVideoDetailInfoView.getContext();
        Navigator.x((Navigator)object3, (Context)object2, null, 2, null);
    }

    private final void Y(boolean bl) {
        View view = this.b.k;
        int n8 = bl ? 0 : 4;
        view.setVisibility(n8);
        view = this.b.t;
        if (bl) {
            ((TextView)view).setText("");
            bl = false;
            ((AppCompatTextView)view).setCompoundDrawablesWithIntrinsicBounds(null, null, null, null);
        }
    }

    /*
     * WARNING - void declaration
     */
    private final void Z(boolean bl) {
        void var1_4;
        if (bl) {
            int n8 = R$drawable.ugc_video_detail_ic_res_post_favorite_selected;
        } else {
            int n9 = R$drawable.ugc_video_detail_ic_res_post_favorite;
        }
        AppCompatTextView appCompatTextView = this.b.m;
        Drawable drawable2 = androidx.core.content.b.getDrawable(this.getContext(), (int)var1_4);
        appCompatTextView.setCompoundDrawablesWithIntrinsicBounds(null, drawable2, null, null);
    }

    private final void a0(boolean bl) {
        int n8;
        this.Z(bl);
        Serializable serializable = this.e;
        if (serializable == null) {
            return;
        }
        Object object = ((UGCVideo)serializable).getInteractiveInfo();
        Object object2 = null;
        if (object != null && (object = ((UGCVideoInteractiveInfo)object).getFavoriteNum()) != null && (object = StringsKt.v((String)object)) != null) {
            n8 = (Integer)object;
        } else {
            n8 = 0;
            object = null;
        }
        if (bl) {
            ++n8;
        } else {
            n8 += -1;
            n8 = Math.max(0, n8);
        }
        object2 = this.b.m;
        String string2 = String.valueOf(n8);
        ((TextView)object2).setText(string2);
        object2 = ((UGCVideo)serializable).getInteractiveInfo();
        if (object2 != null) {
            object = String.valueOf(n8);
            ((UGCVideoInteractiveInfo)object2).setFavoriteNum((String)object);
        }
        if ((serializable = ((UGCVideo)serializable).getInteractiveInfo()) != null) {
            Boolean bl2 = bl;
            ((UGCVideoInteractiveInfo)serializable).setHasFavorite(bl2);
        }
    }

    /*
     * WARNING - void declaration
     */
    private final void b0(boolean bl) {
        void var1_4;
        if (bl) {
            int n8 = R$drawable.ugc_video_detail_ic_res_post_like_selected;
        } else {
            int n9 = R$drawable.ugc_video_detail_ic_res_post_like;
        }
        AppCompatTextView appCompatTextView = this.b.u;
        Drawable drawable2 = androidx.core.content.b.getDrawable(this.getContext(), (int)var1_4);
        appCompatTextView.setCompoundDrawablesWithIntrinsicBounds(null, drawable2, null, null);
    }

    private final void c0(boolean bl) {
        int n8;
        this.b0(bl);
        Serializable serializable = this.e;
        if (serializable == null) {
            return;
        }
        Object object = ((UGCVideo)serializable).getInteractiveInfo();
        Object object2 = null;
        if (object != null && (object = ((UGCVideoInteractiveInfo)object).getLikeNum()) != null && (object = StringsKt.v((String)object)) != null) {
            n8 = (Integer)object;
        } else {
            n8 = 0;
            object = null;
        }
        if (bl) {
            ++n8;
        } else {
            n8 += -1;
            n8 = Math.max(0, n8);
        }
        object2 = this.b.u;
        String string2 = String.valueOf(n8);
        ((TextView)object2).setText(string2);
        object2 = ((UGCVideo)serializable).getInteractiveInfo();
        if (object2 != null) {
            object = String.valueOf(n8);
            ((UGCVideoInteractiveInfo)object2).setLikeNum((String)object);
        }
        if ((serializable = ((UGCVideo)serializable).getInteractiveInfo()) != null) {
            Boolean bl2 = bl;
            ((UGCVideoInteractiveInfo)serializable).setHasLike(bl2);
        }
    }

    private final void d0(boolean bl) {
        BLTextView bLTextView = this.b.t;
        int n8 = 0x40800000;
        float f9 = 4.0f;
        if (bl) {
            Object object = new DrawableCreator$Builder();
            Context context = bLTextView.getContext();
            int n9 = R$color.white_10;
            int n10 = androidx.core.content.b.getColor(context, n9);
            object = ((DrawableCreator$Builder)object).setSolidColor(n10);
            f9 = a0.a(f9);
            object = ((DrawableCreator$Builder)object).setCornersRadius(f9).build();
            bLTextView.setBackground((Drawable)object);
            object = bLTextView.getContext();
            n8 = R$color.white;
            int n11 = androidx.core.content.b.getColor((Context)object, n8);
            bLTextView.setTextColor(n11);
            int n12 = R$drawable.ugc_video_detail_ic_subscribed_hook;
            bLTextView.setCompoundDrawablesWithIntrinsicBounds(n12, 0, 0, 0);
            object = bLTextView.getContext();
            n8 = com.transsion.baseui.R$string.str_Subscribed;
            object = ((Context)object).getString(n8);
            bLTextView.setText((CharSequence)object);
        } else {
            Object object = new DrawableCreator$Builder();
            Context context = bLTextView.getContext();
            int n13 = R$color.white;
            int n14 = androidx.core.content.b.getColor(context, n13);
            object = ((DrawableCreator$Builder)object).setSolidColor(n14);
            f9 = a0.a(f9);
            object = ((DrawableCreator$Builder)object).setCornersRadius(f9).build();
            bLTextView.setBackground((Drawable)object);
            object = bLTextView.getContext();
            n8 = R$color.gray_dark_00;
            int n15 = androidx.core.content.b.getColor((Context)object, n8);
            bLTextView.setTextColor(n15);
            int n16 = R$drawable.ugc_video_detail_ic_subscribe_add;
            bLTextView.setCompoundDrawablesWithIntrinsicBounds(n16, 0, 0, 0);
            object = bLTextView.getContext();
            n8 = com.transsion.baseui.R$string.str_Subscribe;
            object = ((Context)object).getString(n8);
            bLTextView.setText((CharSequence)object);
        }
    }

    private static final UGCVideoDetailViewModel e0(UGCVideoDetailInfoView object) {
        object = ((View)object).getContext();
        Intrinsics.f(object, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        object = (FragmentActivity)object;
        v0 v02 = new v0((y0)object);
        return (UGCVideoDetailViewModel)v02.a(UGCVideoDetailViewModel.class);
    }

    private final ILoginApi getLoginApi() {
        return (ILoginApi)this.h.getValue();
    }

    private final UGCVideoDetailViewModel getViewModel() {
        return (UGCVideoDetailViewModel)this.g.getValue();
    }

    public static /* synthetic */ void h(UGCVideoDetailInfoView uGCVideoDetailInfoView, UGCVideoDetailBaseFragment uGCVideoDetailBaseFragment, View view) {
        UGCVideoDetailInfoView.C(uGCVideoDetailInfoView, uGCVideoDetailBaseFragment, view);
    }

    public static /* synthetic */ void i(UGCVideoDetailInfoView uGCVideoDetailInfoView, UGCVideoDetailBaseFragment uGCVideoDetailBaseFragment, View view) {
        UGCVideoDetailInfoView.B(uGCVideoDetailInfoView, uGCVideoDetailBaseFragment, view);
    }

    public static /* synthetic */ ILoginApi j() {
        return UGCVideoDetailInfoView.N();
    }

    public static /* synthetic */ void k(UGCVideoDetailInfoView uGCVideoDetailInfoView, UGCVideoDetailBaseFragment uGCVideoDetailBaseFragment, View view) {
        UGCVideoDetailInfoView.G(uGCVideoDetailInfoView, uGCVideoDetailBaseFragment, view);
    }

    public static /* synthetic */ void l(UGCVideoDetailInfoView uGCVideoDetailInfoView, UGCVideoDetailBaseFragment uGCVideoDetailBaseFragment, View view) {
        UGCVideoDetailInfoView.J(uGCVideoDetailInfoView, uGCVideoDetailBaseFragment, view);
    }

    public static /* synthetic */ UGCVideoDetailViewModel m(UGCVideoDetailInfoView uGCVideoDetailInfoView) {
        return UGCVideoDetailInfoView.e0(uGCVideoDetailInfoView);
    }

    public static /* synthetic */ void n(UGCVideoDetailInfoView uGCVideoDetailInfoView, UGCVideoDetailBaseFragment uGCVideoDetailBaseFragment, View view) {
        UGCVideoDetailInfoView.D(uGCVideoDetailInfoView, uGCVideoDetailBaseFragment, view);
    }

    public static /* synthetic */ void o(UGCVideoDetailInfoView uGCVideoDetailInfoView, UGCVideoDetailBaseFragment uGCVideoDetailBaseFragment, View view) {
        UGCVideoDetailInfoView.H(uGCVideoDetailInfoView, uGCVideoDetailBaseFragment, view);
    }

    public static /* synthetic */ void p(UGCVideoDetailInfoView uGCVideoDetailInfoView, UGCVideoDetailBaseFragment uGCVideoDetailBaseFragment, View view) {
        UGCVideoDetailInfoView.I(uGCVideoDetailInfoView, uGCVideoDetailBaseFragment, view);
    }

    public static /* synthetic */ void q(UGCVideoDetailInfoView uGCVideoDetailInfoView, UGCVideoDetailBaseFragment uGCVideoDetailBaseFragment, View view) {
        UGCVideoDetailInfoView.F(uGCVideoDetailInfoView, uGCVideoDetailBaseFragment, view);
    }

    public static /* synthetic */ void r(UGCVideo uGCVideo, UGCVideoDetailInfoView uGCVideoDetailInfoView, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        UGCVideoDetailInfoView.X(uGCVideo, uGCVideoDetailInfoView, baseQuickAdapter, view, n8);
    }

    public static /* synthetic */ Unit s(UGCVideoDetailInfoView uGCVideoDetailInfoView, Pair pair) {
        return UGCVideoDetailInfoView.M(uGCVideoDetailInfoView, pair);
    }

    private final void setupHashTags(UGCVideo uGCVideo) {
        boolean bl;
        Object object = uGCVideo.getFilteredHashTags();
        if (object != null && !(bl = object.isEmpty())) {
            this.b.l.setVisibility(0);
            List list2 = uGCVideo.getFilteredHashTags();
            Intrinsics.e(list2);
            object = new i(list2, false, 2, null);
            this.b.l.setAdapter((RecyclerView$Adapter)object);
            z z8 = new z(uGCVideo, this);
            ((BaseQuickAdapter)object).w1(z8);
            return;
        }
        this.b.l.setVisibility(8);
    }

    public static /* synthetic */ Unit t(UGCVideoDetailInfoView uGCVideoDetailInfoView, d d9) {
        return UGCVideoDetailInfoView.P(uGCVideoDetailInfoView, d9);
    }

    public static /* synthetic */ void u(UGCVideoDetailInfoView uGCVideoDetailInfoView, UGCVideoDetailBaseFragment uGCVideoDetailBaseFragment, View view) {
        UGCVideoDetailInfoView.E(uGCVideoDetailInfoView, uGCVideoDetailBaseFragment, view);
    }

    public static /* synthetic */ void v(UGCVideoDetailInfoView uGCVideoDetailInfoView, UGCVideoDetailBaseFragment uGCVideoDetailBaseFragment, View view) {
        UGCVideoDetailInfoView.K(uGCVideoDetailInfoView, uGCVideoDetailBaseFragment, view);
    }

    public static /* synthetic */ void w(UGCVideoDetailInfoView uGCVideoDetailInfoView, UGCVideoDetailBaseFragment uGCVideoDetailBaseFragment, View view) {
        UGCVideoDetailInfoView.A(uGCVideoDetailInfoView, uGCVideoDetailBaseFragment, view);
    }

    public static /* synthetic */ void x(UGCVideoDetailInfoView uGCVideoDetailInfoView, UGCVideoDetailBaseFragment uGCVideoDetailBaseFragment, View view) {
        UGCVideoDetailInfoView.z(uGCVideoDetailInfoView, uGCVideoDetailBaseFragment, view);
    }

    private final void y() {
        UGCVideoDetailFragment uGCVideoDetailFragment = this.c;
        boolean bl = uGCVideoDetailFragment instanceof UGCVideoDetailBaseFragment;
        if (!bl) {
            uGCVideoDetailFragment = null;
        }
        View view = this.b.p;
        View.OnClickListener onClickListener = new j0(this, uGCVideoDetailFragment);
        view.setOnClickListener(onClickListener);
        view = this.b.q;
        onClickListener = new m0(this, uGCVideoDetailFragment);
        view.setOnClickListener(onClickListener);
        view = this.b.u;
        onClickListener = new n0(this, uGCVideoDetailFragment);
        view.setOnClickListener(onClickListener);
        view = this.b.m;
        onClickListener = new o0(this, uGCVideoDetailFragment);
        view.setOnClickListener(onClickListener);
        view = this.b.t;
        onClickListener = new p0(this, uGCVideoDetailFragment);
        view.setOnClickListener(onClickListener);
        view = this.b.v;
        onClickListener = new sv.a0(this, uGCVideoDetailFragment);
        view.setOnClickListener(onClickListener);
        view = this.b.r;
        onClickListener = new b0(this, uGCVideoDetailFragment);
        view.setOnClickListener(onClickListener);
        view = this.b.s;
        onClickListener = new c0(this, uGCVideoDetailFragment);
        view.setOnClickListener(onClickListener);
        view = this.b.i;
        onClickListener = new d0(this, uGCVideoDetailFragment);
        view.setOnClickListener(onClickListener);
        view = this.b.y;
        onClickListener = new e0(this, uGCVideoDetailFragment);
        view.setOnClickListener(onClickListener);
        view = this.b.n;
        onClickListener = new k0(this, uGCVideoDetailFragment);
        view.setOnClickListener(onClickListener);
        view = this.b.f;
        onClickListener = new l0(this, uGCVideoDetailFragment);
        view.setOnClickListener(onClickListener);
    }

    private static final void z(UGCVideoDetailInfoView uGCVideoDetailInfoView, UGCVideoDetailBaseFragment object, View view) {
        String string2 = uGCVideoDetailInfoView.f;
        if (string2 != null) {
            String string3;
            h h9 = com.transsion.ugcvideodetail.hepler.h.a;
            UGCVideo uGCVideo = uGCVideoDetailInfoView.e;
            String string4 = object != null ? (string3 = ((UGCVideoDetailBaseFragment)object).C0()) : null;
            String string5 = object != null ? (string3 = ((UGCVideoDetailBaseFragment)object).A0()) : null;
            Object object2 = object != null ? (object = ((UGCVideoDetailBaseFragment)object).z0()) : null;
            int n8 = 392;
            string3 = "more_details";
            com.transsion.ugcvideodetail.hepler.h.b(h9, string2, string3, uGCVideo, null, string4, string5, (String)object2, null, null, n8, null);
        }
        uGCVideoDetailInfoView.W();
    }

    public final boolean isAutoPlayShowing() {
        Group group = this.b.d;
        Intrinsics.g(group, "groupAutoplay");
        return jg.c.i(group);
    }

    public final void removeAutoPlay() {
        Group group = this.b.d;
        Intrinsics.g(group, "groupAutoplay");
        jg.c.g(group);
    }

    public final void setData(UGCVideo object) {
        boolean bl;
        boolean bl2;
        Intrinsics.h(object, "video");
        this.e = object;
        Object object2 = this.b.x;
        Object object3 = ((UGCVideo)object).getTitle();
        ((TextView)object2).setText((CharSequence)object3);
        object2 = this.b.h;
        Intrinsics.g(object2, "ivPostType");
        int bl3 = 4;
        int n8 = 0;
        Object object4 = null;
        UGCVideoTypeKt.i((ImageView)object2, (UGCVideo)object, null, bl3, null);
        object2 = this.b.z;
        object3 = this.e;
        if (object3 != null) {
            object4 = ((UGCVideo)object3).getWatchNum();
        }
        object3 = this.getContext();
        String string2 = "getContext(...)";
        Intrinsics.g(object3, string2);
        object3 = j.c((String)object4, (Context)object3);
        ((TextView)object2).setText((CharSequence)object3);
        object2 = this.b.w;
        object3 = ((UGCVideo)object).getPublishTime();
        long l8 = object3 != null ? (Long)object3 : 0L;
        object3 = TimeUtilKt.i(l8);
        ((TextView)object2).setText((CharSequence)object3);
        object2 = ((UGCVideo)object).getCreator();
        if (object2 != null) {
            object3 = ej.f.a;
            object4 = this.getContext();
            Intrinsics.g(object4, string2);
            object3 = ((f$a)object3).m((Context)object4);
            object4 = ((UGCVideoCreator)object2).getAvatar();
            if (object4 == null) {
                object4 = "";
            }
            object3 = ((f$b)object3).g((String)object4);
            n8 = com.transsion.wrapperad.R$color.white_20;
            object3 = ((f$b)object3).i(n8);
            object4 = this.b.i;
            string2 = "ivUserCover";
            Intrinsics.g(object4, string2);
            ((f$b)object3).d((ImageView)object4);
            object3 = this.b.y;
            object2 = ((UGCVideoCreator)object2).getNickname();
            ((TextView)object3).setText((CharSequence)object2);
        }
        if ((object2 = ((UGCVideo)object).getDescription()) != null && (bl2 = object2.length())) {
            object2 = this.b.p;
            object3 = ((UGCVideo)object).getDescription();
            ((TextView)object2).setText((CharSequence)object3);
            object2 = this.b.p;
            boolean bl4 = false;
            object3 = null;
            ((View)object2).setVisibility(0);
            object2 = this.b.q;
            ((View)object2).setVisibility(0);
        } else {
            object2 = this.b.p;
            int n9 = 8;
            ((View)object2).setVisibility(n9);
            object2 = this.b.q;
            ((View)object2).setVisibility(n9);
        }
        this.setupHashTags((UGCVideo)object);
        object2 = ((UGCVideo)object).getInteractiveInfo();
        if (object2 != null) {
            object3 = this.b.u;
            object4 = ((UGCVideoInteractiveInfo)object2).getLikeNum();
            string2 = "0";
            if (object4 == null) {
                object4 = string2;
            }
            ((TextView)object3).setText((CharSequence)object4);
            object3 = ((UGCVideoInteractiveInfo)object2).getHasLike();
            object4 = Boolean.TRUE;
            boolean bl5 = Intrinsics.c(object3, object4);
            this.b0(bl5);
            object3 = this.b.m;
            String string3 = ((UGCVideoInteractiveInfo)object2).getFavoriteNum();
            if (string3 != null) {
                string2 = string3;
            }
            ((TextView)object3).setText(string2);
            object2 = ((UGCVideoInteractiveInfo)object2).getHasFavorite();
            bl2 = Intrinsics.c(object2, object4);
            this.Z(bl2);
        }
        if ((object = ((UGCVideo)object).getCreator()) != null) {
            object = ((UGCVideoCreator)object).getHasSubscribe();
            object2 = Boolean.TRUE;
            bl = Intrinsics.c(object, object2);
            this.d0(bl);
        }
        object = o.a;
        bl = ((o)object).i();
        object2 = "llKidsModeButtons";
        object3 = "groupStandardButtons";
        if (bl) {
            object = this.b.e;
            Intrinsics.g(object, (String)object3);
            jg.c.g((View)object);
            object = this.b.j;
            Intrinsics.g(object, (String)object2);
            jg.c.k((View)object);
            object = this.b.l;
            Intrinsics.g(object, "recyclerTag");
            jg.c.g((View)object);
            object = this.b.t;
            Intrinsics.g(object, "tvFollow");
            jg.c.g((View)object);
            object = this.b.k;
            Intrinsics.g(object, "pbSubscribeLoading");
            jg.c.g((View)object);
            object = this.b.d;
            object2 = "groupAutoplay";
            Intrinsics.g(object, (String)object2);
            jg.c.g((View)object);
        } else {
            object = this.b.e;
            Intrinsics.g(object, (String)object3);
            jg.c.k((View)object);
            object = this.b.j;
            Intrinsics.g(object, (String)object2);
            jg.c.g((View)object);
        }
    }

    public final void setPageName(String string2) {
        Intrinsics.h(string2, "pageName");
        this.f = string2;
    }

    public final void setParentFragment(UGCVideoDetailFragment uGCVideoDetailFragment) {
        Intrinsics.h(uGCVideoDetailFragment, "fragment");
        this.c = uGCVideoDetailFragment;
    }
}

