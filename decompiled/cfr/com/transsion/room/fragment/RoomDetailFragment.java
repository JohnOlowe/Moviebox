/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.fragment;

import ab.n$b;
import ak.x;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.BaseBundle;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.c0;
import androidx.viewpager2.widget.ViewPager2;
import androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.d;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.request.target.Target;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout$c;
import com.google.android.material.imageview.ShapeableImageView;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayout$OnTabSelectedListener;
import com.google.android.material.tabs.TabLayout$Tab;
import com.google.android.material.tabs.TabLayoutMediator;
import com.tencent.mmkv.MMKV;
import com.therouter.TheRouter;
import com.tn.lib.view.CheckInAnimationView;
import com.tn.lib.view.ToolBarCheckInAnimationView;
import com.tn.lib.view.expand.ExpandView;
import com.tn.lib.widget.R$color;
import com.tn.lib.widget.R$mipmap;
import com.transsion.baselib.helper.a;
import com.transsion.baselib.report.launch.b;
import com.transsion.baseui.fragment.PageStatusFragment;
import com.transsion.moviedetailapi.bean.RoomItem;
import com.transsion.moviedetailapi.bean.RoomNet;
import com.transsion.publish.view.PublishStateView;
import com.transsion.room.R$drawable;
import com.transsion.room.R$string;
import com.transsion.room.activity.CreateRoomActivity;
import com.transsion.room.fragment.AdultRestrictedDialogFragment;
import com.transsion.room.fragment.RoomDetailFragment$CollapsingToolbarLayoutState;
import com.transsion.room.fragment.RoomDetailFragment$a;
import com.transsion.room.fragment.RoomDetailFragment$b;
import com.transsion.room.fragment.RoomDetailFragment$c;
import com.transsion.room.fragment.RoomDetailFragment$d;
import com.transsion.room.fragment.RoomDetailFragment$e;
import com.transsion.room.fragment.RoomDetailFragment$showCover$2;
import com.transsion.room.fragment.RoomDetailFragment$special$$inlined$viewModels$default$1;
import com.transsion.room.fragment.RoomDetailFragment$special$$inlined$viewModels$default$2;
import com.transsion.room.fragment.RoomDetailFragment$special$$inlined$viewModels$default$3;
import com.transsion.room.fragment.f;
import com.transsion.room.fragment.g;
import com.transsion.room.fragment.h;
import com.transsion.room.fragment.i;
import com.transsion.room.fragment.j;
import com.transsion.room.fragment.k;
import com.transsion.room.fragment.l;
import com.transsion.room.fragment.m;
import com.transsion.room.fragment.n;
import com.transsion.room.fragment.o;
import com.transsion.room.fragment.p;
import com.transsion.room.fragment.q;
import com.transsion.room.fragment.r;
import com.transsion.room.fragment.s;
import com.transsion.room.viewmodel.RoomDetailViewModel;
import com.transsion.share.bean.PostType;
import com.transsion.share.share.ShareDialogFragment;
import com.transsion.share.share.ShareDialogFragment$a;
import com.transsion.usercenterapi.ReportType;
import com.transsnet.loginapi.ILoginApi;
import com.transsnet.loginapi.bean.UserInfo;
import ej.f$a;
import ej.f$b;
import java.util.Arrays;
import jg.c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.reflect.KClass;

