package com.transsion.usercenter.me.adapter;

import android.content.Context;
import android.support.v4.media.session.c;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.content.b;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.widget.R$color;
import com.transsion.baselib.kids.KidsAccountManager;
import com.transsion.moviedetailapi.IMovieDetailService;
import com.transsion.usercenter.R$id;
import com.transsion.usercenter.R$layout;
import com.transsion.usercenter.kids.PinInputDialog;
import com.transsion.usercenter.me.u;
import com.transsion.usercenter.profile.bean.IconItemInfo;
import com.transsnet.loginapi.ILoginApi;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class k extends BaseItemProvider {

    /* renamed from: i  reason: collision with root package name */
    public static final a f69086i = new a((DefaultConstructorMarker) null);

    /* renamed from: e  reason: collision with root package name */
    private final o f69087e;

    /* renamed from: f  reason: collision with root package name */
    private final Lazy f69088f;

    /* renamed from: g  reason: collision with root package name */
    private final Lazy f69089g;

    /* renamed from: h  reason: collision with root package name */
    private final Lazy f69090h;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public k() {
        this((o) null, 1, (DefaultConstructorMarker) null);
    }

    private final void D(BaseViewHolder baseViewHolder, IconItemInfo iconItemInfo) {
        int i11;
        int i12;
        if (TextUtils.equals(iconItemInfo.getModuleName(), "linked_devices")) {
            i11 = dk.a.b(36);
        } else {
            i11 = dk.a.b(52);
        }
        ViewGroup.LayoutParams layoutParams = baseViewHolder.itemView.getLayoutParams();
        if (!(layoutParams == null || layoutParams.height == i11)) {
            layoutParams.height = i11;
            baseViewHolder.itemView.setLayoutParams(layoutParams);
        }
        if (TextUtils.equals(iconItemInfo.getModuleName(), "linked_devices")) {
            i12 = R$color.white_60;
        } else {
            i12 = R$color.text_03;
        }
        ((TextView) baseViewHolder.getView(R$id.desTv)).setTextColor(b.getColor(k(), i12));
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x00dc, code lost:
        if (r1.equals("like_list_type") == false) goto L_0x01de;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:63:0x0167, code lost:
        if (r1.equals("post_list_type") == false) goto L_0x01de;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:0x0171, code lost:
        if (ak.g.f50097a.b() == false) goto L_0x01a2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:67:0x017b, code lost:
        if (kotlin.jvm.internal.Intrinsics.c(r8.getDeepLink(), "post_list_type") == false) goto L_0x018d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:68:0x017d, code lost:
        com.therouter.router.Navigator.x(com.therouter.TheRouter.c("/postdetail/favorite"), r11.itemView.getContext(), (bg.c) null, 2, (java.lang.Object) null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:69:0x018d, code lost:
        new android.os.Bundle();
        com.therouter.router.Navigator.x(com.therouter.TheRouter.c("/ugc/likes"), r11.itemView.getContext(), (bg.c) null, 2, (java.lang.Object) null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:70:0x01a2, code lost:
        r11 = new android.os.Bundle();
        r11.putInt(com.cloud.tmc.integration.event.EventConstants.KEY_SOURCE, kotlin.jvm.internal.Intrinsics.c(r8.getDeepLink(), "post_list_type") ^ true ? 1 : 0);
        r0 = r9.G();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:71:0x01b9, code lost:
        if (r0 == null) goto L_0x01c5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:72:0x01bb, code lost:
        r0 = r0.i();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:73:0x01bf, code lost:
        if (r0 == null) goto L_0x01c5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:74:0x01c1, code lost:
        r4 = r0.getUserId();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:75:0x01c5, code lost:
        r11.putString("userId", r4);
        r0 = r9.H();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:76:0x01ce, code lost:
        if (r0 == null) goto L_0x01e7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:77:0x01d0, code lost:
        r0.b(r9.k(), r11, com.transsion.usercenter.profile.ProfileSubjectListViewModel.class, r8.getTitle());
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final kotlin.Unit F(com.transsion.usercenter.profile.bean.IconItemInfo r8, com.transsion.usercenter.me.adapter.k r9, com.transsion.usercenter.profile.bean.MeItemInfo r10, com.chad.library.adapter.base.viewholder.BaseViewHolder r11, android.view.View r12) {
        /*
            java.lang.String r0 = "it"
            kotlin.jvm.internal.Intrinsics.h(r12, r0)
            java.lang.String r12 = r8.getDeepLink()
            java.lang.String r0 = "my_activity_type"
            boolean r12 = kotlin.jvm.internal.Intrinsics.c(r12, r0)
            if (r12 == 0) goto L_0x001e
            com.transsion.usercenter.me.adapter.o r1 = r9.f69087e
            if (r1 == 0) goto L_0x001e
            kotlin.jvm.functions.Function1 r1 = r1.Q1()
            if (r1 == 0) goto L_0x001e
            r1.invoke(r10)
        L_0x001e:
            boolean r1 = r8.getCheckLogin()
            r2 = 1
            if (r1 == 0) goto L_0x0042
            com.transsnet.loginapi.ILoginApi r1 = r9.G()
            if (r1 == 0) goto L_0x0032
            boolean r1 = r1.a()
            if (r1 != r2) goto L_0x0032
            goto L_0x0042
        L_0x0032:
            com.transsnet.loginapi.ILoginApi r8 = r9.G()
            if (r8 == 0) goto L_0x003f
            android.content.Context r9 = r9.k()
            r8.j(r9)
        L_0x003f:
            kotlin.Unit r8 = kotlin.Unit.f74408a
            return r8
        L_0x0042:
            java.lang.String r1 = r8.getModuleName()
            if (r1 == 0) goto L_0x004d
            com.transsion.usercenter.me.u r3 = com.transsion.usercenter.me.u.f69151a
            r3.b(r1)
        L_0x004d:
            java.lang.String r1 = r8.getModuleName()
            java.lang.String r3 = "linked_devices"
            boolean r1 = android.text.TextUtils.equals(r1, r3)
            r3 = 2
            r4 = 0
            if (r1 == 0) goto L_0x007a
            java.lang.String r8 = "/profile/device_management"
            com.therouter.router.Navigator r8 = com.therouter.TheRouter.c(r8)
            android.view.View r11 = r11.itemView
            android.content.Context r11 = r11.getContext()
            com.therouter.router.Navigator.x(r8, r11, r4, r3, r4)
            com.transsion.usercenter.me.adapter.o r8 = r9.f69087e
            if (r8 == 0) goto L_0x0077
            kotlin.jvm.functions.Function1 r8 = r8.Q1()
            if (r8 == 0) goto L_0x0077
            r8.invoke(r10)
        L_0x0077:
            kotlin.Unit r8 = kotlin.Unit.f74408a
            return r8
        L_0x007a:
            java.lang.String r1 = r8.getModuleName()
            java.lang.String r5 = "tv_download_web_link"
            boolean r1 = android.text.TextUtils.equals(r1, r5)
            r5 = 0
            if (r1 == 0) goto L_0x00c5
            com.transsion.baselib.report.launch.b r12 = com.transsion.baselib.report.launch.b.f1681a
            com.tencent.mmkv.MMKV r12 = r12.b()
            java.lang.String r0 = "key_tv_download_web_link_clicked"
            r12.putBoolean(r0, r2)
            r8.setShowNewBadge(r5)
            int r8 = com.transsion.usercenter.R$id.newBadgeTv
            android.view.View r8 = r11.getView(r8)
            r12 = 8
            r8.setVisibility(r12)
            java.lang.String r8 = "/profile/tv_download_web_link"
            com.therouter.router.Navigator r8 = com.therouter.TheRouter.c(r8)
            java.lang.String r12 = "index"
            com.therouter.router.Navigator r8 = r8.F(r12, r5)
            android.view.View r11 = r11.itemView
            android.content.Context r11 = r11.getContext()
            com.therouter.router.Navigator.x(r8, r11, r4, r3, r4)
            com.transsion.usercenter.me.adapter.o r8 = r9.f69087e
            if (r8 == 0) goto L_0x00c2
            kotlin.jvm.functions.Function1 r8 = r8.Q1()
            if (r8 == 0) goto L_0x00c2
            r8.invoke(r10)
        L_0x00c2:
            kotlin.Unit r8 = kotlin.Unit.f74408a
            return r8
        L_0x00c5:
            java.lang.String r1 = r8.getDeepLink()
            if (r1 == 0) goto L_0x01de
            int r6 = r1.hashCode()
            java.lang.String r7 = "post_list_type"
            switch(r6) {
                case -2037279396: goto L_0x0163;
                case -1499034234: goto L_0x0148;
                case 391932183: goto L_0x012f;
                case 1085848142: goto L_0x0120;
                case 1211088224: goto L_0x00e0;
                case 1897178003: goto L_0x00d6;
                default: goto L_0x00d4;
            }
        L_0x00d4:
            goto L_0x01de
        L_0x00d6:
            java.lang.String r0 = "like_list_type"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L_0x016b
            goto L_0x01de
        L_0x00e0:
            java.lang.String r11 = "study_mode_type"
            boolean r11 = r1.equals(r11)
            if (r11 != 0) goto L_0x00ea
            goto L_0x01de
        L_0x00ea:
            com.transsion.baselib.kids.KidsAccountManager r8 = com.transsion.baselib.kids.KidsAccountManager.f52538a
            java.lang.String r8 = r8.e()
            if (r8 == 0) goto L_0x010a
            int r8 = r8.length()
            if (r8 != 0) goto L_0x00f9
            goto L_0x010a
        L_0x00f9:
            com.transsion.usercenter.kids.AccountSwitchDialog$a r8 = com.transsion.usercenter.kids.AccountSwitchDialog.f68872g
            com.transsion.usercenter.kids.AccountSwitchDialog r8 = com.transsion.usercenter.kids.AccountSwitchDialog.a.b(r8, r5, r2, r4)
            android.content.Context r11 = r9.k()
            java.lang.String r0 = "AccountSwitchDialog"
            r8.X(r11, r0)
            goto L_0x01e7
        L_0x010a:
            com.transsion.usercenter.kids.CreateKidsProfileDialog$a r1 = com.transsion.usercenter.kids.CreateKidsProfileDialog.f68879h
            r5 = 7
            r6 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            com.transsion.usercenter.kids.CreateKidsProfileDialog r8 = com.transsion.usercenter.kids.CreateKidsProfileDialog.a.b(r1, r2, r3, r4, r5, r6)
            android.content.Context r11 = r9.k()
            java.lang.String r0 = "CreateKidsProfileDialog"
            r8.X(r11, r0)
            goto L_0x01e7
        L_0x0120:
            java.lang.String r11 = "parental_pin_type"
            boolean r11 = r1.equals(r11)
            if (r11 != 0) goto L_0x012a
            goto L_0x01de
        L_0x012a:
            r9.M()
            goto L_0x01e7
        L_0x012f:
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L_0x0137
            goto L_0x01de
        L_0x0137:
            java.lang.String r8 = "/profile/my_activity"
            com.therouter.router.Navigator r8 = com.therouter.TheRouter.c(r8)
            android.view.View r11 = r11.itemView
            android.content.Context r11 = r11.getContext()
            com.therouter.router.Navigator.x(r8, r11, r4, r3, r4)
            goto L_0x01e7
        L_0x0148:
            java.lang.String r0 = "subscribe_list_type"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L_0x0152
            goto L_0x01de
        L_0x0152:
            java.lang.String r8 = "/subscription/my_subscription"
            com.therouter.router.Navigator r8 = com.therouter.TheRouter.c(r8)
            android.view.View r11 = r11.itemView
            android.content.Context r11 = r11.getContext()
            com.therouter.router.Navigator.x(r8, r11, r4, r3, r4)
            goto L_0x01e7
        L_0x0163:
            boolean r0 = r1.equals(r7)
            if (r0 != 0) goto L_0x016b
            goto L_0x01de
        L_0x016b:
            ak.g r0 = ak.g.f50097a
            boolean r0 = r0.b()
            if (r0 == 0) goto L_0x01a2
            java.lang.String r8 = r8.getDeepLink()
            boolean r8 = kotlin.jvm.internal.Intrinsics.c(r8, r7)
            if (r8 == 0) goto L_0x018d
            java.lang.String r8 = "/postdetail/favorite"
            com.therouter.router.Navigator r8 = com.therouter.TheRouter.c(r8)
            android.view.View r11 = r11.itemView
            android.content.Context r11 = r11.getContext()
            com.therouter.router.Navigator.x(r8, r11, r4, r3, r4)
            goto L_0x01e7
        L_0x018d:
            android.os.Bundle r8 = new android.os.Bundle
            r8.<init>()
            java.lang.String r8 = "/ugc/likes"
            com.therouter.router.Navigator r8 = com.therouter.TheRouter.c(r8)
            android.view.View r11 = r11.itemView
            android.content.Context r11 = r11.getContext()
            com.therouter.router.Navigator.x(r8, r11, r4, r3, r4)
            goto L_0x01e7
        L_0x01a2:
            android.os.Bundle r11 = new android.os.Bundle
            r11.<init>()
            java.lang.String r0 = r8.getDeepLink()
            boolean r0 = kotlin.jvm.internal.Intrinsics.c(r0, r7)
            r0 = r0 ^ r2
            java.lang.String r1 = "source"
            r11.putInt(r1, r0)
            com.transsnet.loginapi.ILoginApi r0 = r9.G()
            if (r0 == 0) goto L_0x01c5
            com.transsnet.loginapi.bean.UserInfo r0 = r0.i()
            if (r0 == 0) goto L_0x01c5
            java.lang.String r4 = r0.getUserId()
        L_0x01c5:
            java.lang.String r0 = "userId"
            r11.putString(r0, r4)
            com.transsion.moviedetailapi.IMovieDetailService r0 = r9.H()
            if (r0 == 0) goto L_0x01e7
            android.content.Context r1 = r9.k()
            java.lang.Class<com.transsion.usercenter.profile.ProfileSubjectListViewModel> r2 = com.transsion.usercenter.profile.ProfileSubjectListViewModel.class
            java.lang.String r8 = r8.getTitle()
            r0.b(r1, r11, r2, r8)
            goto L_0x01e7
        L_0x01de:
            java.lang.String r8 = r8.getDeepLink()
            if (r8 == 0) goto L_0x01e7
            ak.k.h(r8, r4, r2, r4)
        L_0x01e7:
            if (r12 != 0) goto L_0x01f6
            com.transsion.usercenter.me.adapter.o r8 = r9.f69087e
            if (r8 == 0) goto L_0x01f6
            kotlin.jvm.functions.Function1 r8 = r8.Q1()
            if (r8 == 0) goto L_0x01f6
            r8.invoke(r10)
        L_0x01f6:
            kotlin.Unit r8 = kotlin.Unit.f74408a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.usercenter.me.adapter.k.F(com.transsion.usercenter.profile.bean.IconItemInfo, com.transsion.usercenter.me.adapter.k, com.transsion.usercenter.profile.bean.MeItemInfo, com.chad.library.adapter.base.viewholder.BaseViewHolder, android.view.View):kotlin.Unit");
    }

    private final ILoginApi G() {
        return (ILoginApi) this.f69090h.getValue();
    }

    private final IMovieDetailService H() {
        return (IMovieDetailService) this.f69088f.getValue();
    }

    private final boolean I(String str) {
        if (TextUtils.equals(str, "linked_devices") || TextUtils.equals(str, "tv_download_web_link") || TextUtils.equals(str, "my_activity")) {
            return true;
        }
        return false;
    }

    /* access modifiers changed from: private */
    public static final aq.b J() {
        c.a(TheRouter.d(aq.b.class, new Object[0]));
        return null;
    }

    /* access modifiers changed from: private */
    public static final ILoginApi K() {
        return (ILoginApi) TheRouter.d(ILoginApi.class, new Object[0]);
    }

    /* access modifiers changed from: private */
    public static final IMovieDetailService L() {
        return (IMovieDetailService) TheRouter.d(IMovieDetailService.class, new Object[0]);
    }

    private final void M() {
        KidsAccountManager kidsAccountManager = KidsAccountManager.f52538a;
        String e11 = kidsAccountManager.e();
        if (e11 == null) {
            e11 = "";
        }
        if (kidsAccountManager.i()) {
            Navigator.x(TheRouter.c("/kids/pin_management").K("arg_kids_id", e11), (Context) null, (bg.c) null, 3, (Object) null);
        } else {
            PinInputDialog.a.b(PinInputDialog.f68901o, false, new j(e11), (Function0) null, 5, (Object) null).X(k(), "PinInputDialog");
        }
    }

    /* access modifiers changed from: private */
    public static final Unit N(String str, String str2) {
        Intrinsics.h(str2, "pin");
        KidsAccountManager.f52538a.p(str2);
        Navigator.x(TheRouter.c("/kids/pin_management").K("arg_kids_id", str), (Context) null, (bg.c) null, 3, (Object) null);
        return Unit.f74408a;
    }

    private final void O(String str) {
        if (I(str)) {
            u uVar = u.f69151a;
            if (str == null) {
                str = "";
            }
            uVar.a(str);
        }
    }

    /* JADX WARNING: type inference failed for: r11v18, types: [android.view.ViewGroup$LayoutParams] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* renamed from: E */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void b(com.chad.library.adapter.base.viewholder.BaseViewHolder r10, com.transsion.usercenter.profile.bean.MeItemInfo r11) {
        /*
            r9 = this;
            java.lang.String r0 = "helper"
            kotlin.jvm.internal.Intrinsics.h(r10, r0)
            java.lang.String r0 = "item"
            kotlin.jvm.internal.Intrinsics.h(r11, r0)
            java.lang.Object r0 = r11.getData()
            boolean r1 = r0 instanceof com.transsion.usercenter.profile.bean.IconItemInfo
            r2 = 0
            if (r1 == 0) goto L_0x0016
            com.transsion.usercenter.profile.bean.IconItemInfo r0 = (com.transsion.usercenter.profile.bean.IconItemInfo) r0
            goto L_0x0017
        L_0x0016:
            r0 = r2
        L_0x0017:
            if (r0 != 0) goto L_0x001a
            return
        L_0x001a:
            android.view.View r3 = r10.itemView
            java.lang.String r1 = "itemView"
            kotlin.jvm.internal.Intrinsics.g(r3, r1)
            com.transsion.usercenter.me.adapter.i r6 = new com.transsion.usercenter.me.adapter.i
            r6.<init>(r0, r9, r11, r10)
            r7 = 1
            r8 = 0
            r4 = 0
            jg.c.c(r3, r4, r6, r7, r8)
            int r11 = com.transsion.usercenter.R$id.titleTv
            android.view.View r11 = r10.getView(r11)
            android.widget.TextView r11 = (android.widget.TextView) r11
            java.lang.String r1 = r0.getTitle()
            r11.setText(r1)
            int r11 = com.transsion.usercenter.R$id.desTv
            android.view.View r11 = r10.getView(r11)
            android.widget.TextView r11 = (android.widget.TextView) r11
            java.lang.String r1 = r0.getDes()
            r11.setText(r1)
            int r11 = com.transsion.usercenter.R$id.divider
            android.view.View r11 = r10.getView(r11)
            boolean r1 = r0.getDivider()
            r3 = 8
            r4 = 0
            if (r1 == 0) goto L_0x005c
            r1 = r4
            goto L_0x005d
        L_0x005c:
            r1 = r3
        L_0x005d:
            r11.setVisibility(r1)
            int r11 = com.transsion.usercenter.R$id.bgView
            android.view.View r11 = r10.getView(r11)
            int r1 = r0.getBgRes()
            r11.setBackgroundResource(r1)
            int r11 = com.transsion.usercenter.R$id.icIV
            android.view.View r11 = r10.getView(r11)
            android.widget.ImageView r11 = (android.widget.ImageView) r11
            int r1 = r0.getIconRes()
            r11.setImageResource(r1)
            int r11 = com.transsion.usercenter.R$id.newBadgeTv
            android.view.View r11 = r10.getView(r11)
            boolean r1 = r0.getShowNewBadge()
            if (r1 == 0) goto L_0x008a
            r1 = r4
            goto L_0x008b
        L_0x008a:
            r1 = r3
        L_0x008b:
            r11.setVisibility(r1)
            r9.D(r10, r0)
            java.lang.String r11 = r0.getModuleName()
            r9.O(r11)
            android.view.View r11 = r10.itemView
            android.view.ViewGroup$LayoutParams r11 = r11.getLayoutParams()
            boolean r1 = r11 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r1 == 0) goto L_0x00a5
            r2 = r11
            android.view.ViewGroup$MarginLayoutParams r2 = (android.view.ViewGroup.MarginLayoutParams) r2
        L_0x00a5:
            if (r2 == 0) goto L_0x00ad
            int r11 = r0.getTop()
            r2.topMargin = r11
        L_0x00ad:
            java.lang.String r11 = r0.getModuleName()
            java.lang.String r0 = "setting"
            boolean r11 = android.text.TextUtils.equals(r11, r0)
            if (r11 == 0) goto L_0x00fe
            int r11 = com.transsion.usercenter.R$id.image_red_tips
            android.view.View r11 = r10.getView(r11)
            int r0 = com.transsion.usercenter.R$id.setting_tv_tips
            android.view.View r10 = r10.getView(r0)
            ak.o r0 = ak.o.f50104a
            boolean r0 = r0.j()
            r1 = 1
            if (r0 != 0) goto L_0x00de
            com.transsion.baselib.report.launch.b r0 = com.transsion.baselib.report.launch.b.f1681a
            com.tencent.mmkv.MMKV r0 = r0.b()
            java.lang.String r2 = "k_is_family_mode_badge"
            boolean r0 = r0.getBoolean(r2, r1)
            if (r0 == 0) goto L_0x00de
            r0 = r1
            goto L_0x00df
        L_0x00de:
            r0 = r4
        L_0x00df:
            com.transsion.version.update.UpdateManager$a r2 = com.transsion.version.update.UpdateManager.f69625f
            com.transsion.version.update.UpdateManager r2 = r2.a()
            boolean r2 = r2.g()
            if (r0 == 0) goto L_0x00ed
            r5 = r4
            goto L_0x00ee
        L_0x00ed:
            r5 = r3
        L_0x00ee:
            r11.setVisibility(r5)
            if (r0 != 0) goto L_0x00f6
            if (r2 == 0) goto L_0x00f6
            goto L_0x00f7
        L_0x00f6:
            r1 = r4
        L_0x00f7:
            if (r1 == 0) goto L_0x00fa
            r3 = r4
        L_0x00fa:
            r10.setVisibility(r3)
            goto L_0x0110
        L_0x00fe:
            int r11 = com.transsion.usercenter.R$id.setting_tv_tips
            android.view.View r11 = r10.getView(r11)
            r11.setVisibility(r3)
            int r11 = com.transsion.usercenter.R$id.image_red_tips
            android.view.View r10 = r10.getView(r11)
            r10.setVisibility(r3)
        L_0x0110:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.usercenter.me.adapter.k.b(com.chad.library.adapter.base.viewholder.BaseViewHolder, com.transsion.usercenter.profile.bean.MeItemInfo):void");
    }

    public int l() {
        return 5;
    }

    public int m() {
        return R$layout.mine_item_icon_layout;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k(o oVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : oVar);
    }

    public k(o oVar) {
        this.f69087e = oVar;
        this.f69088f = LazyKt.b(new f());
        this.f69089g = LazyKt.b(new g());
        this.f69090h = LazyKt.b(new h());
    }
}
