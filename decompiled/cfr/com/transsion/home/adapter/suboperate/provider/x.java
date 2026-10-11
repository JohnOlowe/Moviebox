/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.suboperate.provider;

import com.transsion.home.adapter.suboperate.provider.SubHorizontalBannerProvider;

public final class x
implements Runnable {
    public final /* synthetic */ SubHorizontalBannerProvider a;

    public /* synthetic */ x(SubHorizontalBannerProvider subHorizontalBannerProvider) {
        this.a = subHorizontalBannerProvider;
    }

    public final void run() {
        SubHorizontalBannerProvider.y(this.a);
    }
}

