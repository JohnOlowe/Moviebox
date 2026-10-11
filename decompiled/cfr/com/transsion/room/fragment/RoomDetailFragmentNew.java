/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.fragment;

import ab.d;
import ab.n;
import ab.n$b;
import ak.k;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.BaseBundle;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.activity.OnBackPressedDispatcher;
import androidx.activity.result.ActivityResult;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.LiveData;
import androidx.viewpager2.widget.ViewPager2;
import aq.h;
import bq.o;
import com.blankj.utilcode.util.Utils;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.AppBarLayout$g;
import com.google.android.material.imageview.ShapeableImageView;
import com.noober.background.drawable.DrawableCreator$Builder;
import com.noober.background.view.BLLinearLayout;
import com.therouter.TheRouter;
import com.tn.lib.view.RoomJoinAnimationView;
import com.tn.lib.view.RoomJoinStatus;
import com.tn.lib.view.expand.ExpandView;
import com.transsion.baseui.fragment.PageStatusFragment;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.RoomItem;
import com.transsion.moviedetailapi.bean.RoomNet;
import com.transsion.postdetailapi.IPostDetailApi;
import com.transsion.publish.api.IPublishApi;
import com.transsion.publish.bean.PublishResult;
import com.transsion.publish.view.UploadView;
import com.transsion.room.R$color;
import com.transsion.room.R$id;
import com.transsion.room.R$layout;
import com.transsion.room.R$string;
import com.transsion.room.fragment.RoomBaseFragment;
import com.transsion.room.fragment.RoomDetailFragmentNew$a;
import com.transsion.room.fragment.RoomDetailFragmentNew$b;
import com.transsion.room.fragment.RoomDetailFragmentNew$c;
import com.transsion.room.fragment.RoomDetailFragmentNew$d;
import com.transsion.room.fragment.a0;
import com.transsion.room.fragment.b0;
import com.transsion.room.fragment.c0;
import com.transsion.room.fragment.d0;
import com.transsion.room.fragment.e0;
import com.transsion.room.fragment.f0;
import com.transsion.room.fragment.g0;
import com.transsion.room.fragment.t;
import com.transsion.room.fragment.u;
import com.transsion.room.fragment.v;
import com.transsion.room.fragment.w;
import com.transsion.room.fragment.x;
import com.transsion.room.fragment.y;
import com.transsion.room.fragment.z;
import com.transsion.room.view.RoomHomeTabTitleView;
import com.transsion.room.viewmodel.RoomDetailViewModel;
import com.transsion.share.bean.PostType;
import com.transsion.share.share.ShareDialogFragment;
import com.transsion.share.share.ShareDialogFragment$a;
import com.transsion.usercenterapi.ReportType;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.loginapi.ILoginApi;
import ej.f;
import ej.f$a;
import ej.f$b;
import f.j;
import hj.b;
import i00.a;
import java.util.HashMap;
import java.util.List;
import jg.c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.a2;
import kotlinx.coroutines.y0;
import net.lucode.hackware.magicindicator.MagicIndicator;
import nh.m;
import uh.b$a;

