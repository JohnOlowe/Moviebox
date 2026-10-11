package com.transsion.usercenter.me.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.view.RoundedLinearLayout;
import com.tn.lib.widget.R$color;
import com.tn.lib.widget.R$drawable;
import com.tn.lib.widget.R$id;
import com.tn.lib.widget.R$string;
import com.transsion.baselib.helper.f;
import com.transsion.memberapi.IMemberApi;
import com.transsion.memberapi.IPremiumApi;
import com.transsion.memberapi.MemberInfo;
import com.transsion.memberapi.MembershipDetailType;
import com.transsion.usercenter.R$layout;
import com.transsion.usercenter.me.u;
import com.transsion.usercenter.profile.bean.MeItemInfo;
import com.transsion.web.api.WebConstants;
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

/* compiled from: source */
public final class f0 extends BaseItemProvider {

    /* renamed from: e  reason: collision with root package name */
    private final o f69068e;

    /* renamed from: f  reason: collision with root package name */
    private LinearLayout f69069f;

    /* renamed from: g  reason: collision with root package name */
    private LinearLayout f69070g;

    /* renamed from: h  reason: collision with root package name */
    private ViewGroup f69071h;

    /* renamed from: i  reason: collision with root package name */
    private TextView f69072i;

    /* renamed from: j  reason: collision with root package name */
    private TextView f69073j;

    /* renamed from: k  reason: collision with root package name */
    private RoundedLinearLayout f69074k;

    /* renamed from: l  reason: collision with root package name */
    private final String f69075l;

    /* compiled from: source */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f69076a;

