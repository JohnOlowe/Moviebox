/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.me.adapter;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView$b0;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.view.RoundedLinearLayout;
import com.tn.lib.widget.R$color;
import com.tn.lib.widget.R$drawable;
import com.transsion.baselib.helper.f;
import com.transsion.memberapi.IMemberApi;
import com.transsion.memberapi.IPremiumApi;
import com.transsion.memberapi.MemberInfo;
import com.transsion.memberapi.MembershipDetailType;
import com.transsion.usercenter.R$id;
import com.transsion.usercenter.R$layout;
import com.transsion.usercenter.R$string;
import com.transsion.usercenter.me.adapter.c0;
import com.transsion.usercenter.me.adapter.d0;
import com.transsion.usercenter.me.adapter.e0;
import com.transsion.usercenter.me.adapter.f0$a;
import com.transsion.usercenter.me.adapter.o;
import com.transsion.usercenter.me.u;
import com.transsion.usercenter.profile.bean.MeItemInfo;
import com.transsnet.loginapi.ILoginApi;
import gk.b;
import java.util.UUID;
import jg.c;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import lg.a$a;

public final class f0
extends BaseItemProvider {
    private final o e;
    private LinearLayout f;
    private LinearLayout g;
    private ViewGroup h;
    private TextView i;
    private TextView j;
    private RoundedLinearLayout k;
    private final String l;

    public f0() {
        this(null, 1, null);
    }

    public f0(o object) {
        this.e = object;
        object = UUID.randomUUID().toString();
        Intrinsics.g(object, "toString(...)");
        this.l = object;
    }

    public /* synthetic */ f0(o o8, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 1) != 0) {
            o8 = null;
        }
        this(o8);
    }

    public static /* synthetic */ Unit A(f0 f02, MemberInfo memberInfo, BaseViewHolder baseViewHolder, MeItemInfo meItemInfo, View view) {
        return f0.C(f02, memberInfo, baseViewHolder, meItemInfo, view);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private final void B(MemberInfo var1_1, MeItemInfo var2_2, BaseViewHolder var3_3) {
        var4_4 = this;
        var5_5 = var1_1;
        var6_6 = var2_2;
        var7_7 = var3_3;
        var8_8 = 1;
        var9_9 = lg.a.a;
        var10_10 = new Class<IMemberApi>();
        var10_10.append("member detail is ");
        var10_10.append((Object)var1_1);
        var10_10 = var10_10.toString();
        var11_11 = 0;
        var12_12 = null;
        var13_13 = 0;
        var14_14 = 2;
        var15_15 = 0;
        var16_16 = null;
        a$a.g((a$a)var9_9, (String)var10_10, false, var14_14, null);
        if (var1_1 != null) {
            var9_9 = var1_1.getDaysLeft();
        } else {
            var17_17 /* !! */  = 0;
            var9_9 = null;
        }
        if (var9_9 != null) {
            var13_13 = var1_1.getDaysLeft();
        }
lbl29:
        // 4 sources

        while (true) {
            block70: {
                block68: {
                    block69: {
                        var9_9 = MembershipDetailType.Companion.a((MemberInfo)var5_5);
                        var10_10 = (Class<IMemberApi>)f0$a.a;
                        var17_17 /* !! */  = var9_9.ordinal();
                        var17_17 /* !! */  = (int)var10_10[var17_17 /* !! */ ];
                        var10_10 = IMemberApi.class;
                        var18_18 = ILoginApi.class;
                        var19_19 = 83;
                        var20_20 = 7;
                        var15_15 = 8;
                        if (var17_17 /* !! */  == var8_8) break block68;
                        if (var17_17 /* !! */  == var14_14 || var17_17 /* !! */  == (var21_21 = 3)) break block69;
                        var22_23 = 4;
                        if (var17_17 /* !! */  != var22_23 && var17_17 /* !! */  != (var22_23 = 5)) {
                            var5_5 = new NoWhenBranchMatchedException();
                            throw var5_5;
                        }
                        var5_5 = var7_7.itemView;
                        Intrinsics.g(var5_5, "itemView");
                        var23_26 = var4_4.f;
                        if (var23_26 != null) {
                            var23_26.setVisibility(0);
                        }
                        if ((var23_26 = var4_4.g) != null) {
                            var23_26.setVisibility(0);
                        }
                        var9_9 = new e0(var4_4, (BaseViewHolder)var7_7, (MeItemInfo)var6_6);
                        var24_29 = 1;
                        var11_11 = 0;
                        var12_12 = null;
                        var25_30 = 0L;
                        var6_6 = var5_5;
                        c.c((View)var5_5, var25_30, (Function1)var9_9, var24_29, null);
                        var5_5 = var4_4.h;
                        if (var5_5 != null) {
                            var5_5.setVisibility(var15_15);
                        }
                        if ((var5_5 = var4_4.k) != null) {
                            var27_31 = b.a(var15_15);
                            var28_34 = var27_31;
                            var5_5.setCornerRadius(var28_34);
                        }
                        break block70;
                    }
                    var9_9 = var4_4.f;
                    if (var9_9 != null) {
                        var9_9.setVisibility(var15_15);
                    }
                    if ((var9_9 = var4_4.g) != null) {
                        var9_9.setVisibility(var15_15);
                    }
                    if ((var9_9 = var4_4.h) != null) {
                        var9_9.setVisibility(0);
                    }
                    if ((var9_9 = var4_4.h) != null) {
                        var21_21 = com.tn.lib.widget.R$id.tv_member_guide_title;
                        var9_9 = (TextView)var9_9.findViewById(var21_21);
                    } else {
                        var17_17 /* !! */  = 0;
                        var9_9 = null;
                    }
                    var29_38 = var4_4.h;
                    if (var29_38 != null) {
                        var15_15 = com.tn.lib.widget.R$id.tv_member_guide_desc;
                        var16_16 = (TextView)var29_38.findViewById(var15_15);
                    } else {
                        var15_15 = 0;
                        var16_16 = null;
                    }
                    var29_38 = var4_4.h;
                    if (var29_38 != null) {
                        var8_8 = com.tn.lib.widget.R$id.tv_member_guide_btn;
                        var23_27 = (TextView)var29_38.findViewById(var8_8);
                    } else {
                        var8_8 = 0;
                        var23_27 = null;
                    }
                    var29_38 = var4_4.h;
                    if (var29_38 != null) {
                        var14_14 = com.tn.lib.widget.R$id.me_vip_entry_container;
                        var30_40 = (ViewGroup)var29_38.findViewById(var14_14);
                    } else {
                        var14_14 = 0;
                        var30_40 = null;
                    }
                    var29_38 = var4_4.h;
                    if (var29_38 != null) {
                        var31_42 = new d0(var4_4, (MemberInfo)var5_5, (BaseViewHolder)var7_7, (MeItemInfo)var6_6);
                        var32_44 = 1;
                        var33_45 = 0L;
                        c.c(var29_38, var33_45, (Function1)var31_42, var32_44, null);
                    }
                    if ((var6_6 = (IPremiumApi)TheRouter.d(IPremiumApi.class, (Object[])(var7_7 = new Object[0]))) != null) {
                        var27_32 = var6_6.u();
                    } else {
                        var27_32 = 0;
                        var6_6 = null;
                        var28_35 = 0.0f;
                    }
                    if (var23_27 != null) {
                        if (var13_13 != null) {
                            var35_46 = var13_13;
                        } else {
                            var35_46 = 0;
                            var7_7 = null;
                            var36_48 = 0.0f;
                        }
                        var31_42 = var23_27.getContext();
                        var21_21 = var27_32 == 0 && var35_46 > var20_20 ? com.tn.lib.widget.R$string.me_vip_upgrade : com.tn.lib.widget.R$string.member_banner_vip_btn_content;
                        var31_42 = var31_42.getString(var21_21);
                        var23_27.setText((CharSequence)var31_42);
                        var31_42 = var23_27.getContext();
                        var21_21 = var27_32 != 0 ? R$color.yellow_dark_10 : R$color.color_1B2743;
                        var37_50 = var31_42.getColor(var21_21);
                        var23_27.setTextColor(var37_50);
                        var31_42 = var23_27.getContext();
                        var21_21 = var27_32 != 0 ? R$drawable.bg_member_guide_banner_btn : R$drawable.bg_btn_me_vip_entry_basic;
                        var31_42 = var31_42.getDrawable(var21_21);
                        var23_27.setBackground((Drawable)var31_42);
                        if (var27_32 == 0 && var35_46 > var20_20) {
                            var35_46 = b.a(var19_19);
                        } else {
                            var35_46 = 70;
                            var36_48 = 9.8E-44f;
                            var35_46 = b.a(var35_46);
                        }
                        var23_27.setMinWidth(var35_46);
                    }
                    if (var9_9 != null) {
                        var7_7 = var9_9.getContext();
                        var8_8 = var27_32 != 0 ? com.tn.lib.widget.R$string.me_vip_premium_pro : com.tn.lib.widget.R$string.me_vip_premium_basic;
                        var7_7 = var7_7.getString(var8_8);
                        var9_9.setText((CharSequence)var7_7);
                        var7_7 = var9_9.getContext();
                        var8_8 = var27_32 != 0 ? R$color.yellow_dark_10 : R$color.color_1B2743;
                        var35_46 = var7_7.getColor(var8_8);
                        var9_9.setTextColor(var35_46);
                    }
                    if (var16_16 != null) {
                        var7_7 = var16_16.getContext();
                        var8_8 = R$string.user_date_left;
                        if (var5_5 != null) {
                            var5_5 = var1_1.getExpiryDate();
                            var38_52 /* !! */  = var5_5;
                            var22_24 = 2;
                        } else {
                            var22_24 = 2;
                            var38_52 /* !! */  = null;
                        }
                        var5_5 = new Object[var22_24];
                        var5_5[0] = var13_13;
                        var17_17 /* !! */  = 1;
                        var5_5[var17_17 /* !! */ ] = var38_52 /* !! */ ;
                        var5_5 = var7_7.getString(var8_8, (Object[])var5_5);
                        var16_16.setText((CharSequence)var5_5);
                        var5_5 = var16_16.getContext();
                        var35_46 = var27_32 != 0 ? R$color.yellow_dark_10 : R$color.color_1B2743;
                        var22_24 = var5_5.getColor(var35_46);
                        var16_16.setTextColor(var22_24);
                    }
                    if (var30_40 != null) {
                        var5_5 = this.k();
                        var27_32 = var27_32 != 0 ? R$drawable.bg_pro_member_banner : R$drawable.bg_basic_member_banner;
                        var5_5 = var5_5.getDrawable(var27_32);
                        var30_40.setBackground((Drawable)var5_5);
                    }
                    var5_5 = new Object[]{};
                    if ((var5_5 = (ILoginApi)TheRouter.d(var18_18, (Object[])var5_5)) == null) ** GOTO lbl-1000
                    var22_24 = (int)var5_5.a();
                    var27_32 = 1;
                    var28_35 = 1.4E-45f;
                    if (var22_24 != var27_32) ** GOTO lbl-1000
                    var5_5 = new Object[]{};
                    if ((var5_5 = (IMemberApi)TheRouter.d(var10_10, (Object[])var5_5)) != null && (var22_24 = (int)var5_5.f()) == var27_32) {
                        var5_5 = var4_4.k;
                        if (var5_5 != null) {
                            var27_32 = 8;
                            var35_46 = b.a(var27_32);
                            var36_48 = var35_46;
                            var27_32 = b.a(var27_32);
                            var28_35 = var27_32;
                            var8_8 = 0;
                            var23_27 = null;
                            var5_5.setCornerRadii(var36_48, var28_35, 0.0f, 0.0f);
                        }
                    } else if ((var5_5 = var4_4.k) != null) {
                        var8_8 = 8;
                        var27_32 = b.a(var8_8);
                        var28_35 = var27_32;
                        var5_5.setCornerRadius(var28_35);
                    }
                    break block70;
                }
                var8_8 = var15_15;
                var9_9 = var4_4.f;
                if (var9_9 != null) {
                    var9_9.setVisibility(var15_15);
                }
                if ((var9_9 = var4_4.g) != null) {
                    var9_9.setVisibility(var8_8);
                }
                if ((var23_28 = var4_4.h) != null) {
                    var23_28.setVisibility(0);
                }
                if (var13_13 != null) {
                    var8_8 = var13_13;
                } else {
                    var8_8 = 0;
                    var23_28 = null;
                }
                var9_9 = var4_4.h;
                if (var9_9 != null) {
                    var14_14 = com.tn.lib.widget.R$id.tv_member_guide_title;
                    var9_9 = (TextView)var9_9.findViewById(var14_14);
                } else {
                    var17_17 /* !! */  = 0;
                    var9_9 = null;
                }
                var30_41 = var4_4.h;
                if (var30_41 != null) {
                    var15_15 = com.tn.lib.widget.R$id.tv_member_guide_desc;
                    var30_41 = (TextView)var30_41.findViewById(var15_15);
                } else {
                    var14_14 = 0;
                    var30_41 = null;
                }
                var16_16 = var4_4.h;
                if (var16_16 != null) {
                    var37_51 = com.tn.lib.widget.R$id.tv_member_guide_btn;
                    var16_16 = (TextView)var16_16.findViewById(var37_51);
                } else {
                    var15_15 = 0;
                    var16_16 = null;
                }
                var31_43 = var4_4.h;
                if (var31_43 != null) {
                    var21_22 = com.tn.lib.widget.R$id.me_vip_entry_container;
                    var31_43 = (ViewGroup)var31_43.findViewById(var21_22);
                } else {
                    var37_51 = 0;
                    var31_43 = null;
                }
                if (var16_16 != null) {
                    var29_39 = this.k();
                    if (var8_8 <= var20_20) {
                        var39_53 = com.tn.lib.widget.R$string.member_banner_vip_btn_content;
lbl245:
                        // 2 sources

                        while (true) {
                            continue;
                            break;
                        }
                    }
                    var39_53 = com.tn.lib.widget.R$string.me_vip_upgrade;
                    ** continue;
                    var11_11 = var39_53;
                    var12_12 = var29_39.getString(var39_53);
                    var16_16.setText((CharSequence)var12_12);
                }
                if (var16_16 != null) {
                    var8_8 = var8_8 <= var20_20 ? b.a(70) : b.a(var19_19);
                    var16_16.setMinWidth(var8_8);
                }
                if (var16_16 != null) {
                    var23_28 = this.k();
                    var11_11 = R$drawable.bg_btn_me_vip_entry_basic;
                    var23_28 = var23_28.getDrawable(var11_11);
                    var16_16.setBackground((Drawable)var23_28);
                }
                if ((var23_28 = var4_4.h) != null) {
                    var12_12 = new c0(var4_4, (MemberInfo)var5_5, (BaseViewHolder)var7_7, (MeItemInfo)var6_6);
                    var40_54 = 1;
                    var41_55 = 0L;
                    c.c((View)var23_28, var41_55, (Function1)var12_12, var40_54, null);
                }
                if (var9_9 != null) {
                    var6_6 = var9_9.getContext();
                    var35_47 = com.tn.lib.widget.R$string.me_vip_premium_basic;
                    var6_6 = var6_6.getString(var35_47);
                    var9_9.setText((CharSequence)var6_6);
                    var6_6 = var9_9.getContext();
                    var35_47 = R$color.color_1B2743;
                    var27_33 = var6_6.getColor(var35_47);
                    var9_9.setTextColor(var27_33);
                }
                if (var30_41 != null) {
                    var6_6 = this.k();
                    var35_47 = R$string.user_date_left;
                    if (var5_5 != null) {
                        var16_16 = var1_1.getExpiryDate();
                        var22_25 = 2;
                    } else {
                        var22_25 = 2;
                        var15_15 = 0;
                        var16_16 = null;
                    }
                    var5_5 = new Object[var22_25];
                    var23_28 = null;
                    var5_5[0] = var13_13;
                    var8_8 = 1;
                    var5_5[var8_8] = var16_16;
                    var5_5 = var6_6.getString(var35_47, (Object[])var5_5);
                    var30_41.setText((CharSequence)var5_5);
                }
                if (var31_43 != null) {
                    var5_5 = this.k();
                    var27_33 = R$drawable.bg_basic_member_banner;
                    var5_5 = var5_5.getDrawable(var27_33);
                    var31_43.setBackground((Drawable)var5_5);
                }
                var22_25 = 0;
                var5_5 = null;
                var6_6 = new Object[]{};
                if ((var6_6 = (ILoginApi)TheRouter.d(var18_18, (Object[])var6_6)) == null) ** GOTO lbl-1000
                var27_33 = (int)var6_6.a();
                var35_47 = 1;
                var36_49 = 1.4E-45f;
                if (var27_33 != var35_47) ** GOTO lbl-1000
                var5_5 = new Object[]{};
                if ((var5_5 = (IMemberApi)TheRouter.d(var10_10, (Object[])var5_5)) != null && (var22_25 = (int)var5_5.f()) == var35_47) {
                    var5_5 = var4_4.k;
                    if (var5_5 != null) {
                        var27_33 = 8;
                        var35_47 = b.a(var27_33);
                        var36_49 = var35_47;
                        var27_33 = b.a(var27_33);
                        var28_36 = var27_33;
                        var8_8 = 0;
                        var23_28 = null;
                        var5_5.setCornerRadii(var36_49, var28_36, 0.0f, 0.0f);
                    }
                } else if ((var5_5 = var4_4.k) != null) {
                    var27_33 = b.a(8);
                    var28_37 = var27_33;
                    var5_5.setCornerRadius(var28_37);
                }
            }
            return;
        }
        catch (Throwable v0) {
            ** continue;
        }
    }

    private static final Unit C(f0 object, MemberInfo object2, BaseViewHolder object3, MeItemInfo meItemInfo, View view) {
        Intrinsics.h(view, "it");
        u.a.b("member");
        int n8 = ((f0)object).G((MemberInfo)object2);
        ((f0)object).H(n8);
        object2 = TheRouter.c("/member/MemberActivity").K("scene_id", "me/vip_entry");
        String string2 = ((f0)object).l;
        object2 = ((Navigator)object2).K("trace_id", string2);
        object3 = ((RecyclerView$b0)object3).itemView.getContext();
        view = null;
        int n9 = 2;
        Navigator.x((Navigator)object2, (Context)object3, null, n9, null);
        object = ((f0)object).e;
        if (object != null && (object = ((o)object).Q1()) != null) {
            object.invoke(meItemInfo);
        }
        return Unit.a;
    }

    private static final Unit D(f0 object, MemberInfo object2, BaseViewHolder object3, MeItemInfo meItemInfo, View view) {
        Intrinsics.h(view, "it");
        u.a.b("member");
        int n8 = ((f0)object).G((MemberInfo)object2);
        ((f0)object).H(n8);
        object2 = TheRouter.c("/member/MemberActivity").K("scene_id", "me/vip_entry");
        String string2 = ((f0)object).l;
        object2 = ((Navigator)object2).K("trace_id", string2);
        object3 = ((RecyclerView$b0)object3).itemView.getContext();
        view = null;
        int n9 = 2;
        Navigator.x((Navigator)object2, (Context)object3, null, n9, null);
        object = ((f0)object).e;
        if (object != null && (object = ((o)object).Q1()) != null) {
            object.invoke(meItemInfo);
        }
        return Unit.a;
    }

    private static final Unit E(f0 object, BaseViewHolder object2, MeItemInfo meItemInfo, View object3) {
        Intrinsics.h(object3, "it");
        u.a.b("member");
        ((f0)object).H(0);
        object3 = TheRouter.c("/member/MemberActivity").K("scene_id", "me/vip_entry");
        String string2 = ((f0)object).l;
        object3 = ((Navigator)object3).K("trace_id", string2);
        object2 = ((RecyclerView$b0)object2).itemView.getContext();
        int n8 = 2;
        Navigator.x((Navigator)object3, (Context)object2, null, n8, null);
        object = ((f0)object).e;
        if (object != null && (object = ((o)object).Q1()) != null) {
            object.invoke(meItemInfo);
        }
        return Unit.a;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private final int G(MemberInfo serializable) {
        boolean bl;
        int n8 = 0;
        Object object = new Object[]{};
        Class<IPremiumApi> clazz = IPremiumApi.class;
        if ((object = (IPremiumApi)TheRouter.d(clazz, (Object[])object)) != null) {
            bl = object.u();
        } else {
            bl = false;
            object = null;
        }
        boolean bl2 = ((MemberInfo)serializable).isActive();
        if (!bl2) return n8;
        if ((serializable = ((MemberInfo)serializable).getDaysLeft()) == null) return n8;
        int n9 = ((Number)serializable).intValue();
        if (bl) return 3;
        n8 = 7;
        if (n9 > n8) return 4;
        return 3;
    }

    private final void H(int n8) {
        f f9 = com.transsion.baselib.helper.f.a;
        String string2 = this.l;
        com.transsion.baselib.helper.f.g(f9, "profiledetail", "me/vip_entry", string2, null, n8, 8, null);
    }

    private final void I(int n8) {
        f f9 = com.transsion.baselib.helper.f.a;
        String string2 = this.l;
        com.transsion.baselib.helper.f.i(f9, "profiledetail", "me/vip_entry", string2, null, n8, 8, null);
    }

    public static /* synthetic */ Unit y(f0 f02, MemberInfo memberInfo, BaseViewHolder baseViewHolder, MeItemInfo meItemInfo, View view) {
        return f0.D(f02, memberInfo, baseViewHolder, meItemInfo, view);
    }

    public static /* synthetic */ Unit z(f0 f02, BaseViewHolder baseViewHolder, MeItemInfo meItemInfo, View view) {
        return f0.E(f02, baseViewHolder, meItemInfo, view);
    }

    public void F(BaseViewHolder baseViewHolder, MeItemInfo meItemInfo) {
        View view;
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(meItemInfo, "item");
        Object object = meItemInfo.getData();
        int n8 = object instanceof MemberInfo;
        object = n8 != 0 ? (MemberInfo)object : null;
        if (object == null) {
            return;
        }
        n8 = R$id.top_container;
        this.f = view = (LinearLayout)baseViewHolder.getView(n8);
        n8 = R$id.radius_container;
        view = (RoundedLinearLayout)baseViewHolder.getView(n8);
        this.k = view;
        n8 = R$id.bottom_container;
        this.g = view = (LinearLayout)baseViewHolder.getView(n8);
        n8 = R$id.member_guide_banner_container;
        view = (ViewGroup)baseViewHolder.getView(n8);
        this.h = view;
        n8 = R$id.tv_vip_guide_title;
        view = (TextView)baseViewHolder.getView(n8);
        this.i = view;
        n8 = R$id.tv_vip_guide_btn;
        view = (TextView)baseViewHolder.getView(n8);
        this.j = view;
        this.B((MemberInfo)object, meItemInfo, baseViewHolder);
        int n9 = this.G((MemberInfo)object);
        this.I(n9);
    }

    public int l() {
        return 2;
    }

    public int m() {
        return R$layout.mine_item_member_layout;
    }
}