public final class RoomDetailFragmentNew
extends RoomBaseFragment {
    public static final RoomDetailFragmentNew$a z;
    private final List g;
    private final int h;
    private final int i;
    private final int j;
    private final int k;
    private final int l;
    private final int m;
    private final int n;
    private final int o;
    private String p;
    private boolean q;
    private RoomItem r;
    private ShareDialogFragment s;
    private PublishResult t;
    private View u;
    private final n v;
    private final Lazy w;
    private final androidx.activity.result.b x;
    private final Lazy y;

    static {
        RoomDetailFragmentNew$a roomDetailFragmentNew$a;
        z = roomDetailFragmentNew$a = new RoomDetailFragmentNew$a(null);
    }

    public RoomDetailFragmentNew() {
        Object object = Utils.a();
        int n8 = com.transsion.baseui.R$string.Popular;
        object = ((Context)object).getString(n8);
        Object object2 = Utils.a();
        int n9 = com.transsion.baseui.R$string.Newest;
        object2 = ((Context)object2).getString(n9);
        this.g = object = CollectionsKt.o(object, object2);
        int n10 = 24;
        this.h = n8 = dk.a.b(n10);
        this.i = n8 = dk.a.b(52);
        this.j = n10 = dk.a.b(n10);
        this.k = n10 = dk.a.b(28);
        this.l = n10 = dk.a.b(48);
        n10 = 12;
        this.m = n8 = dk.a.b(n10);
        this.n = n10 = dk.a.b(n10);
        this.o = n10 = dk.a.b(54);
        object = ab.n.a().q(0, 10.0f);
        object2 = ab.n.m;
        object = ((n$b)object).p((d)object2).m();
        Intrinsics.g(object, "build(...)");
        this.v = object;
        object = new a0();
        this.w = object = LazyKt.b((Function0)object);
        object = new j();
        object2 = new b0(this);
        object = this.registerForActivityResult((f.a)object, (androidx.activity.result.a)object2);
        Intrinsics.g(object, "registerForActivityResult(...)");
        this.x = object;
        object = new c0();
        this.y = object = LazyKt.b((Function0)object);
    }

    public static /* synthetic */ Unit A0(RoomDetailFragmentNew roomDetailFragmentNew, RoomNet roomNet) {
        return RoomDetailFragmentNew.b1(roomDetailFragmentNew, roomNet);
    }

    public static /* synthetic */ Unit B0(RoomDetailFragmentNew roomDetailFragmentNew, RoomItem roomItem) {
        return RoomDetailFragmentNew.a1(roomDetailFragmentNew, roomItem);
    }

    public static /* synthetic */ void C0(RoomDetailFragmentNew roomDetailFragmentNew, View view) {
        RoomDetailFragmentNew.V0(roomDetailFragmentNew, view);
    }

    public static /* synthetic */ ILoginApi D0() {
        return RoomDetailFragmentNew.mLoginApi_delegate$lambda$0();
    }

    public static /* synthetic */ IPublishApi E0() {
        return RoomDetailFragmentNew.g1();
    }

    public static /* synthetic */ void F0(RoomDetailFragmentNew roomDetailFragmentNew, View view) {
        RoomDetailFragmentNew.X0(roomDetailFragmentNew, view);
    }

    public static /* synthetic */ void G0(RoomDetailFragmentNew roomDetailFragmentNew) {
        RoomDetailFragmentNew.o1(roomDetailFragmentNew);
    }

    public static /* synthetic */ void H0(RoomDetailFragmentNew roomDetailFragmentNew, ActivityResult activityResult) {
        RoomDetailFragmentNew.f1(roomDetailFragmentNew, activityResult);
    }

    public static /* synthetic */ void I0(RoomDetailFragmentNew roomDetailFragmentNew, View view) {
        RoomDetailFragmentNew.Z0(roomDetailFragmentNew, view);
    }

    public static /* synthetic */ void J0(RoomDetailFragmentNew roomDetailFragmentNew, AppBarLayout appBarLayout, int n8) {
        RoomDetailFragmentNew.Y0(roomDetailFragmentNew, appBarLayout, n8);
    }

    public static /* synthetic */ void K0(RoomDetailFragmentNew roomDetailFragmentNew, View view) {
        RoomDetailFragmentNew.W0(roomDetailFragmentNew, view);
    }

    public static /* synthetic */ Unit L0(RoomDetailFragmentNew roomDetailFragmentNew, PublishResult publishResult) {
        return RoomDetailFragmentNew.i1(roomDetailFragmentNew, publishResult);
    }

    public static /* synthetic */ Unit M0(RoomDetailFragmentNew roomDetailFragmentNew, RoomNet roomNet) {
        return RoomDetailFragmentNew.c1(roomDetailFragmentNew, roomNet);
    }

    public static /* synthetic */ void N0(RoomDetailFragmentNew roomDetailFragmentNew, View view) {
        RoomDetailFragmentNew.U0(roomDetailFragmentNew, view);
    }

    public static final /* synthetic */ String O0(RoomDetailFragmentNew roomDetailFragmentNew) {
        return roomDetailFragmentNew.p;
    }

    public static final /* synthetic */ void P0(RoomDetailFragmentNew roomDetailFragmentNew) {
        roomDetailFragmentNew.j1();
    }

    private final void Q0(Context object, float f9) {
        block33: {
            Object object2;
            int n8;
            float f10;
            int n9;
            int n10;
            block32: {
                int n11;
                float f11;
                int n12;
                String string2;
                int n13 = this.i;
                float f12 = n13;
                int n14 = this.j;
                n14 = n13 - n14;
                float f13 = (float)n14 * f9;
                f12 -= f13;
                f13 = n13;
                int n15 = this.k;
                float f14 = (float)(n13 - n15) * f9;
                f13 -= f14;
                n13 = this.m;
                float f15 = n13;
                int n16 = this.l;
                f14 = (float)(n13 - n16) * f9;
                f15 -= f14;
                n13 = this.o;
                float f16 = n13;
                int n17 = this.n;
                f14 = (float)(n13 -= n17) * f9;
                f16 -= f14;
                Object object3 = this.r;
                n17 = 0;
                ViewGroup.LayoutParams layoutParams = null;
                if (object3 != null && (object3 = ((RoomItem)object3).getCover()) != null) {
                    object3 = ((Cover)object3).getAverageHueDark();
                } else {
                    n13 = 0;
                    object3 = null;
                    f14 = 0.0f;
                }
                int n18 = 2;
                float f17 = 2.8E-45f;
                n10 = 0;
                n9 = 1;
                f10 = Float.MIN_VALUE;
                if (object3 != null && (n13 = object3.length()) != 0 && (object3 = this.r) != null && (object3 = ((RoomItem)object3).getCover()) != null && (object3 = ((Cover)object3).getAverageHueDark()) != null && (n13 = (int)(StringsKt.W((String)object3, string2 = "#", false, n18, null) ? 1 : 0)) == n9) {
                    object3 = this.r;
                    if (object3 != null && (object3 = ((RoomItem)object3).getCover()) != null) {
                        object3 = ((Cover)object3).getAverageHueDark();
                    } else {
                        n13 = 0;
                        object3 = null;
                        f14 = 0.0f;
                    }
                    n13 = Color.parseColor((String)object3);
                } else {
                    object3 = ((Context)object).getResources();
                    n12 = R$color.post_detail_top_bg;
                    n13 = ((Resources)object3).getColor(n12);
                }
                object = ((Context)object).getResources();
                n12 = com.tn.lib.widget.R$color.bg_01;
                n8 = ((Resources)object).getColor(n12);
                n8 = a.a(f9, n13, n8);
                object3 = (o)this.getMViewBinding();
                if (object3 != null && (object3 = ((o)object3).k) != null) {
                    ((View)object3).setBackgroundColor(n8);
                }
                if ((object3 = (o)this.getMViewBinding()) != null && (object3 = ((o)object3).e) != null) {
                    ((View)object3).setBackgroundColor(n8);
                }
                if ((object3 = (o)this.getMViewBinding()) != null && (object3 = ((o)object3).c) != null) {
                    ((View)object3).setBackgroundColor(n8);
                }
                if ((object3 = (o)this.getMViewBinding()) != null && (object3 = ((o)object3).s) != null) {
                    ((View)object3).setBackgroundColor(n8);
                }
                if ((object = (o)this.getMViewBinding()) != null && (object = ((o)object).l) != null) {
                    object = ((View)object).getLayoutParams();
                } else {
                    n8 = 0;
                    object = null;
                    f11 = 0.0f;
                }
                Intrinsics.f(object, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                object = (ViewGroup.MarginLayoutParams)object;
                n13 = (int)f15;
                ((ViewGroup.MarginLayoutParams)object).setMarginStart(n13);
                ((ViewGroup.MarginLayoutParams)object).topMargin = n13 = (int)f16;
                ((ViewGroup.MarginLayoutParams)object).height = n13 = (int)f13;
                object3 = (o)this.getMViewBinding();
                if (object3 != null && (object3 = ((o)object3).l) != null) {
                    ((View)object3).setLayoutParams((ViewGroup.LayoutParams)object);
                }
                if ((object = (o)this.getMViewBinding()) != null && (object = ((o)object).i) != null) {
                    layoutParams = ((View)object).getLayoutParams();
                }
                Intrinsics.f(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                layoutParams.width = n8 = (int)f12;
                layoutParams.height = n8;
                object = (o)this.getMViewBinding();
                if (object != null && (object = ((o)object).i) != null) {
                    ((View)object).setLayoutParams(layoutParams);
                }
                if ((object = (o)this.getMViewBinding()) != null && (object = ((o)object).q) != null) {
                    f14 = 0.9f;
                    float f18 = f9 - f14;
                    n13 = f18 == 0.0f ? 0 : (f18 > 0.0f ? 1 : -1);
                    if (n13 > 0) {
                        n13 = n9;
                        f14 = f10;
                    } else {
                        n13 = n18;
                        f14 = f17;
                    }
                    ((TextView)object).setMaxLines(n13);
                }
                f11 = n18;
                f9 *= f11;
                n8 = 1065353216;
                f11 = 1.0f;
                float f19 = f9 - f11;
                n13 = f19 == 0.0f ? 0 : (f19 > 0.0f ? 1 : -1);
                if (n13 > 0) {
                    n11 = n8;
                    f9 = f11;
                }
                if ((object = (o)this.getMViewBinding()) != null && (object = ((o)object).j) != null) {
                    f14 = (float)n9 - f9;
                    ((View)object).setAlpha(f14);
                }
                if ((object = (o)this.getMViewBinding()) != null && (object = ((o)object).d) != null) {
                    f14 = (float)n9 - f9;
                    ((View)object).setAlpha(f14);
                }
                if ((object = (o)this.getMViewBinding()) != null && (object = ((o)object).r) != null) {
                    f14 = (float)n9 - f9;
                    ((View)object).setAlpha(f14);
                }
                f11 = (float)n9 - f9;
                n11 = 0;
                f9 = 0.0f;
                object2 = null;
                float f20 = f11 - 0.0f;
                n8 = f20 == 0.0f ? 0 : (f20 > 0.0f ? 1 : -1);
                if (n8 > 0) {
                    n11 = n9;
                    f9 = f10;
                } else {
                    n11 = 0;
                    object2 = null;
                    f9 = 0.0f;
                }
                object3 = (o)this.getMViewBinding();
                if (object3 == null || (object3 = ((o)object3).r) == null) break block32;
                n13 = ((View)object3).getVisibility();
                if (n13 == 0) {
                    n13 = n9;
                    f14 = f10;
                } else {
                    n13 = 0;
                    object3 = null;
                    f14 = 0.0f;
                }
                if (n13 == n11) break block33;
            }
            if ((object2 = (o)this.getMViewBinding()) != null && (object2 = ((o)object2).r) != null) {
                if (n8 <= 0) {
                    n9 = 0;
                    f10 = 0.0f;
                }
                if (n9 == 0) {
                    n10 = 8;
                }
                ((View)object2).setVisibility(n10);
            }
        }
    }

    private final IPublishApi R0() {
        return (IPublishApi)this.y.getValue();
    }

    private final void S0() {
        String string2 = this.p;
        if (string2 != null) {
            RoomDetailViewModel roomDetailViewModel = this.p0();
            roomDetailViewModel.p(string2);
        }
    }

    private static final void U0(RoomDetailFragmentNew roomDetailFragmentNew, View view) {
        com.transsion.baseui.util.c c9 = com.transsion.baseui.util.c.a;
        int n8 = view.getId();
        long l8 = 2000L;
        if ((n8 = (int)(c9.a(n8, l8) ? 1 : 0)) != 0) {
            return;
        }
        roomDetailFragmentNew.m1();
    }

    private static final void V0(RoomDetailFragmentNew roomDetailFragmentNew, View object) {
        Object object2 = com.transsion.baseui.util.c.a;
        int n8 = ((View)object).getId();
        long l8 = 2000L;
        if ((n8 = (int)(((com.transsion.baseui.util.c)object2).a(n8, l8) ? 1 : 0)) != 0) {
            return;
        }
        object = roomDetailFragmentNew.r;
        if (object != null) {
            object = ((RoomItem)object).getHasJoin();
            object2 = Boolean.TRUE;
            n8 = Intrinsics.c(object, object2) ? 1 : 0;
        } else {
            n8 = 0;
            object = null;
        }
        if (n8 != 0) {
            roomDetailFragmentNew.e1();
        } else {
            roomDetailFragmentNew.d1();
        }
    }

    private static final void W0(RoomDetailFragmentNew roomDetailFragmentNew, View view) {
        roomDetailFragmentNew.k1();
    }

    private static final void X0(RoomDetailFragmentNew roomDetailFragmentNew, View view) {
        roomDetailFragmentNew.k1();
    }

    private static final void Y0(RoomDetailFragmentNew roomDetailFragmentNew, AppBarLayout object, int n8) {
        float f9 = Math.abs(n8);
        float f10 = ((AppBarLayout)object).getTotalScrollRange();
        object = ((View)object).getContext();
        Intrinsics.g(object, "getContext(...)");
        roomDetailFragmentNew.Q0((Context)object, f9 /= f10);
    }

    private static final void Z0(RoomDetailFragmentNew roomDetailFragmentNew, View view) {
        roomDetailFragmentNew.j1();
    }

    private static final Unit a1(RoomDetailFragmentNew roomDetailFragmentNew, RoomItem roomItem) {
        if (roomItem == null) {
            roomDetailFragmentNew.checkToShowEmptyView();
        } else {
            roomDetailFragmentNew.showContentView();
            roomDetailFragmentNew.q1(roomItem);
        }
        return Unit.a;
    }

    private static final Unit b1(RoomDetailFragmentNew object, RoomNet object2) {
        ((RoomDetailFragmentNew)object).S0();
        if (object2 == null) {
            if ((object = (o)((PageStatusFragment)object).getMViewBinding()) != null && (object = ((o)object).r) != null) {
                object2 = RoomJoinStatus.JOIN;
                ((RoomJoinAnimationView)object).setStatus((RoomJoinStatus)((Object)object2));
            }
        } else if ((object = (o)((PageStatusFragment)object).getMViewBinding()) != null && (object = ((o)object).r) != null) {
            object2 = RoomJoinStatus.JOINED;
            ((RoomJoinAnimationView)object).setStatus((RoomJoinStatus)((Object)object2));
        }
        return Unit.a;
    }

    private static final Unit c1(RoomDetailFragmentNew roomDetailFragmentNew, RoomNet roomNet) {
        if (roomNet != null) {
            roomDetailFragmentNew.S0();
        }
        return Unit.a;
    }

    private final boolean checkLogin() {
        ILoginApi iLoginApi;
        boolean bl;
        boolean bl2;
        Object object = this.getMLoginApi();
        if (object != null && (bl2 = object.a()) == (bl = true)) {
            return bl;
        }
        object = this.x;
        Context context = this.getContext();
        Intent intent = null;
        if (context != null && (iLoginApi = this.getMLoginApi()) != null) {
            intent = iLoginApi.o(context);
        }
        ((androidx.activity.result.b)object).a(intent);
        return false;
    }

    private final void checkToShowEmptyView() {
        m m8 = nh.m.a;
        boolean bl = m8.e();
        if (!bl) {
            this.showNoNetworkView(false);
        } else {
            this.showEmptyView(false);
        }
    }

    private final void d1() {
        int n8;
        int n9;
        Object object = (o)this.getMViewBinding();
        if (object != null && (object = ((o)object).r) != null && (n9 = ((RoomJoinAnimationView)object).isLoading()) == (n8 = 1)) {
            return;
        }
        n9 = this.checkLogin();
        if (n9 == 0) {
            return;
        }
        object = com.transsion.baseui.util.c.a;
        n8 = 1001;
        long l8 = 2000L;
        n9 = ((com.transsion.baseui.util.c)object).a(n8, l8) ? 1 : 0;
        if (n9 != 0) {
            return;
        }
        object = nh.m.a;
        n9 = ((m)object).e() ? 1 : 0;
        if (n9 == 0) {
            object = uh.b.a;
            n8 = com.tn.lib.widget.R$string.no_network_toast;
            ((b$a)object).d(n8);
            return;
        }
        object = this.p;
        if (object == null) {
            object = this.r;
            if (object != null) {
                object = ((RoomItem)object).getGroupId();
            } else {
                n9 = 0;
                object = null;
            }
        }
        if (object != null) {
            Object object2;
            Object object3 = (o)this.getMViewBinding();
            if (object3 != null && (object3 = ((o)object3).r) != null) {
                object2 = RoomJoinStatus.LOADING;
                ((RoomJoinAnimationView)object3).setStatus((RoomJoinStatus)((Object)object2));
            }
            object3 = this.p0();
            ((RoomDetailViewModel)object3).w((String)object);
            object2 = com.transsion.baselib.helper.a.a;
            String string2 = this.p;
            int n10 = 56;
            String string3 = "room_detail";
            String string4 = "join";
            com.transsion.baselib.helper.a.j((com.transsion.baselib.helper.a)object2, string3, string4, string2, null, null, null, n10, null);
        }
    }

    private final void e1() {
        boolean bl;
        boolean bl2;
        Object object = (o)this.getMViewBinding();
        if (object != null && (object = ((o)object).r) != null && (bl2 = ((RoomJoinAnimationView)object).isLoading()) == (bl = true)) {
            return;
        }
        object = this.p;
        if (object == null) {
            object = this.r;
            if (object != null) {
                object = ((RoomItem)object).getGroupId();
            } else {
                bl2 = false;
                object = null;
            }
        }
        if (object != null) {
            Object object2;
            Object object3 = (o)this.getMViewBinding();
            if (object3 != null && (object3 = ((o)object3).r) != null) {
                object2 = RoomJoinStatus.LOADING;
                ((RoomJoinAnimationView)object3).setStatus((RoomJoinStatus)((Object)object2));
            }
            object3 = this.p0();
            ((RoomDetailViewModel)object3).x((String)object);
            object2 = com.transsion.baselib.helper.a.a;
            String string2 = this.p;
            int n8 = 56;
            String string3 = "room_detail";
            String string4 = "leave";
            com.transsion.baselib.helper.a.j((com.transsion.baselib.helper.a)object2, string3, string4, string2, null, null, null, n8, null);
        }
    }

    private static final void f1(RoomDetailFragmentNew object, ActivityResult object2) {
        String string2 = "it";
        Intrinsics.h(object2, string2);
        int n8 = object2.getResultCode();
        int n9 = -1;
        if (n8 == n9) {
            ((RoomDetailFragmentNew)object).S0();
            ((RoomDetailFragmentNew)object).d1();
        } else if ((object = (o)((PageStatusFragment)object).getMViewBinding()) != null && (object = ((o)object).r) != null) {
            object2 = RoomJoinStatus.JOIN;
            ((RoomJoinAnimationView)object).setStatus((RoomJoinStatus)((Object)object2));
        }
    }

    private static final IPublishApi g1() {
        Object[] objectArray = new Object[]{};
        return (IPublishApi)TheRouter.d(IPublishApi.class, objectArray);
    }

    private final ILoginApi getMLoginApi() {
        return (ILoginApi)this.w.getValue();
    }

    private final void h1() {
        w w8 = new w(this);
        FlowEventBus flowEventBus = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
        String string2 = PublishResult.class.getName();
        Intrinsics.g(string2, "getName(...)");
        Lifecycle$State lifecycle$State = Lifecycle$State.CREATED;
        a2 a22 = y0.c().d();
        flowEventBus.observeEvent(this, string2, lifecycle$State, a22, false, w8);
    }

    private static final Unit i1(RoomDetailFragmentNew roomDetailFragmentNew, PublishResult publishResult) {
        Intrinsics.h(publishResult, "it");
        roomDetailFragmentNew.n1(publishResult);
        return Unit.a;
    }

    private final void j1() {
        FragmentActivity fragmentActivity;
        boolean bl = this.q;
        if (bl) {
            h h9 = aq.h.a;
            int n8 = 15;
            aq.h.i(h9, null, null, null, false, n8, null);
        }
        if ((fragmentActivity = this.getActivity()) != null) {
            fragmentActivity.finish();
        }
    }

    private final void l1(RoomItem object) {
        int n8;
        int n9 = 0;
        float f9 = 0.0f;
        Object object2 = null;
        int n10 = 1;
        float f10 = Float.MIN_VALUE;
        List list2 = ((RoomItem)object).getMemberAvatars();
        int n11 = 0;
        String string2 = null;
        list2 = list2 != null ? CollectionsKt.U0(list2) : null;
        Object object3 = list2;
        object3 = list2;
        if (object3 != null && (n8 = object3.isEmpty()) == 0) {
            int n12;
            long l8;
            Object object4;
            long l9;
            Object object5;
            long l10;
            object3 = (o)this.getMViewBinding();
            if (object3 != null && (object3 = ((o)object3).f) != null) {
                c.k((View)object3);
            }
            if ((object3 = ((RoomItem)object).getUserCount()) != null) {
                object3 = ((RoomItem)object).getUserCount();
                Intrinsics.e(object3);
                l10 = (Long)object3;
                object3 = ak.k.d(l10);
            } else {
                object3 = "0";
            }
            Object object6 = (o)this.getMViewBinding();
            long l11 = 0L;
            if (object6 != null && (object6 = ((o)object6).o) != null) {
                long l12;
                object5 = ((RoomItem)object).getUserCount();
                long l13 = object5 != null ? (Long)object5 : l11;
                long l14 = l13 - (l12 = 1L);
                l9 = l14 == 0L ? 0 : (l14 < 0L ? -1 : 1);
                if (l9 == false) {
                    object3 = Utils.a();
                    l9 = R$string.one_members;
                    object3 = ((Context)object3).getString((int)l9);
                } else {
                    object5 = Utils.a();
                    int n13 = R$string.x_members;
                    object4 = new Object[n10];
                    object4[0] = object3;
                    object3 = ((Context)object5).getString(n13, (Object[])object4);
                }
                ((TextView)object6).setText((CharSequence)object3);
            }
            if ((object3 = (o)this.getMViewBinding()) != null && (object3 = ((o)object3).n) != null) {
                ((ViewGroup)object3).removeAllViews();
            }
            if ((object3 = ((RoomItem)object).getUserCount()) != null) {
                l11 = (Long)object3;
            }
            if ((n8 = (l8 = l11 - (l10 = (long)8)) == 0L ? 0 : (l8 < 0L ? -1 : 1)) > 0) {
                n8 = n10;
            } else {
                n8 = 0;
                object3 = null;
            }
            object6 = ((RoomItem)object).getCover();
            if (object6 != null) {
                object6 = ((Cover)object6).getAverageHueDark();
            } else {
                n12 = 0;
                object6 = null;
            }
            String string3 = "#";
            int n14 = 2;
            if (object6 != null && (n12 = object6.length()) != 0 && (object6 = ((RoomItem)object).getCover()) != null && (object6 = ((Cover)object6).getAverageHueDark()) != null && (n12 = (int)(StringsKt.W((String)object6, string3, false, n14, null) ? 1 : 0)) == n10) {
                object6 = ((RoomItem)object).getCover();
                if (object6 != null) {
                    object6 = ((Cover)object6).getAverageHueDark();
                } else {
                    n12 = 0;
                    object6 = null;
                }
                n12 = Color.parseColor((String)object6);
                object6 = ColorStateList.valueOf(n12);
            } else {
                object6 = Utils.a();
                l9 = R$color.post_detail_top_bg;
                object6 = androidx.core.content.b.getColorStateList((Context)object6, (int)l9);
            }
            list2 = ((Iterable)list2).iterator();
            while ((l9 = (long)list2.hasNext()) != false) {
                object5 = (String)list2.next();
                Object object7 = (o)this.getMViewBinding();
                if (object7 == null || (object7 = ((o)object7).n) == null) continue;
                Object object8 = ((View)object7).getContext();
                object4 = new ShapeableImageView((Context)object8);
                float f11 = dk.a.b(n14);
                ((ShapeableImageView)object4).setStrokeWidth(f11);
                ((ShapeableImageView)object4).setStrokeColor((ColorStateList)object6);
                object8 = this.v;
                ((ShapeableImageView)object4).setShapeAppearanceModel((n)object8);
                int n15 = dk.a.b(n10);
                ((ShapeableImageView)object4).setPadding(n15, n15, n15, n15);
                object8 = ImageView.ScaleType.CENTER_CROP;
                ((ImageView)object4).setScaleType((ImageView.ScaleType)((Object)object8));
                object8 = f.a;
                Context context = ((View)object7).getContext();
                String string4 = "getContext(...)";
                Intrinsics.g(context, string4);
                object8 = ((f$a)object8).m(context);
                object5 = ((f$b)object8).g((String)object5);
                n15 = this.h;
                object5 = ((f$b)object5).m(n15);
                n15 = this.h;
                object5 = ((f$b)object5).c(n15);
                n15 = com.tn.lib.widget.R$color.transparent;
                object5 = ((f$b)object5).i(n15);
                ((f$b)object5).d((ImageView)object4);
                l9 = this.h;
                ((ViewGroup)object7).addView((View)object4, (int)l9, (int)l9);
            }
            if (n8 != 0) {
                int n16;
                list2 = LayoutInflater.from(this.getContext());
                n8 = R$layout.layout_member_avatar_more;
                list2 = ((LayoutInflater)((Object)list2)).inflate(n8, null);
                object3 = ((RoomItem)object).getCover();
                if (object3 != null) {
                    object3 = ((Cover)object3).getAverageHueDark();
                } else {
                    n8 = 0;
                    object3 = null;
                }
                if (object3 != null && (n8 = object3.length()) != 0 && (object3 = ((RoomItem)object).getCover()) != null && (object3 = ((Cover)object3).getAverageHueDark()) != null && (n9 = (int)(StringsKt.W((String)object3, string3, false, n14, null) ? 1 : 0)) == n10) {
                    if ((object = ((RoomItem)object).getCover()) != null) {
                        string2 = ((Cover)object).getAverageHueDark();
                    }
                    n16 = Color.parseColor(string2);
                } else {
                    object = ((View)((Object)list2)).getContext().getResources();
                    n9 = R$color.post_detail_top_bg;
                    n16 = ((Resources)object).getColor(n9);
                }
                object2 = new DrawableCreator$Builder();
                f10 = dk.a.b(12);
                object2 = ((DrawableCreator$Builder)object2).setCornersRadius(f10);
                Resources resources = ((View)((Object)list2)).getContext().getResources();
                n11 = com.tn.lib.widget.R$color.gray_dark_30;
                n10 = resources.getColor(n11);
                object = ((DrawableCreator$Builder)object2).setSolidColor(n10).setStrokeColor(n16);
                f9 = dk.a.b(n14);
                object = ((DrawableCreator$Builder)object).setStrokeWidth(f9).build();
                n9 = R$id.v_more;
                object2 = (BLLinearLayout)((View)((Object)list2)).findViewById(n9);
                ((View)object2).setBackgroundDrawable((Drawable)object);
                object = (o)this.getMViewBinding();
                if (object != null && (object = ((o)object).n) != null) {
                    n9 = this.h;
                    ((ViewGroup)object).addView((View)((Object)list2), n9, n9);
                }
            }
            return;
        }
        object = (o)this.getMViewBinding();
        if (object != null && (object = ((o)object).f) != null) {
            c.g((View)object);
        }
    }

    private final void m1() {
        boolean bl;
        boolean bl2;
        RoomDetailFragmentNew roomDetailFragmentNew = this;
        Object object = ShareDialogFragment.s;
        Object object2 = PostType.GROUP_TYPE;
        Object object3 = this.p;
        Object object4 = this.r;
        String string2 = null;
        object4 = object4 != null ? ((RoomItem)object4).getCreatorId() : null;
        Object object5 = ReportType.GROUP.getValue();
        Object object6 = roomDetailFragmentNew.r;
        if (object6 != null) {
            string2 = ((RoomItem)object6).getName();
        }
        object6 = string2;
        int n8 = 3072;
        string2 = object5;
        object5 = object6;
        object6 = "";
        String string3 = "groupdetail";
        roomDetailFragmentNew.s = object = ShareDialogFragment$a.b((ShareDialogFragment$a)object, (PostType)((Object)object2), (String)object3, (String)object4, string2, (String)object5, (String)object6, false, false, false, string3, null, null, n8, null);
        if (object != null) {
            object2 = new RoomDetailFragmentNew$d(roomDetailFragmentNew);
            ((ShareDialogFragment)object).G0((com.transsion.share.share.a)object2);
        }
        object = this.getChildFragmentManager();
        ((FragmentManager)object).g0();
        object2 = roomDetailFragmentNew.s;
        if ((object2 == null || (bl2 = ((Fragment)object2).isAdded()) != (bl = true)) && (object3 = ((FragmentManager)object).k0((String)(object2 = "share"))) == null && (object3 = roomDetailFragmentNew.s) != null) {
            ((DialogFragment)object3).show((FragmentManager)object, (String)object2);
        }
        object4 = com.transsion.baselib.helper.a.a;
        object6 = roomDetailFragmentNew.p;
        com.transsion.baselib.helper.a.j((com.transsion.baselib.helper.a)object4, "room_detail", "share", (String)object6, null, null, null, 56, null);
    }

    private static final ILoginApi mLoginApi_delegate$lambda$0() {
        Object[] objectArray = new Object[]{};
        return (ILoginApi)TheRouter.d(ILoginApi.class, objectArray);
    }

    private static final void o1(RoomDetailFragmentNew roomDetailFragmentNew) {
        Application application = Utils.a();
        Intrinsics.g(application, "getApp(...)");
        roomDetailFragmentNew.p1(application);
    }

    private final void p1(Context object) {
        UploadView uploadView = new UploadView((Context)object);
        object = "room_detail";
        uploadView.setPageName((String)object);
        int n8 = uploadView.isShow();
        if (n8 == 0) {
            boolean bl;
            uploadView.setVisibility(0);
            n8 = 1065353216;
            float f9 = 1.0f;
            uploadView.setAlpha(f9);
            object = com.blankj.utilcode.util.a.b();
            if (object == null || (bl = ((Activity)object).isFinishing()) || (bl = ((Activity)object).isDestroyed())) {
                object = com.blankj.utilcode.util.a.b();
            }
            if (object != null && !(bl = ((Activity)object).isFinishing()) && !(bl = ((Activity)object).isDestroyed())) {
                uploadView.show((Activity)object);
            } else {
                return;
            }
        }
        object = this.t;
        uploadView.showFloatView((PublishResult)object);
    }

    private final void q1(RoomItem roomItem) {
        Object object;
        Object object2;
        this.r = roomItem;
        Object object3 = (o)this.getMViewBinding();
        if (object3 != null && (object3 = ((o)object3).i) != null) {
            object2 = f.a;
            object = ((View)object3).getContext();
            String string2 = "getContext(...)";
            Intrinsics.g(object, string2);
            object2 = ((f$a)object2).m((Context)object);
            object = roomItem.getAvatar();
            if (object == null) {
                object = "";
            }
            object2 = ((f$b)object2).g((String)object);
            int n8 = this.h;
            object2 = ((f$b)object2).m(n8);
            n8 = this.h;
            object2 = ((f$b)object2).c(n8);
            ((f$b)object2).d((ImageView)object3);
        }
        if ((object3 = (o)this.getMViewBinding()) != null && (object3 = ((o)object3).q) != null) {
            object2 = roomItem.getName();
            ((TextView)object3).setText((CharSequence)object2);
        }
        if ((object3 = (o)this.getMViewBinding()) != null && (object3 = ((o)object3).d) != null) {
            object2 = roomItem.getDescription();
            ((ExpandView)object3).setTitle((CharSequence)object2);
        }
        if ((object3 = (o)this.getMViewBinding()) != null && (object3 = ((o)object3).r) != null) {
            object2 = roomItem.getHasJoin();
            boolean bl = Intrinsics.c(object2, object = Boolean.TRUE);
            object2 = bl ? RoomJoinStatus.JOINED : RoomJoinStatus.JOIN;
            ((RoomJoinAnimationView)object3).setStatus((RoomJoinStatus)((Object)object2));
        }
        this.l1(roomItem);
    }

    public o T0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = bq.o.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public View getLoadingView() {
        Object object = this.u;
        if (object == null) {
            object = LayoutInflater.from(this.requireContext());
            int n8 = R$layout.layout_room_detail_loading;
            FrameLayout frameLayout = this.getFlStateView();
            this.u = object = ((LayoutInflater)object).inflate(n8, (ViewGroup)frameLayout, false);
        }
        return this.u;
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initListener() {
        View.OnClickListener onClickListener;
        Object object = (o)this.getMViewBinding();
        if (object != null && (object = ((o)object).j) != null) {
            onClickListener = new f0(this);
            ((View)object).setOnClickListener(onClickListener);
        }
        if ((object = (o)this.getMViewBinding()) != null && (object = ((o)object).r) != null) {
            onClickListener = new g0(this);
            ((View)object).setOnClickListener(onClickListener);
        }
        if ((object = (o)this.getMViewBinding()) != null && (object = ((o)object).h) != null) {
            onClickListener = new u(this);
            ((View)object).setOnClickListener(onClickListener);
        }
        if ((object = (o)this.getMViewBinding()) != null && (object = ((o)object).p) != null) {
            onClickListener = new v(this);
            ((View)object).setOnClickListener(onClickListener);
        }
    }

    public void initViewData() {
        boolean bl;
        Object object;
        Object object2 = this.getArguments();
        Object object3 = null;
        if (object2 != null) {
            object = "item";
            object2 = (RoomItem)((Bundle)object2).getParcelable((String)object);
        } else {
            bl = false;
            object2 = null;
        }
        if (object2 != null && (object2 = ((RoomItem)object2).getGroupId()) != null) {
            object3 = object2;
        } else {
            object2 = this.getArguments();
            if (object2 != null) {
                object3 = ((BaseBundle)object2).getString("id");
            }
        }
        this.p = object3;
        object2 = this.getArguments();
        if (object2 != null) {
            object3 = "need_start_room_home";
            bl = ((BaseBundle)object2).getBoolean((String)object3);
        } else {
            bl = false;
            object2 = null;
        }
        this.q = bl;
        object2 = (o)this.getMViewBinding();
        if (object2 != null && (object2 = ((o)object2).k) != null) {
            c.e((View)object2);
        }
        if ((object2 = (o)this.getMViewBinding()) != null && (object2 = ((o)object2).b) != null) {
            object3 = new d0(this);
            ((AppBarLayout)object2).addOnOffsetChangedListener((AppBarLayout$g)object3);
        }
        if ((object2 = (o)this.getMViewBinding()) != null && (object2 = ((o)object2).g) != null) {
            object3 = new e0(this);
            ((View)object2).setOnClickListener((View.OnClickListener)object3);
        }
        if ((object2 = this.getActivity()) != null && (object2 = ((ComponentActivity)object2).getOnBackPressedDispatcher()) != null) {
            object3 = this.getViewLifecycleOwner();
            Intrinsics.g(object3, "getViewLifecycleOwner(...)");
            object = new RoomDetailFragmentNew$b(this);
            ((OnBackPressedDispatcher)object2).i((androidx.lifecycle.u)object3, (androidx.activity.u)object);
        }
        super.initViewData();
        object2 = this.p;
        if (object2 != null && (object3 = this.getLogViewConfig()) != null && (object3 = ((b)object3).g()) != null) {
            object = "group_id";
            object2 = (String)((HashMap)object3).put(object, object2);
        }
    }

    public void initViewModel() {
        super.initViewModel();
        Object object = this.p0().q();
        Object object2 = new t(this);
        RoomDetailFragmentNew$c roomDetailFragmentNew$c = new RoomDetailFragmentNew$c((Function1)object2);
        ((LiveData)object).j(this, roomDetailFragmentNew$c);
        object = this.p0().s();
        object2 = new y(this);
        roomDetailFragmentNew$c = new RoomDetailFragmentNew$c((Function1)object2);
        ((LiveData)object).j(this, roomDetailFragmentNew$c);
        object = this.p0().t();
        object2 = new z(this);
        roomDetailFragmentNew$c = new RoomDetailFragmentNew$c((Function1)object2);
        ((LiveData)object).j(this, roomDetailFragmentNew$c);
        this.h1();
        object = this.p;
        if (object != null) {
            object2 = this.p0();
            ((RoomDetailViewModel)object2).C((String)object);
        }
    }

    public void k1() {
        Object object = this.r;
        if (object == null) {
            return;
        }
        Context context = this.getContext();
        if (context == null) {
            return;
        }
        IPublishApi iPublishApi = this.R0();
        if (iPublishApi != null) {
            String string2;
            String string3 = ((RoomItem)object).getGroupId();
            Object object2 = "";
            if (string3 == null) {
                string3 = object2;
            }
            if ((string2 = ((RoomItem)object).getName()) == null) {
                string2 = object2;
            }
            if ((object = ((RoomItem)object).getAvatar()) != null) {
                object2 = object;
            }
            iPublishApi.a(context, string3, string2, (String)object2);
        }
    }

    public void loadDefaultData() {
        this.showLoadingView();
        this.S0();
    }

    public Fragment m0(int n8) {
        Object object = null;
        if (n8 == 0) {
            IPostDetailApi iPostDetailApi = this.q0();
            if (iPostDetailApi != null) {
                object = this.p;
                object = iPostDetailApi.k((String)object);
            }
        } else {
            IPostDetailApi iPostDetailApi = this.q0();
            if (iPostDetailApi != null) {
                object = this.p;
                object = iPostDetailApi.e((String)object);
            }
        }
        return object;
    }

    public final void n1(PublishResult object) {
        int n8;
        this.t = object;
        if (object != null) {
            n8 = ((PublishResult)object).getState();
            object = n8;
        } else {
            n8 = 0;
            object = null;
        }
        if (object != null && (n8 = ((Integer)object).intValue()) == 0 && (object = (o)this.getMViewBinding()) != null && (object = ((o)object).h) != null) {
            x x8 = new x(this);
            long l8 = 1500L;
            ((View)object).postDelayed(x8, l8);
        }
    }

    public b newLogViewConfig() {
        b b9 = new b("room_detail", false, 2, null);
        return b9;
    }

    public void retryLoadData() {
        this.S0();
    }

    public MagicIndicator u0() {
        Object object = (o)this.getMViewBinding();
        object = object != null ? ((o)object).m : null;
        return object;
    }

    public void v0(int n8) {
    }

    public void x0(RoomHomeTabTitleView roomHomeTabTitleView, int n8, List list2) {
        Intrinsics.h(roomHomeTabTitleView, "tabView");
        Intrinsics.h(list2, "tabList");
        String string2 = (String)list2.get(n8);
        roomHomeTabTitleView.setTitle(string2);
    }

    public List y0() {
        return this.g;
    }

    public ViewPager2 z0() {
        Object object = (o)this.getMViewBinding();
        object = object != null ? ((o)object).t : null;
        return object;
    }
}

