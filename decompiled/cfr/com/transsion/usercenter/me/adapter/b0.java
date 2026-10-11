/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.me.adapter;

import ak.g;
import android.content.Context;
import android.content.res.Resources;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView$b0;
import com.blankj.utilcode.util.Utils;
import com.bumptech.glide.Glide;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.dialog.BaseDialog;
import com.transsion.baselib.kids.KidsAccountManager;
import com.transsion.baseui.widget.GradientBorderTagView;
import com.transsion.usercenter.R$drawable;
import com.transsion.usercenter.R$id;
import com.transsion.usercenter.R$layout;
import com.transsion.usercenter.R$mipmap;
import com.transsion.usercenter.R$string;
import com.transsion.usercenter.edit.ProfileEditCenterActivity;
import com.transsion.usercenter.edit.ProfileEditCenterActivity$a;
import com.transsion.usercenter.kids.AccountSwitchDialog;
import com.transsion.usercenter.kids.AccountSwitchDialog$a;
import com.transsion.usercenter.me.adapter.a0;
import com.transsion.usercenter.me.adapter.o;
import com.transsion.usercenter.me.adapter.y;
import com.transsion.usercenter.me.adapter.z;
import com.transsion.usercenter.me.u;
import com.transsion.usercenter.profile.bean.MeItemInfo;
import com.transsnet.loginapi.ILoginApi;
import com.transsnet.loginapi.bean.UserInfo;
import ej.f;
import ej.f$a;
import ej.f$b;
import java.io.File;
import jg.c;
import jn.e;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class b0
extends BaseItemProvider {
    private final o e;
    private UserInfo f;

    public b0() {
        this(null, 1, null);
    }

    public b0(o o8) {
        this.e = o8;
    }

    public /* synthetic */ b0(o o8, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 1) != 0) {
            o8 = null;
        }
        this(o8);
    }

    public static /* synthetic */ Unit A(b0 b02, View view) {
        return b0.I(b02, view);
    }

    private final boolean C() {
        int n8;
        UserInfo userInfo = this.f;
        if (userInfo != null && (userInfo == null || (n8 = userInfo.getUserType()) != 0)) {
            n8 = 0;
            userInfo = null;
        } else {
            n8 = 1;
        }
        return n8 != 0;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void D(BaseViewHolder var1_1, UserInfo var2_3) {
        block31: {
            block30: {
                block29: {
                    var3_4 = 1;
                    var4_5 = null;
                    var5_6 = KidsAccountManager.a.f();
                    var6_7 = R$id.nameTv;
                    var7_8 = (TextView)var1_1.getView(var6_7);
                    var8_9 = null;
                    if (var5_6 != null) {
                        var9_10 = var5_6.getName();
                    } else {
                        var10_11 = 0;
                        var9_10 = null;
                    }
                    var7_8.setText((CharSequence)var9_10);
                    var7_8.setCompoundDrawables(null, null, null, null);
                    var6_7 = R$id.safeKidsTv;
                    var7_8 = (GradientBorderTagView)var1_1.getView(var6_7);
                    var9_10 = ak.o.a;
                    var10_11 = var9_10.j();
                    var11_12 = 8;
                    if (var10_11 != 0) {
                        var10_11 = 0;
                        var9_10 = null;
                    } else {
                        var10_11 = var11_12;
                    }
                    var7_8.setVisibility(var10_11);
                    var9_10 = Utils.a().getResources();
                    var12_13 = R$string.user_switch_profile;
                    var9_10 = var9_10.getString(var12_13);
                    var13_14 = "getString(...)";
                    Intrinsics.g(var9_10, var13_14);
                    var7_8.setText((String)var9_10);
                    var6_7 = R$id.idTv;
                    var7_8 = (TextView)var1_1.getView(var6_7);
                    var9_10 = Utils.a().getResources();
                    var12_13 = R$string.user_id_show;
                    if (var2_3 != null) {
                        var2_3 = var2_3.getUsername();
                    } else {
                        var14_15 = 0;
                        var2_3 = null;
                    }
                    var15_16 = new Object[var3_4];
                    var15_16[0] = var2_3;
                    var2_3 = var9_10.getString(var12_13, var15_16);
                    var7_8.setText((CharSequence)var2_3);
                    var14_15 = R$id.genderTv;
                    var2_3 = (TextView)var1_1.getView(var14_15);
                    if (var5_6 != null) {
                        var7_8 = var5_6.getGender();
                    } else {
                        var6_7 = 0;
                        var7_8 = null;
                    }
                    if (var7_8 == null) {
                        var6_7 = 0;
                        var7_8 = null;
                    } else {
                        var6_7 = var5_6 != null && (var7_8 = var5_6.getGender()) != null && (var6_7 = var7_8.intValue()) == var3_4 ? R$mipmap.profile_man : R$mipmap.profile_female;
                    }
                    var2_3.setCompoundDrawablesWithIntrinsicBounds(var6_7, 0, 0, 0);
                    if (var5_6 != null && (var7_8 = var5_6.getAge()) != null) {
                        var6_7 = var7_8.intValue();
                    } else {
                        var6_7 = 0;
                        var7_8 = null;
                    }
                    var9_10 = "";
                    if (var6_7 <= 0) {
                        var2_3.setText((CharSequence)var9_10);
                    } else {
                        var7_8 = new SpannableStringBuilder((CharSequence)var9_10);
                        var9_10 = jn.e.a;
                        var9_10.b((SpannableStringBuilder)var7_8);
                        if (var5_6 != null) {
                            var9_10 = var5_6.getAge();
                        } else {
                            var10_11 = 0;
                            var9_10 = null;
                        }
                        var9_10 = String.valueOf(var9_10);
                        var7_8.append((CharSequence)var9_10);
                        var2_3.setText((CharSequence)var7_8);
                    }
                    if (var5_6 != null) {
                        var7_8 = var5_6.getGender();
                    } else {
                        var6_7 = 0;
                        var7_8 = null;
                    }
                    if (var7_8 != null) ** GOTO lbl-1000
                    if (var5_6 != null && (var7_8 = var5_6.getAge()) != null) {
                        var6_7 = var7_8.intValue();
                    } else {
                        var6_7 = 0;
                        var7_8 = null;
                    }
                    if (var6_7 <= 0) {
                        var6_7 = 0;
                        var7_8 = null;
                    } else lbl-1000:
                    // 2 sources

                    {
                        var6_7 = var3_4;
                    }
                    if (var6_7 != 0) {
                        var11_12 = 0;
                    }
                    var2_3.setVisibility(var11_12);
                    var14_15 = R$id.avatarIV;
                    var1_1 = (ImageView)var1_1.getView(var14_15);
                    if (var5_6 != null) {
                        var2_3 = var5_6.getAvatarLocalPath();
                    } else {
                        var14_15 = 0;
                        var2_3 = null;
                    }
                    if (var2_3 != null && (var16_17 = var2_3.length()) != 0) {
                        var3_4 = 0;
                        var17_18 = null;
                    }
                    if (var3_4 == 0) {
                        var17_18 = Glide.with(this.k());
                        var4_5 = new File((String)var2_3);
                        var2_3 = var17_18.load(var4_5);
                        var1_1 = var2_3.into((ImageView)var1_1);
                        Intrinsics.e(var1_1);
                        return;
                    }
                    try {
                        var2_3 = Result.Companion;
                        if (var1_1 == null) break block29;
                        var14_15 = R$drawable.ic_kids_avatar;
                        var1_1.setImageResource(var14_15);
                        var8_9 = Unit.a;
                    }
                    catch (Throwable var1_2) {
                        break block30;
                    }
                }
                var1_1 = Result.constructor-impl(var8_9);
                break block31;
            }
            var2_3 = Result.Companion;
            var1_1 = Result.constructor-impl(ResultKt.a(var1_2));
        }
        Result.box-impl(var1_1);
    }

    /*
     * WARNING - void declaration
     */
    private final void E(BaseViewHolder object, UserInfo object2) {
        Object object3;
        int n8;
        void var12_23;
        boolean bl;
        int n9 = 1;
        int n10 = R$id.loginTv;
        Object object4 = ((BaseViewHolder)object).getView(n10);
        int n11 = 8;
        ((View)object4).setVisibility(n11);
        n10 = R$id.avatarIV;
        ((BaseViewHolder)object).getView(n10).setVisibility(0);
        Object object5 = ((RecyclerView$b0)object).itemView;
        object4 = "itemView";
        Intrinsics.g(object5, (String)object4);
        Object[] objectArray = new y((UserInfo)object2, this);
        int n12 = 1;
        long l8 = 0L;
        c.c((View)object5, l8, (Function1)objectArray, n12, null);
        if (object2 == null) {
            return;
        }
        object4 = g.a;
        n10 = ((g)object4).b() ? 1 : 0;
        if (n10 != 0) {
            void var12_14;
            n10 = R$id.tvLoginMyChannel;
            object4 = ((BaseViewHolder)object).getView(n10);
            object5 = ak.o.a;
            boolean n82 = ((ak.o)object5).i();
            if (!n82) {
                boolean bl2 = false;
                object5 = null;
            } else {
                int n13 = n11;
            }
            ((View)object4).setVisibility((int)var12_14);
            n10 = R$id.tvLoginMyChannel;
            object4 = (TextView)((BaseViewHolder)object).getView(n10);
            object5 = new z((UserInfo)object2, (BaseViewHolder)object);
            ((View)object4).setOnClickListener((View.OnClickListener)object5);
        }
        n10 = R$id.safeKidsGroup;
        ((BaseViewHolder)object).getView(n10).setVisibility(0);
        object4 = new MeItemInfo(n9, object2);
        object5 = this.e;
        if (object5 != null && (object5 = ((o)object5).R1()) != null) {
            object5.invoke(object4);
        }
        n10 = R$id.safeKidsGroup;
        ((BaseViewHolder)object).getView(n10).setVisibility(0);
        object4 = new MeItemInfo(n9, object2);
        object5 = this.e;
        if (object5 != null && (object5 = ((o)object5).R1()) != null) {
            object5.invoke(object4);
        }
        if (bl = ((ak.o)(object4 = ak.o.a)).i()) {
            this.D((BaseViewHolder)object, (UserInfo)object2);
            return;
        }
        int n14 = R$id.nameTv;
        object5 = (TextView)((BaseViewHolder)object).getView(n14);
        String string2 = ((UserInfo)object2).getNickname();
        ((TextView)object5).setText(string2);
        int n15 = 0;
        string2 = null;
        ((TextView)object5).setCompoundDrawables(null, null, null, null);
        int n16 = R$id.safeKidsTv;
        object5 = (GradientBorderTagView)((BaseViewHolder)object).getView(n16);
        n10 = ((ak.o)object4).j() ? 1 : 0;
        if (n10 != 0) {
            n10 = 0;
            object4 = null;
        } else {
            n10 = n11;
        }
        ((View)object5).setVisibility(n10);
        object4 = ((Context)Utils.a()).getResources();
        n15 = R$string.user_safe_kids;
        object4 = ((Resources)object4).getString(n15);
        string2 = "getString(...)";
        Intrinsics.g(object4, string2);
        ((GradientBorderTagView)object5).setText((String)object4);
        n10 = R$id.idTv;
        object4 = (TextView)((BaseViewHolder)object).getView(n10);
        object5 = ((Context)Utils.a()).getResources();
        n15 = R$string.user_id_show;
        String string3 = ((UserInfo)object2).getUsername();
        objectArray = new Object[n9];
        objectArray[0] = string3;
        object5 = ((Resources)object5).getString(n15, objectArray);
        ((TextView)object4).setText((CharSequence)object5);
        n10 = R$id.genderTv;
        object4 = (TextView)((BaseViewHolder)object).getView(n10);
        int n17 = ((UserInfo)object2).getGender();
        if (n17 == 0) {
            boolean bl3 = false;
            object5 = null;
        } else {
            int n18 = ((UserInfo)object2).getGender();
            if (n18 == n9) {
                int n19 = R$mipmap.profile_man;
            } else {
                int n20 = R$mipmap.profile_female;
            }
        }
        ((TextView)object4).setCompoundDrawablesWithIntrinsicBounds((int)var12_23, 0, 0, 0);
        int n21 = ((UserInfo)object2).getAge();
        string2 = "";
        if (n21 <= 0) {
            ((TextView)object4).setText(string2);
        } else {
            object5 = new SpannableStringBuilder(string2);
            jn.e.a.b((SpannableStringBuilder)object5);
            n15 = ((UserInfo)object2).getAge();
            string2 = String.valueOf(n15);
            ((SpannableStringBuilder)object5).append(string2);
            ((TextView)object4).setText((CharSequence)object5);
        }
        int n22 = ((UserInfo)object2).getGender();
        if (n22 == 0 && (n8 = ((UserInfo)object2).getAge()) <= 0) {
            n9 = 0;
            object3 = null;
        }
        if (n9 != 0) {
            n11 = 0;
        }
        ((View)object4).setVisibility(n11);
        n9 = R$id.avatarIV;
        object = (ImageView)((BaseViewHolder)object).getView(n9);
        object3 = ej.f.a;
        object4 = ((View)object).getContext();
        Intrinsics.g(object4, "getContext(...)");
        object3 = ((f$a)object3).m((Context)object4);
        object2 = ((UserInfo)object2).getAvatar();
        object2 = ((f$b)object3).g((String)object2);
        n9 = com.tn.lib.widget.R$mipmap.profile_default_avatar;
        ((f$b)object2).i(n9).d((ImageView)object);
    }

    private static final Unit F(UserInfo object, b0 b02, View object2) {
        Object object3 = "it";
        Intrinsics.h(object2, (String)object3);
        int n8 = 1;
        object2 = new MeItemInfo(n8, object);
        Object object4 = ak.o.a;
        boolean bl = ((ak.o)object4).j();
        if (bl) {
            object = AccountSwitchDialog.g;
            bl = false;
            object = AccountSwitchDialog$a.b((AccountSwitchDialog$a)object, false, n8, null);
            object3 = b02.k();
            object4 = "AccountSwitchDialog";
            ((BaseDialog)object).X((Context)object3, (String)object4);
        } else {
            object3 = ProfileEditCenterActivity.b;
            object4 = b02.k();
            ((ProfileEditCenterActivity$a)object3).a((Context)object4, (UserInfo)object);
        }
        object = b02.e;
        if (object != null && (object = ((o)object).Q1()) != null) {
            object.invoke(object2);
        }
        return Unit.a;
    }

    private static final void G(UserInfo object, BaseViewHolder object2, View object3) {
        object3 = TheRouter.c("/profile/user_profile");
        object = ((UserInfo)object).getUserId();
        object = ((Navigator)object3).K("userId", (String)object);
        object2 = ((RecyclerView$b0)object2).itemView.getContext();
        Navigator.x((Navigator)object, (Context)object2, null, 2, null);
    }

    private final void H(BaseViewHolder baseViewHolder, UserInfo object) {
        int n8 = R$id.genderTv;
        View view = baseViewHolder.getView(n8);
        int n9 = 8;
        view.setVisibility(n9);
        n8 = R$id.avatarIV;
        baseViewHolder.getView(n8).setVisibility(n9);
        n8 = R$id.safeKidsGroup;
        baseViewHolder.getView(n8).setVisibility(n9);
        n8 = R$id.loginTv;
        View view2 = view = baseViewHolder.getView(n8);
        view2 = (TextView)view;
        n8 = 0;
        view = null;
        view2.setVisibility(0);
        int n10 = R$string.user_login;
        ((TextView)view2).setText(n10);
        a0 a02 = new a0(this);
        int n11 = 1;
        long l8 = 0L;
        c.c(view2, l8, a02, n11, null);
        view2 = baseViewHolder.itemView;
        n10 = 0;
        String string2 = null;
        view2.setOnClickListener(null);
        int n12 = R$id.nameTv;
        view2 = (TextView)baseViewHolder.getView(n12);
        int n13 = R$string.user_login_title;
        ((TextView)view2).setText(n13);
        ((TextView)view2).setCompoundDrawables(null, null, null, null);
        n12 = R$id.idTv;
        view2 = (TextView)baseViewHolder.getView(n12);
        Resources resources = ((Context)Utils.a()).getResources();
        int n14 = R$string.user_id_show;
        if (object != null) {
            string2 = object.getUsername();
        }
        object = new Object[]{string2};
        object = resources.getString(n14, object);
        ((TextView)view2).setText((CharSequence)object);
        int n15 = R$id.tvLoginMyChannel;
        baseViewHolder.getView(n15).setVisibility(n9);
    }

    private static final Unit I(b0 object, View object2) {
        Intrinsics.h(object2, "it");
        u.a.b("login");
        object2 = new Object[]{};
        Class<ILoginApi> clazz = ILoginApi.class;
        object2 = (ILoginApi)TheRouter.d(clazz, (Object[])object2);
        if (object2 != null) {
            object = ((BaseItemProvider)object).k();
            object2.j((Context)object);
        }
        return Unit.a;
    }

    public static /* synthetic */ Unit y(UserInfo userInfo, b0 b02, View view) {
        return b0.F(userInfo, b02, view);
    }

    public static /* synthetic */ void z(UserInfo userInfo, BaseViewHolder baseViewHolder, View view) {
        b0.G(userInfo, baseViewHolder, view);
    }

    public void B(BaseViewHolder baseViewHolder, MeItemInfo object) {
        boolean bl;
        Intrinsics.h(baseViewHolder, "helper");
        Object object2 = "item";
        Intrinsics.h(object, (String)object2);
        object = ((MeItemInfo)object).getData();
        boolean bl2 = object instanceof UserInfo;
        String string2 = null;
        if (bl2) {
            object = (UserInfo)object;
        } else {
            bl = false;
            object = null;
        }
        this.f = object;
        object2 = u.a;
        if (object != null) {
            string2 = ((UserInfo)object).getUserId();
        }
        ((u)object2).d(string2);
        bl = this.C();
        if (bl && !(bl = ((ak.o)(object = ak.o.a)).i())) {
            object = this.f;
            this.H(baseViewHolder, (UserInfo)object);
        } else {
            object = this.f;
            this.E(baseViewHolder, (UserInfo)object);
        }
    }

    public int l() {
        return 1;
    }

    public int m() {
        return R$layout.mine_item_header_layout;
    }
}

