package com.transsion.home.adapter.trending.provider;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import bg.c;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.view.MemberGuideBannerView;
import com.transsion.home.R$dimen;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.bean.OperateItem;
import com.transsion.memberapi.IMemberApi;
import com.transsion.memberapi.IPremiumApi;
import com.transsion.memberapi.MemberRemindData;
import com.transsion.moviedetailapi.bean.PostItemType;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.rewardscenterapi.IRewardsCenterApi;
import com.transsion.rewardscenterapi.Lottery;
import com.transsion.rewardscenterapi.RewardsCenterData;
import com.transsion.web.api.WebConstants;
import java.util.UUID;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class h extends BaseItemProvider {

    /* renamed from: g  reason: collision with root package name */
    public static final a f53881g = new a((DefaultConstructorMarker) null);

    /* renamed from: h  reason: collision with root package name */
    public static final int f53882h = 8;

    /* renamed from: e  reason: collision with root package name */
    private final String f53883e;

    /* renamed from: f  reason: collision with root package name */
    private final String f53884f;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public h(String str) {
        Intrinsics.h(str, "sceneId");
        this.f53883e = str;
        String uuid = UUID.randomUUID().toString();
        Intrinsics.g(uuid, "toString(...)");
        this.f53884f = uuid;
    }

    /* access modifiers changed from: private */
    public static final Unit B(h hVar, OperateItem operateItem, MemberGuideBannerView memberGuideBannerView) {
        String str;
        Boolean bool;
        Integer num;
        Boolean bool2;
        String str2 = hVar.f53883e;
        Subject feedsSubject = operateItem.getFeedsSubject();
        if (feedsSubject != null) {
            str = feedsSubject.getSubjectId();
        } else {
            str = null;
        }
        String str3 = hVar.f53884f;
        Class<IPremiumApi> cls = IPremiumApi.class;
        IPremiumApi iPremiumApi = (IPremiumApi) TheRouter.d(cls, new Object[0]);
        if (iPremiumApi != null) {
            bool = Boolean.valueOf(iPremiumApi.c());
        } else {
            bool = null;
        }
        IPremiumApi iPremiumApi2 = (IPremiumApi) TheRouter.d(cls, new Object[0]);
        if (iPremiumApi2 != null) {
            num = iPremiumApi2.o();
        } else {
            num = null;
        }
        IPremiumApi iPremiumApi3 = (IPremiumApi) TheRouter.d(cls, new Object[0]);
        if (iPremiumApi3 != null) {
            bool2 = Boolean.valueOf(iPremiumApi3.u());
        } else {
            bool2 = null;
        }
        memberGuideBannerView.setMemberInfo("stream_detail", str2, str3, str, true, bool, num, bool2);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void C(h hVar, View view) {
        boolean z10 = false;
        IMemberApi iMemberApi = (IMemberApi) TheRouter.d(IMemberApi.class, new Object[0]);
        if (iMemberApi != null) {
            z10 = iMemberApi.f();
        }
        if (z10) {
            Navigator.x(TheRouter.c("/member/MemberActivity").K("scene_id", hVar.f53883e).K("trace_id", hVar.f53884f), (Context) null, (c) null, 3, (Object) null);
        } else {
            Navigator.x(TheRouter.c("/rewards/center"), (Context) null, (c) null, 3, (Object) null);
        }
    }

    /* renamed from: A */
    public void b(BaseViewHolder baseViewHolder, OperateItem operateItem) {
        RewardsCenterData rewardsCenterData;
        String str;
        boolean z10;
        String str2;
        ConstraintLayout.b bVar;
        boolean z11;
        String str3;
        Boolean bool;
        Integer num;
        Boolean bool2;
        Lottery lottery;
        Lottery lottery2;
        BaseViewHolder baseViewHolder2 = baseViewHolder;
        OperateItem operateItem2 = operateItem;
        Intrinsics.h(baseViewHolder2, "helper");
        Intrinsics.h(operateItem2, WebConstants.FIELD_ITEM);
        MemberGuideBannerView memberGuideBannerView = (MemberGuideBannerView) baseViewHolder2.getView(R$id.member_guide_banner);
        memberGuideBannerView.setRefreshMemberInfo(new f(this, operateItem2, memberGuideBannerView));
        MemberRemindData remindData = operateItem.getRemindData();
        IRewardsCenterApi iRewardsCenterApi = (IRewardsCenterApi) TheRouter.d(IRewardsCenterApi.class, new Object[0]);
        if (iRewardsCenterApi != null) {
            rewardsCenterData = iRewardsCenterApi.a();
        } else {
            rewardsCenterData = null;
        }
        if (rewardsCenterData == null || (lottery2 = rewardsCenterData.getLottery()) == null || (str = lottery2.getActivityId()) == null) {
            str = "0";
        }
        if (Integer.parseInt(str) > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (rewardsCenterData == null || (lottery = rewardsCenterData.getLottery()) == null) {
            str2 = null;
        } else {
            str2 = lottery.getBgImage();
        }
        Context context = baseViewHolder2.itemView.getContext();
        ViewGroup.LayoutParams layoutParams = memberGuideBannerView.getLayoutParams();
        if (layoutParams instanceof ConstraintLayout.b) {
            bVar = (ConstraintLayout.b) layoutParams;
        } else {
            bVar = null;
        }
        if (bVar != null) {
            bVar.topMargin = 0;
            if (z10) {
                bVar.topMargin = context.getResources().getDimensionPixelSize(R$dimen.dp_20) * -1;
            }
            memberGuideBannerView.setLayoutParams(bVar);
        }
        if (remindData == null) {
            String str4 = this.f53883e;
            Subject feedsSubject = operateItem.getFeedsSubject();
            if (feedsSubject != null) {
                str3 = feedsSubject.getSubjectId();
            } else {
                str3 = null;
            }
            String str5 = this.f53884f;
            Class<IPremiumApi> cls = IPremiumApi.class;
            IPremiumApi iPremiumApi = (IPremiumApi) TheRouter.d(cls, new Object[0]);
            if (iPremiumApi != null) {
                bool = Boolean.valueOf(iPremiumApi.c());
            } else {
                bool = null;
            }
            IPremiumApi iPremiumApi2 = (IPremiumApi) TheRouter.d(cls, new Object[0]);
            if (iPremiumApi2 != null) {
                num = iPremiumApi2.o();
            } else {
                num = null;
            }
            IPremiumApi iPremiumApi3 = (IPremiumApi) TheRouter.d(cls, new Object[0]);
            if (iPremiumApi3 != null) {
                bool2 = Boolean.valueOf(iPremiumApi3.u());
            } else {
                bool2 = null;
            }
            MemberGuideBannerView memberInfo$default = MemberGuideBannerView.setMemberInfo$default(memberGuideBannerView, "stream_detail", str4, str5, str3, false, bool, num, bool2, 16, (Object) null);
            z11 = z10;
            MemberGuideBannerView.setZeroTreasureVisible$default(memberInfo$default, z11, false, 2, (Object) null).setBtnClickListener(new g(this));
        } else {
            z11 = z10;
        }
        if (z11) {
            if (str2 == null) {
                str2 = "";
            }
            memberGuideBannerView.setZeroTreasureIcon(str2);
        }
    }

    public int l() {
        return PostItemType.MEMBER_BANNER.ordinal();
    }

    public int m() {
        return R$layout.item_member_banner;
    }
}
