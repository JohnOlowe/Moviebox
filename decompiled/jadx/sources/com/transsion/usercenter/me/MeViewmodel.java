package com.transsion.usercenter.me;

import ak.g;
import android.app.Application;
import android.content.res.Resources;
import androidx.lifecycle.b;
import androidx.lifecycle.b0;
import androidx.lifecycle.u0;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.o;
import com.cloud.tmc.kernel.constants.TmcConstants;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.therouter.TheRouter;
import com.tn.lib.widget.R$color;
import com.tn.lib.widget.R$drawable;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.video.ShortTVPlayDao;
import com.transsion.baselib.db.video.UGCVideoDetailPlayDao;
import com.transsion.baselib.db.video.VideoDetailPlayDao;
import com.transsion.baselib.kids.KidsAccountManager;
import com.transsion.mb.config.manager.ConfigBean;
import com.transsion.memberapi.IMemberApi;
import com.transsion.memberapi.IPremiumApi;
import com.transsion.memberapi.MemberInfo;
import com.transsion.push.PushConstants;
import com.transsion.usercenter.R$string;
import com.transsion.usercenter.profile.bean.BffFavoriteInfo;
import com.transsion.usercenter.profile.bean.CountInfo;
import com.transsion.usercenter.profile.bean.IconItemInfo;
import com.transsion.usercenter.profile.bean.MeHistoryInfo;
import com.transsion.usercenter.profile.bean.MeItemInfo;
import com.transsion.usercenter.profile.bean.MineNoticeConfig;
import com.transsion.usercenter.profile.bean.MineNovel;
import com.transsion.usercenter.profile.bean.MinePageInfo;
import com.transsion.usercenter.profile.bean.MyGroup;
import com.transsion.usercenter.profile.bean.MySubject;
import com.transsion.usercenter.profile.bean.SubscribeInfo;
import com.transsion.usercenter.profile.bean.ZeroConfig;
import com.transsion.usercenter.profile.bean.ZeroInfo;
import com.transsion.usercenter.profile.d;
import com.transsnet.loginapi.ILoginApi;
import com.transsnet.loginapi.bean.UserInfo;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import lg.a;
import sm.f;
import zg.c;

/* compiled from: source */
public final class MeViewmodel extends b {

    /* renamed from: s  reason: collision with root package name */
    public static final a f69028s = new a((DefaultConstructorMarker) null);

    /* renamed from: b  reason: collision with root package name */
    private final Lazy f69029b = LazyKt.b(new v());

    /* renamed from: c  reason: collision with root package name */
    private final Lazy f69030c = LazyKt.b(new w());

    /* renamed from: d  reason: collision with root package name */
    private final Lazy f69031d = LazyKt.b(new x());

    /* renamed from: e  reason: collision with root package name */
    private final Lazy f69032e = LazyKt.b(new y());
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public final List f69033f = new ArrayList();
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public ZeroConfig f69034g;

    /* renamed from: h  reason: collision with root package name */
    private final Lazy f69035h = LazyKt.b(new z());

    /* renamed from: i  reason: collision with root package name */
    private MineNoticeConfig f69036i;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public final int f69037j = 10;

    /* renamed from: k  reason: collision with root package name */
    private final b0 f69038k = new b0();
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public volatile List f69039l = new ArrayList();

    /* renamed from: m  reason: collision with root package name */
    private final Lazy f69040m = LazyKt.b(new a0());

    /* renamed from: n  reason: collision with root package name */
    private final Lazy f69041n = LazyKt.b(new b0());

    /* renamed from: o  reason: collision with root package name */
    private final Lazy f69042o = LazyKt.b(new c0());
    /* access modifiers changed from: private */

    /* renamed from: p  reason: collision with root package name */
    public MinePageInfo f69043p;

    /* renamed from: q  reason: collision with root package name */
    private final b0 f69044q = new b0();

    /* renamed from: r  reason: collision with root package name */
    private t1 f69045r;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public MeViewmodel(Application application) {
        super(application);
        Intrinsics.h(application, MimeTypes.BASE_TYPE_APPLICATION);
    }