public final class RoomDetailFragment
extends PageStatusFragment {
    public static final RoomDetailFragment$a p;
    private int a;
    private boolean b;
    private androidx.activity.result.b c;
    private androidx.activity.result.b d;
    private String e;
    private RoomItem f;
    private ShareDialogFragment g;
    private boolean h;
    private final Lazy i;
    private ab.n j;
    private final Lazy k;
    private RoomDetailFragment$CollapsingToolbarLayoutState l;
    private final int m;
    private boolean n;
    private boolean o;

    static {
        RoomDetailFragment$a roomDetailFragment$a;
        p = roomDetailFragment$a = new RoomDetailFragment$a(null);
    }

    public RoomDetailFragment() {
        int n8;
        Object object = new RoomDetailFragment$special$$inlined$viewModels$default$1(this);
        Object object2 = Reflection.b(RoomDetailViewModel.class);
        RoomDetailFragment$special$$inlined$viewModels$default$2 roomDetailFragment$special$$inlined$viewModels$default$2 = new RoomDetailFragment$special$$inlined$viewModels$default$2((Function0)object);
        RoomDetailFragment$special$$inlined$viewModels$default$3 roomDetailFragment$special$$inlined$viewModels$default$3 = new RoomDetailFragment$special$$inlined$viewModels$default$3((Function0)object, this);
        this.i = object = FragmentViewModelLazyKt.a(this, (KClass)object2, roomDetailFragment$special$$inlined$viewModels$default$2, roomDetailFragment$special$$inlined$viewModels$default$3);
        object = ab.n.a();
        float f9 = 20.0f;
        object = ((n$b)object).q(0, f9);
        object2 = ab.n.m;
        object = ((n$b)object).p((ab.d)object2).m();
        Intrinsics.g(object, "build(...)");
        this.j = object;
        object = new f();
        this.k = object = LazyKt.b((Function0)object);
        this.m = n8 = a0.a(f9);
    }

    public static final /* synthetic */ void A0(RoomDetailFragment roomDetailFragment, int n8) {
        roomDetailFragment.a = n8;
    }

    private final void B0(CheckInAnimationView object) {
        int n8;
        int n9;
        int n10 = ((CheckInAnimationView)object).getCurrentState();
        if (n10 != (n9 = 2) && n10 != (n8 = 4)) {
            int n11 = 1;
            if (n10 != n11) {
                n11 = 3;
                if (n10 == n11) {
                    ((CheckInAnimationView)object).upDateState(n8);
                    object = com.transsion.baseui.util.c.a;
                    long l8 = 2000L;
                    boolean bl = ((com.transsion.baseui.util.c)object).a(n9, l8);
                    if (bl) {
                        return;
                    }
                    object = this.e;
                    if (object != null) {
                        RoomDetailViewModel roomDetailViewModel = this.E0();
                        roomDetailViewModel.x((String)object);
                    }
                }
            } else {
                ((CheckInAnimationView)object).upDateState(n9);
                this.C0();
            }
        }
    }

    private final void C0() {
        boolean bl = this.checkLogin();
        if (bl) {
            Object object = com.transsion.baseui.util.c.a;
            int n8 = 1;
            long l8 = 2000L;
            bl = ((com.transsion.baseui.util.c)object).a(n8, l8);
            if (bl) {
                return;
            }
            object = this.f;
            if (object != null && (object = ((RoomItem)object).getGroupId()) != null) {
                RoomDetailViewModel roomDetailViewModel = this.E0();
                roomDetailViewModel.w((String)object);
                object = (bq.n)this.getMViewBinding();
                n8 = 2;
                if (object != null && (object = ((bq.n)object).t) != null) {
                    ((CheckInAnimationView)object).upDateState(n8);
                }
                if ((object = (bq.n)this.getMViewBinding()) != null && (object = ((bq.n)object).r) != null) {
                    ((ToolBarCheckInAnimationView)object).upDateState(n8);
                }
                this.D0();
                a a9 = com.transsion.baselib.helper.a.a;
                String string2 = this.e;
                int n9 = 56;
                String string3 = "groupdetail";
                String string4 = "checkin";
                com.transsion.baselib.helper.a.j(a9, string3, string4, string2, null, null, null, n9, null);
            }
        }
    }

    private final void D0() {
        String string2 = this.e;
        if (string2 != null) {
            RoomDetailViewModel roomDetailViewModel = this.E0();
            roomDetailViewModel.p(string2);
        }
    }

    private final RoomDetailViewModel E0() {
        return (RoomDetailViewModel)this.i.getValue();
    }

    /*
     * Enabled aggressive block sorting
     */
    private final String F0(int n8) {
        String string2 = "getString(...)";
        n8 = n8 == 0 ? R$string.hot : R$string.s_new;
        String string3 = this.getString(n8);
        Intrinsics.g(string3, string2);
        return string3;
    }

    private final void H0() {
        int n8;
        Object object = (bq.n)this.getMViewBinding();
        if (object != null && (object = ((bq.n)object).f) != null) {
            n8 = R$mipmap.icon_white_back;
            ((AppCompatImageView)object).setImageResource(n8);
        }
        if ((object = (bq.n)this.getMViewBinding()) != null && (object = ((bq.n)object).h) != null) {
            n8 = R$mipmap.libui_ic_base_whit_publish;
            ((PublishStateView)object).setImageResource(n8);
        }
        if ((object = (bq.n)this.getMViewBinding()) != null && (object = ((bq.n)object).b) != null) {
            i i8 = new i(this);
            ((AppBarLayout)object).addOnOffsetChangedListener(i8);
        }
    }

    private static final void I0(RoomDetailFragment object, AppBarLayout object2, int n8) {
        if (n8 == 0) {
            object2 = RoomDetailFragment$CollapsingToolbarLayoutState.EXPANDED;
            ((RoomDetailFragment)object).l = object2;
        } else {
            int n9;
            int n10 = Math.abs(n8);
            if (n10 >= (n9 = ((AppBarLayout)object2).getTotalScrollRange())) {
                object2 = RoomDetailFragment$CollapsingToolbarLayoutState.COLLAPSED;
                ((RoomDetailFragment)object).l = object2;
            } else {
                object2 = RoomDetailFragment$CollapsingToolbarLayoutState.INTERNEDIATE;
                ((RoomDetailFragment)object).l = object2;
                n9 = Math.abs(n8);
                float f9 = 80.0f;
                n8 = a0.a(f9);
                n10 = 1110441984;
                float f10 = 44.0f;
                boolean bl = true;
                Object object3 = null;
                if (n9 > n8) {
                    n9 = ((RoomDetailFragment)object).n ? 1 : 0;
                    if (n9 != 0) {
                        return;
                    }
                    ((RoomDetailFragment)object).n = bl;
                    ((RoomDetailFragment)object).o = false;
                    object2 = RoomDetailFragment$CollapsingToolbarLayoutState.TOOLBAR;
                    ((RoomDetailFragment)object).l = object2;
                    object2 = (bq.n)((PageStatusFragment)object).getMViewBinding();
                    if (object2 != null && (object2 = ((bq.n)object2).o) != null && (object2 = ((View)object2).getLayoutParams()) != null) {
                        n8 = a0.a(f10);
                        n10 = com.blankj.utilcode.util.d.c();
                        ((ViewGroup.LayoutParams)object2).height = n8 += n10;
                    }
                    if ((object2 = (bq.n)((PageStatusFragment)object).getMViewBinding()) != null && (object2 = ((bq.n)object2).o) != null) {
                        n8 = com.blankj.utilcode.util.d.c();
                        ((View)object2).setPadding(0, n8, 0, 0);
                    }
                    if ((object2 = (bq.n)((PageStatusFragment)object).getMViewBinding()) != null && (object2 = ((bq.n)object2).o) != null) {
                        object2 = ((View)object2).getLayoutParams();
                    } else {
                        n9 = 0;
                        object2 = null;
                    }
                    n8 = object2 instanceof CollapsingToolbarLayout$c;
                    if (n8 != 0) {
                        object2 = (CollapsingToolbarLayout$c)object2;
                        ((FrameLayout.LayoutParams)object2).topMargin = 0;
                    }
                    if ((object2 = (bq.n)((PageStatusFragment)object).getMViewBinding()) != null && (object2 = ((bq.n)object2).o) != null) {
                        n8 = R$color.bg_01;
                        ((View)object2).setBackgroundResource(n8);
                    }
                    if ((n9 = (int)(((x)(object2 = x.a)).a() ? 1 : 0)) != 0) {
                        object2 = (bq.n)((PageStatusFragment)object).getMViewBinding();
                        if (object2 != null && (object2 = ((bq.n)object2).f) != null) {
                            n8 = R$mipmap.icon_white_back;
                            ((AppCompatImageView)object2).setImageResource(n8);
                        }
                        if ((object2 = (bq.n)((PageStatusFragment)object).getMViewBinding()) != null && (object2 = ((bq.n)object2).k) != null) {
                            n8 = R$mipmap.libui_ic_base_whit_share;
                            ((AppCompatImageView)object2).setImageResource(n8);
                        }
                        if ((object2 = (bq.n)((PageStatusFragment)object).getMViewBinding()) != null && (object2 = ((bq.n)object2).h) != null) {
                            n8 = R$mipmap.libui_ic_base_whit_publish;
                            ((PublishStateView)object2).setImageResource(n8);
                        }
                    } else {
                        object2 = (bq.n)((PageStatusFragment)object).getMViewBinding();
                        if (object2 != null && (object2 = ((bq.n)object2).f) != null) {
                            n8 = R$mipmap.libui_ic_base_black_left;
                            ((AppCompatImageView)object2).setImageResource(n8);
                        }
                        if ((object2 = (bq.n)((PageStatusFragment)object).getMViewBinding()) != null && (object2 = ((bq.n)object2).k) != null) {
                            n8 = R$mipmap.libui_ic_base_black_share;
                            ((AppCompatImageView)object2).setImageResource(n8);
                        }
                        if ((object2 = (bq.n)((PageStatusFragment)object).getMViewBinding()) != null && (object2 = ((bq.n)object2).h) != null) {
                            n8 = R$mipmap.libui_ic_base_black_publish;
                            ((PublishStateView)object2).setImageResource(n8);
                        }
                    }
                    if ((object2 = (bq.n)((PageStatusFragment)object).getMViewBinding()) != null && (object2 = ((bq.n)object2).g) != null) {
                        jg.c.k((View)object2);
                    }
                    if ((object2 = (bq.n)((PageStatusFragment)object).getMViewBinding()) != null) {
                        object2 = ((bq.n)object2).r;
                    } else {
                        n9 = 0;
                        object2 = null;
                    }
                    Object object4 = (bq.n)((PageStatusFragment)object).getMViewBinding();
                    if (object4 != null) {
                        object4 = ((bq.n)object4).s;
                    } else {
                        n8 = 0;
                        object4 = null;
                        f9 = 0.0f;
                    }
                    ((RoomDetailFragment)object).X0((View)object2, (TextView)object4);
                    object2 = (bq.n)((PageStatusFragment)object).getMViewBinding();
                    if (object2 != null && (object2 = ((bq.n)object2).y) != null) {
                        object4 = ((RoomDetailFragment)object).f;
                        if (object4 != null) {
                            object3 = ((RoomItem)object4).getName();
                        }
                        ((TextView)object2).setText((CharSequence)object3);
                        jg.c.k((View)object2);
                    }
                    if ((object = (bq.n)((PageStatusFragment)object).getMViewBinding()) != null && (object = ((bq.n)object).h) != null) {
                        object2 = "#ffffff";
                        n9 = Color.parseColor((String)object2);
                        ((PublishStateView)object).setProgressColor(n9);
                    }
                } else {
                    Object object5;
                    n9 = ((RoomDetailFragment)object).o ? 1 : 0;
                    if (n9 != 0) {
                        return;
                    }
                    ((RoomDetailFragment)object).o = bl;
                    ((RoomDetailFragment)object).n = false;
                    object2 = RoomDetailFragment$CollapsingToolbarLayoutState.APPBAR;
                    ((RoomDetailFragment)object).l = object2;
                    object2 = (bq.n)((PageStatusFragment)object).getMViewBinding();
                    if (object2 != null && (object2 = ((bq.n)object2).o) != null && (object2 = ((View)object2).getLayoutParams()) != null) {
                        ((ViewGroup.LayoutParams)object2).height = n8 = a0.a(f10);
                    }
                    if ((object2 = (bq.n)((PageStatusFragment)object).getMViewBinding()) != null && (object2 = ((bq.n)object2).o) != null) {
                        ((View)object2).setPadding(0, 0, 0, 0);
                    }
                    if ((object2 = (bq.n)((PageStatusFragment)object).getMViewBinding()) != null && (object2 = ((bq.n)object2).o) != null) {
                        object2 = ((View)object2).getLayoutParams();
                    } else {
                        n9 = 0;
                        object2 = null;
                    }
                    n8 = object2 instanceof CollapsingToolbarLayout$c;
                    if (n8 != 0) {
                        object2 = (CollapsingToolbarLayout$c)object2;
                        ((FrameLayout.LayoutParams)object2).topMargin = n8 = com.blankj.utilcode.util.d.c();
                    }
                    if ((object2 = (bq.n)((PageStatusFragment)object).getMViewBinding()) != null && (object2 = ((bq.n)object2).o) != null) {
                        n8 = R$color.transparent;
                        ((View)object2).setBackgroundResource(n8);
                    }
                    if ((object2 = (bq.n)((PageStatusFragment)object).getMViewBinding()) != null && (object2 = ((bq.n)object2).f) != null) {
                        n8 = R$mipmap.icon_white_back;
                        ((AppCompatImageView)object2).setImageResource(n8);
                    }
                    if ((object2 = (bq.n)((PageStatusFragment)object).getMViewBinding()) != null && (object2 = ((bq.n)object2).k) != null) {
                        n8 = R$mipmap.libui_ic_base_whit_share;
                        ((AppCompatImageView)object2).setImageResource(n8);
                    }
                    if ((object2 = (bq.n)((PageStatusFragment)object).getMViewBinding()) != null && (object2 = ((bq.n)object2).h) != null) {
                        n8 = R$mipmap.libui_ic_base_whit_publish;
                        ((PublishStateView)object2).setImageResource(n8);
                    }
                    if ((object2 = (bq.n)((PageStatusFragment)object).getMViewBinding()) != null && (object2 = ((bq.n)object2).h) != null) {
                        object5 = "#FF5ABF";
                        n8 = Color.parseColor((String)object5);
                        ((PublishStateView)object2).setProgressColor(n8);
                    }
                    if ((object2 = (bq.n)((PageStatusFragment)object).getMViewBinding()) != null) {
                        object2 = ((bq.n)object2).t;
                    } else {
                        n9 = 0;
                        object2 = null;
                    }
                    object5 = (bq.n)((PageStatusFragment)object).getMViewBinding();
                    if (object5 != null) {
                        object3 = ((bq.n)object5).u;
                    }
                    ((RoomDetailFragment)object).X0((View)object2, (TextView)object3);
                    object2 = (bq.n)((PageStatusFragment)object).getMViewBinding();
                    if (object2 != null && (object2 = ((bq.n)object2).g) != null) {
                        jg.c.g((View)object2);
                    }
                    if ((object2 = (bq.n)((PageStatusFragment)object).getMViewBinding()) != null && (object2 = ((bq.n)object2).r) != null) {
                        jg.c.g((View)object2);
                    }
                    if ((object2 = (bq.n)((PageStatusFragment)object).getMViewBinding()) != null && (object2 = ((bq.n)object2).s) != null) {
                        jg.c.g((View)object2);
                    }
                    if ((object = (bq.n)((PageStatusFragment)object).getMViewBinding()) != null && (object = ((bq.n)object).y) != null) {
                        jg.c.g((View)object);
                    }
                }
            }
        }
    }

    private static final void J0(RoomDetailFragment roomDetailFragment, CheckInAnimationView checkInAnimationView, View view) {
        roomDetailFragment.B0(checkInAnimationView);
    }

    private static final void K0(RoomDetailFragment roomDetailFragment, ToolBarCheckInAnimationView toolBarCheckInAnimationView, View view) {
        roomDetailFragment.B0(toolBarCheckInAnimationView);
    }

    private static final void L0(RoomDetailFragment object, ActivityResult object2) {
        String string2 = "it";
        Intrinsics.h(object2, string2);
        int n8 = ((ActivityResult)object2).getResultCode();
        int n9 = -1;
        if (n8 == n9) {
            ((RoomDetailFragment)object).C0();
        } else {
            object2 = (bq.n)((PageStatusFragment)object).getMViewBinding();
            n9 = 1;
            if (object2 != null && (object2 = ((bq.n)object2).t) != null) {
                ((CheckInAnimationView)object2).upDateState(n9);
            }
            if ((object = (bq.n)((PageStatusFragment)object).getMViewBinding()) != null && (object = ((bq.n)object).r) != null) {
                ((ToolBarCheckInAnimationView)object).upDateState(n9);
            }
        }
    }

    private static final void M0(RoomDetailFragment roomDetailFragment, ActivityResult activityResult) {
        String string2 = "it";
        Intrinsics.h(activityResult, string2);
        int n8 = activityResult.getResultCode();
        int n9 = -1;
        if (n8 == n9) {
            roomDetailFragment.D0();
        }
    }

    private final void N0() {
        Object object = (bq.n)this.getMViewBinding();
        if (object != null) {
            TabLayout tabLayout = ((bq.n)object).l.d;
            Object object2 = ((bq.n)object).z;
            s s8 = new s(this);
            TabLayoutMediator tabLayoutMediator = new TabLayoutMediator(tabLayout, (ViewPager2)object2, s8);
            tabLayout = ((bq.n)object).l.d;
            object2 = new RoomDetailFragment$b(this);
            tabLayout.addOnTabSelectedListener((TabLayout$OnTabSelectedListener)object2);
            object = ((bq.n)object).z.getAdapter();
            if (object != null) {
                tabLayoutMediator.attach();
            }
        }
    }

    private static final void O0(RoomDetailFragment object, TabLayout$Tab tabLayout$Tab, int n8) {
        Intrinsics.h(tabLayout$Tab, "tab");
        String[] stringArray = ((Fragment)object).requireContext();
        TextView textView = new TextView((Context)stringArray);
        int n9 = R$string.hot;
        stringArray = ((Fragment)object).getString(n9);
        int n10 = R$string.s_new;
        Object object2 = ((Fragment)object).getString(n10);
        stringArray = new String[]{stringArray, object2};
        int[] nArray = new int[]{};
        int[][] nArrayArray = new int[2][];
        int[] nArray2 = new int[]{0x10100A1};
        nArrayArray[0] = nArray2;
        nArrayArray[1] = nArray;
        object2 = ((Fragment)object).requireContext();
        int n11 = R$color.text_01;
        n10 = androidx.core.content.b.getColor((Context)object2, n11);
        object = ((Fragment)object).requireContext();
        n11 = R$color.text_02;
        int n12 = androidx.core.content.b.getColor((Context)object, n11);
        object = new int[]{n10, n12};
        object2 = new ColorStateList(nArrayArray, (int[])object);
        object = stringArray[n8];
        textView.setText((CharSequence)object);
        textView.setGravity(17);
        textView.setTextSize(14.0f);
        textView.setTextColor((ColorStateList)object2);
        tabLayout$Tab.setCustomView(textView);
    }

    private static final void P0(RoomDetailFragment e9, View view) {
        if ((e9 = ((Fragment)e9).getActivity()) != null) {
            ((Activity)((Object)e9)).finish();
        }
    }

    private static final Unit Q0(RoomDetailFragment roomDetailFragment, RoomItem roomItem) {
        roomDetailFragment.showContentView();
        int n8 = 1;
        if (roomItem == null) {
            roomItem = null;
            PageStatusFragment.showEmptyView$default(roomDetailFragment, false, n8, null);
        } else {
            roomDetailFragment.c1(roomItem);
            roomDetailFragment.h = n8;
        }
        return Unit.a;
    }

    private static final Unit R0(RoomDetailFragment object, RoomNet object2) {
        if (object2 == null) {
            object2 = ((RoomDetailFragment)object).l;
            RoomDetailFragment$CollapsingToolbarLayoutState roomDetailFragment$CollapsingToolbarLayoutState = RoomDetailFragment$CollapsingToolbarLayoutState.INTERNEDIATE;
            if (object2 == roomDetailFragment$CollapsingToolbarLayoutState) {
                object2 = (bq.n)((PageStatusFragment)object).getMViewBinding();
                if (object2 != null && (object2 = ((bq.n)object2).r) != null) {
                    ((View)object2).setVisibility(0);
                }
            } else {
                object2 = (bq.n)((PageStatusFragment)object).getMViewBinding();
                if (object2 != null && (object2 = ((bq.n)object2).t) != null) {
                    ((View)object2).setVisibility(0);
                }
            }
            object2 = (bq.n)((PageStatusFragment)object).getMViewBinding();
            int n8 = 1;
            if (object2 != null && (object2 = ((bq.n)object2).t) != null) {
                ((CheckInAnimationView)object2).upDateState(n8);
            }
            if ((object = (bq.n)((PageStatusFragment)object).getMViewBinding()) != null && (object = ((bq.n)object).r) != null) {
                ((ToolBarCheckInAnimationView)object).upDateState(n8);
            }
        } else {
            object2 = ((RoomDetailFragment)object).f;
            if (object2 != null) {
                Boolean bl = Boolean.TRUE;
                ((RoomItem)object2).setHasJoin(bl);
            }
            object2 = (bq.n)((PageStatusFragment)object).getMViewBinding();
            int n9 = 3;
            if (object2 != null && (object2 = ((bq.n)object2).t) != null) {
                ((CheckInAnimationView)object2).upDateState(n9);
            }
            if ((object = (bq.n)((PageStatusFragment)object).getMViewBinding()) != null && (object = ((bq.n)object).r) != null) {
                ((ToolBarCheckInAnimationView)object).upDateState(n9);
            }
        }
        return Unit.a;
    }

    private static final Unit S0(RoomDetailFragment roomDetailFragment, RoomNet roomNet) {
        if (roomNet != null) {
            roomDetailFragment.D0();
        }
        return Unit.a;
    }

    private static final ILoginApi T0() {
        Object[] objectArray = new Object[]{};
        return (ILoginApi)TheRouter.d(ILoginApi.class, objectArray);
    }

    private final void U0() {
        PublishStateView publishStateView;
        Object object;
        Object object2 = this.f;
        if (object2 != null && (object = (bq.n)this.getMViewBinding()) != null && (publishStateView = ((bq.n)object).h) != null) {
            object = this.e;
            String string2 = "";
            Object object3 = object == null ? string2 : object;
            object = ((RoomItem)object2).getAvatar();
            Object object4 = object == null ? string2 : object;
            object2 = ((RoomItem)object2).getName();
            Object object5 = object2 == null ? string2 : object2;
            int n8 = 286;
            int n9 = 4;
            PublishStateView.publishSource$default(publishStateView, n9, null, null, null, null, (String)object3, (String)object5, (String)object4, false, n8, null);
        }
    }

    private final void V0() {
        Object object = (bq.n)this.getMViewBinding();
        if (object != null && (object = ((bq.n)object).k) != null) {
            g g9 = new g(this);
            ((View)object).setOnClickListener(g9);
        }
    }

    private static final void W0(RoomDetailFragment roomDetailFragment, View view) {
        boolean bl;
        boolean bl2;
        RoomDetailFragment roomDetailFragment2 = roomDetailFragment;
        Object object = ShareDialogFragment.s;
        Object object2 = PostType.GROUP_TYPE;
        Object object3 = roomDetailFragment.e;
        Object object4 = roomDetailFragment.f;
        String string2 = null;
        object4 = object4 != null ? ((RoomItem)object4).getCreatorId() : null;
        Object object5 = ReportType.GROUP.getValue();
        Object object6 = roomDetailFragment2.f;
        if (object6 != null) {
            string2 = ((RoomItem)object6).getName();
        }
        object6 = string2;
        int n8 = 3072;
        string2 = object5;
        object5 = object6;
        object6 = "";
        String string3 = "groupdetail";
        roomDetailFragment2.g = object = ShareDialogFragment$a.b((ShareDialogFragment$a)object, (PostType)((Object)object2), (String)object3, (String)object4, string2, (String)object5, (String)object6, false, false, false, string3, null, null, n8, null);
        if (object != null) {
            object2 = new RoomDetailFragment$e(roomDetailFragment2);
            ((ShareDialogFragment)object).G0((com.transsion.share.share.a)object2);
        }
        object = roomDetailFragment.getChildFragmentManager();
        ((FragmentManager)object).g0();
        object2 = roomDetailFragment2.g;
        if ((object2 == null || (bl2 = ((Fragment)object2).isAdded()) != (bl = true)) && (object3 = ((FragmentManager)object).k0((String)(object2 = "share"))) == null && (object3 = roomDetailFragment2.g) != null) {
            ((DialogFragment)object3).show((FragmentManager)object, (String)object2);
        }
        object4 = com.transsion.baselib.helper.a.a;
        object6 = roomDetailFragment2.e;
        com.transsion.baselib.helper.a.j((a)object4, "groupdetail", "share", (String)object6, null, null, null, 56, null);
    }

    /*
     * Enabled aggressive block sorting
     */
    private final void X0(View object, TextView object2) {
        boolean bl;
        boolean bl2;
        Object object3 = this.f;
        String string2 = null;
        if (object3 != null) {
            object3 = ((RoomItem)object3).getCreatorId();
        } else {
            bl2 = false;
            object3 = null;
        }
        bl2 = TextUtils.isEmpty((CharSequence)object3);
        if (!bl2) {
            object3 = this.getLoginApi();
            if (object3 != null && (object3 = object3.i()) != null) {
                object3 = ((UserInfo)object3).getUserId();
            } else {
                bl2 = false;
                object3 = null;
            }
            RoomItem roomItem = this.f;
            if (roomItem != null) {
                string2 = roomItem.getCreatorId();
            }
            if (bl2 = TextUtils.equals((CharSequence)object3, string2)) {
                if (object != null) {
                    jg.c.g((View)object);
                }
                if (object2 != null) {
                    jg.c.k((View)object2);
                }
                if (object2 == null) return;
                object = new h(this);
                ((View)object2).setOnClickListener((View.OnClickListener)object);
                return;
            }
        }
        if (object != null) {
            jg.c.k((View)object);
        }
        if (object2 != null) {
            jg.c.g((View)object2);
        }
        if ((object = this.f) != null) {
            object = ((RoomItem)object).getHasJoin();
            object2 = Boolean.TRUE;
            bl = Intrinsics.c(object, object2);
        } else {
            bl = false;
            object = null;
        }
        if (bl) {
            object = (bq.n)this.getMViewBinding();
            int n8 = 3;
            if (object != null && (object = ((bq.n)object).t) != null) {
                ((CheckInAnimationView)object).upDateState(n8);
            }
            if ((object = (bq.n)this.getMViewBinding()) == null) return;
            object = ((bq.n)object).r;
            if (object == null) return;
            ((ToolBarCheckInAnimationView)object).upDateState(n8);
            return;
        }
        object = (bq.n)this.getMViewBinding();
        int n9 = 1;
        if (object != null && (object = ((bq.n)object).t) != null) {
            ((CheckInAnimationView)object).upDateState(n9);
        }
        if ((object = (bq.n)this.getMViewBinding()) == null) return;
        object = ((bq.n)object).r;
        if (object == null) return;
        ((ToolBarCheckInAnimationView)object).upDateState(n9);
    }

    private static final void Y0(RoomDetailFragment roomDetailFragment, View object) {
        Object object2 = roomDetailFragment.requireActivity();
        object = new Intent((Context)object2, CreateRoomActivity.class);
        Object object3 = roomDetailFragment.f;
        ((Intent)object).putExtra("field_key", (Parcelable)object3);
        object3 = "type_edit";
        ((Intent)object).putExtra("field_type", (String)object3);
        object2 = roomDetailFragment.d;
        if (object2 != null) {
            ((androidx.activity.result.b)object2).a(object);
        }
        object3 = com.transsion.baselib.helper.a.a;
        String string2 = roomDetailFragment.e;
        com.transsion.baselib.helper.a.j((a)object3, "groupdetail", "edit_room", string2, null, null, null, 56, null);
    }

    private final void Z0(String object) {
        int n8;
        Object object2 = (bq.n)this.getMViewBinding();
        if (object2 != null && (object2 = ((bq.n)object2).j) != null && (object2 = ((View)object2).getLayoutParams()) != null) {
            n8 = ((ViewGroup.LayoutParams)object2).width;
            object2 = n8;
        } else {
            n8 = 0;
            object2 = null;
        }
        f$a f$a = ej.f.a;
        if (object2 != null) {
            n8 = (Integer)object2;
        } else {
            n8 = 0;
            object2 = null;
        }
        int n9 = 12;
        ShapeableImageView shapeableImageView = null;
        String string2 = null;
        Object object3 = f$a;
        Object object4 = object;
        object2 = f$a.e(f$a, (String)object, n8, false, false, n9, null);
        object3 = (bq.n)this.getMViewBinding();
        if (object3 != null) {
            object4 = this.requireContext();
            String string3 = "requireContext(...)";
            Intrinsics.g(object4, string3);
            object4 = f$a.m((Context)object4).g((String)object);
            shapeableImageView = ((bq.n)object3).j;
            string2 = "ivRoomCover";
            Intrinsics.g(shapeableImageView, string2);
            ((f$b)object4).d(shapeableImageView);
            object4 = this.requireContext();
            Intrinsics.g(object4, string3);
            object = f$a.m((Context)object4).g((String)object);
            object3 = ((bq.n)object3).g;
            object4 = "ivCoverSmall";
            Intrinsics.g(object3, (String)object4);
            ((f$b)object).d((ImageView)object3);
        }
        object = Glide.with(this.requireContext()).asBitmap().load((String)object2);
        object2 = new RoomDetailFragment$showCover$2(this);
        ((RequestBuilder)object).into((Target)object2);
        object = (bq.n)this.getMViewBinding();
        if (object != null && (object = ((bq.n)object).w) != null) {
            object2 = new j(this);
            ((View)object).addOnLayoutChangeListener((View.OnLayoutChangeListener)object2);
        }
    }

    private static final void a1(RoomDetailFragment object, View object2, int n8, int n9, int n10, int n11, int n12, int n13, int n14, int n15) {
        if ((object = (bq.n)((PageStatusFragment)object).getMViewBinding()) != null) {
            object2 = ((bq.n)object).c.getLayoutParams();
            n11 -= n9;
            n15 -= n13;
            if (object2 != null) {
                n8 = ((ViewGroup.LayoutParams)object2).height;
                ((ViewGroup.LayoutParams)object2).height = n8 += (n11 -= n15);
            }
            object = ((bq.n)object).c;
            ((View)object).setLayoutParams((ViewGroup.LayoutParams)object2);
        }
    }

    private final void b1() {
        long l8;
        Object[] objectArray;
        Object object;
        int n8;
        int n9;
        Object object2 = null;
        int n10 = 1;
        Object object3 = (bq.n)this.getMViewBinding();
        if (object3 != null && (object3 = ((bq.n)object3).m) != null) {
            ((ViewGroup)object3).removeAllViews();
        }
        if ((object3 = this.f) != null && (object3 = ((RoomItem)object3).getMemberAvatars()) != null) {
            n9 = object3.size();
        } else {
            n9 = 0;
            object3 = null;
        }
        Object object4 = null;
        for (n8 = 0; n8 < n9; n8 += n10) {
            int n11;
            object = this.f;
            object = object != null && (object = ((RoomItem)object).getMemberAvatars()) != null ? (String)object.get(n8) : null;
            Object object5 = this.getContext();
            objectArray = new ShapeableImageView((Context)object5);
            object5 = this.j;
            objectArray.setShapeAppearanceModel((ab.n)object5);
            if (object != null) {
                object5 = ej.f.a;
                Context context = this.requireContext();
                String string2 = "requireContext(...)";
                Intrinsics.g(context, string2);
                object5 = ((f$a)object5).m(context);
                object = ((f$b)object5).g((String)object);
                n11 = R$drawable.ic_avatar_default;
                object = ((f$b)object).i(n11);
                n11 = this.m;
                object = ((f$b)object).m(n11);
                n11 = this.m;
                object = ((f$b)object).c(n11);
                ((f$b)object).d((ImageView)objectArray);
            }
            if ((object = (bq.n)this.getMViewBinding()) == null || (object = ((bq.n)object).m) == null) continue;
            n11 = this.m;
            ((ViewGroup)object).addView((View)objectArray, n11, n11);
        }
        object3 = this.f;
        long l9 = object3 != null && (object3 = ((RoomItem)object3).getPostCount()) != null ? (Long)object3 : l8;
        long l10 = l9 - (l8 = 0L);
        n9 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (n9 > 0) {
            object3 = (bq.n)this.getMViewBinding();
            if (object3 != null && (object3 = ((bq.n)object3).v) != null) {
                jg.c.k((View)object3);
            }
            if ((object3 = (bq.n)this.getMViewBinding()) != null && (object3 = ((bq.n)object3).v) != null) {
                object4 = StringCompanionObject.a;
                n8 = R$string.member_count_check_in;
                object4 = this.getString(n8);
                Intrinsics.g(object4, "getString(...)");
                object = l9;
                objectArray = new Object[n10];
                objectArray[0] = object;
                object2 = Arrays.copyOf(objectArray, n10);
                object2 = String.format((String)object4, object2);
                String string3 = "format(...)";
                Intrinsics.g(object2, string3);
                ((TextView)object3).setText((CharSequence)object2);
            }
        }
    }

    private final void c1(RoomItem object) {
        Object object2;
        Object object3;
        this.f = object;
        Object object4 = ((RoomItem)object).getLevel();
        String string2 = "LIMIT";
        boolean bl = TextUtils.equals((CharSequence)object4, string2);
        boolean bl2 = true;
        if (bl && (bl = ((MMKV)(object4 = com.transsion.baselib.report.launch.b.a.b())).getBoolean((String)(object3 = "adult_restricted"), bl2))) {
            object4 = new AdultRestrictedDialogFragment();
            object3 = this.requireActivity().getSupportFragmentManager();
            object2 = "AdultRestrictedDialogFragment";
            ((DialogFragment)object4).show((FragmentManager)object3, (String)object2);
        }
        if ((object4 = (bq.n)this.getMViewBinding()) != null && (object4 = ((bq.n)object4).x) != null) {
            object3 = ((RoomItem)object).getName();
            ((TextView)object4).setText((CharSequence)object3);
        }
        object4 = (bq.n)this.getMViewBinding();
        object3 = null;
        if (object4 != null && (object4 = ((bq.n)object4).w) != null) {
            object2 = this.f;
            object2 = object2 != null ? ((RoomItem)object2).getDescription() : null;
            ((ExpandView)object4).setTitle((CharSequence)object2);
        }
        if ((object4 = this.l) != (object2 = RoomDetailFragment$CollapsingToolbarLayoutState.INTERNEDIATE) && object4 != (object2 = RoomDetailFragment$CollapsingToolbarLayoutState.COLLAPSED)) {
            object4 = (bq.n)this.getMViewBinding();
            if (object4 != null) {
                object4 = ((bq.n)object4).t;
            } else {
                bl = false;
                object4 = null;
            }
            object2 = (bq.n)this.getMViewBinding();
            object2 = object2 != null ? ((bq.n)object2).u : null;
            this.X0((View)object4, (TextView)object2);
        } else {
            object4 = (bq.n)this.getMViewBinding();
            if (object4 != null) {
                object4 = ((bq.n)object4).r;
            } else {
                bl = false;
                object4 = null;
            }
            object2 = (bq.n)this.getMViewBinding();
            object2 = object2 != null ? ((bq.n)object2).s : null;
            this.X0((View)object4, (TextView)object2);
        }
        this.b1();
        object4 = this.f;
        if (object4 != null && (object4 = ((RoomItem)object4).getAvatar()) != null) {
            this.Z0((String)object4);
        }
        this.N0();
        object4 = this.E0();
        ((RoomDetailViewModel)object4).v((RoomItem)object);
        object = this.getLogViewConfig();
        if (object != null) {
            ((hj.b)object).k(bl2);
        }
        if ((object = this.getLogViewConfig()) != null && (object = ((hj.b)object).g()) != null) {
            object4 = this.f;
            if (object4 != null) {
                object3 = ((RoomItem)object4).getGroupId();
            }
            object4 = "group_id";
            object.put(object4, object3);
        }
        this.V0();
        this.U0();
    }

    private final boolean checkLogin() {
        boolean bl;
        Object object = this.getLoginApi();
        boolean bl2 = true;
        if (object != null && !(bl = object.a())) {
            Object object2;
            androidx.activity.result.b b9 = this.c;
            if (b9 == null) {
                this.b = bl2;
            }
            if ((object2 = this.getContext()) != null && (object = object.o((Context)object2)) != null && (object2 = this.c) != null) {
                ((androidx.activity.result.b)object2).a(object);
            }
            return false;
        }
        return bl2;
    }

    private final ILoginApi getLoginApi() {
        return (ILoginApi)this.k.getValue();
    }

    public static /* synthetic */ void j0(RoomDetailFragment roomDetailFragment, View view) {
        RoomDetailFragment.P0(roomDetailFragment, view);
    }

    public static /* synthetic */ void k0(RoomDetailFragment roomDetailFragment, View view) {
        RoomDetailFragment.W0(roomDetailFragment, view);
    }

    public static /* synthetic */ void l0(RoomDetailFragment roomDetailFragment, View view) {
        RoomDetailFragment.Y0(roomDetailFragment, view);
    }

    public static /* synthetic */ ILoginApi m0() {
        return RoomDetailFragment.T0();
    }

    public static /* synthetic */ Unit n0(RoomDetailFragment roomDetailFragment, RoomNet roomNet) {
        return RoomDetailFragment.S0(roomDetailFragment, roomNet);
    }

    public static /* synthetic */ void o0(RoomDetailFragment roomDetailFragment, CheckInAnimationView checkInAnimationView, View view) {
        RoomDetailFragment.J0(roomDetailFragment, checkInAnimationView, view);
    }

    public static /* synthetic */ void p0(RoomDetailFragment roomDetailFragment, ActivityResult activityResult) {
        RoomDetailFragment.L0(roomDetailFragment, activityResult);
    }

    public static /* synthetic */ void q0(RoomDetailFragment roomDetailFragment, AppBarLayout appBarLayout, int n8) {
        RoomDetailFragment.I0(roomDetailFragment, appBarLayout, n8);
    }

    public static /* synthetic */ void r0(RoomDetailFragment roomDetailFragment, View view, int n8, int n9, int n10, int n11, int n12, int n13, int n14, int n15) {
        RoomDetailFragment.a1(roomDetailFragment, view, n8, n9, n10, n11, n12, n13, n14, n15);
    }

    public static /* synthetic */ Unit s0(RoomDetailFragment roomDetailFragment, RoomNet roomNet) {
        return RoomDetailFragment.R0(roomDetailFragment, roomNet);
    }

    public static /* synthetic */ Unit t0(RoomDetailFragment roomDetailFragment, RoomItem roomItem) {
        return RoomDetailFragment.Q0(roomDetailFragment, roomItem);
    }

    public static /* synthetic */ void u0(RoomDetailFragment roomDetailFragment, ActivityResult activityResult) {
        RoomDetailFragment.M0(roomDetailFragment, activityResult);
    }

    public static /* synthetic */ void v0(RoomDetailFragment roomDetailFragment, ToolBarCheckInAnimationView toolBarCheckInAnimationView, View view) {
        RoomDetailFragment.K0(roomDetailFragment, toolBarCheckInAnimationView, view);
    }

    public static /* synthetic */ void w0(RoomDetailFragment roomDetailFragment, TabLayout$Tab tabLayout$Tab, int n8) {
        RoomDetailFragment.O0(roomDetailFragment, tabLayout$Tab, n8);
    }

    public static final /* synthetic */ String x0(RoomDetailFragment roomDetailFragment) {
        return roomDetailFragment.e;
    }

    public static final /* synthetic */ RoomDetailViewModel y0(RoomDetailFragment roomDetailFragment) {
        return roomDetailFragment.E0();
    }

    public static final /* synthetic */ String z0(RoomDetailFragment roomDetailFragment, int n8) {
        return roomDetailFragment.F0(n8);
    }

    public bq.n G0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = bq.n.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initListener() {
        Object object = new f.j();
        Object object2 = new k(this);
        this.c = object = this.registerForActivityResult((f.a)object, (androidx.activity.result.a)object2);
        object = new f.j();
        object2 = new l(this);
        this.d = object = this.registerForActivityResult((f.a)object, (androidx.activity.result.a)object2);
        object = (bq.n)this.getMViewBinding();
        if (object != null && (object = ((bq.n)object).t) != null) {
            object2 = new m(this, (CheckInAnimationView)object);
            ((View)object).setOnClickListener((View.OnClickListener)object2);
        }
        if ((object = (bq.n)this.getMViewBinding()) != null && (object = ((bq.n)object).r) != null) {
            object2 = new n(this, (ToolBarCheckInAnimationView)object);
            ((View)object).setOnClickListener((View.OnClickListener)object2);
        }
        this.U0();
        this.V0();
    }

    public void initViewData() {
        Object object;
        this.pageStateFitStatusBar();
        Object object2 = (bq.n)this.getMViewBinding();
        object2 = object2 != null && (object2 = ((bq.n)object2).o) != null ? ((View)object2).getLayoutParams() : null;
        int n8 = object2 instanceof CollapsingToolbarLayout$c;
        if (n8 != 0) {
            object2 = (CollapsingToolbarLayout$c)object2;
            ((FrameLayout.LayoutParams)object2).topMargin = n8 = com.blankj.utilcode.util.d.c();
        }
        if ((object2 = (bq.n)this.getMViewBinding()) != null && (object2 = ((bq.n)object2).f) != null) {
            object = new o(this);
            ((View)object2).setOnClickListener((View.OnClickListener)object);
        }
        if ((object2 = (bq.n)this.getMViewBinding()) != null) {
            object = ((bq.n)object2).z;
            String string2 = this.e;
            com.transsion.room.adapter.c c9 = new com.transsion.room.adapter.c(string2, this);
            ((ViewPager2)object).setAdapter(c9);
            object2 = ((bq.n)object2).z;
            object = new RoomDetailFragment$c(this);
            ((ViewPager2)object2).registerOnPageChangeCallback((ViewPager2$OnPageChangeCallback)object);
            this.N0();
        }
        this.H0();
    }

    public void initViewModel() {
        Object object = this.E0();
        Object object2 = ((RoomDetailViewModel)object).q();
        Object object3 = new p(this);
        RoomDetailFragment$d roomDetailFragment$d = new RoomDetailFragment$d((Function1)object3);
        ((LiveData)object2).j(this, roomDetailFragment$d);
        object2 = ((RoomDetailViewModel)object).s();
        object3 = new q(this);
        roomDetailFragment$d = new RoomDetailFragment$d((Function1)object3);
        ((LiveData)object2).j(this, roomDetailFragment$d);
        object = ((RoomDetailViewModel)object).t();
        object2 = new r(this);
        object3 = new RoomDetailFragment$d((Function1)object2);
        ((LiveData)object).j(this, (c0)object3);
    }

    public boolean isAudioShowNoNetworkLayout() {
        return false;
    }

    public void loadDefaultData() {
        this.showLoadingView();
        this.D0();
    }

    public hj.b newLogViewConfig() {
        hj.b b9 = new hj.b("groupdetail", false, 2, null);
        return b9;
    }

    public void onActivityResult(int n8, int n9, Intent intent) {
        super.onActivityResult(n8, n9, intent);
        n8 = -1;
        if (n9 == n8) {
            this.D0();
        }
    }

    public void onCreate(Bundle object) {
        super.onCreate((Bundle)object);
        object = this.getArguments();
        Object object2 = null;
        if (object != null) {
            String string2 = "item";
            object = (RoomItem)((Bundle)object).getParcelable(string2);
        } else {
            object = null;
        }
        if (object != null && (object = ((RoomItem)object).getGroupId()) != null) {
            object2 = object;
        } else {
            object = this.getArguments();
            if (object != null) {
                object2 = ((BaseBundle)object).getString("id");
            }
        }
        this.e = object2;
    }

    public void retryLoadData() {
    }
}

