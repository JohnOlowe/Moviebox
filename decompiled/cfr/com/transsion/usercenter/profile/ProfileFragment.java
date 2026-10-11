/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.activity.result.ActivityResult;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout$b;
import androidx.coordinatorlayout.widget.CoordinatorLayout$f;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.c0;
import androidx.lifecycle.v0;
import androidx.lifecycle.y0;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.viewpager2.widget.ViewPager2;
import androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.AppBarLayout$g;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayout$OnTabSelectedListener;
import com.google.android.material.tabs.TabLayout$Tab;
import com.google.android.material.tabs.TabLayout$TabView;
import com.google.android.material.tabs.TabLayoutMediator;
import com.gyf.immersionbar.ImmersionBar;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.view.NoTouchToolBar;
import com.tn.lib.widget.R$color;
import com.tn.lib.widget.TnTextView;
import com.transsion.ad.scene.d;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.report.e;
import com.transsion.baseui.activity.BaseNewActivity;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.memberapi.IMemberApi;
import com.transsion.usercenter.R$id;
import com.transsion.usercenter.R$mipmap;
import com.transsion.usercenter.R$string;
import com.transsion.usercenter.edit.ProfileEditCenterActivity;
import com.transsion.usercenter.edit.ProfileEditCenterActivity$a;
import com.transsion.usercenter.message.UserMessageActivity;
import com.transsion.usercenter.profile.FixAppBarLayoutBehavior;
import com.transsion.usercenter.profile.FixAppBarLayoutBehavior$d;
import com.transsion.usercenter.profile.ProfileActivity;
import com.transsion.usercenter.profile.ProfileFragment$a;
import com.transsion.usercenter.profile.ProfileFragment$b;
import com.transsion.usercenter.profile.ProfileFragment$c;
import com.transsion.usercenter.profile.ProfileFragment$d;
import com.transsion.usercenter.profile.ProfileFragment$e;
import com.transsion.usercenter.profile.ProfileFragment$onClick$2$1;
import com.transsion.usercenter.profile.ProfileFragment$special$$inlined$viewModels$default$1;
import com.transsion.usercenter.profile.ProfileFragment$special$$inlined$viewModels$default$2;
import com.transsion.usercenter.profile.ProfileFragment$special$$inlined$viewModels$default$3;
import com.transsion.usercenter.profile.ProfileViewModel;
import com.transsion.usercenter.profile.a0;
import com.transsion.usercenter.profile.adapter.b;
import com.transsion.usercenter.profile.b0;
import com.transsion.usercenter.profile.bean.BlockInfo;
import com.transsion.usercenter.profile.bean.CoverUrl;
import com.transsion.usercenter.profile.bean.EntranceInfo;
import com.transsion.usercenter.profile.bean.FissionState;
import com.transsion.usercenter.profile.bean.Group;
import com.transsion.usercenter.profile.bean.ProfileEntranceInfo;
import com.transsion.usercenter.profile.bean.ProfileInfo;
import com.transsion.usercenter.profile.bean.Subject;
import com.transsion.usercenter.profile.f;
import com.transsion.usercenter.profile.g;
import com.transsion.usercenter.profile.h;
import com.transsion.usercenter.profile.k;
import com.transsion.usercenter.profile.l;
import com.transsion.usercenter.profile.m;
import com.transsion.usercenter.profile.n;
import com.transsion.usercenter.profile.o;
import com.transsion.usercenter.profile.p;
import com.transsion.usercenter.profile.q;
import com.transsion.usercenter.profile.r;
import com.transsion.usercenter.profile.s;
import com.transsion.usercenter.profile.see.ProfileSeeActivity;
import com.transsion.usercenter.profile.t;
import com.transsion.usercenter.profile.u;
import com.transsion.usercenter.profile.v;
import com.transsion.usercenter.profile.w;
import com.transsion.usercenter.profile.x;
import com.transsion.usercenter.profile.y;
import com.transsion.usercenter.profile.z;
import com.transsion.usercenter.setting.SettingActivity;
import com.transsion.usercenter.setting.SettingActivity$a;
import com.transsion.usercenter.widget.MyRoomView;
import com.transsion.usercenter.widget.MyRoomView$b;
import com.transsion.usercenterapi.UpdateResultEvent;
import com.transsion.version.update.UpdateManager;
import com.transsion.wrapperad.view.NativeSlideshowView;
import com.transsnet.downloader.adapter.u0$b;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.loginapi.ILoginApi;
import com.transsnet.loginapi.bean.UserInfo;
import dz.a;
import ej.f$a;
import ej.f$b;
import f.j;
import fw.c1;
import fw.m0;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.coroutines.a2;
import kotlinx.coroutines.i;
import lg.a$a;
import uw.c;

