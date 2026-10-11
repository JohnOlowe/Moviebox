/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.me;

import ak.g;
import ak.o;
import android.app.Application;
import android.content.Context;
import android.content.res.Resources;
import androidx.lifecycle.b;
import androidx.lifecycle.u0;
import com.blankj.utilcode.util.Utils;
import com.tencent.mmkv.MMKV;
import com.therouter.TheRouter;
import com.tn.lib.widget.R$color;
import com.tn.lib.widget.R$drawable;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.AppDatabase$g1;
import com.transsion.baselib.db.video.ShortTVPlayDao;
import com.transsion.baselib.db.video.UGCVideoDetailPlayDao;
import com.transsion.baselib.db.video.VideoDetailPlayDao;
import com.transsion.baselib.kids.KidsAccountManager;
import com.transsion.mb.config.manager.ConfigBean;
import com.transsion.memberapi.IMemberApi;
import com.transsion.memberapi.IPremiumApi;
import com.transsion.memberapi.MemberInfo;
import com.transsion.usercenter.R$string;
import com.transsion.usercenter.me.MeViewmodel$a;
import com.transsion.usercenter.me.MeViewmodel$fetchHistory$1;
import com.transsion.usercenter.me.MeViewmodel$fetchProfile$1;
import com.transsion.usercenter.me.MeViewmodel$fetchPurchase$1;
import com.transsion.usercenter.me.a0;
import com.transsion.usercenter.me.b0;
import com.transsion.usercenter.me.c0;
import com.transsion.usercenter.me.v;
import com.transsion.usercenter.me.w;
import com.transsion.usercenter.me.x;
import com.transsion.usercenter.me.y;
import com.transsion.usercenter.me.z;
import com.transsion.usercenter.profile.bean.BffFavoriteInfo;
import com.transsion.usercenter.profile.bean.CountInfo;
import com.transsion.usercenter.profile.bean.IconItemInfo;
import com.transsion.usercenter.profile.bean.MeHistoryInfo;
import com.transsion.usercenter.profile.bean.MeItemInfo;
import com.transsion.usercenter.profile.bean.MineNoticeConfig;
import com.transsion.usercenter.profile.bean.MinePageInfo;
import com.transsion.usercenter.profile.bean.MyGroup;
import com.transsion.usercenter.profile.bean.MySubject;
import com.transsion.usercenter.profile.bean.SubscribeInfo;
import com.transsion.usercenter.profile.bean.ZeroConfig;
import com.transsion.usercenter.profile.bean.ZeroInfo;
import com.transsion.usercenter.profile.d;
import com.transsnet.loginapi.ILoginApi;
import dk.a;
import java.io.Serializable;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.Result$Companion;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.t1$a;
import kotlinx.coroutines.y0;
import lg.a$a;
import sm.f;
import sm.f$a;
import zg.c;