        /* JADX WARNING: Can't wrap try/catch for region: R(13:0|1|2|3|4|5|6|7|8|9|10|11|13) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0022 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x002b */
        static {
            /*
                com.transsion.memberapi.MembershipDetailType[] r0 = com.transsion.memberapi.MembershipDetailType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.transsion.memberapi.MembershipDetailType r1 = com.transsion.memberapi.MembershipDetailType.TRIAL     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.transsion.memberapi.MembershipDetailType r1 = com.transsion.memberapi.MembershipDetailType.SUBSCRIPTION_MEMBER     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                com.transsion.memberapi.MembershipDetailType r1 = com.transsion.memberapi.MembershipDetailType.FINANCIAL_MEMBER     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                com.transsion.memberapi.MembershipDetailType r1 = com.transsion.memberapi.MembershipDetailType.EXPIRED     // Catch:{ NoSuchFieldError -> 0x002b }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x002b }
            L_0x002b:
                com.transsion.memberapi.MembershipDetailType r1 = com.transsion.memberapi.MembershipDetailType.GUEST     // Catch:{ NoSuchFieldError -> 0x0034 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0034 }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0034 }
            L_0x0034:
                f69076a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.usercenter.me.adapter.f0.a.<clinit>():void");
        }
    }

    public f0() {
        this((o) null, 1, (DefaultConstructorMarker) null);
    }

    private final void B(MemberInfo memberInfo, MeItemInfo meItemInfo, BaseViewHolder baseViewHolder) {
        int i11;
        TextView textView;
        TextView textView2;
        TextView textView3;
        ViewGroup viewGroup;
        IMemberApi iMemberApi;
        String str;
        int i12;
        int i13;
        int i14;
        TextView textView4;
        TextView textView5;
        TextView textView6;
        ViewGroup viewGroup2;
        boolean z10;
        IMemberApi iMemberApi2;
        int i15;
        String str2;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        Integer num;
        MemberInfo memberInfo2 = memberInfo;
        MeItemInfo meItemInfo2 = meItemInfo;
        BaseViewHolder baseViewHolder2 = baseViewHolder;
        Integer num2 = 0;
        a.C0299a.g(lg.a.f27369a, "member detail is " + memberInfo2, false, 2, (Object) null);
        if (memberInfo2 != null) {
            try {
                num = memberInfo.getDaysLeft();
            } catch (Throwable unused) {
            }
        } else {
            num = null;
        }
        if (num != null) {
            num2 = memberInfo.getDaysLeft();
        }
        int i25 = a.f69076a[MembershipDetailType.Companion.a(memberInfo2).ordinal()];
        Class<IMemberApi> cls = IMemberApi.class;
        Class<ILoginApi> cls2 = ILoginApi.class;
        if (i25 == 1) {
            LinearLayout linearLayout = this.f69069f;
            if (linearLayout != null) {
                linearLayout.setVisibility(8);
            }
            LinearLayout linearLayout2 = this.f69070g;
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(8);
            }
            ViewGroup viewGroup3 = this.f69071h;
            if (viewGroup3 != null) {
                viewGroup3.setVisibility(0);
            }
            if (num2 != null) {
                i11 = num2.intValue();
            } else {
                i11 = 0;
            }
            ViewGroup viewGroup4 = this.f69071h;
            if (viewGroup4 != null) {
                textView = (TextView) viewGroup4.findViewById(R$id.tv_member_guide_title);
            } else {
                textView = null;
            }
            ViewGroup viewGroup5 = this.f69071h;
            if (viewGroup5 != null) {
                textView2 = (TextView) viewGroup5.findViewById(R$id.tv_member_guide_desc);
            } else {
                textView2 = null;
            }
            ViewGroup viewGroup6 = this.f69071h;
            if (viewGroup6 != null) {
                textView3 = (TextView) viewGroup6.findViewById(R$id.tv_member_guide_btn);
            } else {
                textView3 = null;
            }
            ViewGroup viewGroup7 = this.f69071h;
            if (viewGroup7 != null) {
                viewGroup = (ViewGroup) viewGroup7.findViewById(R$id.me_vip_entry_container);
            } else {
                viewGroup = null;
            }
            if (textView3 != null) {
                Context k11 = k();
                if (i11 <= 7) {
                    i14 = R$string.member_banner_vip_btn_content;
                } else {
                    i14 = R$string.me_vip_upgrade;
                }
                textView3.setText(k11.getString(i14));
            }
            if (textView3 != null) {
                if (i11 <= 7) {
                    i13 = b.a(70);
                } else {
                    i13 = b.a(83);
                }
                textView3.setMinWidth(i13);
            }
            if (textView3 != null) {
                textView3.setBackground(k().getDrawable(R$drawable.bg_btn_me_vip_entry_basic));
            }
            ViewGroup viewGroup8 = this.f69071h;
            if (viewGroup8 != null) {
                c.c(viewGroup8, 0, new c0(this, memberInfo2, baseViewHolder2, meItemInfo2), 1, (Object) null);
            }
            if (textView != null) {
                textView.setText(textView.getContext().getString(R$string.me_vip_premium_basic));
                textView.setTextColor(textView.getContext().getColor(R$color.color_1B2743));
            }
            if (textView2 != null) {
                Context k12 = k();
                int i26 = com.transsion.usercenter.R$string.user_date_left;
                if (memberInfo2 != null) {
                    str = memberInfo.getExpiryDate();
                    i12 = 2;
                } else {
                    i12 = 2;
                    str = null;
                }
                Object[] objArr = new Object[i12];
                objArr[0] = num2;
                objArr[1] = str;
                textView2.setText(k12.getString(i26, objArr));
            }
            if (viewGroup != null) {
                viewGroup.setBackground(k().getDrawable(R$drawable.bg_basic_member_banner));
            }
            ILoginApi iLoginApi = (ILoginApi) TheRouter.d(cls2, new Object[0]);
            if (iLoginApi == null || !iLoginApi.a() || (iMemberApi = (IMemberApi) TheRouter.d(cls, new Object[0])) == null || !iMemberApi.f()) {
                RoundedLinearLayout roundedLinearLayout = this.f69074k;
                if (roundedLinearLayout != null) {
                    roundedLinearLayout.setCornerRadius((float) b.a(8));
                    return;
                }
                return;
            }
            RoundedLinearLayout roundedLinearLayout2 = this.f69074k;
            if (roundedLinearLayout2 != null) {
                roundedLinearLayout2.setCornerRadii((float) b.a(8), (float) b.a(8), 0.0f, 0.0f);
            }
        } else if (i25 == 2 || i25 == 3) {
            LinearLayout linearLayout3 = this.f69069f;
            if (linearLayout3 != null) {
                linearLayout3.setVisibility(8);
            }
            LinearLayout linearLayout4 = this.f69070g;
            if (linearLayout4 != null) {
                linearLayout4.setVisibility(8);
            }
            ViewGroup viewGroup9 = this.f69071h;
            if (viewGroup9 != null) {
                viewGroup9.setVisibility(0);
            }
            ViewGroup viewGroup10 = this.f69071h;
            if (viewGroup10 != null) {
                textView4 = (TextView) viewGroup10.findViewById(R$id.tv_member_guide_title);
            } else {
                textView4 = null;
            }
            ViewGroup viewGroup11 = this.f69071h;
            if (viewGroup11 != null) {
                textView5 = (TextView) viewGroup11.findViewById(R$id.tv_member_guide_desc);
            } else {
                textView5 = null;
            }
            ViewGroup viewGroup12 = this.f69071h;
            if (viewGroup12 != null) {
                textView6 = (TextView) viewGroup12.findViewById(R$id.tv_member_guide_btn);
            } else {
                textView6 = null;
            }
            ViewGroup viewGroup13 = this.f69071h;
            if (viewGroup13 != null) {
                viewGroup2 = (ViewGroup) viewGroup13.findViewById(R$id.me_vip_entry_container);
            } else {
                viewGroup2 = null;
            }
            ViewGroup viewGroup14 = this.f69071h;
            if (viewGroup14 != null) {
                c.c(viewGroup14, 0, new d0(this, memberInfo2, baseViewHolder2, meItemInfo2), 1, (Object) null);
            }
            IPremiumApi iPremiumApi = (IPremiumApi) TheRouter.d(IPremiumApi.class, new Object[0]);
            if (iPremiumApi != null) {
                z10 = iPremiumApi.u();
            } else {
                z10 = false;
            }
            if (textView6 != null) {
                if (num2 != null) {
                    i20 = num2.intValue();
                } else {
                    i20 = 0;
                }
                Context context = textView6.getContext();
                if (z10 || i20 <= 7) {
                    i21 = R$string.member_banner_vip_btn_content;
                } else {
                    i21 = R$string.me_vip_upgrade;
                }
                textView6.setText(context.getString(i21));
                Context context2 = textView6.getContext();
                if (z10) {
                    i22 = R$color.yellow_dark_10;
                } else {
                    i22 = R$color.color_1B2743;
                }
                textView6.setTextColor(context2.getColor(i22));
                Context context3 = textView6.getContext();
                if (z10) {
                    i23 = R$drawable.bg_member_guide_banner_btn;
                } else {
                    i23 = R$drawable.bg_btn_me_vip_entry_basic;
                }
                textView6.setBackground(context3.getDrawable(i23));
                if (z10 || i20 <= 7) {
                    i24 = b.a(70);
                } else {
                    i24 = b.a(83);
                }
                textView6.setMinWidth(i24);
            }
            if (textView4 != null) {
                Context context4 = textView4.getContext();
                if (z10) {
                    i18 = R$string.me_vip_premium_pro;
                } else {
                    i18 = R$string.me_vip_premium_basic;
                }
                textView4.setText(context4.getString(i18));
                Context context5 = textView4.getContext();
                if (z10) {
                    i19 = R$color.yellow_dark_10;
                } else {
                    i19 = R$color.color_1B2743;
                }
                textView4.setTextColor(context5.getColor(i19));
            }
            if (textView5 != null) {
                Context context6 = textView5.getContext();
                int i27 = com.transsion.usercenter.R$string.user_date_left;
                if (memberInfo2 != null) {
                    str2 = memberInfo.getExpiryDate();
                    i16 = 2;
                } else {
                    i16 = 2;
                    str2 = null;
                }
                Object[] objArr2 = new Object[i16];
                objArr2[0] = num2;
                objArr2[1] = str2;
                textView5.setText(context6.getString(i27, objArr2));
                Context context7 = textView5.getContext();
                if (z10) {
                    i17 = R$color.yellow_dark_10;
                } else {
                    i17 = R$color.color_1B2743;
                }
                textView5.setTextColor(context7.getColor(i17));
            }
            if (viewGroup2 != null) {
                Context k13 = k();
                if (z10) {
                    i15 = R$drawable.bg_pro_member_banner;
                } else {
                    i15 = R$drawable.bg_basic_member_banner;
                }
                viewGroup2.setBackground(k13.getDrawable(i15));
            }
            ILoginApi iLoginApi2 = (ILoginApi) TheRouter.d(cls2, new Object[0]);
            if (iLoginApi2 == null || !iLoginApi2.a() || (iMemberApi2 = (IMemberApi) TheRouter.d(cls, new Object[0])) == null || !iMemberApi2.f()) {
                RoundedLinearLayout roundedLinearLayout3 = this.f69074k;
                if (roundedLinearLayout3 != null) {
                    roundedLinearLayout3.setCornerRadius((float) b.a(8));
                    return;
                }
                return;
            }
            RoundedLinearLayout roundedLinearLayout4 = this.f69074k;
            if (roundedLinearLayout4 != null) {
                roundedLinearLayout4.setCornerRadii((float) b.a(8), (float) b.a(8), 0.0f, 0.0f);
            }
        } else if (i25 == 4 || i25 == 5) {
            View view = baseViewHolder2.itemView;
            Intrinsics.g(view, "itemView");
            LinearLayout linearLayout5 = this.f69069f;
            if (linearLayout5 != null) {
                linearLayout5.setVisibility(0);
            }
            LinearLayout linearLayout6 = this.f69070g;
            if (linearLayout6 != null) {
                linearLayout6.setVisibility(0);
            }
            c.c(view, 0, new e0(this, baseViewHolder2, meItemInfo2), 1, (Object) null);
            ViewGroup viewGroup15 = this.f69071h;
            if (viewGroup15 != null) {
                viewGroup15.setVisibility(8);
            }
            RoundedLinearLayout roundedLinearLayout5 = this.f69074k;
            if (roundedLinearLayout5 != null) {
                roundedLinearLayout5.setCornerRadius((float) b.a(8));
            }
        } else {
            throw new NoWhenBranchMatchedException();
        }
    }

    /* access modifiers changed from: private */
    public static final Unit C(f0 f0Var, MemberInfo memberInfo, BaseViewHolder baseViewHolder, MeItemInfo meItemInfo, View view) {
        Function1<MeItemInfo, Unit> Q1;
        Intrinsics.h(view, "it");
        u.f69151a.b("member");
        f0Var.H(f0Var.G(memberInfo));
        Navigator.x(TheRouter.c("/member/MemberActivity").K("scene_id", "me/vip_entry").K("trace_id", f0Var.f69075l), baseViewHolder.itemView.getContext(), (bg.c) null, 2, (Object) null);
        o oVar = f0Var.f69068e;
        if (!(oVar == null || (Q1 = oVar.Q1()) == null)) {
            Q1.invoke(meItemInfo);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit D(f0 f0Var, MemberInfo memberInfo, BaseViewHolder baseViewHolder, MeItemInfo meItemInfo, View view) {
        Function1<MeItemInfo, Unit> Q1;
        Intrinsics.h(view, "it");
        u.f69151a.b("member");
        f0Var.H(f0Var.G(memberInfo));
        Navigator.x(TheRouter.c("/member/MemberActivity").K("scene_id", "me/vip_entry").K("trace_id", f0Var.f69075l), baseViewHolder.itemView.getContext(), (bg.c) null, 2, (Object) null);
        o oVar = f0Var.f69068e;
        if (!(oVar == null || (Q1 = oVar.Q1()) == null)) {
            Q1.invoke(meItemInfo);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit E(f0 f0Var, BaseViewHolder baseViewHolder, MeItemInfo meItemInfo, View view) {
        Function1<MeItemInfo, Unit> Q1;
        Intrinsics.h(view, "it");
        u.f69151a.b("member");
        f0Var.H(0);
        Navigator.x(TheRouter.c("/member/MemberActivity").K("scene_id", "me/vip_entry").K("trace_id", f0Var.f69075l), baseViewHolder.itemView.getContext(), (bg.c) null, 2, (Object) null);
        o oVar = f0Var.f69068e;
        if (!(oVar == null || (Q1 = oVar.Q1()) == null)) {
            Q1.invoke(meItemInfo);
        }
        return Unit.f74408a;
    }

    private final int G(MemberInfo memberInfo) {
        boolean z10;
        Integer daysLeft;
        int i11;
        IPremiumApi iPremiumApi = (IPremiumApi) TheRouter.d(IPremiumApi.class, new Object[0]);
        if (iPremiumApi != null) {
            z10 = iPremiumApi.u();
        } else {
            z10 = false;
        }
        if (!memberInfo.isActive() || (daysLeft = memberInfo.getDaysLeft()) == null) {
            return 0;
        }
        int intValue = daysLeft.intValue();
        if (z10 || intValue <= 7) {
            i11 = 3;
        } else {
            i11 = 4;
        }
        return i11;
    }

    private final void H(int i11) {
        f.g(f.f52521a, "profiledetail", "me/vip_entry", this.f69075l, (String) null, i11, 8, (Object) null);
    }

    private final void I(int i11) {
        f.i(f.f52521a, "profiledetail", "me/vip_entry", this.f69075l, (String) null, i11, 8, (Object) null);
    }

    /* renamed from: F */
    public void b(BaseViewHolder baseViewHolder, MeItemInfo meItemInfo) {
        MemberInfo memberInfo;
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(meItemInfo, WebConstants.FIELD_ITEM);
        Object data = meItemInfo.getData();
        if (data instanceof MemberInfo) {
            memberInfo = (MemberInfo) data;
        } else {
            memberInfo = null;
        }
        if (memberInfo != null) {
            this.f69069f = (LinearLayout) baseViewHolder.getView(com.transsion.usercenter.R$id.top_container);
            this.f69074k = (RoundedLinearLayout) baseViewHolder.getView(com.transsion.usercenter.R$id.radius_container);
            this.f69070g = (LinearLayout) baseViewHolder.getView(com.transsion.usercenter.R$id.bottom_container);
            this.f69071h = (ViewGroup) baseViewHolder.getView(com.transsion.usercenter.R$id.member_guide_banner_container);
            this.f69072i = (TextView) baseViewHolder.getView(com.transsion.usercenter.R$id.tv_vip_guide_title);
            this.f69073j = (TextView) baseViewHolder.getView(com.transsion.usercenter.R$id.tv_vip_guide_btn);
            B(memberInfo, meItemInfo, baseViewHolder);
            I(G(memberInfo));
        }
    }

    public int l() {
        return 2;
    }

    public int m() {
        return R$layout.mine_item_member_layout;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f0(o oVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : oVar);
    }

    public f0(o oVar) {
        this.f69068e = oVar;
        String uuid = UUID.randomUUID().toString();
        Intrinsics.g(uuid, "toString(...)");
        this.f69075l = uuid;
    }
}