    private final void B() {
        String str;
        try {
            Result.Companion companion = Result.Companion;
            ConfigBean c11 = f.f2508c.a().c("free_buy_config", true);
            if (c11 != null) {
                str = c11.getValue();
            } else {
                str = null;
            }
            this.f69034g = (ZeroConfig) o.e(str, o.h(ZeroConfig.class, new Type[0]));
            Result.m1constructorimpl(Unit.f74408a);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            Result.m1constructorimpl(ResultKt.a(th2));
        }
    }

    private final IMemberApi D() {
        return (IMemberApi) this.f69032e.getValue();
    }

    private final IPremiumApi E() {
        return (IPremiumApi) this.f69031d.getValue();
    }

    /* access modifiers changed from: private */
    public final ILoginApi F() {
        return (ILoginApi) this.f69030c.getValue();
    }

    /* access modifiers changed from: private */
    public final com.transsion.usercenter.profile.b G() {
        return (com.transsion.usercenter.profile.b) this.f69029b.getValue();
    }

    /* access modifiers changed from: private */
    public final d H() {
        return (d) this.f69035h.getValue();
    }

    /* access modifiers changed from: private */
    public final void J() {
        String str;
        try {
            Result.Companion companion = Result.Companion;
            ConfigBean c11 = f.f2508c.a().c("mine_notice_config_key", true);
            if (c11 != null) {
                str = c11.getValue();
            } else {
                str = null;
            }
            this.f69036i = (MineNoticeConfig) o.e(str, o.h(MineNoticeConfig.class, new Type[0]));
            Result.m1constructorimpl(Unit.f74408a);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            Result.m1constructorimpl(ResultKt.a(th2));
        }
    }

    /* access modifiers changed from: private */
    public final ShortTVPlayDao K() {
        return (ShortTVPlayDao) this.f69041n.getValue();
    }

    /* access modifiers changed from: private */
    public final UGCVideoDetailPlayDao L() {
        return (UGCVideoDetailPlayDao) this.f69042o.getValue();
    }

    /* access modifiers changed from: private */
    public final VideoDetailPlayDao M() {
        return (VideoDetailPlayDao) this.f69040m.getValue();
    }

    /* access modifiers changed from: private */
    public static final IMemberApi N() {
        return (IMemberApi) TheRouter.d(IMemberApi.class, new Object[0]);
    }

    /* access modifiers changed from: private */
    public static final IPremiumApi O() {
        return (IPremiumApi) TheRouter.d(IPremiumApi.class, new Object[0]);
    }

    /* access modifiers changed from: private */
    public static final ILoginApi P() {
        return (ILoginApi) TheRouter.d(ILoginApi.class, new Object[0]);
    }

    /* access modifiers changed from: private */
    public static final com.transsion.usercenter.profile.b Q() {
        return (com.transsion.usercenter.profile.b) c.f2522e.a().h(com.transsion.usercenter.profile.b.class);
    }

    /* access modifiers changed from: private */
    public static final d R() {
        return (d) tw.b.f77242c.a().e(d.class);
    }

    private final void S() {
        UserInfo userInfo;
        ArrayList arrayList = new ArrayList();
        Resources resources = Utils.a().getResources();
        MinePageInfo minePageInfo = this.f69043p;
        if (minePageInfo == null || (userInfo = minePageInfo.getUserInfo()) == null) {
            ILoginApi F = F();
            if (F != null) {
                userInfo = F.i();
            } else {
                userInfo = null;
            }
        }
        arrayList.add(new MeItemInfo(1, userInfo));
        arrayList.add(new MeItemInfo(4, new MeHistoryInfo(this.f69039l)));
        IconItemInfo iconItemInfo = r4;
        IconItemInfo iconItemInfo2 = new IconItemInfo(resources.getString(R$string.user_switch_profile), (String) null, "study_mode_type", R$drawable.ic_me_switch_profile, com.transsion.baseui.R$drawable.bg_radius_bottom_6_color_white_6p, false, 0, false, "study_mode", false, 736, (DefaultConstructorMarker) null);
        arrayList.add(new MeItemInfo(5, iconItemInfo));
        this.f69044q.n(arrayList);
    }

