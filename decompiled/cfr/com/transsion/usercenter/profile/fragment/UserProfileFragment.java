/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile.fragment;

import ab.n$b;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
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
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout$b;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.u;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.viewpager2.widget.ViewPager2;
import androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback;
import com.blankj.utilcode.util.Utils;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.AppBarLayout$g;
import com.google.android.material.imageview.ShapeableImageView;
import com.therouter.TheRouter;
import com.tn.lib.view.RoomJoinAnimationView;
import com.tn.lib.view.RoomJoinStatus;
import com.tn.lib.view.expand.ExpandView;
import com.tn.lib.view.expand.ExpandView$c;
import com.transsion.baseui.fragment.PageStatusFragment;
import com.transsion.baseui.widget.magicindicator.ORCommonNavigator;
import com.transsion.moviedetailapi.IMovieDetailService;
import com.transsion.publish.api.IPublishApi;
import com.transsion.publish.bean.PublishResult;
import com.transsion.publish.view.UploadView;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.usercenter.R$color;
import com.transsion.usercenter.R$drawable;
import com.transsion.usercenter.R$id;
import com.transsion.usercenter.R$mipmap;
import com.transsion.usercenter.R$string;
import com.transsion.usercenter.profile.ProfileSubjectListViewModel;
import com.transsion.usercenter.profile.bean.BffSubscribeInfo;
import com.transsion.usercenter.profile.bean.BffSubscribeItem;
import com.transsion.usercenter.profile.bean.BffUserInfo;
import com.transsion.usercenter.profile.bean.BffUserProfileData;
import com.transsion.usercenter.profile.fragment.UserProfileFragment$a;
import com.transsion.usercenter.profile.fragment.UserProfileFragment$b;
import com.transsion.usercenter.profile.fragment.UserProfileFragment$c;
import com.transsion.usercenter.profile.fragment.UserProfileFragment$d;
import com.transsion.usercenter.profile.fragment.UserProfileFragment$e;
import com.transsion.usercenter.profile.fragment.UserProfileFragment$f;
import com.transsion.usercenter.profile.fragment.UserProfileFragment$g;
import com.transsion.usercenter.profile.fragment.UserProfileFragment$h;
import com.transsion.usercenter.profile.fragment.UserProfileFragment$special$$inlined$viewModels$default$1;
import com.transsion.usercenter.profile.fragment.UserProfileFragment$special$$inlined$viewModels$default$2;
import com.transsion.usercenter.profile.fragment.UserProfileFragment$special$$inlined$viewModels$default$3;
import com.transsion.usercenter.profile.fragment.UserProfileFragment$updateTopMaskHeight$tryUpdate$1;
import com.transsion.usercenter.profile.fragment.UserProfileVideoFragment;
import com.transsion.usercenter.profile.fragment.a;
import com.transsion.usercenter.profile.fragment.b;
import com.transsion.usercenter.profile.fragment.c;
import com.transsion.usercenter.profile.fragment.d;
import com.transsion.usercenter.profile.fragment.f;
import com.transsion.usercenter.profile.fragment.g;
import com.transsion.usercenter.profile.fragment.h;
import com.transsion.usercenter.profile.fragment.i;
import com.transsion.usercenter.profile.fragment.j;
import com.transsion.usercenter.profile.fragment.k;
import com.transsion.usercenter.profile.fragment.l;
import com.transsion.usercenter.profile.fragment.m;
import com.transsion.usercenter.profile.fragment.n;
import com.transsion.usercenter.profile.fragment.o;
import com.transsion.usercenter.profile.fragment.v;
import com.transsion.usercenter.profile.viewmodel.UserProfileViewModel;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.loginapi.ILoginApi;
import com.transsnet.loginapi.bean.UserInfo;
import ej.f$a;
import ej.f$b;
import fw.q0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;
import kotlinx.coroutines.a2;
import kotlinx.coroutines.y0;
import lg.a$a;
import net.lucode.hackware.magicindicator.MagicIndicator;

