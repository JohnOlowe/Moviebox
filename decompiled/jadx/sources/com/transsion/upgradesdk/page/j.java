package com.transsion.upgradesdk.page;

import aw.i;
import com.transsion.upgradesdk.bean.UpgradeData;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: source */
public final class j extends Lambda implements Function0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ i f68761a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public j(i iVar) {
        super(0);
        this.f68761a = iVar;
    }

    public final Object invoke() {
        UpgradeData upgradeData = this.f68761a.f64476h;
        if (upgradeData == null) {
            Intrinsics.z("upgradeData");
            upgradeData = null;
        }
        if (!upgradeData.isForceUpdate()) {
            this.f68761a.dismiss();
        }
        return Unit.f74408a;
    }
}