    /* access modifiers changed from: private */
    public final void T() {
        UserInfo userInfo;
        MemberInfo memberInfo;
        MineNovel mineNovel;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        String str;
        String str2;
        String bottomContent;
        int i18;
        int i19;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        String str3;
        String noticeContent;
        SubscribeInfo subscribeInfo;
        Integer subscribeCount;
        CountInfo myComment;
        CountInfo myLike;
        CountInfo myPost;
        BffFavoriteInfo favoriteInfo;
        Integer favoriteCount;
        MySubject mySubject;
        MyGroup myGroup;
        ak.o oVar = ak.o.f50104a;
        if (oVar.i()) {
            S();
            return;
        }
        ArrayList arrayList = new ArrayList();
        MinePageInfo minePageInfo = this.f69043p;
        Resources resources = Utils.a().getResources();
        if (minePageInfo == null || (userInfo = minePageInfo.getUserInfo()) == null) {
            ILoginApi F = F();
            if (F != null) {
                userInfo = F.i();
            } else {
                userInfo = null;
            }
        }
        if (minePageInfo != null) {
            memberInfo = minePageInfo.getVipInfo();
        } else {
            memberInfo = null;
        }
        if (minePageInfo != null) {
            mineNovel = minePageInfo.getNovelEntry();
        } else {
            mineNovel = null;
        }
        if (minePageInfo == null || (myGroup = minePageInfo.getMyGroup()) == null) {
            i11 = 0;
        } else {
            i11 = myGroup.getCount();
        }
        if (minePageInfo == null || (mySubject = minePageInfo.getMySubject()) == null) {
            i12 = 0;
        } else {
            i12 = mySubject.getWantToSeeCount();
        }
        if (minePageInfo == null || (favoriteInfo = minePageInfo.getFavoriteInfo()) == null || (favoriteCount = favoriteInfo.getFavoriteCount()) == null) {
            i13 = 0;
        } else {
            i13 = favoriteCount.intValue();
        }
        if (minePageInfo == null || (myPost = minePageInfo.getMyPost()) == null) {
            i14 = 0;
        } else {
            i14 = myPost.getCount();
        }
        if (minePageInfo == null || (myLike = minePageInfo.getMyLike()) == null) {
            i15 = 0;
        } else {
            i15 = myLike.getCount();
        }
        if (minePageInfo == null || (myComment = minePageInfo.getMyComment()) == null) {
            i16 = 0;
        } else {
            i16 = myComment.getCount();
        }
        if (minePageInfo == null || (subscribeInfo = minePageInfo.getSubscribeInfo()) == null || (subscribeCount = subscribeInfo.getSubscribeCount()) == null) {
            i17 = 0;
        } else {
            i17 = subscribeCount.intValue();
        }
        arrayList.add(new MeItemInfo(1, userInfo));
        MineNoticeConfig mineNoticeConfig = this.f69036i;
        if (!(mineNoticeConfig == null || !mineNoticeConfig.getNoticeEnable() || (noticeContent = mineNoticeConfig.getNoticeContent()) == null || noticeContent.length() == 0)) {
            arrayList.add(new MeItemInfo(8, mineNoticeConfig));
        }
        if (memberInfo != null) {
            arrayList.add(new MeItemInfo(2, memberInfo));
            IPremiumApi E = E();
            if (E != null) {
                z10 = E.u();
            } else {
                z10 = false;
            }
            IPremiumApi E2 = E();
            if (E2 != null) {
                z11 = E2.k();
            } else {
                z11 = false;
            }
            ILoginApi F2 = F();
            if (F2 != null) {
                z12 = F2.a();
            } else {
                z12 = false;
            }
            IMemberApi D = D();
            if (D != null) {
                z13 = D.f();
            } else {
                z13 = false;
            }
            if (z12 && ((z10 || z11) && z13)) {
                String string = resources.getString(R$string.user_linked_devices);
                Integer deviceCount = memberInfo.getDeviceCount();
                if (deviceCount == null || (str3 = deviceCount.toString()) == null) {
                    str3 = "0";
                }
                arrayList.add(new MeItemInfo(5, new IconItemInfo(string, str3, (String) null, R$drawable.user_linked_devices_icon, com.transsion.baseui.R$drawable.bg_radius_bottom_6_color_white_6p, false, 0, false, "linked_devices", false, 704, (DefaultConstructorMarker) null)));
            }
            arrayList.add(new MeItemInfo(11, memberInfo));
        }
        ZeroInfo zeroInfo = (ZeroInfo) CollectionsKt.k0(this.f69033f);
        if (zeroInfo != null) {
            arrayList.add(new MeItemInfo(3, zeroInfo));
        }
        if (mineNovel != null) {
            arrayList.add(new MeItemInfo(7, mineNovel));
        }
        g gVar = g.f50097a;
        if (gVar.b()) {
            str = "/postdetail/favorite";
        } else {
            str = "/profile/see";
        }
        if (gVar.b()) {
            i12 = i13;
        }
        arrayList.add(new MeItemInfo(4, new MeHistoryInfo(this.f69039l)));
        if (gVar.b()) {
            arrayList.add(new MeItemInfo(5, new IconItemInfo(resources.getString(R$string.profile_my_subscribers), String.valueOf(i17), "subscribe_list_type", R$drawable.ic_me_subscriptions, R$color.white_6, true, 0, false, PushConstants.TOPIC_SUBSCRIBE, false, 704, (DefaultConstructorMarker) null)));
        }
        String string2 = resources.getString(R$string.profile_your_list);
        String valueOf = String.valueOf(i12);
        arrayList.add(new MeItemInfo(5, new IconItemInfo(string2, valueOf, "oneroom://com.community.oneroom" + str, R$drawable.ic_me_my_list, R$color.white_6, true, dk.a.b(0), false, "want_to_see", false, 640, (DefaultConstructorMarker) null)));
        arrayList.add(new MeItemInfo(6, (Object) null));
        arrayList.add(new MeItemInfo(5, new IconItemInfo(resources.getString(R$string.user_tv_download_web_link), (String) null, (String) null, R$drawable.ic_me_tv_download_web_link, com.transsion.baseui.R$drawable.bg_radius_bottom_6_color_white_6p, false, 0, false, "tv_download_web_link", com.transsion.baselib.report.launch.b.f1681a.b().getBoolean("key_tv_download_web_link_clicked", false) ^ true, PsExtractor.AUDIO_STREAM, (DefaultConstructorMarker) null)));
        String string3 = resources.getString(R$string.profile_my_room);
        String valueOf2 = String.valueOf(i11);
        ILoginApi F3 = F();
        if (F3 == null || !F3.a()) {
            str2 = "oneroom://com.community.oneroom/room/list?index=1";
        } else {
            str2 = "oneroom://com.community.oneroom/room/list";
        }
        arrayList.add(new MeItemInfo(5, new IconItemInfo(string3, valueOf2, str2, R$drawable.ic_me_room, com.transsion.baseui.R$drawable.bg_radius_top_6_color_white_6p, true, dk.a.b(8), false, "myrooms", false, 512, (DefaultConstructorMarker) null)));
        arrayList.add(new MeItemInfo(5, new IconItemInfo(resources.getString(com.tn.lib.widget.R$string.my_activity), String.valueOf(i14 + i15 + i16), "my_activity_type", R$drawable.ic_mine_activity, com.transsion.baseui.R$drawable.bg_radius_bottom_6_color_white_6p, false, 0, false, "my_activity", false, 608, (DefaultConstructorMarker) null)));
        arrayList.add(new MeItemInfo(5, new IconItemInfo(resources.getString(R$string.user_setting), (String) null, "oneroom://com.community.oneroom/profile/setting", R$drawable.ic_me_setting, com.transsion.baseui.R$drawable.bg_radius_top_6_color_white_6p, true, dk.a.b(8), false, "setting", false, 640, (DefaultConstructorMarker) null)));
        KidsAccountManager kidsAccountManager = KidsAccountManager.f52538a;
        String e11 = kidsAccountManager.e();
        if (!(e11 == null || e11.length() == 0 || !oVar.j())) {
            String string4 = resources.getString(R$string.user_parental_pin);
            if (!kidsAccountManager.i()) {
                i19 = R$string.user_parental_pin_hint;
            } else {
                i19 = R$string.user_parental_pin_hint_on;
            }
            IconItemInfo iconItemInfo = r7;
            IconItemInfo iconItemInfo2 = new IconItemInfo(string4, resources.getString(i19), "parental_pin_type", R$drawable.ic_user_kids_settings_pin, R$color.white_6, true, 0, false, "parental_pin", false, 704, (DefaultConstructorMarker) null);
            arrayList.add(new MeItemInfo(5, iconItemInfo));
        }
        if (oVar.j()) {
            String string5 = resources.getString(R$string.user_safe_kids);
            if (e11 == null || e11.length() == 0) {
                i18 = R$string.user_create_study_profile;
            } else {
                i18 = R$string.user_switch_profile;
            }
            arrayList.add(new MeItemInfo(5, new IconItemInfo(string5, resources.getString(i18), "study_mode_type", R$drawable.ic_me_study_mode, R$color.white_6, true, 0, false, "study_mode", false, 704, (DefaultConstructorMarker) null)));
        }
        arrayList.add(new MeItemInfo(5, new IconItemInfo(resources.getString(R$string.user_setting_feedback), (String) null, "oneroom://com.community.oneroom/profile/user_center_labels_feedback", R$drawable.ic_me_feedback, com.transsion.baseui.R$drawable.bg_radius_bottom_6_color_white_6p, false, 0, false, TmcConstants.MENU_KEY_FEEDBACK, false, 736, (DefaultConstructorMarker) null)));
        MineNoticeConfig mineNoticeConfig2 = this.f69036i;
        if (!(mineNoticeConfig2 == null || (bottomContent = mineNoticeConfig2.getBottomContent()) == null || bottomContent.length() == 0)) {
            arrayList.add(new MeItemInfo(9, mineNoticeConfig2));
        }
        this.f69044q.n(arrayList);
    }

