/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.ugc.activity;

import ak.x;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.w;
import com.therouter.TheRouter;
import com.tn.lib.view.TitleLayout;
import com.tn.lib.widget.R$color;
import com.transsion.baseui.activity.BaseActivity;
import com.transsnet.downloader.R$id;
import com.transsnet.downloader.ugc.fragment.UGCCollectionDownloadedListFragment;
import com.transsnet.downloader.ugc.fragment.UGCCollectionDownloadedListFragment$a;
import kotlin.jvm.internal.Intrinsics;
import py.c;

public final class UGCDownloadCollectionListActivity
extends BaseActivity {
    public String a;
    public String b;
    public String c;
    public int d = -1;

    public c e0() {
        c c9 = py.c.c(this.getLayoutInflater());
        Intrinsics.g(c9, "inflate(...)");
        return c9;
    }

    public boolean isChangeStatusBar() {
        return false;
    }

    public boolean isStatusDark() {
        return x.a.a() ^ true;
    }

    public boolean isTranslucent() {
        return true;
    }

    protected void onCreate(Bundle object) {
        Object object2;
        TheRouter.l(this);
        super.onCreate((Bundle)object);
        if (object == null) {
            object = UGCCollectionDownloadedListFragment.o;
            object2 = this.b;
            String string2 = this.c;
            int n8 = this.d;
            object = ((UGCCollectionDownloadedListFragment$a)object).a((String)object2, string2, n8);
            object2 = this.getSupportFragmentManager().p();
            int n9 = R$id.container;
            object = ((w)object2).s(n9, (Fragment)object);
            ((w)object).k();
        }
        object = ((c)this.getMViewBinding()).c;
        object2 = this.a;
        if (object2 == null) {
            object2 = "";
        }
        ((TitleLayout)object).setTitleText((String)object2);
    }

    public int statusColor() {
        return R$color.text_01;
    }
}

