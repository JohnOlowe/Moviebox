package com.transsion.member;

import androidx.activity.u;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.w;
import com.cloud.tmc.integration.event.EventConstants;
import com.therouter.TheRouter;
import com.transsion.baseui.activity.BaseNewActivity;
import com.transsion.member.MemberPremiumFragment;
import com.transsion.memberapi.IMemberApi;
import com.transsion.memberapi.IPremiumApi;
import com.transsion.memberapi.SkuPromotionItem;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lg.a;

@SourceDebugExtension
@Metadata(d1 = {"\u0000/\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\b\u0007*\u0001\u0015\b\u0007\u0018\u0000 \u00192\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001aB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\f\u0010\u0004J\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0011\u0010\u0004J\u000f\u0010\u0012\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0012\u0010\u0004J\u000f\u0010\u0013\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0013\u0010\u0004J\u000f\u0010\u0014\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0014\u0010\u0004R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u001b"}, d2 = {"Lcom/transsion/member/MemberActivity;", "Lcom/transsion/baseui/activity/BaseNewActivity;", "Lwm/a;", "<init>", "()V", "", "G0", "H0", "()Lwm/a;", "", "i0", "()Ljava/lang/String;", "o0", "", "isTranslucent", "()Z", "r0", "p0", "n0", "s0", "retryLoadData", "com/transsion/member/MemberActivity$b", "i", "Lcom/transsion/member/MemberActivity$b;", "onBackPress", "j", "a", "Member_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class MemberActivity extends BaseNewActivity<wm.a> {

    /* renamed from: j  reason: collision with root package name */
    private static final a f1937j = new a((DefaultConstructorMarker) null);

    /* renamed from: k  reason: collision with root package name */
    public static final int f1938k = 8;

    /* renamed from: i  reason: collision with root package name */
    private final b f1939i = new b(this);

    /* compiled from: source */
    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b extends u {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ MemberActivity f55243a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(MemberActivity memberActivity) {
            super(true);
            this.f55243a = memberActivity;
        }

        /* access modifiers changed from: private */
        public static final Unit g(SkuPromotionItem skuPromotionItem) {
            Intrinsics.h(skuPromotionItem, "it");
            return Unit.f74408a;
        }

        /* access modifiers changed from: private */
        public static final Unit h(MemberActivity memberActivity) {
            memberActivity.G0();
            return Unit.f74408a;
        }

        /* access modifiers changed from: private */
        public static final Unit i(MemberActivity memberActivity, Throwable th2) {
            Intrinsics.h(th2, "it");
            a.C0299a aVar = lg.a.f27369a;
            String message = th2.getMessage();
            a.C0299a.l(aVar, "premium_discount", "MemberActivity --> onBackPress --> onLoadFailed{} --> " + message, false, 4, (Object) null);
            memberActivity.G0();
            return Unit.f74408a;
        }

        public void handleOnBackPressed() {
            boolean z10;
            IPremiumApi iPremiumApi;
            a.f55325a.a("MemberActivity --> onBackPress --> handleOnBackPressed()");
            Class<IPremiumApi> cls = IPremiumApi.class;
            IPremiumApi iPremiumApi2 = (IPremiumApi) TheRouter.d(cls, new Object[0]);
            if (iPremiumApi2 != null) {
                z10 = iPremiumApi2.c();
            } else {
                z10 = false;
            }
            if (z10) {
                this.f55243a.G0();
            } else if (this.f55243a.getSupportFragmentManager().k0("member_retention_dialog") == null && (iPremiumApi = (IPremiumApi) TheRouter.d(cls, new Object[0])) != null) {
                iPremiumApi.l(this.f55243a, new b(), new c(this.f55243a), new d(this.f55243a));
            }
        }
    }

    /* access modifiers changed from: private */
    public final void G0() {
        boolean z10;
        IMemberApi iMemberApi = (IMemberApi) TheRouter.d(IMemberApi.class, new Object[0]);
        if (iMemberApi != null) {
            z10 = iMemberApi.c();
        } else {
            z10 = false;
        }
        if (z10) {
            setResult(-1);
        } else {
            setResult(0);
        }
        finish();
    }

    /* renamed from: H0 */
    public wm.a getViewBinding() {
        wm.a c11 = wm.a.c(getLayoutInflater());
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public String i0() {
        return "";
    }

    public boolean isTranslucent() {
        return true;
    }

    public void n0() {
    }

    public void o0() {
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.g(supportFragmentManager, "getSupportFragmentManager(...)");
        w p11 = supportFragmentManager.p();
        Intrinsics.g(p11, "beginTransaction()");
        p11.t(R$id.flContent, MemberPremiumFragment.a.b(MemberPremiumFragment.f55251q, getIntent().getStringExtra(EventConstants.KEY_SOURCE), getIntent().getStringExtra("scene_id"), getIntent().getStringExtra("trace_id"), (String) null, 8, (Object) null), "MemberFragment");
        p11.j();
    }

    public void p0() {
        getOnBackPressedDispatcher().i(this, this.f1939i);
    }

    public boolean r0() {
        return false;
    }

    public void retryLoadData() {
    }

    public void s0() {
    }
}
