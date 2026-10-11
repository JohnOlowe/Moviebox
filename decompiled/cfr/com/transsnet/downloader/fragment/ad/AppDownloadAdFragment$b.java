/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment.ad;

import android.view.View;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsnet.downloader.fragment.ad.AppDownloadAdFragment;
import di.a;
import java.util.Collection;
import java.util.List;
import py.t;

public final class AppDownloadAdFragment$b
extends a {
    final /* synthetic */ AppDownloadAdFragment d;

    AppDownloadAdFragment$b(AppDownloadAdFragment appDownloadAdFragment) {
        this.d = appDownloadAdFragment;
    }

    public void w(List object) {
        int n8;
        Object object2;
        int n9;
        int n10;
        super.w((List)object);
        Collection collection = AppDownloadAdFragment.l0(this.d);
        collection.clear();
        if (object != null) {
            collection = object;
            collection = (Collection)object;
            n10 = collection.isEmpty();
            n9 = 1;
            if ((n10 ^= n9) == n9) {
                collection = AppDownloadAdFragment.l0(this.d);
                object = (Collection)object;
                collection.addAll(object);
            }
        }
        if ((object = AppDownloadAdFragment.n0(this.d)) != null) {
            collection = AppDownloadAdFragment.l0(this.d);
            ((BaseQuickAdapter)object).n1(collection);
        }
        object = (t)this.d.getMViewBinding();
        n10 = 8;
        n9 = 0;
        if (object != null && (object = ((t)object).e) != null) {
            object2 = this.d;
            Collection collection2 = AppDownloadAdFragment.l0((AppDownloadAdFragment)object2);
            boolean bl = collection2.isEmpty();
            if (!bl) {
                ((View)object).setVisibility(0);
                n8 = AppDownloadAdFragment.l0((AppDownloadAdFragment)object2).size();
                object2 = String.valueOf(n8);
                ((TextView)object).setText((CharSequence)object2);
            } else {
                ((View)object).setVisibility(n10);
            }
        }
        if ((object = (t)this.d.getMViewBinding()) != null && (object = ((t)object).c) != null) {
            object2 = AppDownloadAdFragment.l0(this.d);
            n8 = object2.isEmpty();
            if (n8 == 0) {
                n10 = 0;
                collection = null;
            }
            ((View)object).setVisibility(n10);
        }
    }
}

