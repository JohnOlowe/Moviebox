package com.transsion.player.longvideo.member;

import android.app.Application;
import androidx.fragment.app.FragmentManager;
import com.blankj.utilcode.util.Utils;
import com.transsion.ad.ps.activate.PSActivateManager;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.member.MemberResolutionDao;
import com.transsion.memberapi.MemberSource;
import com.transsion.wrapperad.activate.ui.LongVodActivateDialog;
import go.a;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.y0;
import lg.a;
import zx.e;

/* compiled from: source */
public final class ResolutionMemberManager {

    /* renamed from: a  reason: collision with root package name */
    public static final ResolutionMemberManager f57094a = new ResolutionMemberManager();

    /* renamed from: b  reason: collision with root package name */
    private static final Lazy f57095b = LazyKt.b(new l());

    private ResolutionMemberManager() {
    }

    /* access modifiers changed from: private */
    public final String d() {
        String simpleName = ResolutionMemberManager.class.getSimpleName();
        Intrinsics.g(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    /* access modifiers changed from: private */
    public final MemberResolutionDao e() {
        return (MemberResolutionDao) f57095b.getValue();
    }

    /* access modifiers changed from: private */
    public static final MemberResolutionDao g() {
        AppDatabase.g1 g1Var = AppDatabase.f1616p;
        Application a11 = Utils.a();
        Intrinsics.g(a11, "getApp(...)");
        return g1Var.b(a11).s1();
    }

    public final Object f(a aVar, Continuation continuation) {
        return i.g(y0.b(), new ResolutionMemberManager$isVipResolutionTip$2(aVar, (Continuation<? super ResolutionMemberManager$isVipResolutionTip$2>) null), continuation);
    }

    public final void h(FragmentManager fragmentManager, MemberSource memberSource, a aVar, String str, e eVar) {
        Intrinsics.h(fragmentManager, "fragmentManager");
        Intrinsics.h(memberSource, "from");
        if (yx.a.f77567a.k(memberSource)) {
            a.C0299a aVar2 = lg.a.f27369a;
            String d11 = d();
            a.C0299a.g(aVar2, d11 + " --> showRewardDialog() --> 解锁高清视频播放权限开关关闭 --> from = " + memberSource, false, 2, (Object) null);
        } else if (!PSActivateManager.f51529a.d()) {
            a.C0299a aVar3 = lg.a.f27369a;
            String d12 = d();
            a.C0299a.g(aVar3, d12 + " --> showRewardDialog() --> 没有激励广告，无法解锁高清视频播放权限 --> from = " + memberSource, false, 2, (Object) null);
            if (eVar != null) {
                eVar.a(false);
            }
        } else {
            LongVodActivateDialog longVodActivateDialog = new LongVodActivateDialog();
            longVodActivateDialog.v0(new ResolutionMemberManager$showRewardDialog$1$1(aVar, eVar));
            longVodActivateDialog.r0(memberSource, str);
            longVodActivateDialog.show(fragmentManager, "解锁高清视频播放权限");
        }
    }

    public final Object i(go.a aVar, Continuation continuation) {
        if (aVar == null) {
            return Unit.f74408a;
        }
        Object g11 = i.g(y0.b(), new ResolutionMemberManager$unlock$2(aVar, (Continuation<? super ResolutionMemberManager$unlock$2>) null), continuation);
        if (g11 == IntrinsicsKt.f()) {
            return g11;
        }
        return Unit.f74408a;
    }

    public final Object j(go.a aVar, Continuation continuation) {
        if (aVar == null) {
            return Unit.f74408a;
        }
        Object g11 = i.g(y0.b(), new ResolutionMemberManager$updateVipResolutionTip$2(aVar, (Continuation<? super ResolutionMemberManager$updateVipResolutionTip$2>) null), continuation);
        if (g11 == IntrinsicsKt.f()) {
            return g11;
        }
        return Unit.f74408a;
    }
}