public final class MeViewmodel
extends b {
    public static final MeViewmodel$a s;
    private final Lazy b;
    private final Lazy c;
    private final Lazy d;
    private final Lazy e;
    private final List f;
    private ZeroConfig g;
    private final Lazy h;
    private MineNoticeConfig i;
    private final int j;
    private final androidx.lifecycle.b0 k;
    private volatile List l;
    private final Lazy m;
    private final Lazy n;
    private final Lazy o;
    private MinePageInfo p;
    private final androidx.lifecycle.b0 q;
    private t1 r;

    static {
        MeViewmodel$a meViewmodel$a;
        s = meViewmodel$a = new MeViewmodel$a(null);
    }

    public MeViewmodel(Application object) {
        Intrinsics.h(object, "application");
        super((Application)object);
        object = new v();
        this.b = object = LazyKt.b((Function0)object);
        object = new w();
        this.c = object = LazyKt.b((Function0)object);
        object = new x();
        this.d = object = LazyKt.b((Function0)object);
        object = new y();
        this.e = object = LazyKt.b((Function0)object);
        object = new ArrayList();
        this.f = object;
        object = new z();
        this.h = object = LazyKt.b((Function0)object);
        this.j = 10;
        this.k = object = new androidx.lifecycle.b0();
        object = new ArrayList();
        this.l = object;
        object = new a0();
        this.m = object = LazyKt.b((Function0)object);
        object = new b0();
        this.n = object = LazyKt.b((Function0)object);
        object = new c0();
        this.o = object = LazyKt.b((Function0)object);
        this.q = object = new androidx.lifecycle.b0();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void B() {
        Throwable throwable2;
        block2: {
            boolean bl;
            Object object;
            Object object2;
            try {
                object2 = Result.Companion;
                object2 = sm.f.c;
                object2 = ((f$a)object2).a();
                object = "free_buy_config";
                bl = true;
                object2 = ((f)object2).c((String)object, bl);
                object2 = object2 != null ? ((ConfigBean)object2).getValue() : null;
            }
            catch (Throwable throwable2) {
                break block2;
            }
            object = ZeroConfig.class;
            bl = false;
            Type[] typeArray = null;
            typeArray = new Type[]{};
            object = com.blankj.utilcode.util.o.h((Type)object, typeArray);
            object2 = com.blankj.utilcode.util.o.e((String)object2, (Type)object);
            this.g = object2 = (ZeroConfig)object2;
            object2 = Unit.a;
            Result.constructor-impl(object2);
            return;
        }
        Result$Companion result$Companion = Result.Companion;
        Object object = ResultKt.a(throwable2);
        Result.constructor-impl(object);
    }

    private final IMemberApi D() {
        return (IMemberApi)this.e.getValue();
    }

    private final IPremiumApi E() {
        return (IPremiumApi)this.d.getValue();
    }

    private final ILoginApi F() {
        return (ILoginApi)this.c.getValue();
    }

    private final com.transsion.usercenter.profile.b G() {
        return (com.transsion.usercenter.profile.b)this.b.getValue();
    }

    private final d H() {
        return (d)this.h.getValue();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void J() {
        Throwable throwable2;
        block2: {
            boolean bl;
            Object object;
            Object object2;
            try {
                object2 = Result.Companion;
                object2 = sm.f.c;
                object2 = ((f$a)object2).a();
                object = "mine_notice_config_key";
                bl = true;
                object2 = ((f)object2).c((String)object, bl);
                object2 = object2 != null ? ((ConfigBean)object2).getValue() : null;
            }
            catch (Throwable throwable2) {
                break block2;
            }
            object = MineNoticeConfig.class;
            bl = false;
            Type[] typeArray = null;
            typeArray = new Type[]{};
            object = com.blankj.utilcode.util.o.h((Type)object, typeArray);
            object2 = com.blankj.utilcode.util.o.e((String)object2, (Type)object);
            this.i = object2 = (MineNoticeConfig)object2;
            object2 = Unit.a;
            Result.constructor-impl(object2);
            return;
        }
        Result$Companion result$Companion = Result.Companion;
        Object object = ResultKt.a(throwable2);
        Result.constructor-impl(object);
    }

    private final ShortTVPlayDao K() {
        return (ShortTVPlayDao)this.n.getValue();
    }

    private final UGCVideoDetailPlayDao L() {
        return (UGCVideoDetailPlayDao)this.o.getValue();
    }

    private final VideoDetailPlayDao M() {
        return (VideoDetailPlayDao)this.m.getValue();
    }

    private static final IMemberApi N() {
        Object[] objectArray = new Object[]{};
        return (IMemberApi)TheRouter.d(IMemberApi.class, objectArray);
    }

    private static final IPremiumApi O() {
        Object[] objectArray = new Object[]{};
        return (IPremiumApi)TheRouter.d(IPremiumApi.class, objectArray);
    }

    private static final ILoginApi P() {
        Object[] objectArray = new Object[]{};
        return (ILoginApi)TheRouter.d(ILoginApi.class, objectArray);
    }

    private static final com.transsion.usercenter.profile.b Q() {
        return (com.transsion.usercenter.profile.b)zg.c.e.a().h(com.transsion.usercenter.profile.b.class);
    }

    private static final d R() {
        return (d)tw.b.c.a().e(d.class);
    }

    private final void S() {
        IconItemInfo iconItemInfo;
        MeViewmodel meViewmodel = this;
        ArrayList<Object> arrayList = new ArrayList<Object>();
        Resources resources = ((Context)Utils.a()).getResources();
        Object object = this.p;
        if (object == null || (object = ((MinePageInfo)object).getUserInfo()) == null) {
            object = this.F();
            object = object != null ? object.i() : null;
        }
        Serializable serializable = new MeItemInfo(1, object);
        arrayList.add(serializable);
        Object object2 = meViewmodel.l;
        serializable = new MeHistoryInfo((List)object2);
        object = new MeItemInfo(4, serializable);
        arrayList.add(object);
        int n8 = R$string.user_switch_profile;
        object2 = resources.getString(n8);
        int n9 = R$drawable.ic_me_switch_profile;
        int n10 = com.transsion.baseui.R$drawable.bg_radius_bottom_6_color_white_6p;
        serializable = iconItemInfo;
        int n11 = 736;
        iconItemInfo = new IconItemInfo((String)object2, null, "study_mode_type", n9, n10, false, 0, false, "study_mode", false, n11, null);
        object = new MeItemInfo(5, iconItemInfo);
        arrayList.add(object);
        meViewmodel.q.n(arrayList);
    }

    /*
     * Enabled aggressive block sorting
     */
    private final void T() {
        boolean bl;
        String string2;
        int n8;
        boolean bl2;
        Object object;
        int n9;
        int n10;
        int n11;
        Object object2;
        int n12;
        Object object3;
        Object object4;
        Object object5;
        String string3;
        int n13;
        int n14;
        int n15;
        Object object6;
        int n16;
        Object object7;
        int n17;
        CountInfo countInfo;
        int n18;
        Object object8;
        int n19;
        MySubject mySubject;
        int n20;
        Object object9;
        int n21;
        Object object10;
        int n22;
        Object object11;
        int n23;
        Object object12;
        MeViewmodel meViewmodel = this;
        Object object13 = ak.o.a;
        boolean bl3 = ((o)object13).i();
        if (bl3) {
            this.S();
            return;
        }
        ArrayList<Object> arrayList = new ArrayList<Object>();
        Object object14 = this.p;
        Resources resources = ((Context)Utils.a()).getResources();
        if (object14 == null || (object12 = ((MinePageInfo)object14).getUserInfo()) == null) {
            object12 = this.F();
            if (object12 != null) {
                object12 = object12.i();
            } else {
                n23 = 0;
                object12 = null;
            }
        }
        if (object14 != null) {
            object11 = ((MinePageInfo)object14).getVipInfo();
        } else {
            n22 = 0;
            object11 = null;
        }
        if (object14 != null) {
            object10 = ((MinePageInfo)object14).getNovelEntry();
        } else {
            n21 = 0;
            object10 = null;
        }
        if (object14 != null && (object9 = ((MinePageInfo)object14).getMyGroup()) != null) {
            n20 = ((MyGroup)object9).getCount();
        } else {
            n20 = 0;
            object9 = null;
        }
        if (object14 != null && (mySubject = ((MinePageInfo)object14).getMySubject()) != null) {
            n19 = mySubject.getWantToSeeCount();
        } else {
            n19 = 0;
            mySubject = null;
        }
        if (object14 != null && (object8 = ((MinePageInfo)object14).getFavoriteInfo()) != null && (object8 = ((BffFavoriteInfo)object8).getFavoriteCount()) != null) {
            n18 = (Integer)object8;
        } else {
            n18 = 0;
            object8 = null;
        }
        if (object14 != null && (countInfo = ((MinePageInfo)object14).getMyPost()) != null) {
            n17 = countInfo.getCount();
        } else {
            n17 = 0;
            countInfo = null;
        }
        if (object14 != null && (object7 = ((MinePageInfo)object14).getMyLike()) != null) {
            n16 = ((CountInfo)object7).getCount();
        } else {
            n16 = 0;
            object7 = null;
        }
        if (object14 != null && (object6 = ((MinePageInfo)object14).getMyComment()) != null) {
            n15 = ((CountInfo)object6).getCount();
        } else {
            n15 = 0;
            object6 = null;
        }
        if (object14 != null && (object14 = ((MinePageInfo)object14).getSubscribeInfo()) != null && (object14 = ((SubscribeInfo)object14).getSubscribeCount()) != null) {
            n14 = (Integer)object14;
        } else {
            n14 = 0;
            object14 = null;
        }
        int n24 = 1;
        Object object15 = new MeItemInfo(n24, object12);
        arrayList.add(object15);
        object15 = meViewmodel.i;
        n23 = 8;
        if (object15 != null && (n13 = ((MineNoticeConfig)object15).getNoticeEnable()) != 0 && (string3 = ((MineNoticeConfig)object15).getNoticeContent()) != null && (n13 = string3.length()) != 0) {
            object5 = new MeItemInfo(n23, object15);
            arrayList.add(object5);
        }
        if (object11 != null) {
            boolean bl4;
            boolean bl5;
            n23 = 2;
            object5 = new MeItemInfo(n23, object11);
            arrayList.add(object5);
            object12 = this.E();
            if (object12 != null) {
                n23 = object12.u() ? 1 : 0;
            } else {
                n23 = 0;
                object12 = null;
            }
            object5 = this.E();
            if (object5 != null) {
                n24 = object5.k() ? 1 : 0;
            } else {
                n24 = 0;
                object5 = null;
            }
            object4 = this.F();
            if (object4 != null) {
                bl5 = object4.a();
            } else {
                bl5 = false;
                object4 = null;
            }
            object3 = this.D();
            if (object3 != null) {
                bl4 = object3.f();
            } else {
                bl4 = false;
                object3 = null;
            }
            if (bl5 && (n23 != 0 || n24 != 0) && bl4) {
                n12 = R$string.user_linked_devices;
                object3 = resources.getString(n12);
                object15 = ((MemberInfo)object11).getDeviceCount();
                if (object15 == null || (object15 = ((Integer)object15).toString()) == null) {
                    object15 = "0";
                }
                object2 = object15;
                n11 = R$drawable.user_linked_devices_icon;
                n10 = com.transsion.baseui.R$drawable.bg_radius_bottom_6_color_white_6p;
                n9 = 704;
                object = null;
                bl2 = false;
                n8 = 0;
                string2 = "linked_devices";
                boolean bl6 = false;
                object4 = object5;
                object5 = new IconItemInfo((String)object3, (String)object15, null, n11, n10, false, 0, false, string2, false, n9, null);
                n12 = 5;
                object12 = new MeItemInfo(n12, object5);
                arrayList.add(object12);
            }
            n23 = 11;
            object15 = new MeItemInfo(n23, object11);
            arrayList.add(object15);
        }
        if ((object15 = (ZeroInfo)CollectionsKt.k0(meViewmodel.f)) != null) {
            n22 = 3;
            object12 = new MeItemInfo(n22, object15);
            arrayList.add(object12);
        }
        if (object10 != null) {
            n23 = 7;
            object15 = new MeItemInfo(n23, object10);
            arrayList.add(object15);
        }
        object12 = (n23 = (int)(((g)(object15 = ak.g.a)).b() ? 1 : 0)) != 0 ? "/postdetail/favorite" : "/profile/see";
        n22 = ((g)object15).b() ? 1 : 0;
        if (n22 != 0) {
            n19 = n18;
        }
        object5 = meViewmodel.l;
        object10 = new MeHistoryInfo((List)object5);
        n24 = 4;
        object11 = new MeItemInfo(n24, object10);
        arrayList.add(object11);
        n12 = ((g)object15).b();
        if (n12 != 0) {
            n21 = R$string.profile_my_subscribers;
            object3 = resources.getString(n21);
            object2 = String.valueOf(n14);
            n11 = R$drawable.ic_me_subscriptions;
            n10 = R$color.white_6;
            n9 = 704;
            object = "subscribe_list_type";
            bl2 = true;
            n8 = 0;
            string2 = "subscribe";
            boolean bl7 = false;
            object4 = object11;
            object11 = new IconItemInfo((String)object3, (String)object2, (String)object, n11, n10, bl2, 0, false, string2, false, n9, null);
            n14 = 5;
            object15 = new MeItemInfo(n14, object11);
            arrayList.add(object15);
        }
        n22 = R$string.profile_your_list;
        object3 = resources.getString(n22);
        object2 = String.valueOf(n19);
        object11 = new StringBuilder();
        ((StringBuilder)object11).append("oneroom://com.community.oneroom");
        ((StringBuilder)object11).append((String)object12);
        object = ((StringBuilder)object11).toString();
        n11 = R$drawable.ic_me_my_list;
        n10 = R$color.white_6;
        n8 = a.b(0);
        object4 = object15;
        object15 = new IconItemInfo((String)object3, (String)object2, (String)object, n11, n10, true, n8, false, "want_to_see", false, 640, null);
        object14 = new MeItemInfo(5, object15);
        arrayList.add(object14);
        n12 = 6;
        object14 = new MeItemInfo(n12, null);
        arrayList.add(object14);
        n23 = R$string.user_tv_download_web_link;
        object3 = resources.getString(n23);
        n11 = R$drawable.ic_me_tv_download_web_link;
        n10 = com.transsion.baseui.R$drawable.bg_radius_bottom_6_color_white_6p;
        object12 = com.transsion.baselib.report.launch.b.a.b();
        object11 = "key_tv_download_web_link_clicked";
        n21 = 0;
        object10 = null;
        n23 = ((MMKV)object12).getBoolean((String)object11, false) ? 1 : 0;
        n22 = 1;
        boolean bl8 = n23 ^ 1;
        n9 = 192;
        object = null;
        bl2 = false;
        n8 = 0;
        string2 = "tv_download_web_link";
        object4 = object15;
        object15 = new IconItemInfo((String)object3, null, null, n11, n10, false, 0, false, string2, bl8, n9, null);
        object14 = new MeItemInfo(5, object15);
        arrayList.add(object14);
        n23 = R$string.profile_my_room;
        object3 = resources.getString(n23);
        object2 = String.valueOf(n20);
        object12 = this.F();
        object12 = object12 != null && (n23 = (int)(object12.a() ? 1 : 0)) == (n22 = 1) ? "oneroom://com.community.oneroom/room/list" : "oneroom://com.community.oneroom/room/list?index=1";
        object = object12;
        n11 = R$drawable.ic_me_room;
        n10 = com.transsion.baseui.R$drawable.bg_radius_top_6_color_white_6p;
        n8 = a.b(8);
        boolean bl9 = false;
        object4 = object15;
        object15 = new IconItemInfo((String)object3, (String)object2, (String)object12, n11, n10, true, n8, false, "myrooms", false, 512, null);
        object14 = new MeItemInfo(5, object15);
        arrayList.add(object14);
        n17 = n17 + n16 + n15;
        n23 = com.tn.lib.widget.R$string.my_activity;
        object3 = resources.getString(n23);
        object2 = String.valueOf(n17);
        n11 = R$drawable.ic_mine_activity;
        n10 = com.transsion.baseui.R$drawable.bg_radius_bottom_6_color_white_6p;
        n9 = 608;
        object = "my_activity_type";
        bl2 = false;
        n8 = 0;
        string2 = "my_activity";
        object4 = object15;
        object15 = new IconItemInfo((String)object3, (String)object2, (String)object, n11, n10, false, 0, false, string2, false, n9, null);
        object14 = new MeItemInfo(5, object15);
        arrayList.add(object14);
        n12 = R$string.user_setting;
        object11 = resources.getString(n12);
        n20 = R$drawable.ic_me_setting;
        n19 = com.transsion.baseui.R$drawable.bg_radius_top_6_color_white_6p;
        n12 = 8;
        n17 = a.b(n12);
        int n25 = 640;
        n13 = 0;
        string3 = null;
        n21 = 0;
        object10 = null;
        object5 = "oneroom://com.community.oneroom/profile/setting";
        n18 = 1;
        n16 = 0;
        object7 = null;
        object6 = "setting";
        int n26 = 0;
        String string4 = null;
        object12 = object15;
        object15 = new IconItemInfo((String)object11, null, (String)object5, n20, n19, n18 != 0, n17, false, (String)object6, false, n25, null);
        n23 = 5;
        object14 = new MeItemInfo(n23, object15);
        arrayList.add(object14);
        object14 = KidsAccountManager.a;
        object15 = ((KidsAccountManager)object14).e();
        if (object15 != null && (n23 = object15.length()) != 0 && (n23 = (int)(((o)object13).j() ? 1 : 0)) != 0) {
            n22 = R$string.user_parental_pin;
            object10 = resources.getString(n22);
            n14 = ((KidsAccountManager)object14).i() ? 1 : 0;
            n14 = n14 == 0 ? R$string.user_parental_pin_hint : R$string.user_parental_pin_hint_on;
            object5 = object14 = resources.getString(n14);
            n19 = R$drawable.ic_user_kids_settings_pin;
            n18 = R$color.white_6;
            n13 = 704;
            object9 = "parental_pin_type";
            n17 = 1;
            n16 = 0;
            object7 = null;
            object14 = null;
            string4 = "parental_pin";
            n25 = 0;
            object11 = object6;
            n15 = 0;
            object6 = null;
            object11 = new IconItemInfo((String)object10, (String)object5, (String)object9, n19, n18, n17 != 0, 0, false, string4, false, n13, null);
            n14 = 5;
            object12 = new MeItemInfo(n14, object11);
            arrayList.add(object12);
        }
        if (bl = ((o)object13).j()) {
            n23 = R$string.user_safe_kids;
            object11 = resources.getString(n23);
            n12 = object15 != null && (n12 = object15.length()) != 0 ? R$string.user_switch_profile : R$string.user_create_study_profile;
            object10 = object15 = resources.getString(n12);
            n20 = R$drawable.ic_me_study_mode;
            n19 = R$color.white_6;
            n25 = 704;
            n13 = 0;
            string3 = null;
            object5 = "study_mode_type";
            n18 = 1;
            n17 = 0;
            countInfo = null;
            n16 = 0;
            object7 = null;
            object6 = "study_mode";
            n26 = 0;
            string4 = null;
            object12 = object14;
            object14 = new IconItemInfo((String)object11, (String)object15, (String)object5, n20, n19, n18 != 0, 0, false, (String)object6, false, n25, null);
            n12 = 5;
            object13 = new MeItemInfo(n12, object14);
            arrayList.add(object13);
        }
        n12 = R$string.user_setting_feedback;
        object12 = resources.getString(n12);
        n24 = R$drawable.ic_me_feedback;
        n20 = com.transsion.baseui.R$drawable.bg_radius_bottom_6_color_white_6p;
        n26 = 736;
        n25 = 0;
        n22 = 0;
        object11 = null;
        object10 = "oneroom://com.community.oneroom/profile/user_center_labels_feedback";
        n19 = 0;
        mySubject = null;
        n18 = 0;
        object8 = null;
        n17 = 0;
        countInfo = null;
        object7 = "feedback";
        n15 = 0;
        object6 = null;
        object15 = object14;
        object14 = new IconItemInfo((String)object12, null, (String)object10, n24, n20, false, 0, false, (String)object7, false, n26, null);
        int n27 = 5;
        object13 = new MeItemInfo(n27, object14);
        arrayList.add(object13);
        object13 = meViewmodel.i;
        if (object13 != null && (object14 = ((MineNoticeConfig)object13).getBottomContent()) != null && (n14 = object14.length()) != 0) {
            n27 = 9;
            object14 = new MeItemInfo(n27, object13);
            arrayList.add(object14);
        }
        meViewmodel.q.n(arrayList);
    }

    private static final ShortTVPlayDao U() {
        AppDatabase$g1 appDatabase$g1 = AppDatabase.p;
        Application application = Utils.a();
        Intrinsics.g(application, "getApp(...)");
        return appDatabase$g1.b(application).x1();
    }

    private static final UGCVideoDetailPlayDao V() {
        AppDatabase$g1 appDatabase$g1 = AppDatabase.p;
        Application application = Utils.a();
        Intrinsics.g(application, "getApp(...)");
        return appDatabase$g1.b(application).C1();
    }

    private static final VideoDetailPlayDao W() {
        AppDatabase$g1 appDatabase$g1 = AppDatabase.p;
        Application application = Utils.a();
        Intrinsics.g(application, "getApp(...)");
        return appDatabase$g1.b(application).D1();
    }

    public static /* synthetic */ IPremiumApi c() {
        return MeViewmodel.O();
    }

    public static /* synthetic */ ShortTVPlayDao d() {
        return MeViewmodel.U();
    }

    public static /* synthetic */ ILoginApi e() {
        return MeViewmodel.P();
    }

    public static /* synthetic */ com.transsion.usercenter.profile.b f() {
        return MeViewmodel.Q();
    }

    public static /* synthetic */ d g() {
        return MeViewmodel.R();
    }

    public static /* synthetic */ IMemberApi h() {
        return MeViewmodel.N();
    }

    public static /* synthetic */ UGCVideoDetailPlayDao i() {
        return MeViewmodel.V();
    }

    public static /* synthetic */ VideoDetailPlayDao j() {
        return MeViewmodel.W();
    }

    public static final /* synthetic */ int k(MeViewmodel meViewmodel) {
        return meViewmodel.j;
    }

    public static final /* synthetic */ List l(MeViewmodel meViewmodel) {
        return meViewmodel.l;
    }

    public static final /* synthetic */ ILoginApi m(MeViewmodel meViewmodel) {
        return meViewmodel.F();
    }

    public static final /* synthetic */ com.transsion.usercenter.profile.b n(MeViewmodel meViewmodel) {
        return meViewmodel.G();
    }

    public static final /* synthetic */ d o(MeViewmodel meViewmodel) {
        return meViewmodel.H();
    }

    public static final /* synthetic */ void p(MeViewmodel meViewmodel) {
        meViewmodel.J();
    }

    public static final /* synthetic */ ShortTVPlayDao q(MeViewmodel meViewmodel) {
        return meViewmodel.K();
    }

    public static final /* synthetic */ UGCVideoDetailPlayDao r(MeViewmodel meViewmodel) {
        return meViewmodel.L();
    }

    public static final /* synthetic */ VideoDetailPlayDao s(MeViewmodel meViewmodel) {
        return meViewmodel.M();
    }

    public static final /* synthetic */ ZeroConfig t(MeViewmodel meViewmodel) {
        return meViewmodel.g;
    }

    public static final /* synthetic */ List u(MeViewmodel meViewmodel) {
        return meViewmodel.f;
    }

    public static final /* synthetic */ void v(MeViewmodel meViewmodel) {
        meViewmodel.T();
    }

    public static final /* synthetic */ void w(MeViewmodel meViewmodel, List list2) {
        meViewmodel.l = list2;
    }

    public static final /* synthetic */ void x(MeViewmodel meViewmodel, MinePageInfo minePageInfo) {
        meViewmodel.p = minePageInfo;
    }

    public final void A() {
        boolean bl;
        boolean bl2;
        ZeroConfig zeroConfig = this.g;
        if (zeroConfig == null) {
            this.B();
        }
        a$a a$a = lg.a.a;
        zeroConfig = this.g;
        Object object = new StringBuilder();
        ((StringBuilder)object).append("zeroConfig:");
        ((StringBuilder)object).append(zeroConfig);
        Object object2 = ((StringBuilder)object).toString();
        int n8 = 4;
        int n9 = 0;
        object = "MeViewmodel";
        a$a.f(a$a, (String)object, (String)object2, false, n8, null);
        zeroConfig = this.g;
        if (zeroConfig != null && (bl2 = zeroConfig.getEnable()) == (bl = true)) {
            object = u0.a(this);
            object2 = y0.b();
            bl2 = false;
            zeroConfig = null;
            MeViewmodel$fetchPurchase$1 meViewmodel$fetchPurchase$1 = new MeViewmodel$fetchPurchase$1(this, null);
            n9 = 2;
            kotlinx.coroutines.i.d((n0)object, (CoroutineContext)object2, null, meViewmodel$fetchPurchase$1, n9, null);
        }
    }

    public final androidx.lifecycle.b0 C() {
        return this.k;
    }

    public final androidx.lifecycle.b0 I() {
        return this.q;
    }

    public final void y() {
        n0 n02 = u0.a(this);
        i0 i02 = y0.b();
        MeViewmodel$fetchHistory$1 meViewmodel$fetchHistory$1 = new MeViewmodel$fetchHistory$1(this, null);
        kotlinx.coroutines.i.d(n02, i02, null, meViewmodel$fetchHistory$1, 2, null);
    }

    public final void z() {
        this.y();
        t1 t12 = this.r;
        if (t12 != null) {
            int n8 = 1;
            t1$a.b(t12, null, n8, null);
        }
        n0 n02 = u0.a(this);
        i0 i02 = y0.b();
        MeViewmodel$fetchProfile$1 meViewmodel$fetchProfile$1 = new MeViewmodel$fetchProfile$1(this, null);
        this.r = t12 = kotlinx.coroutines.i.d(n02, i02, null, meViewmodel$fetchProfile$1, 2, null);
    }
}

