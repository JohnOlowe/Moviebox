/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.me.adapter;

import android.content.Context;
import android.os.BaseBundle;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.b;
import androidx.recyclerview.widget.RecyclerView$b0;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.tencent.mmkv.MMKV;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.dialog.BaseDialog;
import com.tn.lib.widget.R$color;
import com.transsion.baselib.kids.KidsAccountManager;
import com.transsion.moviedetailapi.IMovieDetailService;
import com.transsion.usercenter.R$id;
import com.transsion.usercenter.R$layout;
import com.transsion.usercenter.kids.AccountSwitchDialog;
import com.transsion.usercenter.kids.AccountSwitchDialog$a;
import com.transsion.usercenter.kids.CreateKidsProfileDialog;
import com.transsion.usercenter.kids.CreateKidsProfileDialog$a;
import com.transsion.usercenter.kids.PinInputDialog;
import com.transsion.usercenter.kids.PinInputDialog$a;
import com.transsion.usercenter.me.adapter.f;
import com.transsion.usercenter.me.adapter.g;
import com.transsion.usercenter.me.adapter.h;
import com.transsion.usercenter.me.adapter.i;
import com.transsion.usercenter.me.adapter.j;
import com.transsion.usercenter.me.adapter.k$a;
import com.transsion.usercenter.me.adapter.o;
import com.transsion.usercenter.me.u;
import com.transsion.usercenter.profile.ProfileSubjectListViewModel;
import com.transsion.usercenter.profile.bean.IconItemInfo;
import com.transsion.usercenter.profile.bean.MeItemInfo;
import com.transsion.version.update.UpdateManager;
import com.transsnet.loginapi.ILoginApi;
import com.transsnet.loginapi.bean.UserInfo;
import dk.a;
import jg.c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class k
extends BaseItemProvider {
    public static final k$a i;
    private final o e;
    private final Lazy f;
    private final Lazy g;
    private final Lazy h;

    static {
        k$a k$a;
        i = k$a = new k$a(null);
    }

    public k() {
        this(null, 1, null);
    }

    public k(o object) {
        this.e = object;
        object = new f();
        this.f = object = LazyKt.b((Function0)object);
        object = new g();
        this.g = object = LazyKt.b((Function0)object);
        object = new h();
        this.h = object = LazyKt.b((Function0)object);
    }

    public /* synthetic */ k(o o8, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 1) != 0) {
            o8 = null;
        }
        this(o8);
    }

    public static /* synthetic */ Unit A(IconItemInfo iconItemInfo, k k8, MeItemInfo meItemInfo, BaseViewHolder baseViewHolder, View view) {
        return k.F(iconItemInfo, k8, meItemInfo, baseViewHolder, view);
    }

    public static /* synthetic */ Unit B(String string2, String string3) {
        return k.N(string2, string3);
    }

    public static /* synthetic */ aq.b C() {
        k.J();
        return null;
    }

    private final void D(BaseViewHolder object, IconItemInfo object2) {
        int n8;
        int n9;
        String string2;
        Object object3 = ((IconItemInfo)object2).getModuleName();
        int n10 = TextUtils.equals((CharSequence)object3, string2 = "linked_devices");
        n10 = n10 != 0 ? dk.a.b(36) : dk.a.b(52);
        ViewGroup.LayoutParams layoutParams = ((RecyclerView$b0)object).itemView.getLayoutParams();
        if (layoutParams != null && (n9 = layoutParams.height) != n10) {
            layoutParams.height = n10;
            object3 = ((RecyclerView$b0)object).itemView;
            ((View)object3).setLayoutParams(layoutParams);
        }
        n8 = (n8 = TextUtils.equals((CharSequence)(object2 = ((IconItemInfo)object2).getModuleName()), string2)) != 0 ? R$color.white_60 : R$color.text_03;
        n10 = R$id.desTv;
        object = (TextView)((BaseViewHolder)object).getView(n10);
        n8 = b.getColor(this.k(), n8);
        ((TextView)object).setTextColor(n8);
    }

    /*
     * Enabled aggressive block sorting
     */
    private static final Unit F(IconItemInfo object, k object2, MeItemInfo meItemInfo, BaseViewHolder object3, View object4) {
        int n8;
        block26: {
            int n9;
            block27: {
                int n10;
                Object object5;
                Object object6;
                Intrinsics.h(object4, "it");
                object4 = ((IconItemInfo)object).getDeepLink();
                Object object7 = "my_activity_type";
                n8 = Intrinsics.c(object4, object7);
                if (n8 != 0 && (object6 = ((k)object2).e) != null && (object6 = ((o)object6).Q1()) != null) {
                    object6.invoke(meItemInfo);
                }
                int n11 = ((IconItemInfo)object).getCheckLogin();
                n9 = 1;
                if (n11 != 0 && ((object6 = super.G()) == null || (n11 = object6.a()) != n9)) {
                    object = super.G();
                    if (object != null) {
                        object2 = ((BaseItemProvider)object2).k();
                        object.j((Context)object2);
                    }
                    return Unit.a;
                }
                object6 = ((IconItemInfo)object).getModuleName();
                if (object6 != null) {
                    object5 = u.a;
                    ((u)object5).b((String)object6);
                }
                object6 = ((IconItemInfo)object).getModuleName();
                object5 = "linked_devices";
                n11 = TextUtils.equals((CharSequence)object6, (CharSequence)object5);
                int n12 = 2;
                String string2 = null;
                if (n11 != 0) {
                    object = TheRouter.c("/profile/device_management");
                    object3 = ((RecyclerView$b0)object3).itemView.getContext();
                    Navigator.x((Navigator)object, (Context)object3, null, n12, null);
                    object = ((k)object2).e;
                    if (object != null && (object = ((o)object).Q1()) != null) {
                        object.invoke(meItemInfo);
                    }
                    return Unit.a;
                }
                object6 = ((IconItemInfo)object).getModuleName();
                n11 = TextUtils.equals((CharSequence)object6, "tv_download_web_link");
                int n13 = 0;
                if (n11 != 0) {
                    object4 = com.transsion.baselib.report.launch.b.a.b();
                    object7 = "key_tv_download_web_link_clicked";
                    ((MMKV)object4).putBoolean((String)object7, n9 != 0);
                    ((IconItemInfo)object).setShowNewBadge(false);
                    int n14 = R$id.newBadgeTv;
                    object = ((BaseViewHolder)object3).getView(n14);
                    n8 = 8;
                    ((View)object).setVisibility(n8);
                    object = TheRouter.c("/profile/tv_download_web_link");
                    object4 = "index";
                    object = ((Navigator)object).F((String)object4, 0);
                    object3 = ((RecyclerView$b0)object3).itemView.getContext();
                    Navigator.x((Navigator)object, (Context)object3, null, n12, null);
                    object = ((k)object2).e;
                    if (object != null && (object = ((o)object).Q1()) != null) {
                        object.invoke(meItemInfo);
                    }
                    return Unit.a;
                }
                object6 = ((IconItemInfo)object).getDeepLink();
                if (object6 == null) break block27;
                int n15 = ((String)object6).hashCode();
                String string3 = "post_list_type";
                switch (n15) {
                    default: {
                        break block27;
                    }
                    case 1897178003: {
                        object7 = "like_list_type";
                        n10 = ((String)object6).equals(object7);
                        if (n10 != 0) break;
                        break block27;
                    }
                    case 1211088224: {
                        int n16;
                        object3 = "study_mode_type";
                        boolean bl = ((String)object6).equals(object3);
                        if (!bl) break block27;
                        object = KidsAccountManager.a.e();
                        if (object != null && (n16 = object.length()) != 0) {
                            object = AccountSwitchDialog$a.b(AccountSwitchDialog.g, false, n9, null);
                            object3 = ((BaseItemProvider)object2).k();
                            object7 = "AccountSwitchDialog";
                            ((BaseDialog)object).X((Context)object3, (String)object7);
                            break block26;
                        } else {
                            object6 = CreateKidsProfileDialog.h;
                            n13 = 7;
                            n15 = 0;
                            n9 = 0;
                            Object var19_24 = null;
                            n12 = 0;
                            object5 = null;
                            string2 = null;
                            object = CreateKidsProfileDialog$a.b((CreateKidsProfileDialog$a)object6, false, false, false, n13, null);
                            object3 = ((BaseItemProvider)object2).k();
                            object7 = "CreateKidsProfileDialog";
                            ((BaseDialog)object).X((Context)object3, (String)object7);
                        }
                        break block26;
                    }
                    case 1085848142: {
                        object3 = "parental_pin_type";
                        boolean bl = ((String)object6).equals(object3);
                        if (!bl) break block27;
                        super.M();
                        break block26;
                    }
                    case 391932183: {
                        boolean bl = ((String)object6).equals(object7);
                        if (!bl) break block27;
                        object = TheRouter.c("/profile/my_activity");
                        object3 = ((RecyclerView$b0)object3).itemView.getContext();
                        Navigator.x((Navigator)object, (Context)object3, null, n12, null);
                        break block26;
                    }
                    case -1499034234: {
                        object7 = "subscribe_list_type";
                        boolean bl = ((String)object6).equals(object7);
                        if (!bl) break block27;
                        object = TheRouter.c("/subscription/my_subscription");
                        object3 = ((RecyclerView$b0)object3).itemView.getContext();
                        Navigator.x((Navigator)object, (Context)object3, null, n12, null);
                        break block26;
                    }
                    case -2037279396: {
                        n10 = ((String)object6).equals(string3);
                        if (n10 == 0) break block27;
                    }
                }
                if ((n10 = ((ak.g)(object7 = ak.g.a)).b()) != 0) {
                    boolean bl = Intrinsics.c(object = ((IconItemInfo)object).getDeepLink(), string3);
                    if (bl) {
                        object = TheRouter.c("/postdetail/favorite");
                        object3 = ((RecyclerView$b0)object3).itemView.getContext();
                        Navigator.x((Navigator)object, (Context)object3, null, n12, null);
                        break block26;
                    } else {
                        new Bundle();
                        object = TheRouter.c("/ugc/likes");
                        object3 = ((RecyclerView$b0)object3).itemView.getContext();
                        Navigator.x((Navigator)object, (Context)object3, null, n12, null);
                    }
                    break block26;
                } else {
                    object3 = new Bundle();
                    n10 = Intrinsics.c(((IconItemInfo)object).getDeepLink(), string3) ^ n9;
                    object6 = "source";
                    ((BaseBundle)object3).putInt((String)object6, n10);
                    object7 = super.G();
                    if (object7 != null && (object7 = object7.i()) != null) {
                        string2 = ((UserInfo)object7).getUserId();
                    }
                    ((BaseBundle)object3).putString("userId", string2);
                    object7 = super.H();
                    if (object7 != null) {
                        object6 = ((BaseItemProvider)object2).k();
                        Class<ProfileSubjectListViewModel> clazz = ProfileSubjectListViewModel.class;
                        object = ((IconItemInfo)object).getTitle();
                        object7.b((Context)object6, (Bundle)object3, clazz, (String)object);
                    }
                }
                break block26;
            }
            if ((object = ((IconItemInfo)object).getDeepLink()) != null) {
                ak.k.h((String)object, null, n9, null);
            }
        }
        if (n8 == 0 && (object = ((k)object2).e) != null && (object = ((o)object).Q1()) != null) {
            object.invoke(meItemInfo);
        }
        return Unit.a;
    }

    private final ILoginApi G() {
        return (ILoginApi)this.h.getValue();
    }

    private final IMovieDetailService H() {
        return (IMovieDetailService)this.f.getValue();
    }

    private final boolean I(String string2) {
        boolean bl;
        String string3 = "linked_devices";
        boolean bl2 = TextUtils.equals(string2, string3);
        if (!(bl2 || (bl2 = TextUtils.equals(string2, string3 = "tv_download_web_link")) || (bl = TextUtils.equals(string2, string3 = "my_activity")))) {
            bl = false;
            string2 = null;
        } else {
            bl = true;
        }
        return bl;
    }

    private static final aq.b J() {
        Object[] objectArray = new Object[]{};
        android.support.v4.media.session.c.a(TheRouter.d(aq.b.class, objectArray));
        return null;
    }

    private static final ILoginApi K() {
        Object[] objectArray = new Object[]{};
        return (ILoginApi)TheRouter.d(ILoginApi.class, objectArray);
    }

    private static final IMovieDetailService L() {
        Object[] objectArray = new Object[]{};
        return (IMovieDetailService)TheRouter.d(IMovieDetailService.class, objectArray);
    }

    private final void M() {
        boolean bl;
        Object object = KidsAccountManager.a;
        Object object2 = ((KidsAccountManager)object).e();
        if (object2 == null) {
            object2 = "";
        }
        if (bl = ((KidsAccountManager)object).i()) {
            object = TheRouter.c("/kids/pin_management").K("arg_kids_id", (String)object2);
            int n8 = 3;
            Object var5_5 = null;
            Navigator.x((Navigator)object, null, null, n8, null);
        } else {
            PinInputDialog$a pinInputDialog$a = PinInputDialog.o;
            j j8 = new j((String)object2);
            int n9 = 5;
            object = PinInputDialog$a.b(pinInputDialog$a, false, j8, null, n9, null);
            object2 = this.k();
            String string2 = "PinInputDialog";
            ((BaseDialog)object).X((Context)object2, string2);
        }
    }

    private static final Unit N(String string2, String string3) {
        Intrinsics.h(string3, "pin");
        KidsAccountManager.a.p(string3);
        Navigator.x(TheRouter.c("/kids/pin_management").K("arg_kids_id", string2), null, null, 3, null);
        return Unit.a;
    }

    private final void O(String string2) {
        boolean bl = this.I(string2);
        if (!bl) {
            return;
        }
        u u8 = u.a;
        if (string2 == null) {
            string2 = "";
        }
        u8.a(string2);
    }

    public static /* synthetic */ IMovieDetailService y() {
        return k.L();
    }

    public static /* synthetic */ ILoginApi z() {
        return k.K();
    }

    /*
     * WARNING - void declaration
     */
    public void E(BaseViewHolder object, MeItemInfo object2) {
        void var4_14;
        void var4_8;
        int n8;
        Intrinsics.h(object, "helper");
        Intrinsics.h(object2, "item");
        Object object3 = ((MeItemInfo)object2).getData();
        boolean n9 = object3 instanceof IconItemInfo;
        boolean bl = false;
        Object object4 = null;
        if (n9) {
            object3 = (IconItemInfo)object3;
        } else {
            n8 = 0;
            object3 = null;
        }
        if (object3 == null) {
            return;
        }
        View view = ((RecyclerView$b0)object).itemView;
        Intrinsics.g(view, "itemView");
        i i8 = new i((IconItemInfo)object3, this, (MeItemInfo)object2, (BaseViewHolder)object);
        int n10 = 1;
        long l8 = 0L;
        c.c(view, l8, i8, n10, null);
        int n11 = R$id.titleTv;
        object2 = (TextView)((BaseViewHolder)object).getView(n11);
        String string2 = ((IconItemInfo)object3).getTitle();
        ((TextView)object2).setText(string2);
        n11 = R$id.desTv;
        object2 = (TextView)((BaseViewHolder)object).getView(n11);
        string2 = ((IconItemInfo)object3).getDes();
        ((TextView)object2).setText(string2);
        n11 = R$id.divider;
        object2 = ((BaseViewHolder)object).getView(n11);
        boolean bl2 = ((IconItemInfo)object3).getDivider();
        int n12 = 8;
        float f9 = 1.1E-44f;
        if (bl2) {
            boolean bl3 = false;
            string2 = null;
        } else {
            int n13 = n12;
        }
        ((View)object2).setVisibility((int)var4_8);
        n11 = R$id.bgView;
        object2 = ((BaseViewHolder)object).getView(n11);
        int n14 = ((IconItemInfo)object3).getBgRes();
        ((View)object2).setBackgroundResource(n14);
        n11 = R$id.icIV;
        object2 = (ImageView)((BaseViewHolder)object).getView(n11);
        int n15 = ((IconItemInfo)object3).getIconRes();
        ((ImageView)object2).setImageResource(n15);
        n11 = R$id.newBadgeTv;
        object2 = ((BaseViewHolder)object).getView(n11);
        boolean bl4 = ((IconItemInfo)object3).getShowNewBadge();
        if (bl4) {
            boolean bl5 = false;
            string2 = null;
        } else {
            int n16 = n12;
        }
        ((View)object2).setVisibility((int)var4_14);
        this.D((BaseViewHolder)object, (IconItemInfo)object3);
        object2 = ((IconItemInfo)object3).getModuleName();
        this.O((String)object2);
        object2 = ((RecyclerView$b0)object).itemView.getLayoutParams();
        boolean bl6 = object2 instanceof ViewGroup.MarginLayoutParams;
        if (bl6) {
            object4 = object2;
            object4 = (ViewGroup.MarginLayoutParams)object2;
        }
        if (object4 != null) {
            ((ViewGroup.MarginLayoutParams)object4).topMargin = n11 = ((IconItemInfo)object3).getTop();
        }
        if ((n11 = (int)(TextUtils.equals((CharSequence)(object2 = ((IconItemInfo)object3).getModuleName()), (CharSequence)(object3 = "setting")) ? 1 : 0)) != 0) {
            boolean bl7;
            n11 = R$id.image_red_tips;
            object2 = ((BaseViewHolder)object).getView(n11);
            n8 = R$id.setting_tv_tips;
            object = ((BaseViewHolder)object).getView(n8);
            object3 = ak.o.a;
            n8 = ((ak.o)object3).j() ? 1 : 0;
            int n17 = 1;
            if (n8 == 0 && (n8 = (int)(((MMKV)(object3 = com.transsion.baselib.report.launch.b.a.b())).getBoolean((String)(object4 = "k_is_family_mode_badge"), n17 != 0) ? 1 : 0)) != 0) {
                n8 = n17;
            } else {
                n8 = 0;
                object3 = null;
            }
            object4 = UpdateManager.f.a();
            bl = ((UpdateManager)object4).g();
            int n18 = n8 != 0 ? 0 : n12;
            ((View)object2).setVisibility(n18);
            if (n8 != 0 || !bl) {
                bl7 = false;
                string2 = null;
            }
            if (bl7) {
                n12 = 0;
                view = null;
                f9 = 0.0f;
            }
            ((View)object).setVisibility(n12);
        } else {
            n11 = R$id.setting_tv_tips;
            object2 = ((BaseViewHolder)object).getView(n11);
            ((View)object2).setVisibility(n12);
            n11 = R$id.image_red_tips;
            object = ((BaseViewHolder)object).getView(n11);
            ((View)object).setVisibility(n12);
        }
    }

    public int l() {
        return 5;
    }

    public int m() {
        return R$layout.mine_item_icon_layout;
    }
}

