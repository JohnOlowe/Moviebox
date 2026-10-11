package com.transsnet.downloader.util;

import android.content.Context;
import bg.c;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.memberapi.IMemberApi;
import com.transsnet.downloader.popup.PopupManager;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class a0 {

    /* renamed from: a  reason: collision with root package name */
    public static final a0 f71888a = new a0();

    private a0() {
    }

    public final void a(Context context, PopupManager popupManager, String str, String str2) {
        boolean z10;
        Intrinsics.h(context, "context");
        Intrinsics.h(popupManager, "popupManager");
        Intrinsics.h(str, "sceneId");
        Intrinsics.h(str2, "traceId");
        boolean z11 = false;
        IMemberApi iMemberApi = (IMemberApi) TheRouter.d(IMemberApi.class, new Object[0]);
        if (iMemberApi != null) {
            z10 = iMemberApi.c();
        } else {
            z10 = false;
        }
        if (z10) {
            PopupManager.M(popupManager, context, false, (Function2) null, 6, (Object) null);
            return;
        }
        if (iMemberApi != null) {
            z11 = iMemberApi.f();
        }
        if (z11) {
            Navigator.x(TheRouter.c("/member/MemberActivity").K("scene_id", str).K("trace_id", str2), (Context) null, (c) null, 3, (Object) null);
        } else {
            Navigator.x(TheRouter.c("/rewards/center"), (Context) null, (c) null, 3, (Object) null);
        }
    }
}
