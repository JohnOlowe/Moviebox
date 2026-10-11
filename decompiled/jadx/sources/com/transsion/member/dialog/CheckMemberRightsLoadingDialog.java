package com.transsion.member.dialog;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.v;
import com.mbridge.msdk.MBridgeConstans;
import com.transsion.baseui.dialog.BaseMemberLoadingDialog;
import com.transsion.member.R$string;
import com.transsion.memberapi.MemberCheckResult;
import com.transsion.memberapi.MemberSceneType;
import com.transsion.memberapi.OpType;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import uh.b;
import zm.a;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u001a\u001a\u00020\u00042\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u001a\u0010\u001bR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0018\u0010!\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0018\u0010$\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Lcom/transsion/member/dialog/CheckMemberRightsLoadingDialog;", "Lcom/transsion/baseui/dialog/BaseMemberLoadingDialog;", "<init>", "()V", "", "t0", "Lcom/transsion/memberapi/MemberCheckResult;", "it", "s0", "(Lcom/transsion/memberapi/MemberCheckResult;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lzm/a;", "listener", "u0", "(Lzm/a;)V", "Lcom/transsion/memberapi/MemberSceneType;", "sceneType", "", "resolution", "v0", "(Lcom/transsion/memberapi/MemberSceneType;Ljava/lang/Integer;)V", "c", "Lzm/a;", "mListener", "d", "Lcom/transsion/memberapi/MemberSceneType;", "mSceneType", "e", "Ljava/lang/Integer;", "mResolution", "Member_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class CheckMemberRightsLoadingDialog extends BaseMemberLoadingDialog {

    /* renamed from: c  reason: collision with root package name */
    private a f55350c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public MemberSceneType f55351d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public Integer f55352e;

    /* access modifiers changed from: private */
    public final void s0(MemberCheckResult memberCheckResult) {
        Resources resources;
        com.transsion.member.a aVar = com.transsion.member.a.f55325a;
        String classTag = getClassTag();
        aVar.a(classTag + " --> checkMember() --> it = " + memberCheckResult);
        String str = null;
        if (memberCheckResult == null) {
            b.a aVar2 = b.f35468a;
            Context context = getContext();
            if (!(context == null || (resources = context.getResources()) == null)) {
                str = resources.getString(R$string.co_network_error);
            }
            aVar2.e(str);
            a aVar3 = this.f55350c;
            if (aVar3 != null) {
                aVar3.onFail("权益校验接口请求失败");
            }
            if (isAdded() && !isDetached()) {
                dismissAllowingStateLoss();
                return;
            }
            return;
        }
        if (Intrinsics.c(memberCheckResult.isPassed(), Boolean.TRUE)) {
            a aVar4 = this.f55350c;
            if (aVar4 != null) {
                aVar4.e();
            }
        } else {
            String interceptType = memberCheckResult.getInterceptType();
            if (Intrinsics.c(interceptType, OpType.OP_INSTALL.getValue())) {
                a aVar5 = this.f55350c;
                if (aVar5 != null) {
                    aVar5.d(memberCheckResult);
                }
            } else if (Intrinsics.c(interceptType, OpType.OP_AD.getValue())) {
                a aVar6 = this.f55350c;
                if (aVar6 != null) {
                    aVar6.b(memberCheckResult);
                }
            } else if (Intrinsics.c(interceptType, OpType.OP_VIP.getValue())) {
                a aVar7 = this.f55350c;
                if (aVar7 != null) {
                    aVar7.a(memberCheckResult);
                }
            } else if (Intrinsics.c(interceptType, OpType.LOTTERY_DRAW.getValue())) {
                a aVar8 = this.f55350c;
                if (aVar8 != null) {
                    aVar8.c(memberCheckResult);
                }
            } else {
                a aVar9 = this.f55350c;
                if (aVar9 != null) {
                    aVar9.f(memberCheckResult);
                }
            }
        }
        t1 unused = k.d(v.a(this), (CoroutineContext) null, (CoroutineStart) null, new CheckMemberRightsLoadingDialog$analysis$1(this, (Continuation<? super CheckMemberRightsLoadingDialog$analysis$1>) null), 3, (Object) null);
    }

    private final void t0() {
        t1 unused = k.d(v.a(this), (CoroutineContext) null, (CoroutineStart) null, new CheckMemberRightsLoadingDialog$checkMember$1(this, (Continuation<? super CheckMemberRightsLoadingDialog$checkMember$1>) null), 3, (Object) null);
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        com.transsion.member.a aVar = com.transsion.member.a.f55325a;
        String classTag = getClassTag();
        aVar.a(classTag + " --> onCreate() --> 会员权益校验 --> 中间过度弹窗 --> 请求接口判断是否需要拦截");
    }

    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        t0();
    }

    public final void u0(a aVar) {
        this.f55350c = aVar;
    }

    public final void v0(MemberSceneType memberSceneType, Integer num) {
        this.f55351d = memberSceneType;
        this.f55352e = num;
    }
}