    /* access modifiers changed from: private */
    public static final ShortTVPlayDao U() {
        AppDatabase.g1 g1Var = AppDatabase.f1616p;
        Application a11 = Utils.a();
        Intrinsics.g(a11, "getApp(...)");
        return g1Var.b(a11).x1();
    }

    /* access modifiers changed from: private */
    public static final UGCVideoDetailPlayDao V() {
        AppDatabase.g1 g1Var = AppDatabase.f1616p;
        Application a11 = Utils.a();
        Intrinsics.g(a11, "getApp(...)");
        return g1Var.b(a11).C1();
    }

    /* access modifiers changed from: private */
    public static final VideoDetailPlayDao W() {
        AppDatabase.g1 g1Var = AppDatabase.f1616p;
        Application a11 = Utils.a();
        Intrinsics.g(a11, "getApp(...)");
        return g1Var.b(a11).D1();
    }

    public final void A() {
        if (this.f69034g == null) {
            B();
        }
        a.C0299a aVar = lg.a.f27369a;
        ZeroConfig zeroConfig = this.f69034g;
        a.C0299a.f(aVar, "MeViewmodel", "zeroConfig:" + zeroConfig, false, 4, (Object) null);
        ZeroConfig zeroConfig2 = this.f69034g;
        if (zeroConfig2 != null && zeroConfig2.getEnable()) {
            t1 unused = k.d(u0.a(this), y0.b(), (CoroutineStart) null, new MeViewmodel$fetchPurchase$1(this, (Continuation<? super MeViewmodel$fetchPurchase$1>) null), 2, (Object) null);
        }
    }

    public final b0 C() {
        return this.f69038k;
    }

    public final b0 I() {
        return this.f69044q;
    }

    public final void y() {
        t1 unused = k.d(u0.a(this), y0.b(), (CoroutineStart) null, new MeViewmodel$fetchHistory$1(this, (Continuation<? super MeViewmodel$fetchHistory$1>) null), 2, (Object) null);
    }

    public final void z() {
        y();
        t1 t1Var = this.f69045r;
        if (t1Var != null) {
            t1.a.b(t1Var, (CancellationException) null, 1, (Object) null);
        }
        this.f69045r = k.d(u0.a(this), y0.b(), (CoroutineStart) null, new MeViewmodel$fetchProfile$1(this, (Continuation<? super MeViewmodel$fetchProfile$1>) null), 2, (Object) null);
    }
}
