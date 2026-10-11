package com.transsion.usercenter.me.adapter;

import ak.g;
import ak.o;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.blankj.utilcode.util.Utils;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.baseui.widget.GradientBorderTagView;
import com.transsion.usercenter.R$id;
import com.transsion.usercenter.R$layout;
import com.transsion.usercenter.R$mipmap;
import com.transsion.usercenter.R$string;
import com.transsion.usercenter.edit.ProfileEditCenterActivity;
import com.transsion.usercenter.kids.AccountSwitchDialog;
import com.transsion.usercenter.me.u;
import com.transsion.usercenter.profile.bean.MeItemInfo;
import com.transsion.web.api.WebConstants;
import com.transsnet.loginapi.ILoginApi;
import com.transsnet.loginapi.bean.UserInfo;
import ej.f;
import jg.c;
import jn.e;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class b0 extends BaseItemProvider {

    /* renamed from: e  reason: collision with root package name */
    private final o f69051e;

    /* renamed from: f  reason: collision with root package name */
    private UserInfo f69052f;

    public b0() {
        this((o) null, 1, (DefaultConstructorMarker) null);
    }

    private final boolean C() {
        UserInfo userInfo = this.f69052f;
        if (userInfo == null || (userInfo != null && userInfo.getUserType() == 0)) {
            return true;
        }
        return false;
    }

    /* JADX WARNING: Removed duplicated region for block: B:52:0x00ef  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x00fd  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x0102  */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x010f  */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x0128 A[SYNTHETIC, Splitter:B:63:0x0128] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void D(com.chad.library.adapter.base.viewholder.BaseViewHolder r10, com.transsnet.loginapi.bean.UserInfo r11) {
        /*
            r9 = this;
            r0 = 1
            r1 = 0
            com.transsion.baselib.kids.KidsAccountManager r2 = com.transsion.baselib.kids.KidsAccountManager.f52538a
            com.transsion.baselib.kids.KidsProfile r2 = r2.f()
            int r3 = com.transsion.usercenter.R$id.nameTv
            android.view.View r3 = r10.getView(r3)
            android.widget.TextView r3 = (android.widget.TextView) r3
            r4 = 0
            if (r2 == 0) goto L_0x0018
            java.lang.String r5 = r2.getName()
            goto L_0x0019
        L_0x0018:
            r5 = r4
        L_0x0019:
            r3.setText(r5)
            r3.setCompoundDrawables(r4, r4, r4, r4)
            int r3 = com.transsion.usercenter.R$id.safeKidsTv
            android.view.View r3 = r10.getView(r3)
            com.transsion.baseui.widget.GradientBorderTagView r3 = (com.transsion.baseui.widget.GradientBorderTagView) r3
            ak.o r5 = ak.o.f50104a
            boolean r5 = r5.j()
            r6 = 8
            if (r5 == 0) goto L_0x0033
            r5 = r1
            goto L_0x0034
        L_0x0033:
            r5 = r6
        L_0x0034:
            r3.setVisibility(r5)
            android.app.Application r5 = com.blankj.utilcode.util.Utils.a()
            android.content.res.Resources r5 = r5.getResources()
            int r7 = com.transsion.usercenter.R$string.user_switch_profile
            java.lang.String r5 = r5.getString(r7)
            java.lang.String r7 = "getString(...)"
            kotlin.jvm.internal.Intrinsics.g(r5, r7)
            r3.setText(r5)
            int r3 = com.transsion.usercenter.R$id.idTv
            android.view.View r3 = r10.getView(r3)
            android.widget.TextView r3 = (android.widget.TextView) r3
            android.app.Application r5 = com.blankj.utilcode.util.Utils.a()
            android.content.res.Resources r5 = r5.getResources()
            int r7 = com.transsion.usercenter.R$string.user_id_show
            if (r11 == 0) goto L_0x0066
            java.lang.String r11 = r11.getUsername()
            goto L_0x0067
        L_0x0066:
            r11 = r4
        L_0x0067:
            java.lang.Object[] r8 = new java.lang.Object[r0]
            r8[r1] = r11
            java.lang.String r11 = r5.getString(r7, r8)
            r3.setText(r11)
            int r11 = com.transsion.usercenter.R$id.genderTv
            android.view.View r11 = r10.getView(r11)
            android.widget.TextView r11 = (android.widget.TextView) r11
            if (r2 == 0) goto L_0x0081
            java.lang.Integer r3 = r2.getGender()
            goto L_0x0082
        L_0x0081:
            r3 = r4
        L_0x0082:
            if (r3 != 0) goto L_0x0086
            r3 = r1
            goto L_0x009a
        L_0x0086:
            if (r2 == 0) goto L_0x0098
            java.lang.Integer r3 = r2.getGender()
            if (r3 != 0) goto L_0x008f
            goto L_0x0098
        L_0x008f:
            int r3 = r3.intValue()
            if (r3 != r0) goto L_0x0098
            int r3 = com.transsion.usercenter.R$mipmap.profile_man
            goto L_0x009a
        L_0x0098:
            int r3 = com.transsion.usercenter.R$mipmap.profile_female
        L_0x009a:
            r11.setCompoundDrawablesWithIntrinsicBounds(r3, r1, r1, r1)
            if (r2 == 0) goto L_0x00aa
            java.lang.Integer r3 = r2.getAge()
            if (r3 == 0) goto L_0x00aa
            int r3 = r3.intValue()
            goto L_0x00ab
        L_0x00aa:
            r3 = r1
        L_0x00ab:
            java.lang.String r5 = ""
            if (r3 > 0) goto L_0x00b3
            r11.setText(r5)
            goto L_0x00cf
        L_0x00b3:
            android.text.SpannableStringBuilder r3 = new android.text.SpannableStringBuilder
            r3.<init>(r5)
            jn.e r5 = jn.e.f62268a
            r5.b(r3)
            if (r2 == 0) goto L_0x00c4
            java.lang.Integer r5 = r2.getAge()
            goto L_0x00c5
        L_0x00c4:
            r5 = r4
        L_0x00c5:
            java.lang.String r5 = java.lang.String.valueOf(r5)
            r3.append(r5)
            r11.setText(r3)
        L_0x00cf:
            if (r2 == 0) goto L_0x00d6
            java.lang.Integer r3 = r2.getGender()
            goto L_0x00d7
        L_0x00d6:
            r3 = r4
        L_0x00d7:
            if (r3 != 0) goto L_0x00ec
            if (r2 == 0) goto L_0x00e6
            java.lang.Integer r3 = r2.getAge()
            if (r3 == 0) goto L_0x00e6
            int r3 = r3.intValue()
            goto L_0x00e7
        L_0x00e6:
            r3 = r1
        L_0x00e7:
            if (r3 <= 0) goto L_0x00ea
            goto L_0x00ec
        L_0x00ea:
            r3 = r1
            goto L_0x00ed
        L_0x00ec:
            r3 = r0
        L_0x00ed:
            if (r3 == 0) goto L_0x00f0
            r6 = r1
        L_0x00f0:
            r11.setVisibility(r6)
            int r11 = com.transsion.usercenter.R$id.avatarIV
            android.view.View r10 = r10.getView(r11)
            android.widget.ImageView r10 = (android.widget.ImageView) r10
            if (r2 == 0) goto L_0x0102
            java.lang.String r11 = r2.getAvatarLocalPath()
            goto L_0x0103
        L_0x0102:
            r11 = r4
        L_0x0103:
            if (r11 == 0) goto L_0x010d
            int r2 = r11.length()
            if (r2 != 0) goto L_0x010c
            goto L_0x010d
        L_0x010c:
            r0 = r1
        L_0x010d:
            if (r0 != 0) goto L_0x0128
            android.content.Context r0 = r9.k()
            com.bumptech.glide.RequestManager r0 = com.bumptech.glide.Glide.with((android.content.Context) r0)
            java.io.File r1 = new java.io.File
            r1.<init>(r11)
            com.bumptech.glide.RequestBuilder r11 = r0.load((java.io.File) r1)
            com.bumptech.glide.request.target.ViewTarget r10 = r11.into((android.widget.ImageView) r10)
            kotlin.jvm.internal.Intrinsics.e(r10)
            goto L_0x0148
        L_0x0128:
            kotlin.Result$Companion r11 = kotlin.Result.Companion     // Catch:{ all -> 0x0134 }
            if (r10 == 0) goto L_0x0136
            int r11 = com.transsion.usercenter.R$drawable.ic_kids_avatar     // Catch:{ all -> 0x0134 }
            r10.setImageResource(r11)     // Catch:{ all -> 0x0134 }
            kotlin.Unit r4 = kotlin.Unit.f74408a     // Catch:{ all -> 0x0134 }
            goto L_0x0136
        L_0x0134:
            r10 = move-exception
            goto L_0x013b
        L_0x0136:
            java.lang.Object r10 = kotlin.Result.m1constructorimpl(r4)     // Catch:{ all -> 0x0134 }
            goto L_0x0145
        L_0x013b:
            kotlin.Result$Companion r11 = kotlin.Result.Companion
            java.lang.Object r10 = kotlin.ResultKt.a(r10)
            java.lang.Object r10 = kotlin.Result.m1constructorimpl(r10)
        L_0x0145:
            kotlin.Result.m0boximpl(r10)
        L_0x0148:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.usercenter.me.adapter.b0.D(com.chad.library.adapter.base.viewholder.BaseViewHolder, com.transsnet.loginapi.bean.UserInfo):void");
    }

    private final void E(BaseViewHolder baseViewHolder, UserInfo userInfo) {
        int i11;
        int i12;
        Function1<MeItemInfo, Unit> R1;
        Function1<MeItemInfo, Unit> R12;
        int i13;
        boolean z10 = true;
        int i14 = 8;
        baseViewHolder.getView(R$id.loginTv).setVisibility(8);
        baseViewHolder.getView(R$id.avatarIV).setVisibility(0);
        View view = baseViewHolder.itemView;
        Intrinsics.g(view, "itemView");
        c.c(view, 0, new y(userInfo, this), 1, (Object) null);
        if (userInfo != null) {
            if (g.f50097a.b()) {
                View view2 = baseViewHolder.getView(R$id.tvLoginMyChannel);
                if (!o.f50104a.i()) {
                    i13 = 0;
                } else {
                    i13 = 8;
                }
                view2.setVisibility(i13);
                ((TextView) baseViewHolder.getView(R$id.tvLoginMyChannel)).setOnClickListener(new z(userInfo, baseViewHolder));
            }
            baseViewHolder.getView(R$id.safeKidsGroup).setVisibility(0);
            MeItemInfo meItemInfo = new MeItemInfo(1, userInfo);
            o oVar = this.f69051e;
            if (!(oVar == null || (R12 = oVar.R1()) == null)) {
                R12.invoke(meItemInfo);
            }
            baseViewHolder.getView(R$id.safeKidsGroup).setVisibility(0);
            MeItemInfo meItemInfo2 = new MeItemInfo(1, userInfo);
            o oVar2 = this.f69051e;
            if (!(oVar2 == null || (R1 = oVar2.R1()) == null)) {
                R1.invoke(meItemInfo2);
            }
            o oVar3 = o.f50104a;
            if (oVar3.i()) {
                D(baseViewHolder, userInfo);
                return;
            }
            TextView textView = (TextView) baseViewHolder.getView(R$id.nameTv);
            textView.setText(userInfo.getNickname());
            textView.setCompoundDrawables((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
            GradientBorderTagView gradientBorderTagView = (GradientBorderTagView) baseViewHolder.getView(R$id.safeKidsTv);
            if (oVar3.j()) {
                i11 = 0;
            } else {
                i11 = 8;
            }
            gradientBorderTagView.setVisibility(i11);
            String string = Utils.a().getResources().getString(R$string.user_safe_kids);
            Intrinsics.g(string, "getString(...)");
            gradientBorderTagView.setText(string);
            ((TextView) baseViewHolder.getView(R$id.idTv)).setText(Utils.a().getResources().getString(R$string.user_id_show, new Object[]{userInfo.getUsername()}));
            TextView textView2 = (TextView) baseViewHolder.getView(R$id.genderTv);
            if (userInfo.getGender() == 0) {
                i12 = 0;
            } else if (userInfo.getGender() == 1) {
                i12 = R$mipmap.profile_man;
            } else {
                i12 = R$mipmap.profile_female;
            }
            textView2.setCompoundDrawablesWithIntrinsicBounds(i12, 0, 0, 0);
            if (userInfo.getAge() <= 0) {
                textView2.setText("");
            } else {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("");
                e.f62268a.b(spannableStringBuilder);
                spannableStringBuilder.append(String.valueOf(userInfo.getAge()));
                textView2.setText(spannableStringBuilder);
            }
            if (userInfo.getGender() == 0 && userInfo.getAge() <= 0) {
                z10 = false;
            }
            if (z10) {
                i14 = 0;
            }
            textView2.setVisibility(i14);
            ImageView imageView = (ImageView) baseViewHolder.getView(R$id.avatarIV);
            f.a aVar = f.f61182a;
            Context context = imageView.getContext();
            Intrinsics.g(context, "getContext(...)");
            aVar.m(context).g(userInfo.getAvatar()).i(com.tn.lib.widget.R$mipmap.profile_default_avatar).d(imageView);
        }
    }

    /* access modifiers changed from: private */
    public static final Unit F(UserInfo userInfo, b0 b0Var, View view) {
        Function1<MeItemInfo, Unit> Q1;
        Intrinsics.h(view, "it");
        MeItemInfo meItemInfo = new MeItemInfo(1, userInfo);
        if (o.f50104a.j()) {
            AccountSwitchDialog.a.b(AccountSwitchDialog.f68872g, false, 1, (Object) null).X(b0Var.k(), "AccountSwitchDialog");
        } else {
            ProfileEditCenterActivity.f68823b.a(b0Var.k(), userInfo);
        }
        o oVar = b0Var.f69051e;
        if (!(oVar == null || (Q1 = oVar.Q1()) == null)) {
            Q1.invoke(meItemInfo);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void G(UserInfo userInfo, BaseViewHolder baseViewHolder, View view) {
        Navigator.x(TheRouter.c("/profile/user_profile").K("userId", userInfo.getUserId()), baseViewHolder.itemView.getContext(), (bg.c) null, 2, (Object) null);
    }

    private final void H(BaseViewHolder baseViewHolder, UserInfo userInfo) {
        baseViewHolder.getView(R$id.genderTv).setVisibility(8);
        baseViewHolder.getView(R$id.avatarIV).setVisibility(8);
        baseViewHolder.getView(R$id.safeKidsGroup).setVisibility(8);
        TextView textView = (TextView) baseViewHolder.getView(R$id.loginTv);
        textView.setVisibility(0);
        textView.setText(R$string.user_login);
        c.c(textView, 0, new a0(this), 1, (Object) null);
        String str = null;
        baseViewHolder.itemView.setOnClickListener((View.OnClickListener) null);
        TextView textView2 = (TextView) baseViewHolder.getView(R$id.nameTv);
        textView2.setText(R$string.user_login_title);
        textView2.setCompoundDrawables((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
        TextView textView3 = (TextView) baseViewHolder.getView(R$id.idTv);
        Resources resources = Utils.a().getResources();
        int i11 = R$string.user_id_show;
        if (userInfo != null) {
            str = userInfo.getUsername();
        }
        textView3.setText(resources.getString(i11, new Object[]{str}));
        baseViewHolder.getView(R$id.tvLoginMyChannel).setVisibility(8);
    }

    /* access modifiers changed from: private */
    public static final Unit I(b0 b0Var, View view) {
        Intrinsics.h(view, "it");
        u.f69151a.b("login");
        ILoginApi iLoginApi = (ILoginApi) TheRouter.d(ILoginApi.class, new Object[0]);
        if (iLoginApi != null) {
            iLoginApi.j(b0Var.k());
        }
        return Unit.f74408a;
    }

    /* renamed from: B */
    public void b(BaseViewHolder baseViewHolder, MeItemInfo meItemInfo) {
        UserInfo userInfo;
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(meItemInfo, WebConstants.FIELD_ITEM);
        Object data = meItemInfo.getData();
        String str = null;
        if (data instanceof UserInfo) {
            userInfo = (UserInfo) data;
        } else {
            userInfo = null;
        }
        this.f69052f = userInfo;
        u uVar = u.f69151a;
        if (userInfo != null) {
            str = userInfo.getUserId();
        }
        uVar.d(str);
        if (!C() || o.f50104a.i()) {
            E(baseViewHolder, this.f69052f);
        } else {
            H(baseViewHolder, this.f69052f);
        }
    }

    public int l() {
        return 1;
    }

    public int m() {
        return R$layout.mine_item_header_layout;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b0(o oVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : oVar);
    }

    public b0(o oVar) {
        this.f69051e = oVar;
    }
}
