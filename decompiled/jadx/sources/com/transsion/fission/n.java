package com.transsion.fission;

import com.transsion.bean.HomePopupEntity;

/* compiled from: source */
public final /* synthetic */ class n implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ HomePopupEntity f53299a;

    public /* synthetic */ n(HomePopupEntity homePopupEntity) {
        this.f53299a = homePopupEntity;
    }

    public final void run() {
        FissionProvider$finishPalmPayTask$1.g(this.f53299a);
    }
}
