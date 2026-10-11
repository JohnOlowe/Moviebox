/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.player.orplayer.g;
import com.transsion.postdetail.layer.local.LocalUiType;
import com.transsion.postdetail.layer.local.c0;
import com.transsion.postdetail.ui.fragment.LocalVideoDetailFragment;
import com.transsion.postdetail.util.LocalVideoAdHelper;
import com.transsion.postdetail.util.u;
import com.transsion.subtitle.VideoSubtitleControl;
import com.transsion.subtitle.helper.LocalVideoUiType;
import kotlin.jvm.internal.Intrinsics;
import vo.b;

public final class LocalVideoDetailFragment$c
implements b {
    final /* synthetic */ LocalVideoDetailFragment a;

    LocalVideoDetailFragment$c(LocalVideoDetailFragment localVideoDetailFragment) {
        this.a = localVideoDetailFragment;
    }

    public void a(LocalUiType localUiType) {
        Object object;
        Intrinsics.h((Object)localUiType, "uiType");
        this.a.C3(localUiType);
        Object object2 = LocalVideoDetailFragment.c1(this.a);
        if (object2 != null) {
            object = u.c(localUiType);
            ((VideoSubtitleControl)object2).P((LocalVideoUiType)((Object)object));
        }
        LocalVideoDetailFragment.Q1(this.a, localUiType);
        object2 = LocalVideoDetailFragment.V0(this.a);
        object = LocalVideoDetailFragment.Y0(this.a);
        ((LocalVideoAdHelper)object2).r2(localUiType, (g)object);
        object2 = LocalVideoDetailFragment.W0(this.a);
        if (object2 != null) {
            ((c0)object2).l(localUiType);
        }
    }

    public void b(DownloadBean object) {
        object = LocalVideoDetailFragment.W0(this.a);
        if (object != null) {
            ((c0)object).p();
        }
        if ((object = LocalVideoDetailFragment.W0(this.a)) != null) {
            ((c0)object).g();
        }
        if ((object = LocalVideoDetailFragment.W0(this.a)) != null) {
            ((c0)object).a();
        }
        if ((object = LocalVideoDetailFragment.W0(this.a)) != null) {
            ((c0)object).o();
        }
    }

    public void c(DownloadBean downloadBean) {
        LocalVideoDetailFragment.D1(this.a, true);
    }

    public void d(DownloadBean object) {
        LocalVideoDetailFragment.P1(this.a);
        object = LocalVideoDetailFragment.W0(this.a);
        if (object != null) {
            int n8 = 1;
            c0.c((c0)object, false, n8, null);
        }
    }
}

