/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.member;

import android.app.Application;
import androidx.fragment.app.FragmentManager;
import com.blankj.utilcode.util.Utils;
import com.transsion.ad.ps.activate.PSActivateManager;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.AppDatabase$g1;
import com.transsion.baselib.db.member.MemberResolutionDao;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.memberapi.MemberSource;
import com.transsion.player.longvideo.member.ResolutionMemberManager$isVipResolutionTip$2;
import com.transsion.player.longvideo.member.ResolutionMemberManager$showRewardDialog$1$1;
import com.transsion.player.longvideo.member.ResolutionMemberManager$unlock$2;
import com.transsion.player.longvideo.member.ResolutionMemberManager$updateVipResolutionTip$2;
import com.transsion.player.longvideo.member.l;
import com.transsion.wrapperad.activate.ui.LongVodActivateDialog;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.y0;
import lg.a$a;
import yx.a;
import zx.e;

public final class ResolutionMemberManager {
    public static final ResolutionMemberManager a;
    private static final Lazy b;

    static {
        Object object = new ResolutionMemberManager();
        a = object;
        object = new l();
        b = LazyKt.b((Function0)object);
    }

    private ResolutionMemberManager() {
    }

    public static /* synthetic */ MemberResolutionDao a() {
        return ResolutionMemberManager.g();
    }

    public static final /* synthetic */ String b(ResolutionMemberManager resolutionMemberManager) {
        return resolutionMemberManager.d();
    }

    public static final /* synthetic */ MemberResolutionDao c(ResolutionMemberManager resolutionMemberManager) {
        return resolutionMemberManager.e();
    }

    private final String d() {
        String string2 = ResolutionMemberManager.class.getSimpleName();
        Intrinsics.g(string2, "getSimpleName(...)");
        return string2;
    }

    private final MemberResolutionDao e() {
        return (MemberResolutionDao)b.getValue();
    }

    private static final MemberResolutionDao g() {
        AppDatabase$g1 appDatabase$g1 = AppDatabase.p;
        Application application = Utils.a();
        Intrinsics.g(application, "getApp(...)");
        return appDatabase$g1.b(application).s1();
    }

    public final Object f(go.a a9, Continuation continuation) {
        i0 i02 = y0.b();
        ResolutionMemberManager$isVipResolutionTip$2 resolutionMemberManager$isVipResolutionTip$2 = new ResolutionMemberManager$isVipResolutionTip$2(a9, null);
        return i.g(i02, resolutionMemberManager$isVipResolutionTip$2, continuation);
    }

    public final void h(FragmentManager object, MemberSource object2, go.a object3, String charSequence, e e9) {
        Intrinsics.h(object, "fragmentManager");
        Intrinsics.h(object2, "from");
        Object object4 = yx.a.a;
        boolean bl = ((a)object4).k((MemberSource)object2);
        ResolutionMemberManager$showRewardDialog$1$1 resolutionMemberManager$showRewardDialog$1$1 = null;
        int n8 = 2;
        if (bl) {
            object = lg.a.a;
            object3 = this.d();
            charSequence = new StringBuilder();
            ((StringBuilder)charSequence).append((String)object3);
            ((StringBuilder)charSequence).append(" --> showRewardDialog() --> \u89e3\u9501\u9ad8\u6e05\u89c6\u9891\u64ad\u653e\u6743\u9650\u5f00\u5173\u5173\u95ed --> from = ");
            ((StringBuilder)charSequence).append(object2);
            object2 = ((StringBuilder)charSequence).toString();
            a$a.g((a$a)object, (String)object2, false, n8, null);
            return;
        }
        object4 = PSActivateManager.a;
        bl = ((PSActivateManager)object4).d();
        if (!bl) {
            object = lg.a.a;
            object3 = this.d();
            charSequence = new StringBuilder();
            ((StringBuilder)charSequence).append((String)object3);
            object3 = " --> showRewardDialog() --> \u6ca1\u6709\u6fc0\u52b1\u5e7f\u544a\uff0c\u65e0\u6cd5\u89e3\u9501\u9ad8\u6e05\u89c6\u9891\u64ad\u653e\u6743\u9650 --> from = ";
            ((StringBuilder)charSequence).append((String)object3);
            ((StringBuilder)charSequence).append(object2);
            object2 = ((StringBuilder)charSequence).toString();
            a$a.g((a$a)object, (String)object2, false, n8, null);
            if (e9 != null) {
                e9.a(false);
            }
            return;
        }
        object4 = new LongVodActivateDialog();
        resolutionMemberManager$showRewardDialog$1$1 = new ResolutionMemberManager$showRewardDialog$1$1((go.a)object3, e9);
        ((LongVodActivateDialog)object4).v0(resolutionMemberManager$showRewardDialog$1$1);
        ((LongVodActivateDialog)object4).r0((MemberSource)object2, (String)charSequence);
        ((BaseDialog)object4).show((FragmentManager)object, "\u89e3\u9501\u9ad8\u6e05\u89c6\u9891\u64ad\u653e\u6743\u9650");
    }

    public final Object i(go.a object, Continuation object2) {
        ResolutionMemberManager$unlock$2 resolutionMemberManager$unlock$2;
        if (object == null) {
            return Unit.a;
        }
        i0 i02 = y0.b();
        object = i.g(i02, resolutionMemberManager$unlock$2 = new ResolutionMemberManager$unlock$2((go.a)object, null), (Continuation)object2);
        if (object == (object2 = IntrinsicsKt.f())) {
            return object;
        }
        return Unit.a;
    }

    public final Object j(go.a object, Continuation object2) {
        ResolutionMemberManager$updateVipResolutionTip$2 resolutionMemberManager$updateVipResolutionTip$2;
        if (object == null) {
            return Unit.a;
        }
        i0 i02 = y0.b();
        object = i.g(i02, resolutionMemberManager$updateVipResolutionTip$2 = new ResolutionMemberManager$updateVipResolutionTip$2((go.a)object, null), (Continuation)object2);
        if (object == (object2 = IntrinsicsKt.f())) {
            return object;
        }
        return Unit.a;
    }
}

