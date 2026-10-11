/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.view;

import com.therouter.TheRouter;
import com.transsion.mb.config.manager.ConfigBean;
import com.transsion.memberapi.IPremiumApi;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.StringsKt;
import sm.f;

public final class LongVodTvProPanelView$a {
    private LongVodTvProPanelView$a() {
    }

    public /* synthetic */ LongVodTvProPanelView$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static final /* synthetic */ String a(LongVodTvProPanelView$a longVodTvProPanelView$a) {
        return longVodTvProPanelView$a.c();
    }

    public static final /* synthetic */ boolean b(LongVodTvProPanelView$a longVodTvProPanelView$a) {
        return longVodTvProPanelView$a.d();
    }

    private final String c() {
        Object object = f.c.a();
        String string2 = "sa_me_tv_download_url";
        boolean bl = true;
        if ((object = (object = ((f)object).c(string2, bl)) != null ? ((ConfigBean)object).getValue() : null) == null) {
            object = "";
        }
        return ((Object)StringsKt.n1((CharSequence)object)).toString();
    }

    private final boolean d() {
        boolean bl;
        boolean bl2;
        boolean bl3 = false;
        Object object = new Object[]{};
        Class<IPremiumApi> clazz = IPremiumApi.class;
        if ((object = (IPremiumApi)TheRouter.d(clazz, (Object[])object)) != null && (bl2 = object.u()) == (bl = true)) {
            bl3 = bl;
        }
        return bl3;
    }
}

