package com.transsion.member.view;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.therouter.TheRouter;
import com.transsion.member.adapter.c;
import com.transsion.member.g;
import com.transsion.member.z0;
import com.transsion.memberapi.IMemberApi;
import com.transsion.memberapi.MemberFeatureData;
import com.transsion.memberapi.MemberPriceItem;
import com.transsion.memberapi.MemberSource;
import com.transsion.memberapi.SkuPromotionItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lg.a;
import wm.v;
import zm.f;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000f\u001a\u00020\n2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0011\u001a\u00020\n2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\r¢\u0006\u0004\b\u0011\u0010\u0010J\u001d\u0010\u0012\u001a\u00020\n2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\r¢\u0006\u0004\b\u0012\u0010\u0010J\u0015\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0017\u0010\u0016J\u0015\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0018\u0010\u0016J1\u0010\u001e\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u00192\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010!\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020 ¢\u0006\u0004\b!\u0010\"J9\u0010)\u001a\u00020\n2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020$0#2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020$0#2\u000e\u0010(\u001a\n\u0012\u0004\u0012\u00020'\u0018\u00010#¢\u0006\u0004\b)\u0010*J\u0015\u0010-\u001a\u00020\n2\u0006\u0010,\u001a\u00020+¢\u0006\u0004\b-\u0010.J\u0015\u0010/\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b/\u0010\u0016J\u0015\u00100\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b0\u0010\u0016J\u0015\u00101\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b1\u0010\u0016J\u0017\u00104\u001a\u00020\n2\b\u00103\u001a\u0004\u0018\u000102¢\u0006\u0004\b4\u00105J!\u00108\u001a\u00020\n2\b\u00106\u001a\u0004\u0018\u00010\u00192\b\u00107\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b8\u00109J\r\u0010:\u001a\u00020\n¢\u0006\u0004\b:\u0010\fJ\u001d\u0010=\u001a\u00020\n2\u000e\u0010<\u001a\n\u0012\u0004\u0012\u00020;\u0018\u00010#¢\u0006\u0004\b=\u0010>J\r\u0010?\u001a\u00020\n¢\u0006\u0004\b?\u0010\fJ\u001d\u0010@\u001a\u00020\n2\u000e\u0010<\u001a\n\u0012\u0004\u0012\u00020;\u0018\u00010#¢\u0006\u0004\b@\u0010>J\u001d\u0010A\u001a\u00020\n2\u000e\u0010<\u001a\n\u0012\u0004\u0012\u00020;\u0018\u00010#¢\u0006\u0004\bA\u0010>R\u0014\u0010E\u001a\u00020B8\u0002X\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u0018\u0010I\u001a\u0004\u0018\u00010F8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0016\u0010L\u001a\u00020\u00138\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u0016\u0010\u001b\u001a\u00020\u00198\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\"\u0010\u001a\u001a\u00020\u00198\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bO\u0010N\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR\"\u0010U\u001a\u00020\u00138\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bT\u0010K\u001a\u0004\bU\u0010V\"\u0004\bW\u0010\u0016¨\u0006X"}, d2 = {"Lcom/transsion/member/view/PremiumContentView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "i", "()V", "Lkotlin/Function0;", "listener", "setOnPromoCodeClickListener", "(Lkotlin/jvm/functions/Function0;)V", "setOnFeedbackClickListener", "setOnBasicRenewClickListener", "", "isVisible", "setFeedbackContainerVisible", "(Z)V", "setFeedbackVisible", "setPromoCodeVisible", "", "sceneId", "pageName", "traceId", "subjectId", "setTrackerInfo", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lzm/f;", "setOnPurchaseListener", "(Lzm/f;)V", "", "Lcom/transsion/memberapi/MemberPriceItem;", "proMembers", "basicMembers", "Lcom/transsion/memberapi/SkuPromotionItem;", "promotionItems", "setMemberGoodsData", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "Landroid/app/Activity;", "activity", "initMemberCard", "(Landroid/app/Activity;)V", "setProVisible", "setBasicVisible", "setBasicStatusVisible", "Lcom/transsion/memberapi/MemberDetail;", "memberDetail", "setMemberDetail", "(Lcom/transsion/memberapi/MemberDetail;)V", "title", "content", "setAgreement", "(Ljava/lang/String;Ljava/lang/String;)V", "hideAgreement", "Lcom/transsion/memberapi/MemberFeatureData;", "data", "refreshFeaturesList", "(Ljava/util/List;)V", "checkVisible", "setBasicFeatureData", "setProFeatureData", "Lwm/v;", "a", "Lwm/v;", "binding", "Lcom/transsion/member/adapter/c;", "b", "Lcom/transsion/member/adapter/c;", "memberFeatureAdapter", "c", "Z", "hasExpRv", "d", "Ljava/lang/String;", "e", "getSceneId", "()Ljava/lang/String;", "setSceneId", "(Ljava/lang/String;)V", "f", "isActivity", "()Z", "setActivity", "Member_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class PremiumContentView extends LinearLayout {
    public static final int $stable = 8;

    /* renamed from: a  reason: collision with root package name */
    private final v f55755a;

    /* renamed from: b  reason: collision with root package name */
    private c f55756b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f55757c;

    /* renamed from: d  reason: collision with root package name */
    private String f55758d;

    /* renamed from: e  reason: collision with root package name */
    private String f55759e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f55760f;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PremiumContentView(Context context) {
        this(context, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null);
        Intrinsics.h(context, "context");
    }

    /* access modifiers changed from: private */
    public static final void e(PremiumContentView premiumContentView) {
        premiumContentView.checkVisible();
    }

    /* access modifiers changed from: private */
    public static final Unit f(Function0 function0, View view) {
        Intrinsics.h(view, "it");
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit g(Function0 function0, View view) {
        Intrinsics.h(view, "it");
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit h(Function0 function0, View view) {
        Intrinsics.h(view, "it");
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.f74408a;
    }

    /* JADX WARNING: Removed duplicated region for block: B:7:0x002e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void i() {
        /*
            r4 = this;
            wm.v r0 = r4.f55755a
            android.view.View r0 = r0.f64226m
            java.lang.String r1 = "viewFeedbackDivider"
            kotlin.jvm.internal.Intrinsics.g(r0, r1)
            wm.v r1 = r4.f55755a
            android.widget.TextView r1 = r1.f64224k
            java.lang.String r2 = "tvFeedback"
            kotlin.jvm.internal.Intrinsics.g(r1, r2)
            int r1 = r1.getVisibility()
            r2 = 0
            if (r1 != 0) goto L_0x002a
            wm.v r1 = r4.f55755a
            android.widget.TextView r1 = r1.f64225l
            java.lang.String r3 = "tvPromoCode"
            kotlin.jvm.internal.Intrinsics.g(r1, r3)
            int r1 = r1.getVisibility()
            if (r1 != 0) goto L_0x002a
            r1 = 1
            goto L_0x002b
        L_0x002a:
            r1 = r2
        L_0x002b:
            if (r1 == 0) goto L_0x002e
            goto L_0x0030
        L_0x002e:
            r2 = 8
        L_0x0030:
            r0.setVisibility(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.member.view.PremiumContentView.i():void");
    }

    public static /* synthetic */ void setTrackerInfo$default(PremiumContentView premiumContentView, String str, String str2, String str3, String str4, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            str4 = null;
        }
        premiumContentView.setTrackerInfo(str, str2, str3, str4);
    }

    public final void checkVisible() {
        int i11;
        List<Object> data;
        if (!this.f55757c) {
            c cVar = this.f55756b;
            if (cVar == null || (data = cVar.getData()) == null) {
                i11 = 0;
            } else {
                i11 = data.size();
            }
            this.f55757c = z0.f55816a.a((LinearLayoutManager) this.f55755a.f64215b.getLayoutManager(), i11, this.f55758d);
        }
    }

    public final String getSceneId() {
        return this.f55759e;
    }

    public final void hideAgreement() {
        TextView textView = this.f55755a.f64222i;
        Intrinsics.g(textView, "tvAgreementTitle");
        textView.setVisibility(8);
        TextView textView2 = this.f55755a.f64221h;
        Intrinsics.g(textView2, "tvAgreementContent");
        textView2.setVisibility(8);
    }

    public final void initMemberCard(Activity activity) {
        Intrinsics.h(activity, "activity");
        this.f55755a.f64218e.setActivity(activity);
        this.f55755a.f64217d.setActivity(activity);
        MemberProView.init$default(this.f55755a.f64218e, (Function0) null, (Function0) null, (MemberSource) null, (Function2) null, 15, (Object) null);
        MemberBasicView.init$default(this.f55755a.f64217d, (Function0) null, (Function0) null, (MemberSource) null, (Function2) null, 15, (Object) null);
    }

    public final boolean isActivity() {
        return this.f55760f;
    }

    public final void refreshFeaturesList(List<MemberFeatureData> list) {
        boolean z10;
        boolean z11;
        int i11;
        List a11 = g.f55474a.a(list);
        IMemberApi iMemberApi = (IMemberApi) TheRouter.d(IMemberApi.class, new Object[0]);
        if (iMemberApi != null) {
            z10 = iMemberApi.f();
        } else {
            z10 = false;
        }
        LinearLayout linearLayout = this.f55755a.f64220g;
        Intrinsics.g(linearLayout, "llFeatureRights");
        if (a11.isEmpty() || !z10) {
            z11 = false;
        } else {
            z11 = true;
        }
        if (z11) {
            i11 = 0;
        } else {
            i11 = 8;
        }
        linearLayout.setVisibility(i11);
        if (!a11.isEmpty() && z10) {
            if (this.f55755a.f64215b.getLayoutManager() == null) {
                LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
                linearLayoutManager.setSmoothScrollbarEnabled(false);
                this.f55755a.f64215b.setLayoutManager(linearLayoutManager);
            }
            c cVar = this.f55756b;
            if (cVar == null) {
                c cVar2 = new c(CollectionsKt.U0(a11));
                this.f55756b = cVar2;
                this.f55755a.f64215b.setAdapter(cVar2);
                this.f55755a.f64215b.setNestedScrollingEnabled(false);
            } else {
                cVar.n1(a11);
            }
            this.f55755a.f64215b.postDelayed(new h0(this), 500);
        }
    }

    public final void setActivity(boolean z10) {
        this.f55760f = z10;
    }

    public final void setAgreement(String str, String str2) {
        if (this.f55760f) {
            TextView textView = this.f55755a.f64222i;
            Intrinsics.g(textView, "tvAgreementTitle");
            textView.setVisibility(0);
            TextView textView2 = this.f55755a.f64221h;
            Intrinsics.g(textView2, "tvAgreementContent");
            textView2.setVisibility(0);
            this.f55755a.f64222i.setText(str);
            this.f55755a.f64221h.setText(str2);
        }
    }

    public final void setBasicFeatureData(List<MemberFeatureData> list) {
        MemberBasicView memberBasicView = this.f55755a.f64217d;
        if (list == null) {
            list = CollectionsKt.l();
        }
        memberBasicView.setFeatureData(list);
    }

    public final void setBasicStatusVisible(boolean z10) {
        int i11;
        LinearLayout linearLayout = this.f55755a.f64219f;
        Intrinsics.g(linearLayout, "layoutUserBasicStatus");
        if (z10) {
            i11 = 0;
        } else {
            i11 = 8;
        }
        linearLayout.setVisibility(i11);
    }

    public final void setBasicVisible(boolean z10) {
        int i11;
        MemberBasicView memberBasicView = this.f55755a.f64217d;
        Intrinsics.g(memberBasicView, "layoutPremiumBasic");
        if (z10) {
            i11 = 0;
        } else {
            i11 = 8;
        }
        memberBasicView.setVisibility(i11);
    }

    public final void setFeedbackContainerVisible(boolean z10) {
        int i11;
        LinearLayout linearLayout = this.f55755a.f64216c;
        Intrinsics.g(linearLayout, "layoutFeedback");
        if (z10) {
            i11 = 0;
        } else {
            i11 = 8;
        }
        linearLayout.setVisibility(i11);
    }

    public final void setFeedbackVisible(boolean z10) {
        int i11;
        TextView textView = this.f55755a.f64224k;
        Intrinsics.g(textView, "tvFeedback");
        if (z10) {
            i11 = 0;
        } else {
            i11 = 8;
        }
        textView.setVisibility(i11);
        i();
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v3, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v2, resolved type: com.transsion.memberapi.MemberAgreement} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void setMemberDetail(com.transsion.memberapi.MemberDetail r7) {
        /*
            r6 = this;
            r0 = 0
            r6.setBasicStatusVisible(r0)
            java.lang.Class<com.transsion.memberapi.IMemberApi> r1 = com.transsion.memberapi.IMemberApi.class
            java.lang.Object[] r2 = new java.lang.Object[r0]
            java.lang.Object r1 = com.therouter.TheRouter.d(r1, r2)
            com.transsion.memberapi.IMemberApi r1 = (com.transsion.memberapi.IMemberApi) r1
            if (r1 == 0) goto L_0x0015
            boolean r1 = r1.f()
            goto L_0x0016
        L_0x0015:
            r1 = r0
        L_0x0016:
            r6.setProVisible(r1)
            if (r7 == 0) goto L_0x0026
            com.transsion.memberapi.MembershipDetailType$a r2 = com.transsion.memberapi.MembershipDetailType.Companion
            com.transsion.memberapi.MemberInfo r3 = r7.getMemberInfo()
            com.transsion.memberapi.MembershipDetailType r2 = r2.a(r3)
            goto L_0x0028
        L_0x0026:
            com.transsion.memberapi.MembershipDetailType r2 = com.transsion.memberapi.MembershipDetailType.GUEST
        L_0x0028:
            com.transsion.memberapi.MembershipDetailType r3 = com.transsion.memberapi.MembershipDetailType.TRIAL
            r4 = 0
            r5 = 1
            if (r2 == r3) goto L_0x003b
            com.transsion.memberapi.MembershipDetailType r3 = com.transsion.memberapi.MembershipDetailType.FINANCIAL_MEMBER
            if (r2 == r3) goto L_0x003b
            com.transsion.memberapi.MembershipDetailType r3 = com.transsion.memberapi.MembershipDetailType.SUBSCRIPTION_MEMBER
            if (r2 != r3) goto L_0x0037
            goto L_0x003b
        L_0x0037:
            r6.setBasicVisible(r5)
            goto L_0x0083
        L_0x003b:
            if (r7 == 0) goto L_0x004c
            com.transsion.memberapi.MemberInfo r2 = r7.getMemberInfo()
            if (r2 == 0) goto L_0x004c
            int r2 = r2.getVipLevel()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            goto L_0x004d
        L_0x004c:
            r2 = r4
        L_0x004d:
            if (r2 != 0) goto L_0x0050
            goto L_0x0069
        L_0x0050:
            int r3 = r2.intValue()
            if (r3 != r5) goto L_0x0069
            if (r1 == 0) goto L_0x005f
            r6.setBasicVisible(r0)
            r6.setBasicStatusVisible(r5)
            goto L_0x0083
        L_0x005f:
            r6.setProVisible(r0)
            r6.setBasicVisible(r5)
            r6.setBasicStatusVisible(r0)
            goto L_0x0083
        L_0x0069:
            if (r2 != 0) goto L_0x006c
            goto L_0x0080
        L_0x006c:
            int r2 = r2.intValue()
            r3 = 2
            if (r2 != r3) goto L_0x0080
            if (r1 == 0) goto L_0x0079
            r6.setBasicVisible(r0)
            goto L_0x007c
        L_0x0079:
            r6.setBasicVisible(r5)
        L_0x007c:
            r6.setBasicStatusVisible(r0)
            goto L_0x0083
        L_0x0080:
            r6.setBasicVisible(r5)
        L_0x0083:
            if (r7 == 0) goto L_0x0092
            java.util.List r7 = r7.getMemberAgreements()
            if (r7 == 0) goto L_0x0092
            java.lang.Object r7 = kotlin.collections.CollectionsKt.k0(r7)
            r4 = r7
            com.transsion.memberapi.MemberAgreement r4 = (com.transsion.memberapi.MemberAgreement) r4
        L_0x0092:
            if (r4 == 0) goto L_0x00a0
            java.lang.String r7 = r4.getTitle()
            java.lang.String r0 = r4.getContent()
            r6.setAgreement(r7, r0)
            goto L_0x00a3
        L_0x00a0:
            r6.hideAgreement()
        L_0x00a3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.member.view.PremiumContentView.setMemberDetail(com.transsion.memberapi.MemberDetail):void");
    }

    public final void setMemberGoodsData(List<MemberPriceItem> list, List<MemberPriceItem> list2, List<SkuPromotionItem> list3) {
        Intrinsics.h(list, "proMembers");
        Intrinsics.h(list2, "basicMembers");
        a.C0299a aVar = a.f27369a;
        a.C0299a.f(aVar, "liyang", "setMemberGoodsData: proMembers ->" + list + ", basicMembers -> " + list2, false, 4, (Object) null);
        this.f55755a.f64218e.setMemberGoodsData(list, list3);
        this.f55755a.f64217d.setMemberGoodsData(list2, list3);
    }

    public final void setOnBasicRenewClickListener(Function0<Unit> function0) {
        TextView textView = this.f55755a.f64223j;
        Intrinsics.g(textView, "tvBasicRenew");
        jg.c.c(textView, 0, new k0(function0), 1, (Object) null);
    }

    public final void setOnFeedbackClickListener(Function0<Unit> function0) {
        TextView textView = this.f55755a.f64224k;
        Intrinsics.g(textView, "tvFeedback");
        jg.c.c(textView, 0, new j0(function0), 1, (Object) null);
    }

    public final void setOnPromoCodeClickListener(Function0<Unit> function0) {
        TextView textView = this.f55755a.f64225l;
        Intrinsics.g(textView, "tvPromoCode");
        jg.c.c(textView, 0, new i0(function0), 1, (Object) null);
    }

    public final void setOnPurchaseListener(f fVar) {
        Intrinsics.h(fVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f55755a.f64218e.setOnPurchaseListener(fVar);
        this.f55755a.f64217d.setOnPurchaseListener(fVar);
    }

    public final void setProFeatureData(List<MemberFeatureData> list) {
        MemberProView memberProView = this.f55755a.f64218e;
        if (list == null) {
            list = CollectionsKt.l();
        }
        memberProView.setFeatureData(list);
    }

    public final void setProVisible(boolean z10) {
        int i11;
        MemberProView memberProView = this.f55755a.f64218e;
        Intrinsics.g(memberProView, "layoutPremiumPro");
        if (z10) {
            i11 = 0;
        } else {
            i11 = 8;
        }
        memberProView.setVisibility(i11);
    }

    public final void setPromoCodeVisible(boolean z10) {
        int i11;
        TextView textView = this.f55755a.f64225l;
        Intrinsics.g(textView, "tvPromoCode");
        if (z10) {
            i11 = 0;
        } else {
            i11 = 8;
        }
        textView.setVisibility(i11);
        i();
    }

    public final void setSceneId(String str) {
        Intrinsics.h(str, "<set-?>");
        this.f55759e = str;
    }

    public final void setTrackerInfo(String str, String str2, String str3, String str4) {
        String str5;
        int i11;
        int i12;
        Intrinsics.h(str, "sceneId");
        Intrinsics.h(str2, "pageName");
        Intrinsics.h(str3, "traceId");
        this.f55755a.f64218e.setModuleName("pro");
        this.f55755a.f64217d.setModuleName("basic");
        this.f55758d = str2;
        this.f55755a.f64218e.setPageName(str2);
        this.f55755a.f64217d.setPageName(str2);
        this.f55759e = str;
        this.f55755a.f64218e.setSceneId(str);
        this.f55755a.f64217d.setSceneId(str);
        this.f55755a.f64218e.setTraceId(str3);
        this.f55755a.f64217d.setTraceId(str3);
        MemberProView memberProView = this.f55755a.f64218e;
        if (str4 == null) {
            str5 = "";
        } else {
            str5 = str4;
        }
        memberProView.setSubjectId(str5);
        MemberBasicView memberBasicView = this.f55755a.f64217d;
        if (str4 == null) {
            str4 = "";
        }
        memberBasicView.setSubjectId(str4);
        TextView textView = this.f55755a.f64222i;
        Intrinsics.g(textView, "tvAgreementTitle");
        int i13 = 8;
        if (this.f55760f) {
            i11 = 0;
        } else {
            i11 = 8;
        }
        textView.setVisibility(i11);
        TextView textView2 = this.f55755a.f64221h;
        Intrinsics.g(textView2, "tvAgreementContent");
        if (this.f55760f) {
            i12 = 0;
        } else {
            i12 = 8;
        }
        textView2.setVisibility(i12);
        LinearLayout linearLayout = this.f55755a.f64216c;
        Intrinsics.g(linearLayout, "layoutFeedback");
        if (this.f55760f) {
            i13 = 0;
        }
        linearLayout.setVisibility(i13);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PremiumContentView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (DefaultConstructorMarker) null);
        Intrinsics.h(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ PremiumContentView(Context context, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PremiumContentView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.h(context, "context");
        v c11 = v.c(LayoutInflater.from(context), this, true);
        Intrinsics.g(c11, "inflate(...)");
        this.f55755a = c11;
        setOrientation(1);
        this.f55758d = "";
        this.f55759e = "";
    }
}