public final class ProfileFragment
extends BaseFragment
implements View.OnClickListener,
a {
    public static final ProfileFragment$a u;
    private UserInfo a;
    private ProfileInfo b;
    private final Lazy c;
    private f d;
    private final Lazy e;
    private androidx.activity.result.b f;
    private androidx.activity.result.b g;
    private boolean h;
    private long i;
    private boolean j;
    private final Lazy k;
    private int l;
    private int m;
    private final Lazy n;
    private final int o;
    private final int p;
    private int q;
    private ck.h r;
    private final DecelerateInterpolator s;
    private long t;

    static {
        ProfileFragment$a profileFragment$a;
        u = profileFragment$a = new ProfileFragment$a(null);
    }

    public ProfileFragment() {
        Object object = new ProfileFragment$special$$inlined$viewModels$default$1(this);
        KClass kClass = Reflection.b(ProfileViewModel.class);
        ProfileFragment$special$$inlined$viewModels$default$2 profileFragment$special$$inlined$viewModels$default$2 = new ProfileFragment$special$$inlined$viewModels$default$2((Function0)object);
        ProfileFragment$special$$inlined$viewModels$default$3 profileFragment$special$$inlined$viewModels$default$3 = new ProfileFragment$special$$inlined$viewModels$default$3((Function0)object, this);
        this.c = object = FragmentViewModelLazyKt.a(this, kClass, profileFragment$special$$inlined$viewModels$default$2, profileFragment$special$$inlined$viewModels$default$3);
        object = new g();
        this.e = object = LazyKt.b((Function0)object);
        object = new r();
        this.k = object = LazyKt.b((Function0)object);
        this.m = 15;
        object = new u();
        this.n = object = LazyKt.b((Function0)object);
        this.o = 128;
        this.p = 2;
        this.q = 1;
        this.s = object = new DecelerateInterpolator();
    }

    private final void A0(View view, float f9) {
        view.setAlpha(f9);
    }

    private final void C0() {
        boolean bl = this.isAdded();
        if (!bl) {
            return;
        }
        Object object = oh.g.a;
        Context context = this.requireContext();
        String string2 = "requireContext(...)";
        Intrinsics.g(context, string2);
        bl = ((oh.g)object).a(context);
        if (bl) {
            this.refresh();
        } else {
            object = this.r;
            if (object == null) {
                Intrinsics.z("mLoadingDialog");
                bl = false;
                object = null;
            }
            ((ck.h)object).dismiss();
            object = com.tn.lib.widget.toast.core.h.a;
            int n8 = R$string.no_network;
            ((com.tn.lib.widget.toast.core.h)object).k(n8);
        }
    }

    /*
     * WARNING - void declaration
     */
    private final void D0() {
        void var5_7;
        boolean bl;
        Object object = this.b;
        int n9 = 0;
        if (object != null && (object = ((ProfileInfo)object).getBlockInfo()) != null) {
            bl = ((BlockInfo)object).getBlock();
        } else {
            bl = false;
            object = null;
        }
        Object object2 = this.b;
        if (object2 != null && (object2 = ((ProfileInfo)object2).getBlockInfo()) != null) {
            boolean n8 = ((BlockInfo)object2).getBlocked();
        } else {
            boolean bl2 = false;
            object2 = null;
        }
        int n8 = this.W0();
        if (n8 == 0 && (bl || var5_7 != false)) {
            object = (m0)this.getMViewBinding();
            n8 = 4;
            if (object != null && (object = ((m0)object).B) != null) {
                ((View)object).setVisibility(n8);
            }
            if ((object = (m0)this.getMViewBinding()) != null && (object = ((m0)object).w) != null) {
                ((View)object).setVisibility(n8);
            }
            if ((object = (m0)this.getMViewBinding()) != null && (object = ((m0)object).R) != null) {
                ((View)object).setVisibility(n8);
            }
            if ((object = (m0)this.getMViewBinding()) != null && (object = ((m0)object).E) != null) {
                ((View)object).setVisibility(n8);
            }
            if ((object = (m0)this.getMViewBinding()) != null && (object = ((m0)object).e) != null) {
                ((View)object).setVisibility(n8);
            }
            if (var5_7 != false) {
                object = (m0)this.getMViewBinding();
                if (object != null && (object = ((m0)object).H) != null) {
                    int n10 = R$string.str_block_been;
                    ((TnTextView)object).setTextById(n10);
                }
            } else {
                object = (m0)this.getMViewBinding();
                if (object != null && (object = ((m0)object).H) != null) {
                    object2 = new t(this);
                    ((TnTextView)object).setTextAction((Function0)object2);
                }
            }
            if ((object = (m0)this.getMViewBinding()) != null && (object = ((m0)object).Y) != null) {
                ((View)object).setVisibility(0);
            }
            if ((object = (m0)this.getMViewBinding()) != null && (object = ((m0)object).u) != null) {
                ((View)object).setVisibility(0);
            }
        } else {
            object = (m0)this.getMViewBinding();
            if (object != null && (object = ((m0)object).B) != null) {
                ((View)object).setVisibility(0);
            }
            if ((object = (m0)this.getMViewBinding()) != null && (object = ((m0)object).w) != null) {
                ((View)object).setVisibility(0);
            }
            if ((object = (m0)this.getMViewBinding()) != null && (object = ((m0)object).R) != null) {
                ((View)object).setVisibility(0);
            }
            if ((object = (m0)this.getMViewBinding()) != null && (object = ((m0)object).E) != null) {
                ((View)object).setVisibility(0);
            }
            if ((object = (m0)this.getMViewBinding()) != null && (object = ((m0)object).e) != null) {
                ((View)object).setVisibility(0);
            }
            object = (m0)this.getMViewBinding();
            n9 = 8;
            if (object != null && (object = ((m0)object).Y) != null) {
                ((View)object).setVisibility(n9);
            }
            if ((object = (m0)this.getMViewBinding()) != null && (object = ((m0)object).u) != null) {
                ((View)object).setVisibility(n9);
            }
        }
    }

    private static final CharSequence E0(ProfileFragment object) {
        int n8 = R$string.str_block_blocked;
        String string2 = ((Fragment)object).getString(n8);
        object = ((ProfileFragment)object).b;
        object = object != null && (object = ((ProfileInfo)object).getUserInfo()) != null ? ((UserInfo)object).getNickname() : null;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" ");
        stringBuilder.append((String)object);
        return stringBuilder.toString();
    }

    private final void F0(EntranceInfo object) {
        Object object2 = (m0)this.getMViewBinding();
        if (object2 != null && (object2 = ((m0)object2).f) != null) {
            boolean bl = false;
            String string2 = null;
            Object object3 = new Object[0];
            Object object4 = (IMemberApi)TheRouter.d(IMemberApi.class, object3);
            if (object4 != null) {
                bl = object4.B();
            }
            int n8 = this.W0();
            object3 = "getRoot(...)";
            if (n8 != 0 && object != null && (object4 = ((EntranceInfo)object).getJumpUrl()) != null && (n8 = object4.length()) != 0 && (object4 = ((EntranceInfo)object).getTitle()) != null && (n8 = object4.length()) != 0 && bl) {
                object4 = ((c1)object2).b();
                Intrinsics.g(object4, (String)object3);
                jg.c.k((View)object4);
                object4 = ((c1)object2).d;
                string2 = ((EntranceInfo)object).getTitle();
                ((TextView)object4).setText(string2);
                object2 = ((c1)object2).b;
                object = ((EntranceInfo)object).getDescription();
                ((TextView)object2).setText((CharSequence)object);
            } else {
                object = ((c1)object2).b();
                Intrinsics.g(object, (String)object3);
                jg.c.g((View)object);
            }
        }
    }

    private final void G0() {
        boolean bl;
        Object object = (m0)this.getMViewBinding();
        if (object != null && (object = ((m0)object).F) != null) {
            jg.c.e((View)object);
        }
        if ((object = (m0)this.getMViewBinding()) != null && (object = ((m0)object).G) != null) {
            jg.c.e((View)object);
        }
        if ((object = (bl = (object = this.getActivity()) instanceof ProfileActivity) ? (ProfileActivity)object : null) != null) {
            ((BaseNewActivity)object).w0();
        }
    }

    private final ProfileViewModel H0() {
        return (ProfileViewModel)this.c.getValue();
    }

    private static final Unit J0(ProfileFragment e9, ProfileInfo profileInfo) {
        if (profileInfo != null) {
            ((ProfileFragment)e9).k1(profileInfo);
        }
        if ((e9 = ((ProfileFragment)e9).r) == null) {
            Intrinsics.z("mLoadingDialog");
            e9 = null;
        }
        ((ck.h)e9).dismiss();
        return Unit.a;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static final Unit K0(ProfileFragment profileFragment, Pair object) {
        Throwable throwable2;
        block8: {
            Unit unit;
            block5: {
                int n8;
                Object object2;
                Object object3;
                int n9;
                MyRoomView myRoomView;
                int n10;
                int n11;
                Object object4;
                block7: {
                    block6: {
                        Iterator iterator;
                        unit = null;
                        int n12 = 3;
                        object4 = new MyRoomView$b[n12];
                        object4[0] = null;
                        n11 = 1;
                        object4[n11] = null;
                        n10 = 2;
                        object4[n10] = null;
                        object4 = CollectionsKt.h((Object[])object4);
                        profileFragment.getClass();
                        if (object != null && (iterator = (List)((Pair)object).getSecond()) != null) {
                            iterator = ((Iterable)((Object)iterator)).iterator();
                            int n13 = 0;
                            myRoomView = null;
                            while ((n9 = iterator.hasNext()) != 0) {
                                Object object5 = iterator.next();
                                int n14 = n13 + 1;
                                if (n13 < 0) {
                                    CollectionsKt.u();
                                }
                                object5 = (DownloadBean)object5;
                                object3 = ((DownloadBean)object5).getCover();
                                n9 = ((DownloadBean)object5).getType();
                                object2 = new MyRoomView$b((String)object3, n9);
                                ((ArrayList)object4).set(n13, object2);
                                n13 = n14;
                            }
                        }
                        try {
                            iterator = Result.Companion;
                            iterator = profileFragment.getMViewBinding();
                            iterator = (m0)((Object)iterator);
                            if (iterator == null || (myRoomView = ((m0)((Object)iterator)).y) == null) break block5;
                            if (object == null) break block6;
                            object = ((Pair)object).getFirst();
                            object = (Number)object;
                            n8 = ((Number)object).intValue();
                            break block7;
                        }
                        catch (Throwable throwable2) {
                            break block8;
                        }
                    }
                    n8 = 0;
                    object = null;
                }
                Integer n15 = n8;
                object2 = object = ((ArrayList)object4).get(0);
                object2 = (MyRoomView$b)object;
                object3 = object = ((ArrayList)object4).get(n11);
                object3 = (MyRoomView$b)object;
                Object object6 = object = ((ArrayList)object4).get(n10);
                object6 = (MyRoomView$b)object;
                n n16 = new n(profileFragment);
                n9 = 2;
                myRoomView.showDownloadsData(n9, n15, (MyRoomView$b)object2, (MyRoomView$b)object3, (MyRoomView$b)object6, n16);
                unit = Unit.a;
            }
            Result.constructor-impl(unit);
            return Unit.a;
        }
        object = Result.Companion;
        Object object7 = ResultKt.a(throwable2);
        Result.constructor-impl(object7);
        return Unit.a;
    }

    private static final Unit L0(ProfileFragment object) {
        ((ProfileFragment)object).e1("downloads");
        Navigator navigator = TheRouter.c("/download/panel_activity");
        object = ((Fragment)object).requireContext();
        Navigator.x(navigator, (Context)object, null, 2, null);
        return Unit.a;
    }

    private static final Unit M0(ProfileFragment profileFragment, ProfileEntranceInfo serializable) {
        serializable = serializable != null ? serializable.getEntranceInfo() : null;
        profileFragment.F0((EntranceInfo)serializable);
        return Unit.a;
    }

    private static final Unit N0(ProfileFragment object, Integer n8) {
        Object object2 = (m0)((BaseFragment)object).getMViewBinding();
        int n9 = 8;
        if (object2 != null && (object2 = ((m0)object2).W) != null) {
            int n10 = n8;
            n10 = n10 > 0 ? 0 : n9;
            ((View)object2).setVisibility(n10);
        }
        if ((object = (m0)((BaseFragment)object).getMViewBinding()) != null && (object = ((m0)object).X) != null) {
            int n11 = n8;
            if (n11 > 0) {
                n9 = 0;
            }
            ((View)object).setVisibility(n9);
        }
        return Unit.a;
    }

    private final void O0() {
        Object object = (m0)this.getMViewBinding();
        if (object != null) {
            Object object2 = ((m0)object).E;
            ViewPager2 viewPager2 = ((m0)object).S;
            m m8 = new m(this);
            TabLayoutMediator tabLayoutMediator = new TabLayoutMediator((TabLayout)object2, viewPager2, m8);
            object = ((m0)object).E;
            object2 = new ProfileFragment$b();
            ((TabLayout)object).addOnTabSelectedListener((TabLayout$OnTabSelectedListener)object2);
            tabLayoutMediator.attach();
        }
    }

    private static final void P0(ProfileFragment profileFragment, TabLayout$Tab tabLayout$Tab, int n8) {
        Intrinsics.h(tabLayout$Tab, "tab");
        Object object = profileFragment.requireContext();
        Intrinsics.g(object, "requireContext(...)");
        Object object2 = new TnTextView((Context)object);
        object = R$string.profile_post;
        Object object3 = R$string.profile_like;
        int n9 = 2;
        Integer[] integerArray = new Integer[n9];
        integerArray[0] = object;
        int n10 = 1;
        integerArray[n10] = object3;
        object3 = new int[0];
        int[][] nArrayArray = new int[n9][];
        int[] nArray = new int[]{0x10100A1};
        nArrayArray[0] = nArray;
        nArrayArray[n10] = (int[])object3;
        object = profileFragment.requireContext();
        int n11 = R$color.text_01;
        n10 = androidx.core.content.b.getColor((Context)object, n11);
        object3 = profileFragment.requireContext();
        int n12 = R$color.text_02;
        n11 = androidx.core.content.b.getColor((Context)object3, n12);
        object = new int[]{n10, n11};
        object3 = new ColorStateList(nArrayArray, (int[])object);
        n8 = integerArray[n8];
        ((TnTextView)object2).setTextById(n8);
        ((TextView)object2).setGravity(17);
        ((TextView)object2).setTextSize(16.0f);
        ((TextView)object2).setTextColor((ColorStateList)object3);
        tabLayout$Tab.setCustomView((View)object2);
        TabLayout$TabView tabLayout$TabView = tabLayout$Tab.view;
        object2 = new s(tabLayout$Tab, profileFragment);
        tabLayout$TabView.setOnClickListener((View.OnClickListener)object2);
    }

    private static final void Q0(TabLayout$Tab object, ProfileFragment profileFragment, View view) {
        int n8;
        ((TabLayout$Tab)object).select();
        object = (m0)profileFragment.getMViewBinding();
        if (object != null && (object = ((m0)object).S) != null && (n8 = ((ViewPager2)object).getCurrentItem()) == 0) {
            object = "post";
            profileFragment.f1((String)object);
        } else {
            object = "like";
            profileFragment.f1((String)object);
        }
    }

    private static final Unit R0(m0 object, ProfileFragment object2, UpdateResultEvent object3) {
        String string2 = "it";
        Intrinsics.h(object3, string2);
        boolean bl = ((UpdateResultEvent)object3).getHasUpdate();
        if (bl) {
            object3 = ((m0)object).D;
            int n8 = ((ProfileFragment)object2).j;
            int n9 = 8;
            if (n8 != 0) {
                n8 = 0;
                string2 = null;
            } else {
                n8 = n9;
            }
            ((View)object3).setVisibility(n8);
            object3 = ((m0)object).C;
            n8 = ((ProfileFragment)object2).j ? 1 : 0;
            if (n8 != 0) {
                n8 = 0;
                string2 = null;
            } else {
                n8 = n9;
            }
            ((View)object3).setVisibility(n8);
            object3 = ((m0)object).s;
            n8 = ((ProfileFragment)object2).j ? 1 : 0;
            if (n8 != 0) {
                n8 = 0;
                string2 = null;
            } else {
                n8 = n9;
            }
            ((View)object3).setVisibility(n8);
            object3 = ((m0)object).t;
            n8 = ((ProfileFragment)object2).j ? 1 : 0;
            if (n8 != 0) {
                n8 = 0;
                string2 = null;
            } else {
                n8 = n9;
            }
            ((View)object3).setVisibility(n8);
            object = ((m0)object).O;
            boolean bl2 = ((ProfileFragment)object2).j;
            if (bl2) {
                n9 = 0;
            }
            ((View)object).setVisibility(n9);
        } else {
            object2 = ((m0)object).D;
            Intrinsics.g(object2, "settingRedTips");
            jg.c.g((View)object2);
            object2 = ((m0)object).C;
            Intrinsics.g(object2, "settingBlankRedTips");
            jg.c.g((View)object2);
            object2 = ((m0)object).s;
            Intrinsics.g(object2, "ivUpdate");
            jg.c.g((View)object2);
            object2 = ((m0)object).P;
            Intrinsics.g(object2, "updateRedTips");
            jg.c.g((View)object2);
            object2 = ((m0)object).t;
            object3 = "ivUpdateBlank";
            Intrinsics.g(object2, (String)object3);
            jg.c.g((View)object2);
            object = ((m0)object).O;
            object2 = "updateBlankRedTips";
            Intrinsics.g(object, (String)object2);
            jg.c.g((View)object);
        }
        return Unit.a;
    }

    private static final void S0(ProfileFragment profileFragment, m0 m02, AppBarLayout appBarLayout, int n8) {
        int n9 = appBarLayout != null ? appBarLayout.getTotalScrollRange() : n8;
        float f9 = Math.abs((float)n8 * 1.0f);
        float f10 = n9;
        profileFragment.j1(m02, f9 /= f10);
    }

    private static final void T0(ProfileFragment profileFragment, float f9, boolean n8) {
        if (n8 != 0) {
            float f10 = 0.0f;
            float f11 = f9 - 0.0f;
            n8 = f11 == 0.0f ? 0 : (f11 > 0.0f ? 1 : -1);
            if (n8 > 0) {
                n8 = 0x3DCCCCCD;
                f10 = 0.1f;
                float f12 = f9 - f10;
                float f13 = f12 == 0.0f ? 0 : (f12 < 0.0f ? -1 : 1);
                if (f13 < 0) {
                    ck.h h9 = profileFragment.r;
                    if (h9 == null) {
                        Intrinsics.z("mLoadingDialog");
                        f13 = 0.0f;
                        f9 = 0.0f;
                        h9 = null;
                    }
                    if ((f13 = (float)h9.isShowing()) == false) {
                        long l8 = System.currentTimeMillis();
                        long l9 = profileFragment.i;
                        long l10 = (l8 -= l9) - (l9 = 500L);
                        f13 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
                        if (f13 > 0) {
                            profileFragment.i = l8 = System.currentTimeMillis();
                            profileFragment.C0();
                        }
                    }
                }
            }
        }
    }

    private static final void U0(ActivityResult activityResult) {
        String string2 = "it";
        Intrinsics.h(activityResult, string2);
        int n8 = activityResult.getResultCode();
        int n9 = -1;
        if (n8 == n9) {
            a$a a$a = lg.a.a;
            int n10 = 4;
            String string3 = "loginStatus";
            String string4 = "\u767b\u5f55\u6210\u529f";
            a$a.f(a$a, string3, string4, false, n10, null);
        } else {
            a$a a$a = lg.a.a;
            int n11 = 4;
            String string5 = "loginStatus";
            String string6 = "\u767b\u5f55\u5931\u8d25\u6216\u8005\u53d6\u6d88";
            a$a.f(a$a, string5, string6, false, n11, null);
        }
    }

    private static final void V0(ProfileFragment object, ActivityResult parcelable) {
        Object object2 = "it";
        Intrinsics.h(parcelable, (String)object2);
        int n8 = ((ActivityResult)parcelable).getResultCode();
        int n9 = -1;
        if (n8 == n9 && (parcelable = ((ActivityResult)parcelable).getData()) != null && (object = ((ProfileFragment)object).b) != null) {
            object2 = ((ProfileInfo)object).getMySubject();
            object = ((ProfileInfo)object).getMySubject();
            int n10 = ((Subject)object).getWantToSeeCount();
            String string2 = "want2SeeCount";
            n10 = ((Intent)parcelable).getIntExtra(string2, n10);
            ((Subject)object2).setWantToSeeCount(n10);
        }
    }

    private final boolean W0() {
        return this.j;
    }

    private final boolean X0() {
        int n8;
        Object object = this.getMLoginApi();
        int n9 = 1;
        if (!(object != null && (object = object.i()) != null && (n8 = ((UserInfo)object).getUserType()) == 0 && (n8 = (int)(this.W0() ? 1 : 0)) != 0 || (object = this.b) != null && (n8 = (int)(((ProfileInfo)object).isVisitor() ? 1 : 0)) == n9)) {
            n9 = 0;
        }
        return n9 != 0;
    }

    private static final void Y0(m0 m02) {
        m02.S.setCurrentItem(1);
    }

    private static final ILoginApi Z0() {
        Object[] objectArray = new Object[]{};
        return (ILoginApi)TheRouter.d(ILoginApi.class, objectArray);
    }

    public static /* synthetic */ void a0(TabLayout$Tab tabLayout$Tab, ProfileFragment profileFragment, View view) {
        ProfileFragment.Q0(tabLayout$Tab, profileFragment, view);
    }

    private static final Handler a1() {
        Looper looper = Looper.getMainLooper();
        Handler handler = new Handler(looper);
        return handler;
    }

    public static /* synthetic */ Unit b0(ProfileFragment profileFragment) {
        return ProfileFragment.i1(profileFragment);
    }

    private static final Unit b1(ProfileFragment object) {
        Object object2 = (ProfileEntranceInfo)((ProfileFragment)object).H0().l().f();
        if (object2 != null && (object2 = ((ProfileEntranceInfo)object2).getEntranceInfo()) != null) {
            String string2 = ((EntranceInfo)object2).getJumpUrl();
            int n8 = ((EntranceInfo)object2).getJumpType();
            Object object3 = new StringBuilder();
            ((StringBuilder)object3).append("jumpUrl :");
            ((StringBuilder)object3).append(string2);
            String string3 = ", jumpType:";
            ((StringBuilder)object3).append(string3);
            ((StringBuilder)object3).append(n8);
            if (string2 != null && (n8 = string2.length()) != 0) {
                int n9 = ((EntranceInfo)object2).getJumpType();
                if (n9 == (n8 = 2)) {
                    object2 = TheRouter.c("/web/web").K("url", string2);
                    object = ((Fragment)object).requireContext();
                    object3 = null;
                    Navigator.x((Navigator)object2, (Context)object, null, n8, null);
                } else {
                    zj.b b9 = zj.b.a;
                    object3 = ((Fragment)object).requireContext();
                    object = "requireContext(...)";
                    Intrinsics.g(object3, (String)object);
                    int n10 = 4;
                    string3 = null;
                    zj.b.d(b9, (Context)object3, string2, null, n10, null);
                }
            } else {
                return Unit.a;
            }
        }
        return Unit.a;
    }

    public static /* synthetic */ Unit c0(ProfileFragment profileFragment) {
        return ProfileFragment.b1(profileFragment);
    }

    private final void c1() {
        Navigator navigator = TheRouter.c("/profile/qr_code");
        Context context = this.requireContext();
        Navigator.x(navigator, context, null, 2, null);
    }

    private final boolean checkLogin() {
        boolean bl;
        Object object = this.getLoginApi();
        boolean bl2 = true;
        if (object != null && !(bl = object.a())) {
            androidx.activity.result.b b9 = this.f;
            if (b9 == null) {
                this.h = bl2;
            }
            if (b9 != null) {
                Context context = this.requireContext();
                String string2 = "requireContext(...)";
                Intrinsics.g(context, string2);
                object = object.o(context);
                b9.a(object);
            }
            return false;
        }
        return bl2;
    }

    public static /* synthetic */ Unit d0(ProfileFragment profileFragment, ProfileInfo profileInfo) {
        return ProfileFragment.J0(profileFragment, profileInfo);
    }

    private final void d1() {
        boolean bl = this.isHidden();
        if (bl) {
            return;
        }
        ProfileViewModel profileViewModel = this.H0();
        Object object = this.a;
        object = object != null ? ((UserInfo)object).getUserId() : null;
        profileViewModel.k((String)object);
        bl = this.j;
        if (bl) {
            this.H0().j();
            profileViewModel = this.H0();
            profileViewModel.i();
        }
    }

    public static /* synthetic */ void e0(ProfileFragment profileFragment, m0 m02, AppBarLayout appBarLayout, int n8) {
        ProfileFragment.S0(profileFragment, m02, appBarLayout, n8);
    }

    private final void e1(String object) {
        HashMap<String, Object> hashMap = new HashMap<String, Object>();
        Object object2 = this.a;
        Object object3 = "";
        if (object2 == null || (object2 = ((UserInfo)object2).getUserId()) == null) {
            object2 = object3;
        }
        String string2 = "user_id";
        hashMap.put(string2, object2);
        boolean bl = this.j;
        object2 = bl ? "me" : "others";
        string2 = "user_status";
        hashMap.put(string2, object2);
        hashMap.put("module_name", object);
        object = hj.i.a;
        object2 = this.getLogViewConfig();
        if (object2 != null && (object2 = ((hj.b)object2).f()) != null) {
            object3 = object2;
        }
        ((hj.i)object).p((String)object3, hashMap);
    }

    public static /* synthetic */ CharSequence f0(ProfileFragment profileFragment, UserInfo userInfo) {
        return ProfileFragment.o1(profileFragment, userInfo);
    }

    private final void f1(String object) {
        HashMap<String, String> hashMap = new HashMap<String, String>();
        hashMap.put("page_tab_name", (String)object);
        object = hj.i.a;
        Object object2 = this.getLogViewConfig();
        if (object2 == null || (object2 = ((hj.b)object2).f()) == null) {
            object2 = "";
        }
        ((hj.i)object).p((String)object2, hashMap);
    }

    public static /* synthetic */ Handler g0() {
        return ProfileFragment.a1();
    }

    private final void g1() {
        int n8;
        int n9;
        int n10;
        int n11;
        Object object = (m0)this.getMViewBinding();
        ViewGroup.LayoutParams layoutParams = null;
        if (object != null && (object = ((m0)object).g) != null) {
            object = ((View)object).getLayoutParams();
        } else {
            n11 = 0;
            object = null;
        }
        String string2 = "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams";
        Intrinsics.f(object, string2);
        object = (ConstraintLayout$b)object;
        Object object2 = (m0)this.getMViewBinding();
        if (object2 != null && (object2 = ((m0)object2).N) != null) {
            object2 = ((View)object2).getLayoutParams();
        } else {
            n10 = 0;
            object2 = null;
        }
        Intrinsics.f(object2, string2);
        object2 = (ConstraintLayout$b)object2;
        Object object3 = (m0)this.getMViewBinding();
        if (object3 != null && (object3 = ((m0)object3).J) != null) {
            object3 = ((View)object3).getLayoutParams();
        } else {
            n9 = 0;
            object3 = null;
        }
        Intrinsics.f(object3, string2);
        object3 = (ConstraintLayout$b)object3;
        Object object4 = (m0)this.getMViewBinding();
        object4 = object4 != null && (object4 = ((m0)object4).M) != null ? ((View)object4).getLayoutParams() : null;
        Intrinsics.f(object4, string2);
        object4 = (ConstraintLayout$b)object4;
        ((ConstraintLayout$b)object).v = 0;
        ((ViewGroup.MarginLayoutParams)object).setMarginStart(0);
        ((ViewGroup.MarginLayoutParams)object).topMargin = n8 = dk.a.b(32);
        Object object5 = (m0)this.getMViewBinding();
        if (object5 != null && (object5 = ((m0)object5).g) != null) {
            ((View)object5).setLayoutParams((ViewGroup.LayoutParams)object);
        }
        ((ViewGroup.MarginLayoutParams)object2).topMargin = n11 = dk.a.b(8);
        ((ViewGroup.MarginLayoutParams)object2).setMarginStart(0);
        ((ViewGroup.MarginLayoutParams)object2).setMarginEnd(0);
        ((ViewGroup.MarginLayoutParams)object2).width = -2;
        ((ConstraintLayout$b)object2).i = n11 = -1;
        ((ConstraintLayout$b)object2).k = n11;
        ((ConstraintLayout$b)object2).s = n11;
        ((ConstraintLayout$b)object2).v = n11;
        ((ConstraintLayout$b)object2).O = n11;
        ((ConstraintLayout$b)object2).N = 2;
        ((ConstraintLayout$b)object2).j = n8 = R$id.iv_avatar;
        ((ConstraintLayout$b)object2).t = n8;
        ((ConstraintLayout$b)object2).u = n8 = R$id.tv_gender;
        object5 = (m0)this.getMViewBinding();
        if (object5 != null && (object5 = ((m0)object5).N) != null) {
            ((View)object5).setLayoutParams((ViewGroup.LayoutParams)object2);
        }
        if ((object2 = (m0)this.getMViewBinding()) != null && (object2 = ((m0)object2).N) != null) {
            n8 = dk.a.b(200);
            ((TextView)object2).setMaxWidth(n8);
        }
        ((ViewGroup.MarginLayoutParams)object3).topMargin = 0;
        n10 = dk.a.b(4);
        ((ViewGroup.MarginLayoutParams)object3).setMarginStart(n10);
        ((ConstraintLayout$b)object3).t = n11;
        ((ConstraintLayout$b)object3).j = n11;
        ((ConstraintLayout$b)object3).s = n10 = R$id.tv_user_name;
        ((ConstraintLayout$b)object3).i = n10;
        ((ConstraintLayout$b)object3).v = n8 = R$id.iv_avatar;
        ((ConstraintLayout$b)object3).l = n10;
        object2 = (m0)this.getMViewBinding();
        if (object2 != null && (object2 = ((m0)object2).J) != null) {
            ((View)object2).setLayoutParams((ViewGroup.LayoutParams)object3);
        }
        ((ViewGroup.MarginLayoutParams)object4).setMarginStart(0);
        ((ConstraintLayout$b)object4).s = n11;
        ((ConstraintLayout$b)object4).l = n11;
        ((ConstraintLayout$b)object4).t = n11 = R$id.iv_avatar;
        ((ConstraintLayout$b)object4).v = n11;
        ((ConstraintLayout$b)object4).j = n11 = R$id.tv_user_name;
        object = (m0)this.getMViewBinding();
        if (object != null && (object = ((m0)object).M) != null) {
            ((View)object).setLayoutParams((ViewGroup.LayoutParams)object4);
        }
        if ((object = (m0)this.getMViewBinding()) != null && (object = ((m0)object).w) != null) {
            object = ((View)object).getLayoutParams();
        } else {
            n11 = 0;
            object = null;
        }
        Intrinsics.f(object, string2);
        object = (ConstraintLayout$b)object;
        n10 = 71;
        ((ConstraintLayout$b)object).x = n9 = dk.a.b(n10);
        object3 = (m0)this.getMViewBinding();
        if (object3 != null && (object3 = ((m0)object3).w) != null) {
            ((View)object3).setLayoutParams((ViewGroup.LayoutParams)object);
        }
        if ((object = (m0)this.getMViewBinding()) != null && (object = ((m0)object).Q) != null) {
            layoutParams = ((View)object).getLayoutParams();
        }
        Intrinsics.f(layoutParams, string2);
        layoutParams = layoutParams;
        layoutParams.x = n11 = dk.a.b(n10);
        object = (m0)this.getMViewBinding();
        if (object != null && (object = ((m0)object).Q) != null) {
            ((View)object).setLayoutParams(layoutParams);
        }
        if ((object = (m0)this.getMViewBinding()) != null && (object = ((m0)object).x) != null) {
            ((MyRoomView)object).resetUserUi();
        }
        if ((object = (m0)this.getMViewBinding()) != null && (object = ((m0)object).z) != null) {
            ((MyRoomView)object).resetUserUi();
        }
    }

    private final ILoginApi getLoginApi() {
        return (ILoginApi)this.e.getValue();
    }

    private final Handler getMHandler() {
        return (Handler)this.n.getValue();
    }

    private final ILoginApi getMLoginApi() {
        return (ILoginApi)this.k.getValue();
    }

    public static /* synthetic */ ILoginApi h0() {
        return ProfileFragment.mLoginApi_delegate$lambda$1();
    }

    private final void h1(int n8, CoverUrl coverUrl, CoverUrl coverUrl2, CoverUrl coverUrl3, CoverUrl coverUrl4) {
        MyRoomView myRoomView;
        m0 m02 = (m0)this.getMViewBinding();
        if (m02 != null && (myRoomView = m02.z) != null) {
            boolean bl = this.W0();
            Integer n9 = n8;
            q q8 = new q(this);
            int n10 = 3;
            myRoomView.showCollectionData(n10, bl, n9, coverUrl, coverUrl2, coverUrl3, coverUrl4, q8);
        }
    }

    public static /* synthetic */ Unit i0(ProfileFragment profileFragment, Integer n8) {
        return ProfileFragment.N0(profileFragment, n8);
    }

    private static final Unit i1(ProfileFragment object) {
        Object object2 = ((ProfileFragment)object).b;
        if (object2 != null) {
            ((ProfileFragment)object).e1("want_to_see");
            Object object3 = ((Fragment)object).requireContext();
            Class<ProfileSeeActivity> clazz = ProfileSeeActivity.class;
            Intent intent = new Intent((Context)object3, clazz);
            object2 = ((ProfileInfo)object2).getUserInfo().getUserId();
            object3 = "userId";
            intent.putExtra((String)object3, (String)object2);
            object = ((ProfileFragment)object).g;
            if (object != null) {
                ((androidx.activity.result.b)object).a(intent);
            }
        }
        return Unit.a;
    }

    public static /* synthetic */ Unit j0(ProfileFragment profileFragment, ProfileEntranceInfo profileEntranceInfo) {
        return ProfileFragment.M0(profileFragment, profileEntranceInfo);
    }

    /*
     * WARNING - void declaration
     */
    private final void j1(m0 object, float f9) {
        void var3_9;
        Object object2;
        DecelerateInterpolator decelerateInterpolator;
        float f10;
        int n8;
        boolean n9 = this.isAdded();
        if (!n9) {
            return;
        }
        int n10 = 1045220557;
        float f11 = 0.2f;
        float f12 = f9 == f11 ? 0 : (f9 < f11 ? -1 : 1);
        int n11 = 1065353216;
        float f13 = 1.0f;
        boolean bl = false;
        if (f12 < 0) {
            n8 = 0;
            f9 = 0.0f;
        } else {
            f10 = 0.4f;
            float f14 = f9 - f10;
            f12 = f14 == 0.0f ? 0 : (f14 < 0.0f ? -1 : 1);
            if (f12 < 0) {
                decelerateInterpolator = this.s;
                f9 -= f11;
                int n12 = 0x40A00000;
                f11 = 5.0f;
                f9 *= f11;
                f9 = decelerateInterpolator.getInterpolation(f9);
            } else {
                n8 = n11;
                f9 = f13;
            }
        }
        float f15 = f9 == f13 ? 0 : (f9 < f13 ? -1 : 1);
        f12 = 0.0f;
        f10 = 0.0f;
        decelerateInterpolator = null;
        n11 = 1;
        f13 = Float.MIN_VALUE;
        if (f15 == false) {
            int n13 = n11;
            f11 = f13;
        } else {
            boolean bl2 = false;
            object2 = null;
            f11 = 0.0f;
        }
        this.B0((boolean)var3_9);
        boolean bl3 = this.W0();
        String string2 = "ivMoreBlank";
        String string3 = "ivMore";
        if (bl3) {
            int n14;
            object2 = ((m0)object).p;
            String string4 = "ivSetting";
            Intrinsics.g(object2, string4);
            float f16 = (float)n11 - f9;
            this.A0((View)object2, f16);
            object2 = ((m0)object).q;
            String string5 = "ivSettingBlank";
            Intrinsics.g(object2, string5);
            this.A0((View)object2, f9);
            object2 = UpdateManager.f.a();
            boolean bl4 = ((UpdateManager)object2).g();
            if (bl4) {
                object2 = ((m0)object).D;
                Intrinsics.g(object2, "settingRedTips");
                this.A0((View)object2, f16);
                object2 = ((m0)object).C;
                Intrinsics.g(object2, "settingBlankRedTips");
                this.A0((View)object2, f9);
                object2 = ((m0)object).s;
                Intrinsics.g(object2, "ivUpdate");
                this.A0((View)object2, f16);
                object2 = ((m0)object).P;
                Intrinsics.g(object2, "updateRedTips");
                this.A0((View)object2, f16);
                object2 = ((m0)object).t;
                Intrinsics.g(object2, "ivUpdateBlank");
                this.A0((View)object2, f9);
                object2 = ((m0)object).O;
                string5 = "updateBlankRedTips";
                Intrinsics.g(object2, string5);
                this.A0((View)object2, f9);
            }
            object2 = ((m0)object).l;
            Intrinsics.g(object2, "ivNotice");
            this.A0((View)object2, f16);
            object2 = ((m0)object).W;
            Intrinsics.g(object2, "viewRed");
            this.A0((View)object2, f16);
            object2 = ((m0)object).n;
            Intrinsics.g(object2, "ivQrCode");
            this.A0((View)object2, f16);
            object2 = ((m0)object).m;
            Intrinsics.g(object2, "ivNoticeBlank");
            this.A0((View)object2, f9);
            object2 = ((m0)object).X;
            Intrinsics.g(object2, "viewRedBlank");
            this.A0((View)object2, f9);
            object2 = ((m0)object).o;
            string5 = "ivQrCodeBlank";
            Intrinsics.g(object2, string5);
            this.A0((View)object2, f9);
            object2 = (m0)this.getMViewBinding();
            if (object2 != null && (object2 = ((m0)object2).W) != null && (n14 = ((View)object2).getVisibility()) == 0) {
                object2 = (m0)this.getMViewBinding();
                if (object2 != null && (object2 = ((m0)object2).W) != null) {
                    this.A0((View)object2, f16);
                }
                if ((object2 = (m0)this.getMViewBinding()) != null && (object2 = ((m0)object2).X) != null) {
                    this.A0((View)object2, f9);
                }
            }
            object2 = ((m0)object).j;
            Intrinsics.g(object2, string3);
            jg.c.g((View)object2);
            object2 = ((m0)object).k;
            Intrinsics.g(object2, string2);
            jg.c.g((View)object2);
        } else {
            object2 = ((m0)object).j;
            Intrinsics.g(object2, string3);
            float f17 = (float)n11 - f9;
            this.A0((View)object2, f17);
            object2 = ((m0)object).k;
            Intrinsics.g(object2, string2);
            this.A0((View)object2, f9);
            object2 = ((m0)object).f.b();
            string2 = "getRoot(...)";
            Intrinsics.g(object2, string2);
            jg.c.g((View)object2);
        }
        object2 = this.getActivity();
        boolean bl5 = object2 instanceof ProfileActivity;
        if (bl5) {
            object2 = ((m0)object).h;
            string2 = "ivBack";
            Intrinsics.g(object2, string2);
            jg.c.k((View)object2);
            object2 = ((m0)object).i;
            string3 = "ivBackBlack";
            Intrinsics.g(object2, string3);
            jg.c.k((View)object2);
            object2 = ((m0)object).h;
            Intrinsics.g(object2, string2);
            float f18 = (float)n11 - f9;
            this.A0((View)object2, f18);
            object2 = ((m0)object).i;
            Intrinsics.g(object2, string3);
            this.A0((View)object2, f9);
        } else {
            object2 = ((m0)object).h;
            int n15 = 8;
            float f19 = 1.1E-44f;
            ((View)object2).setVisibility(n15);
            object2 = ((m0)object).i;
            ((View)object2).setVisibility(n15);
        }
        object2 = ((m0)object).F;
        float f20 = f9 - 0.0f;
        float f21 = f20 == 0.0f ? 0 : (f20 < 0.0f ? -1 : 1);
        if (f21 == false) {
            f12 = n11;
            f10 = f13;
        }
        f12 = f12 ^ n11;
        ((NoTouchToolBar)object2).setIntercept((boolean)f12);
        object2 = ((m0)object).r;
        Intrinsics.g(object2, "ivTitleAvatar");
        this.A0((View)object2, f9);
        object2 = ((m0)object).L;
        Intrinsics.g(object2, "tvTitleUserName");
        this.A0((View)object2, f9);
        object = ((m0)object).F;
        object2 = this.requireContext();
        f12 = R$color.bg_01;
        int n16 = androidx.core.content.b.getColor((Context)object2, (int)f12);
        n8 = this.z0(n16, f9);
        ((View)object).setBackgroundColor(n8);
    }

    public static /* synthetic */ void k0(m0 m02) {
        ProfileFragment.Y0(m02);
    }

    private final void k1(ProfileInfo profileInfo) {
        Object object;
        int n8;
        Object object2;
        int n9;
        Object object3;
        ProfileFragment profileFragment = this;
        Object object4 = profileInfo;
        int n10 = 2;
        int n11 = 3;
        Object object5 = this.getLogViewConfig();
        int n12 = 1;
        if (object5 != null) {
            ((hj.b)object5).k(n12 != 0);
        }
        profileFragment.b = object4;
        object5 = profileInfo.getUserInfo();
        profileFragment.m1((UserInfo)object5);
        object5 = (m0)this.getMViewBinding();
        Object object6 = null;
        if (object5 != null && (object3 = ((m0)object5).x) != null) {
            n9 = this.W0();
            object5 = profileInfo.getMyGroup();
            object2 = object5 != null ? (object5 = ((Group)object5).getCount()) : null;
            String string2 = ((ProfileInfo)object4).getMyGroupIconByIndex(0);
            String string3 = ((ProfileInfo)object4).getMyGroupIconByIndex(n12);
            String string4 = ((ProfileInfo)object4).getMyGroupIconByIndex(n10);
            String string5 = ((ProfileInfo)object4).getMyGroupIconByIndex(n11);
            object5 = new l(profileFragment);
            n8 = 1;
            ((MyRoomView)object3).showMyRoomData(n8, n9 != 0, (Integer)object2, string2, string3, string4, string5, (Function1)object5);
        }
        int n13 = 4;
        object5 = new CoverUrl[n13];
        object5[0] = null;
        object5[n12] = null;
        object5[n10] = null;
        object5[n11] = null;
        object6 = CollectionsKt.h((Object[])object5);
        object5 = profileInfo.getMySubject().getWantSubjects();
        if (object5 != null) {
            object3 = ((Iterable)object5).iterator();
            n13 = 0;
            object5 = null;
            while ((n8 = object3.hasNext()) != 0) {
                object = object3.next();
                n9 = n13 + 1;
                if (n13 < 0) {
                    CollectionsKt.u();
                }
                object = (CoverUrl)object;
                object2 = Result.Companion;
                ((ArrayList)object6).set(n13, object);
                object5 = Unit.a;
                try {
                    Result.constructor-impl(object5);
                }
                catch (Throwable throwable) {
                    object = Result.Companion;
                    object5 = ResultKt.a(throwable);
                    Result.constructor-impl(object5);
                }
                n13 = n9;
            }
        }
        object5 = profileInfo.getMySubject();
        n13 = ((Subject)object5).getWantToSeeCount();
        object3 = object4 = ((ArrayList)object6).get(0);
        object3 = (CoverUrl)object4;
        Object object7 = object4 = ((ArrayList)object6).get(n12);
        object7 = (CoverUrl)object4;
        object4 = ((ArrayList)object6).get(n10);
        object = object4;
        object = (CoverUrl)object4;
        object6 = object4 = ((ArrayList)object6).get(n11);
        object6 = (CoverUrl)object4;
        object4 = this;
        Object object8 = object7;
        object7 = object;
        this.h1(n13, (CoverUrl)object3, (CoverUrl)object8, (CoverUrl)object, (CoverUrl)object6);
        n13 = this.W0() ? 1 : 0;
        if (n13 != 0 && (object5 = profileFragment.d) != null) {
            ((f)object5).d();
        }
        this.D0();
    }

    public static /* synthetic */ void l0(ProfileFragment profileFragment, TabLayout$Tab tabLayout$Tab, int n8) {
        ProfileFragment.P0(profileFragment, tabLayout$Tab, n8);
    }

    private static final Unit l1(ProfileFragment object, int n8) {
        int n9 = 4;
        int n10 = 2;
        if (n8 != n9) {
            n9 = 5;
            if (n8 == n9 && (n8 = (int)(((ProfileFragment)object).W0() ? 1 : 0)) != 0) {
                ((ProfileFragment)object).e1("addroom");
                Navigator navigator = TheRouter.c("/room/home");
                object = ((Fragment)object).requireContext();
                Navigator.x(navigator, (Context)object, null, n10, null);
            }
        } else {
            Object object2 = "myrooms";
            ((ProfileFragment)object).e1((String)object2);
            n8 = ((ProfileFragment)object).W0() ? 1 : 0;
            if (n8 != 0) {
                object2 = TheRouter.c("/room/list");
                object = ((Fragment)object).requireContext();
                Navigator.x((Navigator)object2, (Context)object, null, n10, null);
            } else {
                object2 = TheRouter.c("/room/others_list");
                Object object3 = ((ProfileFragment)object).a;
                if (object3 != null) {
                    object3 = ((UserInfo)object3).getUserId();
                } else {
                    n9 = 0;
                    object3 = null;
                }
                String string2 = "user_id";
                object2 = ((Navigator)object2).K(string2, (String)object3);
                object = ((Fragment)object).requireContext();
                Navigator.x((Navigator)object2, (Context)object, null, n10, null);
            }
        }
        return Unit.a;
    }

    public static /* synthetic */ void m0(ActivityResult activityResult) {
        ProfileFragment.U0(activityResult);
    }

    /*
     * Enabled aggressive block sorting
     */
    private final void m1(UserInfo object) {
        Object object2;
        Object object3;
        if (object == null) {
            return;
        }
        Object object4 = this.getLogViewConfig();
        Object object5 = "";
        if (object4 != null && (object4 = ((hj.b)object4).g()) != null) {
            object3 = ((UserInfo)object).getUserId();
            if (object3 == null) {
                object3 = object5;
            }
            object2 = "user_id";
            ((HashMap)object4).put(object2, object3);
            boolean bl = this.j;
            object3 = bl ? "me" : "others";
            object2 = "user_status";
            ((HashMap)object4).put(object2, object3);
        }
        if ((object4 = (m0)this.getMViewBinding()) != null) {
            float f9;
            int n8;
            object3 = ((m0)object4).c;
            object2 = this.requireContext();
            int n9 = R$color.cl31_30_p;
            object2 = androidx.core.content.b.getDrawable((Context)object2, n9);
            ((View)object3).setForeground((Drawable)object2);
            object3 = ((m0)object4).c.getLayoutParams();
            Intrinsics.f(object3, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            object3 = (FrameLayout.LayoutParams)object3;
            object2 = ((m0)object4).Q.getLayoutParams();
            Object object6 = "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams";
            Intrinsics.f(object2, (String)object6);
            object2 = (ConstraintLayout$b)object2;
            int n10 = this.X0();
            Object object7 = "ivTitleAvatar";
            Object object8 = "ivAvatar";
            String string2 = "getContext(...)";
            int n11 = 8;
            float f10 = 1.1E-44f;
            if (n10 != 0) {
                ((m0)object4).K.setVisibility(0);
                ((m0)object4).J.setVisibility(n11);
                ((m0)object4).I.setVisibility(n11);
                object6 = ej.f.a;
                Object object9 = ((m0)object4).g.getContext();
                Intrinsics.g(object9, string2);
                object9 = ((f$a)object6).m((Context)object9);
                Object object10 = ((UserInfo)object).getAvatar();
                if (object10 == null) {
                    object10 = object5;
                }
                object9 = ((f$b)object9).g((String)object10);
                int n12 = R$mipmap.profile_visitor_avatar;
                object9 = ((f$b)object9).i(n12);
                object10 = ((m0)object4).g;
                Intrinsics.g(object10, (String)object8);
                ((f$b)object9).d((ImageView)object10);
                object9 = ((m0)object4).r.getContext();
                Intrinsics.g(object9, string2);
                object6 = ((f$a)object6).m((Context)object9);
                object9 = ((UserInfo)object).getAvatar();
                if (object9 != null) {
                    object5 = object9;
                }
                object5 = ((f$b)object6).g((String)object5);
                n9 = R$mipmap.profile_visitor_avatar;
                object5 = ((f$b)object5).i(n9);
                object6 = ((m0)object4).r;
                Intrinsics.g(object6, (String)object7);
                ((f$b)object5).d((ImageView)object6);
                n8 = this.W0();
                if (n8 != 0) {
                    n8 = 0x43300000;
                    f9 = 176.0f;
                } else {
                    n8 = 1127809024;
                    f9 = 185.0f;
                }
                n8 = com.blankj.utilcode.util.a0.a(f9);
                n9 = com.blankj.utilcode.util.d.c();
                ((FrameLayout.LayoutParams)object3).height = n8 += n9;
                f9 = 106.0f;
                n8 = com.blankj.utilcode.util.a0.a(f9);
                n9 = com.blankj.utilcode.util.d.c();
                ((ViewGroup.MarginLayoutParams)object2).height = n8 += n9;
                object5 = ((m0)object4).K;
                ((ConstraintLayout$b)object2).j = n8 = ((View)object5).getId();
            } else {
                Object object11;
                ((m0)object4).K.setVisibility(n11);
                Object object12 = ((m0)object4).I;
                int n13 = this.W0();
                if (n13 != 0) {
                    n13 = 0;
                    object11 = null;
                } else {
                    n13 = n11;
                }
                ((View)object12).setVisibility(n13);
                object12 = ej.f.a;
                object11 = ((m0)object4).g.getContext();
                Intrinsics.g(object11, string2);
                object11 = ((f$a)object12).m((Context)object11);
                Object object13 = ((UserInfo)object).getAvatar();
                object11 = ((f$b)object11).g((String)object13);
                int n14 = com.tn.lib.widget.R$mipmap.profile_default_avatar;
                object11 = ((f$b)object11).i(n14);
                object13 = ((m0)object4).g;
                Intrinsics.g(object13, (String)object8);
                ((f$b)object11).d((ImageView)object13);
                object8 = ((m0)object4).r.getContext();
                Intrinsics.g(object8, string2);
                object12 = ((f$a)object12).m((Context)object8);
                object8 = ((UserInfo)object).getAvatar();
                object12 = ((f$b)object12).g((String)object8);
                int n15 = com.tn.lib.widget.R$mipmap.profile_default_avatar;
                object12 = ((f$b)object12).i(n15);
                object8 = ((m0)object4).r;
                Intrinsics.g(object8, (String)object7);
                ((f$b)object12).d((ImageView)object8);
                n10 = ((UserInfo)object).getGender();
                if (n10 == 0) {
                    n10 = 0;
                    object12 = null;
                } else {
                    int n16;
                    n10 = ((UserInfo)object).getGender();
                    n10 = n10 == (n16 = 1) ? R$mipmap.profile_man : R$mipmap.profile_female;
                }
                object7 = ((m0)object4).J;
                ((AppCompatTextView)object7).setCompoundDrawablesWithIntrinsicBounds(n10, 0, 0, 0);
                n10 = ((UserInfo)object).getAge();
                if (n10 <= 0) {
                    object12 = ((m0)object4).J;
                    ((TnTextView)object12).setTextWithString((CharSequence)object5);
                } else {
                    n8 = ((UserInfo)object).getGender();
                    if (n8 == 0) {
                        object5 = ((m0)object4).J;
                        object12 = new o(this, (UserInfo)object);
                        ((TnTextView)object5).setTextAction((Function0)object12);
                    } else {
                        object5 = ((m0)object4).J;
                        n10 = ((UserInfo)object).getAge();
                        object12 = String.valueOf(n10);
                        ((TnTextView)object5).setTextWithString((CharSequence)object12);
                    }
                }
                n8 = ((UserInfo)object).getGender();
                if (n8 == 0 && (n8 = ((UserInfo)object).getAge()) <= 0) {
                    object5 = ((m0)object4).J;
                    n8 = ((View)object5).getVisibility();
                    if (n8 != n11) {
                        ((m0)object4).J.setVisibility(n11);
                        object5 = ((m0)object4).I.getLayoutParams();
                        Intrinsics.f(object5, (String)object6);
                        object5 = (ConstraintLayout$b)object5;
                        float f11 = 16.0f;
                        n9 = com.blankj.utilcode.util.a0.a(f11);
                        ((ViewGroup.MarginLayoutParams)object5).setMarginStart(n9);
                        object6 = ((m0)object4).I;
                        ((View)object6).setLayoutParams((ViewGroup.LayoutParams)object5);
                    }
                } else {
                    object5 = ((m0)object4).J;
                    n8 = ((View)object5).getVisibility();
                    if (n8 != 0) {
                        ((m0)object4).J.setVisibility(0);
                        object5 = ((m0)object4).I.getLayoutParams();
                        Intrinsics.f(object5, (String)object6);
                        object5 = (ConstraintLayout$b)object5;
                        float f12 = 8.0f;
                        n9 = com.blankj.utilcode.util.a0.a(f12);
                        ((ViewGroup.MarginLayoutParams)object5).setMarginStart(n9);
                        object6 = ((m0)object4).I;
                        ((View)object6).setLayoutParams((ViewGroup.LayoutParams)object5);
                    }
                }
                if ((n8 = (int)(this.W0() ? 1 : 0)) != 0) {
                    n8 = 1125908480;
                    f9 = 156.0f;
                } else {
                    n8 = 1127153664;
                    f9 = 175.0f;
                }
                n8 = com.blankj.utilcode.util.a0.a(f9);
                n9 = com.blankj.utilcode.util.d.c();
                ((FrameLayout.LayoutParams)object3).height = n8 += n9;
                object5 = ((m0)object4).J;
                n8 = ((View)object5).getVisibility();
                object5 = n8 == 0 ? ((m0)object4).J : ((m0)object4).I;
                n8 = ((View)object5).getId();
                ((ConstraintLayout$b)object2).j = n8;
            }
            ((m0)object4).c.setLayoutParams((ViewGroup.LayoutParams)object3);
            ((m0)object4).Q.setLayoutParams((ViewGroup.LayoutParams)object2);
            object5 = ((m0)object4).L;
            object3 = ((UserInfo)object).getNickname();
            ((TextView)object5).setText((CharSequence)object3);
            object5 = androidx.core.text.a.c();
            object3 = ((UserInfo)object).getNickname();
            object2 = androidx.core.text.u.a;
            object5 = ((androidx.core.text.a)object5).m((String)object3, (androidx.core.text.t)object2);
            ((m0)object4).N.setText((CharSequence)object5);
            object5 = ((m0)object4).M;
            object3 = new p(this, (UserInfo)object);
            ((TnTextView)object5).setTextAction((Function0)object3);
            object = ((m0)object4).p;
            n8 = this.W0() ? 1 : 0;
            if (n8 != 0) {
                n8 = 0;
                object5 = null;
                f9 = 0.0f;
            } else {
                n8 = n11;
                f9 = f10;
            }
            ((View)object).setVisibility(n8);
            object = UpdateManager.f.a();
            boolean bl = ((UpdateManager)object).g();
            if (bl) {
                object = ((m0)object4).D;
                n8 = this.W0() ? 1 : 0;
                if (n8 != 0) {
                    n8 = 0;
                    object5 = null;
                    f9 = 0.0f;
                } else {
                    n8 = n11;
                    f9 = f10;
                }
                ((View)object).setVisibility(n8);
                object = ((m0)object4).C;
                n8 = this.W0() ? 1 : 0;
                if (n8 != 0) {
                    n8 = 0;
                    object5 = null;
                    f9 = 0.0f;
                } else {
                    n8 = n11;
                    f9 = f10;
                }
                ((View)object).setVisibility(n8);
                object = ((m0)object4).s;
                n8 = this.W0() ? 1 : 0;
                if (n8 != 0) {
                    n8 = 0;
                    object5 = null;
                    f9 = 0.0f;
                } else {
                    n8 = n11;
                    f9 = f10;
                }
                ((View)object).setVisibility(n8);
                object = ((m0)object4).P;
                n8 = this.W0() ? 1 : 0;
                if (n8 != 0) {
                    n8 = 0;
                    object5 = null;
                    f9 = 0.0f;
                } else {
                    n8 = n11;
                    f9 = f10;
                }
                ((View)object).setVisibility(n8);
                object = ((m0)object4).t;
                n8 = this.W0() ? 1 : 0;
                if (n8 != 0) {
                    n8 = 0;
                    object5 = null;
                    f9 = 0.0f;
                } else {
                    n8 = n11;
                    f9 = f10;
                }
                ((View)object).setVisibility(n8);
                object = ((m0)object4).O;
                boolean bl2 = this.W0();
                if (bl2) {
                    n11 = 0;
                    f10 = 0.0f;
                }
                ((View)object).setVisibility(n11);
            }
        }
    }

    private static final ILoginApi mLoginApi_delegate$lambda$1() {
        Object[] objectArray = new Object[]{};
        return (ILoginApi)TheRouter.d(ILoginApi.class, objectArray);
    }

    public static /* synthetic */ void n0(ProfileFragment profileFragment, float f9, boolean bl) {
        ProfileFragment.T0(profileFragment, f9, bl);
    }

    private static final CharSequence n1(ProfileFragment object, UserInfo objectArray) {
        int n8 = R$string.years_old;
        object = ((Fragment)object).getString(n8);
        Intrinsics.g(object, "getString(...)");
        objectArray = objectArray.getAge();
        n8 = 1;
        Object[] objectArray2 = new Object[n8];
        objectArray2[0] = objectArray;
        objectArray = Arrays.copyOf(objectArray2, n8);
        object = String.format((String)object, objectArray);
        Intrinsics.g(object, "format(...)");
        return object;
    }

    public static /* synthetic */ CharSequence o0(ProfileFragment profileFragment) {
        return ProfileFragment.E0(profileFragment);
    }

    private static final CharSequence o1(ProfileFragment profileFragment, UserInfo object) {
        int n8 = R$string.profile_one_room_id;
        object = ((UserInfo)object).getUsername();
        Object[] objectArray = new Object[]{object};
        return profileFragment.getString(n8, objectArray);
    }

    public static /* synthetic */ Unit p0(m0 m02, ProfileFragment profileFragment, UpdateResultEvent updateResultEvent) {
        return ProfileFragment.R0(m02, profileFragment, updateResultEvent);
    }

    public static /* synthetic */ CharSequence q0(ProfileFragment profileFragment, UserInfo userInfo) {
        return ProfileFragment.n1(profileFragment, userInfo);
    }

    public static /* synthetic */ Unit r0(ProfileFragment profileFragment, Pair pair) {
        return ProfileFragment.K0(profileFragment, pair);
    }

    private final void refresh() {
        int n8;
        this.d1();
        Object object = (m0)this.getMViewBinding();
        if (object != null && (object = ((m0)object).S) != null && (object = ((ViewPager2)object).getAdapter()) != null && (n8 = object instanceof b) != 0) {
            object = (b)object;
            n8 = this.l;
            ((b)object).h(n8);
        }
        if ((object = (m0)this.getMViewBinding()) != null && (object = ((m0)object).S) != null) {
            n8 = this.l;
            ((ViewPager2)object).setCurrentItem(n8);
        }
    }

    public static /* synthetic */ Unit s0(ProfileFragment profileFragment) {
        return ProfileFragment.L0(profileFragment);
    }

    public static /* synthetic */ ILoginApi t0() {
        return ProfileFragment.Z0();
    }

    public static /* synthetic */ void u0(ProfileFragment profileFragment, ActivityResult activityResult) {
        ProfileFragment.V0(profileFragment, activityResult);
    }

    public static /* synthetic */ Unit v0(ProfileFragment profileFragment, int n8) {
        return ProfileFragment.l1(profileFragment, n8);
    }

    public static final /* synthetic */ ProfileInfo w0(ProfileFragment profileFragment) {
        return profileFragment.b;
    }

    public static final /* synthetic */ void x0(ProfileFragment profileFragment) {
        profileFragment.d1();
    }

    public static final /* synthetic */ void y0(ProfileFragment profileFragment, int n8) {
        profileFragment.l = n8;
    }

    private final int z0(int n8, float f9) {
        int n9 = Color.red(n8);
        int n10 = Color.green(n8);
        int n11 = Color.blue(n8);
        return Color.argb((int)((float)Color.alpha(n8) * f9), n9, n10, n11);
    }

    public final void B0(boolean bl) {
        ak.x x8;
        ImmersionBar immersionBar = ImmersionBar.with(this);
        boolean bl2 = false;
        if (bl && !(bl = (x8 = ak.x.a).a())) {
            bl2 = true;
        }
        immersionBar.statusBarDarkFont(bl2).init();
    }

    public m0 I0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = m0.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public void initData(View object, Bundle object2) {
        Object object3 = "view";
        Intrinsics.h(object, (String)object3);
        super.initData((View)object, (Bundle)object2);
        boolean bl = this.W0();
        if (bl && (object = this.getMLoginApi()) != null) {
            object.g(this);
        }
        object = this.H0();
        object2 = ((ProfileViewModel)object).p();
        object3 = this.getViewLifecycleOwner();
        Object object4 = new v(this);
        ProfileFragment$e profileFragment$e = new ProfileFragment$e((Function1)object4);
        ((LiveData)object2).j((androidx.lifecycle.u)object3, profileFragment$e);
        object2 = ((ProfileViewModel)object).m();
        object3 = this.getViewLifecycleOwner();
        object4 = new w(this);
        profileFragment$e = new ProfileFragment$e((Function1)object4);
        ((LiveData)object2).j((androidx.lifecycle.u)object3, profileFragment$e);
        object = ((ProfileViewModel)object).l();
        object2 = this.getViewLifecycleOwner();
        object3 = new x(this);
        object4 = new ProfileFragment$e((Function1)object3);
        ((LiveData)object).j((androidx.lifecycle.u)object2, (c0)object4);
        object = this.a;
        this.m1((UserInfo)object);
        object = this.getActivity();
        if (object != null) {
            object2 = new v0((y0)object);
            this.d = object = (f)((v0)object2).a(f.class);
            if (object != null && (object = ((f)object).h()) != null) {
                object2 = this.getViewLifecycleOwner();
                object3 = new y(this);
                object4 = new ProfileFragment$e((Function1)object3);
                ((LiveData)object).j((androidx.lifecycle.u)object2, (c0)object4);
            }
        }
        if (bl = this.W0()) {
            object = this.H0();
            ((ProfileViewModel)object).j();
        }
    }

    public void initView(View object, Bundle object2) {
        boolean bl;
        int n8;
        Intrinsics.h(object, "view");
        this.G0();
        object2 = this.requireContext();
        String string2 = "requireContext(...)";
        Intrinsics.g(object2, string2);
        object = new ck.h((Context)object2);
        this.r = object;
        object = new j();
        object2 = new b0();
        this.f = object = this.registerForActivityResult((f.a)object, (androidx.activity.result.a)object2);
        object = new j();
        object2 = new h(this);
        this.g = object = this.registerForActivityResult((f.a)object, (androidx.activity.result.a)object2);
        object = (m0)this.getMViewBinding();
        int n9 = 0;
        object2 = null;
        int n10 = 8;
        if (object != null) {
            Object object3 = ((m0)object).b;
            Class<FlowEventBus> clazz = new Class<FlowEventBus>(this, (m0)object);
            ((AppBarLayout)object3).addOnOffsetChangedListener((AppBarLayout$g)((Object)clazz));
            n8 = 0;
            this.j1((m0)object, 0.0f);
            object3 = ((m0)object).p;
            int n11 = this.j;
            if (n11 != 0) {
                n11 = 0;
                clazz = null;
            } else {
                n11 = n10;
            }
            ((View)object3).setVisibility(n11);
            object3 = UpdateManager.f.a();
            n8 = ((UpdateManager)object3).g() ? 1 : 0;
            if (n8 != 0) {
                object3 = ((m0)object).D;
                n11 = this.j ? 1 : 0;
                if (n11 != 0) {
                    n11 = 0;
                    clazz = null;
                } else {
                    n11 = n10;
                }
                ((View)object3).setVisibility(n11);
                object3 = ((m0)object).s;
                n11 = this.j ? 1 : 0;
                if (n11 != 0) {
                    n11 = 0;
                    clazz = null;
                } else {
                    n11 = n10;
                }
                ((View)object3).setVisibility(n11);
                object3 = ((m0)object).P;
                n11 = this.j ? 1 : 0;
                if (n11 != 0) {
                    n11 = 0;
                    clazz = null;
                } else {
                    n11 = n10;
                }
                ((View)object3).setVisibility(n11);
                object3 = ((m0)object).t;
                n11 = this.j ? 1 : 0;
                if (n11 != 0) {
                    n11 = 0;
                    clazz = null;
                } else {
                    n11 = n10;
                }
                ((View)object3).setVisibility(n11);
                object3 = ((m0)object).O;
                n11 = this.j ? 1 : 0;
                if (n11 != 0) {
                    n11 = 0;
                    clazz = null;
                } else {
                    n11 = n10;
                }
                ((View)object3).setVisibility(n11);
            }
            object3 = ((m0)object).b.getLayoutParams();
            clazz = "null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams";
            Intrinsics.f(object3, (String)((Object)clazz));
            object3 = ((CoordinatorLayout$f)object3).f();
            n11 = object3 instanceof FixAppBarLayoutBehavior;
            if (n11 != 0) {
                object3 = (FixAppBarLayoutBehavior)object3;
                clazz = new Class<FlowEventBus>(this);
                ((FixAppBarLayoutBehavior)object3).S0((FixAppBarLayoutBehavior$d)((Object)clazz));
            }
            k k8 = new k((m0)object, this);
            object3 = AppScopeVMlProvider.INSTANCE;
            clazz = FlowEventBus.class;
            Object object4 = object3 = ((AppScopeVMlProvider)object3).getApplicationScopeViewModel(clazz);
            object4 = (FlowEventBus)object3;
            String string3 = UpdateResultEvent.class.getName();
            Intrinsics.g(string3, "getName(...)");
            Lifecycle$State lifecycle$State = Lifecycle$State.CREATED;
            a2 a22 = kotlinx.coroutines.y0.c().d();
            ((FlowEventBus)object4).observeEvent(this, string3, lifecycle$State, a22, false, k8);
            ((m0)object).p.setOnClickListener(this);
            ((m0)object).q.setOnClickListener(this);
            ((m0)object).s.setOnClickListener(this);
            ((m0)object).t.setOnClickListener(this);
            ((m0)object).j.setOnClickListener(this);
            ((m0)object).k.setOnClickListener(this);
            ((m0)object).l.setOnClickListener(this);
            ((m0)object).m.setOnClickListener(this);
            ((m0)object).K.setOnClickListener(this);
            ((m0)object).I.setOnClickListener(this);
            ((m0)object).g.setOnClickListener(this);
            ((m0)object).h.setOnClickListener(this);
            ((m0)object).i.setOnClickListener(this);
            object3 = ((m0)object).n;
            ((View)object3).setOnClickListener(this);
            object = ((m0)object).f.c;
            ((View)object).setOnClickListener(this);
        }
        if ((object = (m0)this.getMViewBinding()) != null && (object = ((m0)object).x) != null) {
            n8 = R$string.profile_my_room;
            ((MyRoomView)object).setTitle(n8);
        }
        if ((object = (m0)this.getMViewBinding()) != null && (object = ((m0)object).y) != null) {
            n8 = R$string.profile_my_downloads;
            ((MyRoomView)object).setTitle(n8);
        }
        if (!(bl = this.W0())) {
            object = (m0)this.getMViewBinding();
            if (object != null && (object = ((m0)object).T) != null) {
                ((View)object).setVisibility(n10);
            }
            if ((object = (m0)this.getMViewBinding()) != null && (object = ((m0)object).y) != null) {
                ((View)object).setVisibility(n10);
            }
            if ((object = (m0)this.getMViewBinding()) != null && (object = ((m0)object).U) != null) {
                ((View)object).setVisibility(n10);
            }
            if ((object = (m0)this.getMViewBinding()) != null && (object = ((m0)object).V) != null) {
                ((View)object).setVisibility(0);
            }
            if ((object = (m0)this.getMViewBinding()) != null && (object = ((m0)object).z) != null) {
                n9 = R$string.profile_list;
                ((MyRoomView)object).setTitle(n9);
            }
            if ((object = (m0)this.getMViewBinding()) != null && (object = ((m0)object).n) != null) {
                jg.c.g((View)object);
            }
            if ((object = (m0)this.getMViewBinding()) != null && (object = ((m0)object).o) != null) {
                jg.c.g((View)object);
            }
            if ((object = (m0)this.getMViewBinding()) != null && (object = ((m0)object).j) != null) {
                jg.c.g((View)object);
            }
            if ((object = (m0)this.getMViewBinding()) != null && (object = ((m0)object).k) != null) {
                jg.c.g((View)object);
            }
            if ((object = (m0)this.getMViewBinding()) != null && (object = ((m0)object).l) != null) {
                jg.c.g((View)object);
            }
            if ((object = (m0)this.getMViewBinding()) != null && (object = ((m0)object).m) != null) {
                jg.c.g((View)object);
            }
            this.g1();
        } else {
            object = (m0)this.getMViewBinding();
            if (object != null && (object = ((m0)object).z) != null) {
                n9 = R$string.profile_your_list;
                ((MyRoomView)object).setTitle(n9);
            }
        }
    }

    public void lazyLoadData() {
        m0 m02 = (m0)this.getMViewBinding();
        if (m02 != null) {
            ViewPager2 viewPager2 = m02.S;
            int n8 = 1;
            viewPager2.setOffscreenPageLimit(n8);
            viewPager2 = m02.S;
            Object object = this.a;
            object = object != null ? ((UserInfo)object).getUserId() : null;
            Object object2 = new b((String)object, this);
            viewPager2.setAdapter((RecyclerView$Adapter)object2);
            viewPager2 = m02.S;
            object2 = new ProfileFragment$c(this);
            viewPager2.registerOnPageChangeCallback((ViewPager2$OnPageChangeCallback)object2);
            this.O0();
            boolean bl = this.X0();
            if (bl) {
                viewPager2 = m02.S;
                object2 = new a0(m02);
                viewPager2.post((Runnable)object2);
            }
        }
        this.H0().i();
    }

    public void logPause() {
        super.logPause();
        long l8 = this.t;
        long l9 = 0L;
        long l10 = l8 == l9 ? 0 : (l8 < l9 ? -1 : 1);
        if (l10 != false) {
            l8 = SystemClock.elapsedRealtime();
            l9 = this.t;
            e e9 = com.transsion.baselib.report.e.a;
            Long l11 = l8 -= l9;
            Context context = this.getContext();
            String string2 = "profiledetail";
            e9.n(string2, l11, context);
        }
    }

    public void logResume() {
        long l8;
        super.logResume();
        this.t = l8 = SystemClock.elapsedRealtime();
    }

    public hj.b newLogViewConfig() {
        hj.b b9 = new hj.b("profiledetail", false, 2, null);
        return b9;
    }

    public void onClick(View object) {
        int n8;
        Intrinsics.h(object, "view");
        Object object2 = com.transsion.baseui.util.c.a;
        int bl = ((View)object).getId();
        long l8 = 1000L;
        boolean bl2 = ((com.transsion.baseui.util.c)object2).a(bl, l8);
        if (bl2) {
            return;
        }
        int n9 = ((View)object).getId();
        if (n9 == (n8 = R$id.tv_login)) {
            this.e1("login");
            object = this.getMLoginApi();
            if (object != null) {
                object2 = this.requireContext();
                String string2 = "requireContext(...)";
                Intrinsics.g(object2, string2);
                object.j((Context)object2);
            }
        } else {
            int n10 = R$id.tv_find_movie;
            boolean bl3 = false;
            Object object3 = null;
            boolean bl4 = false;
            Serializable serializable = null;
            if (n9 == n10) {
                this.e1("findmovies");
                object = TheRouter.c("/main/tab").F("tabIndex", 0);
                object3 = "Trending";
                object = ((Navigator)object).K("topTab", (String)object3);
                object2 = this.requireContext();
                int n11 = 2;
                Navigator.x((Navigator)object, (Context)object2, null, n11, null);
            } else {
                int n12;
                int n13 = R$id.iv_setting;
                if (n9 != n13 && n9 != (n12 = R$id.iv_setting_blank)) {
                    int n14;
                    int n15 = R$id.iv_update;
                    if (n9 != n15 && n9 != (n14 = R$id.iv_update_blank)) {
                        int n16;
                        int n17 = R$id.iv_notice_blank;
                        if (n9 != n17 && n9 != (n16 = R$id.iv_notice)) {
                            int n18 = R$id.tv_edit;
                            if (n9 == n18) {
                                object = "editinfo";
                                this.e1((String)object);
                                n9 = this.checkLogin() ? 1 : 0;
                                if (n9 != 0) {
                                    object = com.transsion.usercenter.edit.u.b.a();
                                    object2 = (m0)this.getMViewBinding();
                                    if (object2 != null && (object2 = ((m0)object2).g) != null) {
                                        object2 = ((ImageView)object2).getDrawable();
                                    } else {
                                        boolean bl5 = false;
                                        object2 = null;
                                    }
                                    ((com.transsion.usercenter.edit.u)object).f((Drawable)object2);
                                    object = this.getActivity();
                                    if (object != null) {
                                        object2 = ProfileEditCenterActivity.b;
                                        object3 = this.b;
                                        if (object3 != null) {
                                            serializable = ((ProfileInfo)object3).getUserInfo();
                                        }
                                        ((ProfileEditCenterActivity$a)object2).a((Context)object, (UserInfo)serializable);
                                    }
                                }
                            } else {
                                int n19;
                                int n20 = R$id.iv_back;
                                if (n9 != n20 && n9 != (n19 = R$id.iv_back_black)) {
                                    int n21;
                                    int n22 = R$id.iv_more;
                                    boolean bl6 = true;
                                    if (n9 != n22 && n9 != (n21 = R$id.iv_more_blank)) {
                                        int n23 = R$id.tvJump;
                                        if (n9 == n23) {
                                            object = new z(this);
                                            long l9 = 0L;
                                            com.transsion.baseui.util.d.b(l9, (Function0)object, bl6 ? 1 : 0, null);
                                        } else {
                                            int n24;
                                            int n25 = R$id.iv_qr_code;
                                            if (n9 == n25 || n9 == (n24 = R$id.iv_qr_code_blank)) {
                                                this.c1();
                                            }
                                        }
                                    } else {
                                        object = this.b;
                                        if (object == null) {
                                            return;
                                        }
                                        object = new c();
                                        object2 = (m0)this.getMViewBinding();
                                        if (object2 != null && (object2 = ((m0)object2).j) != null) {
                                            boolean bl7;
                                            serializable = this.b;
                                            if (serializable != null && (serializable = ((ProfileInfo)serializable).getBlockInfo()) != null) {
                                                bl7 = ((BlockInfo)serializable).getBlock();
                                            }
                                            if ((serializable = this.b) == null || (serializable = ((ProfileInfo)serializable).getBlockInfo()) == null || (bl4 = ((BlockInfo)serializable).getBlocked()) != bl6) {
                                                bl6 = bl7;
                                            }
                                            ((c)object).g((View)object2, bl6);
                                            object2 = new ProfileFragment$d(this);
                                            ((c)object).f((u0$b)object2);
                                        }
                                    }
                                } else {
                                    object = this.getActivity();
                                    if (object != null) {
                                        ((ComponentActivity)object).onBackPressed();
                                    }
                                }
                            }
                        } else {
                            this.e1("notice");
                            object2 = this.getActivity();
                            object3 = UserMessageActivity.class;
                            object = new Intent((Context)object2, (Class<?>)object3);
                            this.startActivity((Intent)object);
                            object = this.d;
                            if (object != null) {
                                ((f)object).e();
                            }
                        }
                    } else {
                        this.e1("update");
                        object = UpdateManager.f.a();
                        n9 = ((UpdateManager)object).g() ? 1 : 0;
                        if (n9 != 0) {
                            object = this.getActivity();
                            if (object != null) {
                                LifecycleCoroutineScope lifecycleCoroutineScope = androidx.lifecycle.v.a(this);
                                ProfileFragment$onClick$2$1 profileFragment$onClick$2$1 = new ProfileFragment$onClick$2$1((FragmentActivity)object, this, null);
                                int n26 = 3;
                                kotlinx.coroutines.i.d(lifecycleCoroutineScope, null, null, profileFragment$onClick$2$1, n26, null);
                            }
                        } else {
                            object = (m0)this.getMViewBinding();
                            if (object != null && (object = ((m0)object).s) != null) {
                                jg.c.g((View)object);
                            }
                            if ((object = (m0)this.getMViewBinding()) != null && (object = ((m0)object).P) != null) {
                                jg.c.g((View)object);
                            }
                            if ((object = (m0)this.getMViewBinding()) != null && (object = ((m0)object).t) != null) {
                                jg.c.g((View)object);
                            }
                            if ((object = (m0)this.getMViewBinding()) != null && (object = ((m0)object).O) != null) {
                                jg.c.g((View)object);
                            }
                        }
                    }
                } else {
                    this.e1("setting");
                    object = this.getActivity();
                    if (object != null) {
                        object2 = SettingActivity.t;
                        object3 = this.b;
                        if (object3 != null) {
                            serializable = ((ProfileInfo)object3).getFissionState();
                        }
                        ((SettingActivity$a)object2).a((Context)object, (FissionState)serializable);
                    }
                }
            }
        }
    }

    /*
     * Unable to fully structure code
     */
    public void onCreate(Bundle var1_1) {
        super.onCreate((Bundle)var1_1);
        var1_1 = this.getArguments();
        var2_2 = null;
        if (var1_1 != null) {
            var3_3 = "userInfo";
            var1_1 = var1_1.getSerializable((String)var3_3);
        } else {
            var4_4 = 0;
            var1_1 = null;
        }
        this.a = var1_1 = (UserInfo)var1_1;
        var1_1 = this.getArguments();
        if (var1_1 != null) {
            var3_3 = "userId";
            var1_1 = var1_1.getString((String)var3_3);
        } else {
            var4_4 = 0;
            var1_1 = null;
        }
        var3_3 = this.a;
        if (var3_3 == null) {
            if (var1_1 != null && (var5_5 = var1_1.length()) != 0) {
                var3_3 = new UserInfo();
                var3_3.setUserId((String)var1_1);
                this.a = var3_3;
            } else {
                var1_1 = this.getLoginApi();
                if (var1_1 != null) {
                    var1_1 = var1_1.i();
                } else {
                    var4_4 = 0;
                    var1_1 = null;
                }
                this.a = var1_1;
            }
        }
        if ((var1_1 = this.a) != null) {
            var1_1 = var1_1.getUserId();
        } else {
            var4_4 = 0;
            var1_1 = null;
        }
        if (var1_1 == null || (var4_4 = var1_1.length()) == 0) ** GOTO lbl-1000
        var1_1 = this.a;
        if (var1_1 != null) {
            var1_1 = var1_1.getUserId();
        } else {
            var4_4 = 0;
            var1_1 = null;
        }
        var3_3 = this.getMLoginApi();
        if (var3_3 != null && (var3_3 = var3_3.i()) != null) {
            var2_2 = var3_3.getUserId();
        }
        if ((var4_4 = (int)Intrinsics.c(var1_1, var2_2)) == 0) {
            var4_4 = 0;
            var1_1 = null;
        } else lbl-1000:
        // 2 sources

        {
            var4_4 = 1;
        }
        this.j = var4_4;
        var1_1 = com.transsion.ad.scene.d.a;
        var2_2 = "ProfileDetailBottomScene";
        var1_1 = var1_1.b(var2_2);
        var4_4 = var1_1 != null && (var1_1 = var1_1.get((String)(var3_3 = "refreshTime"))) != null ? var1_1.getAsInt() : 15;
        this.m = var4_4;
        var1_1 = (m0)this.getMViewBinding();
        if (var1_1 != null && (var1_1 = var1_1.A) != null) {
            var1_1.setSceneId(var2_2);
        }
        if ((var1_1 = (m0)this.getMViewBinding()) != null && (var1_1 = var1_1.A) != null) {
            var1_1.initAd();
        }
    }

    public void onDestroy() {
        Object object;
        super.onDestroy();
        boolean bl = this.W0();
        if (bl && (object = this.getMLoginApi()) != null) {
            object.p(this);
        }
        this.getMHandler().removeCallbacksAndMessages(null);
        object = (m0)this.getMViewBinding();
        if (object != null && (object = ((m0)object).A) != null) {
            ((NativeSlideshowView)object).destroy();
        }
    }

    public void onHiddenChanged(boolean bl) {
        super.onHiddenChanged(bl);
        boolean bl2 = this.isResumed();
        if (bl2) {
            if (bl) {
                this.logPause();
            } else {
                this.d1();
                this.logResume();
            }
        }
        com.transsion.baseui.activity.k.h(null, this, bl, null, 9, null);
    }

    public void onLogin(UserInfo object) {
        Object object2 = "user";
        Intrinsics.h(object, (String)object2);
        int n8 = this.W0();
        if (n8 != 0) {
            this.a = object;
            object = null;
            this.b = null;
            object2 = (m0)this.getMViewBinding();
            if (object2 != null && (object2 = ((m0)object2).S) != null) {
                UserInfo userInfo = this.a;
                if (userInfo != null) {
                    object = userInfo.getUserId();
                }
                b b9 = new b((String)object, this);
                ((ViewPager2)object2).setAdapter(b9);
            }
            if ((object = (m0)this.getMViewBinding()) != null && (object = ((m0)object).S) != null && (object = ((ViewPager2)object).getAdapter()) != null) {
                ((RecyclerView$Adapter)object).notifyDataSetChanged();
            }
            if ((object = (m0)this.getMViewBinding()) != null && (object = ((m0)object).S) != null) {
                n8 = this.l;
                ((ViewPager2)object).setCurrentItem(n8);
            }
        }
    }

    public void onLogout() {
        boolean bl = this.W0();
        if (bl) {
            Object object = this.getLoginApi();
            int n8 = 0;
            String string2 = null;
            if (object != null) {
                object = object.i();
            } else {
                bl = false;
                object = null;
            }
            this.a = object;
            this.b = null;
            object = this.H0();
            Object object2 = this.a;
            object2 = object2 != null ? ((UserInfo)object2).getUserId() : null;
            ((ProfileViewModel)object).k((String)object2);
            bl = true;
            this.l = bl ? 1 : 0;
            object = (m0)this.getMViewBinding();
            if (object != null && (object = ((m0)object).S) != null) {
                UserInfo userInfo = this.a;
                if (userInfo != null) {
                    string2 = userInfo.getUserId();
                }
                object2 = new b(string2, this);
                ((ViewPager2)object).setAdapter((RecyclerView$Adapter)object2);
            }
            if ((object = (m0)this.getMViewBinding()) != null && (object = ((m0)object).S) != null && (object = ((ViewPager2)object).getAdapter()) != null) {
                ((RecyclerView$Adapter)object).notifyDataSetChanged();
            }
            if ((object = (m0)this.getMViewBinding()) != null && (object = ((m0)object).S) != null) {
                n8 = this.l;
                ((ViewPager2)object).setCurrentItem(n8);
            }
        }
    }

    public void onPause() {
        super.onPause();
        com.transsion.baseui.activity.k.l(null, this, null, 5, null);
    }

    public void onResume() {
        super.onResume();
        this.d1();
        boolean bl = this.isVisible();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("visible=");
        stringBuilder.append(bl);
        String string2 = stringBuilder.toString();
        com.transsion.baseui.activity.k.p(null, this, string2, 1, null);
    }

    public void onUpdateUserInfo(UserInfo userInfo) {
        String string2 = "user";
        Intrinsics.h(userInfo, string2);
        boolean bl = this.W0();
        if (bl) {
            this.m1(userInfo);
        }
    }
}

