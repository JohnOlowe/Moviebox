package com.transsion.upgradesdk.page;

import com.transsion.upgradesdk.bean.UpgradeData;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: source */
public final class d extends Lambda implements Function0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ f f68743a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public d(f fVar) {
        super(0);
        this.f68743a = fVar;
    }

    public final Object invoke() {
        UpgradeData upgradeData = this.f68743a.f68752h;
        if (upgradeData == null) {
            Intrinsics.z("upgradeData");
            upgradeData = null;
        }
        if (!upgradeData.isForceUpdate()) {
            this.f68743a.dismiss();
        }
        return Unit.f74408a;
    }
}