public final class UserProfileFragment
extends PageStatusFragment {
    public static final UserProfileFragment$a B;
    private final Lazy A;
    private boolean a;
    private final Lazy b;
    private String c;
    private String d;
    private boolean e;
    private boolean f;
    private int g;
    private int h;
    private int i;
    private int j;
    private int k;
    private final List l;
    private final int m;
    private final int n;
    private final int o;
    private final int p;
    private final int q;
    private final int r;
    private final int s;
    private final int t;
    private final int u;
    private final int v;
    private boolean w;
    private PublishResult x;
    private UGCVideo y;
    private final Lazy z;

    static {
        UserProfileFragment$a userProfileFragment$a;
        B = userProfileFragment$a = new UserProfileFragment$a(null);
    }

    public UserProfileFragment() {
        int n8;
        Object object = new UserProfileFragment$special$$inlined$viewModels$default$1(this);
        KClass kClass = Reflection.b(UserProfileViewModel.class);
        UserProfileFragment$special$$inlined$viewModels$default$2 userProfileFragment$special$$inlined$viewModels$default$2 = new UserProfileFragment$special$$inlined$viewModels$default$2((Function0)object);
        UserProfileFragment$special$$inlined$viewModels$default$3 userProfileFragment$special$$inlined$viewModels$default$3 = new UserProfileFragment$special$$inlined$viewModels$default$3((Function0)object, this);
        this.b = object = FragmentViewModelLazyKt.a(this, kClass, userProfileFragment$special$$inlined$viewModels$default$2, userProfileFragment$special$$inlined$viewModels$default$3);
        object = new ArrayList();
        this.l = object;
        int n9 = 24;
        this.m = n8 = dk.a.b(n9);
        this.n = n8 = dk.a.b(52);
        this.o = n9 = dk.a.b(n9);
        this.p = n9 = dk.a.b(28);
        this.q = n9 = dk.a.b(48);
        n9 = 12;
        this.r = n8 = dk.a.b(n9);
        this.s = n9 = dk.a.b(n9);
        this.t = n9 = dk.a.b(54);
        this.u = n9 = dk.a.b(105);
        object = new j();
        this.z = object = LazyKt.b((Function0)object);
        object = new k();
        this.A = object = LazyKt.b((Function0)object);
    }

    public static final /* synthetic */ UserProfileVideoFragment A0(UserProfileFragment userProfileFragment, String string2) {
        return userProfileFragment.V0(string2);
    }

    public static final /* synthetic */ boolean B0(UserProfileFragment userProfileFragment) {
        return userProfileFragment.w;
    }

    public static final /* synthetic */ int C0(UserProfileFragment userProfileFragment) {
        return userProfileFragment.j;
    }

    public static final /* synthetic */ int D0(UserProfileFragment userProfileFragment) {
        return userProfileFragment.k;
    }

    public static final /* synthetic */ List E0(UserProfileFragment userProfileFragment) {
        return userProfileFragment.l;
    }

    public static final /* synthetic */ String F0(UserProfileFragment userProfileFragment) {
        return userProfileFragment.c;
    }

    public static final /* synthetic */ void G0(UserProfileFragment userProfileFragment) {
        userProfileFragment.l1();
    }

    public static final /* synthetic */ void H0(UserProfileFragment userProfileFragment, UGCVideo uGCVideo) {
        userProfileFragment.y = uGCVideo;
    }

    public static final /* synthetic */ void I0(UserProfileFragment userProfileFragment, boolean bl) {
        userProfileFragment.w = bl;
    }

    public static final /* synthetic */ void J0(UserProfileFragment userProfileFragment, int n8) {
        userProfileFragment.g = n8;
    }

    public static final /* synthetic */ void K0(UserProfileFragment userProfileFragment, int n8) {
        userProfileFragment.h = n8;
    }

    public static final /* synthetic */ void L0(UserProfileFragment userProfileFragment, int n8) {
        userProfileFragment.i = n8;
    }

    public static final /* synthetic */ void M0(UserProfileFragment userProfileFragment, int n8, int n9) {
        userProfileFragment.y1(n8, n9);
    }

    public static final /* synthetic */ void N0(UserProfileFragment userProfileFragment) {
        userProfileFragment.z1();
    }

    private final void O0(float f9) {
        Object object;
        int n8;
        Object object2;
        int n9 = this.n;
        float f10 = n9;
        int n10 = this.o;
        n10 = n9 - n10;
        float f11 = (float)n10 * f9;
        f10 -= f11;
        f11 = n9;
        int n11 = this.p;
        float f12 = (float)(n9 - n11) * f9;
        f11 -= f12;
        n9 = this.r;
        float f13 = n9;
        int n12 = this.q;
        f12 = (float)(n9 - n12) * f9;
        f13 -= f12;
        n9 = this.t;
        float f14 = n9;
        int n13 = this.s;
        f12 = (float)(n9 -= n13) * f9;
        f14 -= f12;
        Object object3 = (q0)this.getMViewBinding();
        n13 = 0;
        ViewGroup.LayoutParams layoutParams = null;
        if (object3 != null && (object3 = ((q0)object3).m) != null) {
            object3 = ((View)object3).getLayoutParams();
        } else {
            n9 = 0;
            object3 = null;
            f12 = 0.0f;
        }
        String string2 = "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams";
        Intrinsics.f(object3, string2);
        object3 = (ViewGroup.MarginLayoutParams)object3;
        n11 = (int)f13;
        ((ViewGroup.MarginLayoutParams)object3).setMarginStart(n11);
        ((ViewGroup.MarginLayoutParams)object3).topMargin = n11 = (int)f14;
        ((ViewGroup.MarginLayoutParams)object3).height = n10 = (int)f11;
        Object object4 = (q0)this.getMViewBinding();
        if (object4 != null && (object4 = ((q0)object4).m) != null) {
            ((View)object4).setLayoutParams((ViewGroup.LayoutParams)object3);
        }
        if ((object3 = (q0)this.getMViewBinding()) != null && (object3 = ((q0)object3).i) != null) {
            layoutParams = ((View)object3).getLayoutParams();
        }
        Intrinsics.f(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        layoutParams.width = n9 = (int)f10;
        layoutParams.height = n9;
        object3 = (q0)this.getMViewBinding();
        if (object3 != null && (object3 = ((q0)object3).i) != null) {
            ((View)object3).setLayoutParams(layoutParams);
        }
        n9 = 2;
        f12 = (float)n9 * f9;
        int n14 = 1065353216;
        f10 = 1.0f;
        float f15 = f12 - f10;
        n10 = f15 == 0.0f ? 0 : (f15 > 0.0f ? 1 : -1);
        if (n10 > 0) {
            n9 = n14;
            f12 = f10;
        }
        Object object5 = (q0)this.getMViewBinding();
        n10 = 1;
        f11 = Float.MIN_VALUE;
        if (object5 != null && (object5 = ((q0)object5).j) != null) {
            f13 = (float)n10 - f12;
            ((View)object5).setAlpha(f13);
        }
        if ((object5 = (q0)this.getMViewBinding()) != null && (object5 = ((q0)object5).d) != null) {
            f13 = (float)n10 - f12;
            ((View)object5).setAlpha(f13);
        }
        if ((n14 = (int)(Intrinsics.c(object5 = this.X0().q().f(), object2 = Boolean.TRUE) ? 1 : 0)) == 0) {
            object5 = (q0)this.getMViewBinding();
            if (object5 != null && (object5 = ((q0)object5).s) != null) {
                f13 = (float)n10 - f12;
                ((View)object5).setAlpha(f13);
            }
            f10 = (float)n10 - f12;
            f12 = 0.0f;
            object3 = null;
            float f16 = f10 - 0.0f;
            n9 = f16 == 0.0f ? 0 : (f16 > 0.0f ? 1 : -1);
            n14 = 0;
            f10 = 0.0f;
            object5 = null;
            if (n9 > 0) {
                n9 = n10;
                f12 = f11;
            } else {
                n9 = 0;
                object3 = null;
                f12 = 0.0f;
            }
            object2 = (q0)this.getMViewBinding();
            if (object2 != null && (object2 = ((q0)object2).s) != null && (n11 = ((View)object2).getVisibility()) == 0) {
                n11 = n10;
                f13 = f11;
            } else {
                n11 = 0;
                object2 = null;
                f13 = 0.0f;
            }
            n12 = 8;
            f14 = 1.1E-44f;
            if (n11 != n9 && (object2 = (q0)this.getMViewBinding()) != null && (object2 = ((q0)object2).s) != null) {
                if (n9 != 0 && (n9 = (int)(((ak.o)(object3 = ak.o.a)).i() ? 1 : 0)) == 0) {
                    n9 = 0;
                    object3 = null;
                    f12 = 0.0f;
                } else {
                    n9 = n12;
                    f12 = f14;
                }
                ((View)object2).setVisibility(n9);
            }
            n9 = 0x3F000000;
            f12 = 0.5f;
            float f17 = f9 - f12;
            n8 = f17 == 0.0f ? 0 : (f17 > 0.0f ? 1 : -1);
            if (n8 > 0 && (n8 = (int)(this.a ? 1 : 0)) == 0) {
                n8 = n10;
                f9 = f11;
            } else {
                n8 = 0;
                object = null;
                f9 = 0.0f;
            }
            object3 = (q0)this.getMViewBinding();
            if (object3 == null || (object3 = ((q0)object3).t) == null || (n9 = ((View)object3).getVisibility()) != 0) {
                n10 = 0;
                object4 = null;
                f11 = 0.0f;
            }
            if (n10 != n8 && (object3 = (q0)this.getMViewBinding()) != null && (object3 = ((q0)object3).t) != null) {
                if (n8 == 0 || (n8 = (int)(((ak.o)(object = ak.o.a)).i() ? 1 : 0)) != 0) {
                    n14 = n12;
                    f10 = f14;
                }
                ((View)object3).setVisibility(n14);
            }
        }
        n8 = (object = (q0)this.getMViewBinding()) != null && (object = ((q0)object).t) != null && (n8 = ((View)object).getVisibility()) == 0 ? this.u : this.v;
        object3 = (q0)this.getMViewBinding();
        if (object3 != null && (object3 = ((q0)object3).r) != null) {
            n14 = ((View)object3).getPaddingStart();
            n10 = ((View)object3).getPaddingTop();
            n11 = ((View)object3).getPaddingBottom();
            ((View)object3).setPaddingRelative(n14, n10, n8, n11);
        }
    }

    private final void P0(BffUserProfileData object) {
        int n8;
        int n9;
        int n10;
        Iterator iterator;
        int n11;
        Object object2;
        int n12;
        int n13;
        Object object3;
        int n14;
        Object object4;
        block29: {
            block28: {
                object4 = this.getLogViewConfig();
                n14 = 1;
                if (object4 != null) {
                    ((hj.b)object4).k(n14 != 0);
                }
                if ((object4 = (q0)this.getMViewBinding()) == null) {
                    return;
                }
                object3 = ((BffUserProfileData)object).getUserInfo();
                if (object3 != null && (object3 = ((BffUserInfo)object3).getUserType()) != null && (n13 = ((Integer)object3).intValue()) == 0 || (object3 = ((BffUserProfileData)object).getUserInfo()) != null && (object3 = ((BffUserInfo)object3).getUserType()) != null && (n13 = ((Integer)object3).intValue()) == n14 || (n13 = (int)(((ak.g)(object3 = ak.g.a)).b() ? 1 : 0)) == 0) {
                    object3 = this.l;
                    n12 = R$string.profile_post;
                    object2 = n12;
                    object3.add(object2);
                } else {
                    object3 = this.l;
                    object2 = R$string.profile_video;
                    object3.add(object2);
                    object3 = this.l;
                    n12 = R$string.profile_post;
                    object2 = n12;
                    object3.add(object2);
                }
                this.S0();
                object3 = ((BffUserProfileData)object).getUserInfo();
                object2 = "";
                n11 = 0;
                iterator = null;
                if (object3 == null || (object3 = ((BffUserInfo)object3).getNickname()) == null) break block28;
                n10 = StringsKt.q0((CharSequence)object3);
                if (n10 != 0) {
                    n13 = 0;
                    object3 = null;
                }
                if (object3 != null) break block29;
            }
            if ((object3 = ((BffUserProfileData)object).getUserInfo()) != null) {
                object3 = ((BffUserInfo)object3).getUsername();
            } else {
                n13 = 0;
                object3 = null;
            }
            if (object3 == null) {
                object3 = object2;
            }
        }
        Object object5 = ((q0)object4).r;
        ((TextView)object5).setText((CharSequence)object3);
        object3 = ((BffUserProfileData)object).getUserInfo();
        if (object3 != null) {
            iterator = ((BffUserInfo)object3).getProfile();
        }
        if (iterator == null) {
            iterator = object2;
        }
        if ((n11 = (object3 = ((Object)StringsKt.n1((CharSequence)((Object)iterator))).toString()).length()) == 0) {
            ((q0)object4).d.setVisibility(8);
            object3 = ((q0)object4).c;
            n11 = 12;
            n10 = dk.a.b(n11);
            n9 = dk.a.b(55);
            int n15 = dk.a.b(n11);
            n11 = dk.a.b(n11);
            ((View)object3).setPadding(n10, n9, n15, n11);
        } else {
            ((q0)object4).d.setVisibility(0);
            iterator = ((q0)object4).d;
            ((ExpandView)((Object)iterator)).setTitle((CharSequence)object3);
        }
        n13 = R$string.user_profile_video_count;
        iterator = ((BffUserProfileData)object).getSubscribeInfo();
        if (iterator != null && (iterator = ((BffSubscribeInfo)((Object)iterator)).getPublishCount()) != null) {
            n11 = (Integer)((Object)iterator);
        } else {
            n11 = 0;
            iterator = null;
        }
        iterator = String.valueOf(n11);
        object5 = new Object[n14];
        object5[0] = iterator;
        object3 = this.getString(n13, (Object[])object5);
        Intrinsics.g(object3, "getString(...)");
        iterator = ((q0)object4).w;
        ((TextView)((Object)iterator)).setText((CharSequence)object3);
        object3 = ((BffUserProfileData)object).getUserInfo();
        if (object3 != null && (object3 = ((BffUserInfo)object3).getAvatar()) != null) {
            object2 = object3;
        }
        object3 = ej.f.a;
        iterator = this.requireContext();
        Intrinsics.g(iterator, "requireContext(...)");
        object3 = ((f$a)object3).m((Context)((Object)iterator)).g((String)object2);
        n11 = R$mipmap.profile_visitor_avatar;
        object3 = ((f$b)object3).i(n11);
        iterator = ((q0)object4).i;
        object5 = "ivRoomCover";
        Intrinsics.g(iterator, (String)object5);
        ((f$b)object3).d((ImageView)((Object)iterator));
        object3 = this.requireContext();
        n11 = R$color.post_detail_top_bg;
        n13 = androidx.core.content.b.getColor((Context)object3, n11);
        iterator = ((BffUserProfileData)object).getSubscribeInfo();
        if (iterator != null && (iterator = ((BffSubscribeInfo)((Object)iterator)).getFollowerItems()) != null) {
            iterator = (Iterable)((Object)iterator);
            object5 = new ArrayList();
            iterator = iterator.iterator();
            while ((n9 = (int)(iterator.hasNext() ? 1 : 0)) != 0) {
                String string2 = ((BffSubscribeItem)iterator.next()).getAvatar();
                if (string2 == null) continue;
                object5.add(string2);
            }
        } else {
            object5 = CollectionsKt.l();
        }
        iterator = new Iterator(this, (List)object5, (q0)object4);
        this.W0((String)object2, n13, (Function1)((Object)iterator));
        object3 = ((BffUserProfileData)object).getSubscribeInfo();
        if (object3 != null && (object3 = ((BffSubscribeInfo)object3).isSubscribed()) != null) {
            n13 = ((Boolean)object3).booleanValue() ? 1 : 0;
            this.x1(n13 != 0);
        }
        if ((object = ((BffUserProfileData)object).getSubscribeInfo()) != null && (object = ((BffSubscribeInfo)object).getFollowerCount()) != null) {
            n8 = (Integer)object;
        } else {
            n8 = 0;
            object = null;
        }
        if (n8 <= 0) {
            object3 = ((q0)object4).q;
            n12 = 4;
            ((View)object3).setVisibility(n12);
        } else {
            object3 = ((q0)object4).q;
            ((View)object3).setVisibility(0);
        }
        object4 = ((q0)object4).q;
        if (n8 == n14) {
            n8 = R$string.one_follower;
            object = this.getString(n8);
        } else {
            n13 = R$string.x_followers;
            object = String.valueOf(n8);
            Object[] objectArray = new Object[n14];
            objectArray[0] = object;
            object = this.getString(n13, objectArray);
        }
        ((TextView)object4).setText((CharSequence)object);
    }

    private static final Unit Q0(UserProfileFragment object, List list2, q0 q02, int n8) {
        ((UserProfileFragment)object).v1(list2, n8);
        object = q02.b();
        int n9 = R$id.v_top_bg_color;
        ((View)((View)object).findViewById(n9)).setBackgroundColor(n8);
        q02.f.setBackgroundColor(n8);
        return Unit.a;
    }

    private final int R0(int n8) {
        int n9 = 3;
        float[] fArray = new float[n9];
        Color.colorToHSV(n8, fArray);
        float f9 = fArray[0];
        int n10 = 1;
        float f10 = fArray[n10];
        int n11 = 2;
        float f11 = RangesKt.h(fArray[n11], 0.6f);
        float[] fArray2 = new float[n9];
        fArray2[0] = f9;
        fArray2[n10] = f10;
        fArray2[n11] = f11;
        return Color.HSVToColor(fArray2);
    }

    private final void S0() {
        Object object = (q0)this.getMViewBinding();
        if (object != null && (object = ((q0)object).x) != null) {
            Object object2 = new UserProfileFragment$b(this);
            ((ViewPager2)object).setAdapter((RecyclerView$Adapter)object2);
            object2 = (q0)this.getMViewBinding();
            object2 = object2 != null ? ((q0)object2).n : null;
            this.T0((ViewPager2)object, (MagicIndicator)object2);
        }
    }

    private final void T0(ViewPager2 viewPager2, MagicIndicator magicIndicator) {
        Object object;
        if (magicIndicator != null) {
            Object object2 = this.requireContext();
            object = new ORCommonNavigator((Context)object2);
            boolean bl = true;
            ((ORCommonNavigator)object).setFollowTouch(bl);
            object2 = new UserProfileFragment$c(this, viewPager2);
            ((ORCommonNavigator)object).setAdapter((ik.a)object2);
            magicIndicator.setNavigator((h00.a)object);
        }
        object = new UserProfileFragment$d(magicIndicator, this);
        viewPager2.registerOnPageChangeCallback((ViewPager2$OnPageChangeCallback)object);
        if (magicIndicator != null) {
            viewPager2 = null;
            magicIndicator.onPageSelected(0);
        }
    }

    private final Fragment U0() {
        Object object = new Bundle();
        ((BaseBundle)object).putInt("source", 0);
        Object object2 = this.c;
        ((BaseBundle)object).putString("userId", (String)object2);
        IMovieDetailService iMovieDetailService = this.Y0();
        if (iMovieDetailService != null) {
            object2 = ProfileSubjectListViewModel.class;
            object = iMovieDetailService.e((Bundle)object, (Class)object2);
        } else {
            object = null;
        }
        return object;
    }

    private final UserProfileVideoFragment V0(String object) {
        object = UserProfileVideoFragment.i.a((String)object);
        UserProfileFragment$e userProfileFragment$e = new UserProfileFragment$e(this);
        ((UserProfileVideoFragment)object).m0(userProfileFragment$e);
        return object;
    }

    private final void W0(String object, int n8, Function1 function1) {
        boolean bl;
        if (object != null && !(bl = StringsKt.q0((CharSequence)object))) {
            object = Glide.with(this.requireContext()).asBitmap().load((String)object);
            UserProfileFragment$f userProfileFragment$f = new UserProfileFragment$f(function1, this, n8);
            ((RequestBuilder)object).into(userProfileFragment$f);
            return;
        }
        object = this.R0(n8);
        function1.invoke(object);
    }

    private final UserProfileViewModel X0() {
        return (UserProfileViewModel)this.b.getValue();
    }

    private final IMovieDetailService Y0() {
        return (IMovieDetailService)this.z.getValue();
    }

    private final IPublishApi Z0() {
        return (IPublishApi)this.A.getValue();
    }

    private static final void b1(UserProfileFragment userProfileFragment, View view) {
        userProfileFragment.m1();
    }

    private static final void c1(UserProfileFragment object, View view) {
        if ((object = ((Fragment)object).getActivity()) != null && (object = ((ComponentActivity)object).getOnBackPressedDispatcher()) != null) {
            ((OnBackPressedDispatcher)object).l();
        }
    }

    private static final void d1(View view) {
    }

    private static final void e1(UserProfileFragment userProfileFragment, View view) {
        userProfileFragment.m1();
    }

    private static final void f1(UserProfileFragment userProfileFragment, AppBarLayout appBarLayout, int n8) {
        int n9;
        userProfileFragment.j = n8;
        userProfileFragment.k = n9 = appBarLayout.getTotalScrollRange();
        float f9 = Math.abs(n8);
        float f10 = appBarLayout.getTotalScrollRange();
        userProfileFragment.O0(f9 /= f10);
        int n10 = appBarLayout.getTotalScrollRange();
        userProfileFragment.y1(n8, n10);
    }

    private static final void g1(UserProfileFragment userProfileFragment, View view) {
        userProfileFragment.l1();
    }

    private static final void h1(UserProfileFragment userProfileFragment, View view) {
        lg.a.a.c("Userpage", "click iv_publish", false);
        userProfileFragment.n1();
    }

    private static final IMovieDetailService i1() {
        Object[] objectArray = new Object[]{};
        return (IMovieDetailService)TheRouter.d(IMovieDetailService.class, objectArray);
    }

    public static /* synthetic */ void j0(UserProfileFragment userProfileFragment, View view) {
        UserProfileFragment.b1(userProfileFragment, view);
    }

    private final void j1() {
        Object object = this.getContext();
        boolean bl = object instanceof ComponentActivity;
        if (bl) {
            Object object2 = object;
            object2 = (u)object;
            l l8 = new l(this);
            object = AppScopeVMlProvider.INSTANCE;
            Class<FlowEventBus> clazz = FlowEventBus.class;
            Object object3 = object = ((AppScopeVMlProvider)object).getApplicationScopeViewModel(clazz);
            object3 = (FlowEventBus)object;
            String string2 = PublishResult.class.getName();
            Intrinsics.g(string2, "getName(...)");
            Lifecycle$State lifecycle$State = Lifecycle$State.CREATED;
            object = y0.c();
            a2 a22 = ((a2)object).d();
            ((FlowEventBus)object3).observeEvent((u)object2, string2, lifecycle$State, a22, false, l8);
        }
    }

    public static /* synthetic */ void k0(UserProfileFragment userProfileFragment, View view) {
        UserProfileFragment.e1(userProfileFragment, view);
    }

    private static final Unit k1(UserProfileFragment userProfileFragment, PublishResult publishResult) {
        Intrinsics.h(publishResult, "evt");
        userProfileFragment.t1(publishResult);
        return Unit.a;
    }

    public static /* synthetic */ void l0(UserProfileFragment userProfileFragment, View view) {
        UserProfileFragment.h1(userProfileFragment, view);
    }

    private final void l1() {
        FragmentActivity fragmentActivity = this.getActivity();
        if (fragmentActivity != null) {
            fragmentActivity.finish();
        }
    }

    public static /* synthetic */ IMovieDetailService m0() {
        return UserProfileFragment.i1();
    }

    private final void m1() {
        RoomJoinStatus roomJoinStatus;
        Object object;
        Object object2 = com.transsion.baseui.util.c.a;
        int bl = 2;
        long l8 = 2000L;
        boolean bl2 = ((com.transsion.baseui.util.c)object2).a(bl, l8);
        if (bl2) {
            return;
        }
        object2 = this.c;
        if (object2 == null) {
            return;
        }
        HashMap<String, Object> hashMap = this.X0().q().f();
        boolean bl3 = Intrinsics.c(hashMap, object = Boolean.TRUE);
        if (bl3) {
            return;
        }
        hashMap = new HashMap<String, Object>();
        hashMap.put("module_name", "subscribe");
        int n8 = R$string.profile_video;
        object = this.getString(n8);
        hashMap.put("page_tab_name", object);
        object = this.c;
        Object object3 = new Object[]{};
        Object object4 = (ILoginApi)TheRouter.d(ILoginApi.class, (Object[])object3);
        object4 = object4 != null && (object4 = object4.i()) != null ? ((UserInfo)object4).getUserId() : null;
        n8 = Intrinsics.c(object, object4) ? 1 : 0;
        object = n8 != 0 ? "me" : "others";
        hashMap.put("uploader_type", object);
        object = com.transsion.baselib.helper.a.a;
        object4 = "Userpage";
        ((com.transsion.baselib.helper.a)object).f((String)object4, hashMap);
        int n9 = this.a;
        this.e = n9;
        n8 = 1;
        boolean bl4 = n9 ^ n8;
        object3 = (q0)this.getMViewBinding();
        if (object3 != null && (object3 = ((q0)object3).s) != null) {
            roomJoinStatus = RoomJoinStatus.LOADING;
            ((RoomJoinAnimationView)object3).setStatus(roomJoinStatus);
        }
        if ((object3 = (q0)this.getMViewBinding()) != null && (object3 = ((q0)object3).t) != null) {
            roomJoinStatus = RoomJoinStatus.LOADING;
            ((RoomJoinAnimationView)object3).setStatus(roomJoinStatus);
        }
        this.f = n8;
        object = lg.a.a;
        object3 = new StringBuilder();
        ((StringBuilder)object3).append("click subscribe toggle -> ");
        ((StringBuilder)object3).append(bl4);
        object3 = ((StringBuilder)object3).toString();
        ((a$a)object).c((String)object4, (String)object3, false);
        this.X0().u((String)object2, bl4);
    }

    public static /* synthetic */ Unit n0(UserProfileFragment userProfileFragment, BffUserProfileData bffUserProfileData) {
        return UserProfileFragment.s1(userProfileFragment, bffUserProfileData);
    }

    private final void n1() {
        Context context = this.getContext();
        if (context == null) {
            return;
        }
        IPublishApi iPublishApi = this.Z0();
        if (iPublishApi != null) {
            iPublishApi.b(context);
        }
    }

    public static /* synthetic */ Unit o0(UserProfileFragment userProfileFragment, List list2, q0 q02, int n8) {
        return UserProfileFragment.Q0(userProfileFragment, list2, q02, n8);
    }

    private static final IPublishApi o1() {
        Object[] objectArray = new Object[]{};
        return (IPublishApi)TheRouter.d(IPublishApi.class, objectArray);
    }

    public static /* synthetic */ void p0(UserProfileFragment userProfileFragment, View view) {
        UserProfileFragment.g1(userProfileFragment, view);
    }

    private final void p1() {
        LiveData liveData = this.X0().q();
        u u8 = this.getViewLifecycleOwner();
        Function1 function1 = new m(this);
        v v8 = new v(function1);
        liveData.j(u8, v8);
        liveData = this.X0().n();
        u8 = this.getViewLifecycleOwner();
        function1 = new n(this);
        v8 = new v(function1);
        liveData.j(u8, v8);
        liveData = this.X0().o();
        u8 = this.getViewLifecycleOwner();
        function1 = new o(this);
        v8 = new v(function1);
        liveData.j(u8, v8);
    }

    public static /* synthetic */ void q0(View view) {
        UserProfileFragment.d1(view);
    }

    private static final Unit q1(UserProfileFragment object, Boolean bl) {
        int n8;
        Object object2;
        Object object3 = (q0)((PageStatusFragment)object).getMViewBinding();
        int n9 = 8;
        if (object3 != null && (object3 = ((q0)object3).s) != null) {
            object2 = Boolean.TRUE;
            n8 = Intrinsics.c(bl, object2);
            if (n8 == 0 && (n8 = (int)(((ak.o)(object2 = ak.o.a)).i() ? 1 : 0)) == 0) {
                n8 = 0;
                object2 = null;
            } else {
                n8 = n9;
            }
            ((View)object3).setVisibility(n8);
        }
        if ((object3 = (q0)((PageStatusFragment)object).getMViewBinding()) != null && (object3 = ((q0)object3).t) != null) {
            object2 = Boolean.TRUE;
            n8 = Intrinsics.c(bl, object2) ? 1 : 0;
            if (n8 == 0 && (n8 = (int)(((ak.o)(object2 = ak.o.a)).i() ? 1 : 0)) == 0) {
                n8 = 0;
                object2 = null;
            } else {
                n8 = n9;
            }
            ((View)object3).setVisibility(n8);
        }
        if ((object = (q0)((PageStatusFragment)object).getMViewBinding()) != null && (object = ((q0)object).h) != null) {
            object3 = Boolean.TRUE;
            boolean bl2 = Intrinsics.c(bl, object3);
            if (bl2) {
                n9 = 0;
            }
            ((View)object).setVisibility(n9);
        }
        return Unit.a;
    }

    public static /* synthetic */ Unit r0(UserProfileFragment userProfileFragment, Boolean bl) {
        return UserProfileFragment.q1(userProfileFragment, bl);
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit r1(UserProfileFragment userProfileFragment, Boolean object) {
        block9: {
            block8: {
                if (object == null) break block8;
                boolean n8 = (Boolean)object;
                userProfileFragment.x1(n8);
                Object object2 = userProfileFragment.c;
                if (object2 != null) {
                    ov.d d9 = new ov.d((String)object2, n8);
                    object2 = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
                    String string2 = ov.d.class.getName();
                    String string3 = "getName(...)";
                    Intrinsics.g(string2, string3);
                    long l8 = 0L;
                    ((FlowEventBus)object2).postEvent(string2, d9, l8);
                    boolean bl = userProfileFragment.f;
                    if (bl) {
                        void var2_5;
                        if (n8) {
                            int n9 = com.transsion.baseui.R$string.ugc_video_detail_followed;
                        } else {
                            int n10 = com.transsion.baseui.R$string.ugc_video_detail_unfollowed;
                        }
                        com.transsion.baseui.util.m.c((int)var2_5);
                        userProfileFragment.f = false;
                    }
                    object = Unit.a;
                } else {
                    boolean bl = false;
                    object = null;
                }
                if (object != null) break block9;
            }
            boolean bl = userProfileFragment.e;
            userProfileFragment.x1(bl);
            userProfileFragment.f = false;
        }
        return Unit.a;
    }

    public static /* synthetic */ IPublishApi s0() {
        return UserProfileFragment.o1();
    }

    private static final Unit s1(UserProfileFragment userProfileFragment, BffUserProfileData bffUserProfileData) {
        if (bffUserProfileData != null) {
            userProfileFragment.P0(bffUserProfileData);
        }
        return Unit.a;
    }

    public static /* synthetic */ void t0(UserProfileFragment userProfileFragment, AppBarLayout appBarLayout, int n8) {
        UserProfileFragment.f1(userProfileFragment, appBarLayout, n8);
    }

    public static /* synthetic */ void u0(UserProfileFragment userProfileFragment) {
        UserProfileFragment.u1(userProfileFragment);
    }

    private static final void u1(UserProfileFragment userProfileFragment) {
        Application application = Utils.a();
        Intrinsics.g(application, "getApp(...)");
        userProfileFragment.w1(application);
    }

    public static /* synthetic */ Unit v0(UserProfileFragment userProfileFragment, PublishResult publishResult) {
        return UserProfileFragment.k1(userProfileFragment, publishResult);
    }

    private final void v1(List object, int n8) {
        boolean bl = this.isAdded();
        if (bl && !(bl = this.isDetached()) && !(bl = this.isRemoving())) {
            Object object2;
            int n9;
            int n10;
            int n11;
            Object object3 = (q0)this.getMViewBinding();
            if (object3 == null) {
                return;
            }
            object3 = ((q0)object3).o;
            String string2 = "plMemberIc";
            Intrinsics.g(object3, string2);
            ((ViewGroup)object3).removeAllViews();
            int n12 = this.m;
            Object object4 = ColorStateList.valueOf(n8);
            Intrinsics.g(object4, "valueOf(...)");
            Object object5 = ab.n.a().q(0, 10.0f);
            Object object6 = ab.n.m;
            object5 = ((n$b)object5).p((ab.d)object6).m();
            Intrinsics.g(object5, "build(...)");
            object6 = object;
            object6 = (Iterable)object;
            int n13 = 8;
            object6 = ((Iterable)CollectionsKt.K0((Iterable)object6, n13)).iterator();
            while (true) {
                n11 = object6.hasNext();
                n10 = 2;
                float f9 = 2.8E-45f;
                n9 = 1;
                if (n11 == 0) break;
                object2 = (String)object6.next();
                Object object7 = this.requireContext();
                ShapeableImageView shapeableImageView = new ShapeableImageView((Context)object7);
                object7 = ImageView.ScaleType.CENTER_CROP;
                shapeableImageView.setScaleType((ImageView.ScaleType)((Object)object7));
                shapeableImageView.setShapeAppearanceModel((ab.n)object5);
                f9 = dk.a.b(n10);
                shapeableImageView.setStrokeWidth(f9);
                shapeableImageView.setStrokeColor((ColorStateList)object4);
                n10 = dk.a.b(n9);
                shapeableImageView.setPadding(n10, n10, n10, n10);
                Object object8 = ej.f.a;
                Context context = this.requireContext();
                object7 = "requireContext(...)";
                Intrinsics.g(context, (String)object7);
                object8 = ((f$a)object8).m(context);
                object2 = ((f$b)object8).g((String)object2);
                n10 = R$mipmap.profile_visitor_avatar;
                object2 = ((f$b)object2).i(n10).m(n12).c(n12);
                ((f$b)object2).d(shapeableImageView);
                ((ViewGroup)object3).addView((View)shapeableImageView, n12, n12);
            }
            int n14 = object.size();
            if (n14 > n13) {
                object6 = this.requireContext();
                object = new FrameLayout((Context)object6);
                Object object9 = this.requireContext();
                object6 = new View((Context)object9);
                object9 = new GradientDrawable();
                ((GradientDrawable)object9).setShape(n9);
                n11 = ((ColorStateList)object4).getDefaultColor();
                ((GradientDrawable)object9).setColor(n11);
                ((View)object6).setBackground((Drawable)object9);
                object2 = this.requireContext();
                object9 = new ShapeableImageView((Context)object2);
                object2 = ImageView.ScaleType.CENTER_CROP;
                ((ImageView)object9).setScaleType((ImageView.ScaleType)((Object)object2));
                ((ShapeableImageView)object9).setShapeAppearanceModel((ab.n)object5);
                int n15 = dk.a.b(n10);
                float f10 = n15;
                ((ShapeableImageView)object9).setStrokeWidth(f10);
                ((ShapeableImageView)object9).setStrokeColor((ColorStateList)object4);
                n8 = dk.a.b(n9);
                ((ShapeableImageView)object9).setPadding(n8, n8, n8, n8);
                n8 = R$drawable.ic_member_more;
                ((AppCompatImageView)object9).setImageResource(n8);
                object4 = new FrameLayout.LayoutParams(n12, n12);
                ((ViewGroup)object).addView((View)object6, (ViewGroup.LayoutParams)object4);
                object4 = new FrameLayout.LayoutParams(n12, n12);
                ((ViewGroup)object).addView((View)object9, (ViewGroup.LayoutParams)object4);
                ((ViewGroup)object3).addView((View)object, n12, n12);
            }
        }
    }

    public static /* synthetic */ void w0(UserProfileFragment userProfileFragment, View view) {
        UserProfileFragment.c1(userProfileFragment, view);
    }

    private final void w1(Context object) {
        UploadView uploadView = new UploadView((Context)object);
        object = "Userpage";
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
        object = this.x;
        uploadView.showFloatView((PublishResult)object);
    }

    public static /* synthetic */ Unit x0(UserProfileFragment userProfileFragment, Boolean bl) {
        return UserProfileFragment.r1(userProfileFragment, bl);
    }

    private final void x1(boolean bl) {
        this.a = bl;
        RoomJoinStatus roomJoinStatus = bl ? RoomJoinStatus.JOINED : RoomJoinStatus.JOIN;
        Object object = (q0)this.getMViewBinding();
        if (object != null && (object = ((q0)object).s) != null) {
            ((RoomJoinAnimationView)object).setStatus(roomJoinStatus);
        }
        if ((object = (q0)this.getMViewBinding()) != null && (object = ((q0)object).t) != null) {
            ((RoomJoinAnimationView)object).setStatus(roomJoinStatus);
        }
    }

    public static final /* synthetic */ int y0(UserProfileFragment userProfileFragment, int n8) {
        return userProfileFragment.R0(n8);
    }

    private final void y1(int n8, int n9) {
        int n10;
        View view;
        float f9;
        q0 q02 = (q0)this.getMViewBinding();
        if (q02 == null) {
            return;
        }
        if (n9 < 0) {
            return;
        }
        if (n9 == 0) {
            n9 = 0;
            f9 = 0.0f;
            view = null;
        } else {
            n10 = Math.abs(n8);
            float f10 = n10;
            f9 = n9;
            f9 = f10 / f9;
        }
        Object object = q02.l;
        float f11 = 1.0f - f9;
        ((View)object).setAlpha(f11);
        n9 = this.g;
        if (n9 == 0 || (n9 = this.i) == 0) {
            this.g = n9 = q02.k.getHeight();
            this.h = n9 = q02.u.getHeight();
            view = q02.c;
            this.i = n9 = view.getHeight();
        }
        if ((n9 = this.i) == 0) {
            return;
        }
        n8 = Math.abs(n8);
        n8 = RangesKt.f(n9 - n8, 0);
        n9 = this.g;
        n10 = this.h;
        n9 = n9 + n10 + n8;
        Object object2 = q02.b();
        n10 = R$id.v_top_bg_color;
        object2 = ((View)object2).findViewById(n10);
        object = ((View)object2).getLayoutParams();
        String string2 = "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams";
        Intrinsics.f(object, string2);
        object = (ConstraintLayout$b)object;
        int n11 = ((ViewGroup.MarginLayoutParams)object).height;
        if (n11 != n9) {
            ((ViewGroup.MarginLayoutParams)object).height = n11 = n9 + 300;
            ((View)object2).setLayoutParams((ViewGroup.LayoutParams)object);
        }
        object2 = q02.l.getLayoutParams();
        Intrinsics.f(object2, string2);
        object2 = (ConstraintLayout$b)object2;
        n10 = ((ViewGroup.MarginLayoutParams)object2).height;
        if (n10 != n9) {
            ((ViewGroup.MarginLayoutParams)object2).height = n9;
            view = q02.l;
            view.setLayoutParams((ViewGroup.LayoutParams)object2);
        }
    }

    public static final /* synthetic */ Fragment z0(UserProfileFragment userProfileFragment) {
        return userProfileFragment.U0();
    }

    private final void z1() {
        q0 q02 = (q0)this.getMViewBinding();
        if (q02 == null) {
            return;
        }
        UserProfileFragment$updateTopMaskHeight$tryUpdate$1 userProfileFragment$updateTopMaskHeight$tryUpdate$1 = new UserProfileFragment$updateTopMaskHeight$tryUpdate$1(q02, this);
        q02.b().post(userProfileFragment$updateTopMaskHeight$tryUpdate$1);
    }

    public q0 a1(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = q0.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initListener() {
        View.OnClickListener onClickListener;
        Object object = (q0)this.getMViewBinding();
        if (object != null && (object = ((q0)object).g) != null) {
            onClickListener = new a(this);
            ((View)object).setOnClickListener(onClickListener);
        }
        if ((object = (q0)this.getMViewBinding()) != null && (object = ((q0)object).j) != null) {
            onClickListener = new g();
            ((View)object).setOnClickListener(onClickListener);
        }
        if ((object = (q0)this.getMViewBinding()) != null && (object = ((q0)object).s) != null) {
            onClickListener = new h(this);
            ((View)object).setOnClickListener(onClickListener);
        }
        if ((object = (q0)this.getMViewBinding()) != null && (object = ((q0)object).t) != null) {
            onClickListener = new i(this);
            ((View)object).setOnClickListener(onClickListener);
        }
    }

    public void initViewData() {
        Object object;
        Object object2 = (q0)this.getMViewBinding();
        if (object2 != null && (object2 = ((q0)object2).d) != null) {
            object = new UserProfileFragment$g(this);
            ((ExpandView)object2).setExpandListener((ExpandView$c)object);
        }
        if ((object2 = (q0)this.getMViewBinding()) != null && (object2 = ((q0)object2).k) != null) {
            jg.c.e((View)object2);
        }
        if ((object2 = (q0)this.getMViewBinding()) != null && (object2 = ((q0)object2).b) != null) {
            object = new b(this);
            ((AppBarLayout)object2).addOnOffsetChangedListener((AppBarLayout$g)object);
        }
        if ((object2 = (q0)this.getMViewBinding()) != null && (object2 = ((q0)object2).g) != null) {
            object = new c(this);
            ((View)object2).setOnClickListener((View.OnClickListener)object);
        }
        if ((object2 = this.getActivity()) != null && (object2 = ((ComponentActivity)object2).getOnBackPressedDispatcher()) != null) {
            object = this.getViewLifecycleOwner();
            Intrinsics.g(object, "getViewLifecycleOwner(...)");
            UserProfileFragment$h userProfileFragment$h = new UserProfileFragment$h(this);
            ((OnBackPressedDispatcher)object2).i((u)object, userProfileFragment$h);
        }
        this.z1();
        object2 = (q0)this.getMViewBinding();
        if (object2 != null && (object2 = ((q0)object2).h) != null) {
            object = new d(this);
            ((View)object2).setOnClickListener((View.OnClickListener)object);
        }
    }

    public void initViewModel() {
        Object[] objectArray;
        int n8;
        Object object;
        Object object2 = this.getArguments();
        Object object3 = ILoginApi.class;
        String string2 = null;
        if (object2 == null || (object2 = ((BaseBundle)object2).getString((String)(object = "userId"))) == null) {
            object2 = new Object[]{};
            if ((object2 = (ILoginApi)TheRouter.d(object3, (Object[])object2)) != null && (object2 = object2.i()) != null) {
                object2 = ((UserInfo)object2).getUserId();
            } else {
                n8 = 0;
                object2 = null;
            }
        }
        this.c = object2;
        object2 = this.getArguments();
        if (object2 != null) {
            object = "fromOptId";
            object2 = ((BaseBundle)object2).getString((String)object);
        } else {
            n8 = 0;
            object2 = null;
        }
        this.d = object2;
        if (object2 != null && (object = this.getLogViewConfig()) != null && (object = ((hj.b)object).g()) != null) {
            objectArray = "from_opt_id";
            object2 = (String)((HashMap)object).put(objectArray, object2);
        }
        if ((object2 = this.getLogViewConfig()) != null && (object2 = ((hj.b)object2).g()) != null) {
            object = hj.i.a.i();
            objectArray = "page_from";
            object2 = (String)((HashMap)object2).put(objectArray, object);
        }
        if ((object2 = this.getLogViewConfig()) != null && (object2 = ((hj.b)object2).g()) != null) {
            object = "uploader_id";
            objectArray = this.c;
            object2 = ((HashMap)object2).put(object, objectArray);
        }
        if ((object2 = this.getLogViewConfig()) != null && (object2 = ((hj.b)object2).g()) != null) {
            boolean bl;
            object = this.c;
            objectArray = new Object[0];
            if ((object3 = (ILoginApi)TheRouter.d(object3, objectArray)) != null && (object3 = object3.i()) != null) {
                string2 = ((UserInfo)object3).getUserId();
            }
            object3 = (bl = Intrinsics.c(object, string2)) ? "me" : "others";
            string2 = "uploader_type";
            object2 = (String)((HashMap)object2).put(string2, object3);
        }
        if ((n8 = (object2 = (Collection)this.l).isEmpty()) == 0) {
            n8 = ((Number)this.l.get(0)).intValue();
            object2 = this.getString(n8);
            Intrinsics.g(object2, "getString(...)");
            object3 = this.getLogViewConfig();
            if (object3 != null && (object3 = ((hj.b)object3).g()) != null) {
                string2 = "page_tab_name";
                object2 = (String)((HashMap)object3).put(string2, object2);
            }
        }
        this.p1();
        object2 = this.X0();
        object3 = this.c;
        ((UserProfileViewModel)object2).p((String)object3);
        this.j1();
    }

    public hj.b newLogViewConfig() {
        hj.b b9 = new hj.b("Userpage", false, 2, null);
        return b9;
    }

    public void retryLoadData() {
        UserProfileViewModel userProfileViewModel = this.X0();
        String string2 = this.c;
        if (string2 == null) {
            string2 = "";
        }
        userProfileViewModel.p(string2);
    }

    public final void t1(PublishResult object) {
        int n8;
        this.x = object;
        if (object != null) {
            n8 = ((PublishResult)object).getState();
            object = n8;
        } else {
            n8 = 0;
            object = null;
        }
        if (object != null && (n8 = ((Integer)object).intValue()) == 0 && (object = (q0)this.getMViewBinding()) != null && (object = ((q0)object).h) != null) {
            f f9 = new f(this);
            long l8 = 1500L;
            ((View)object).postDelayed(f9, l8);
        }
    }
}

