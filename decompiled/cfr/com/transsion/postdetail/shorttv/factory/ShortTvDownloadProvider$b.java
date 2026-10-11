/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.shorttv.factory;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.postdetail.shorttv.factory.ShortTvDownloadProvider;
import kotlin.jvm.internal.Intrinsics;
import lj.s0;
import qs.n;
import ts.a;

public final class ShortTvDownloadProvider$b
implements s0 {
    final /* synthetic */ ShortTvDownloadProvider a;

    ShortTvDownloadProvider$b(ShortTvDownloadProvider shortTvDownloadProvider) {
        this.a = shortTvDownloadProvider;
    }

    private final a d(DownloadBean downloadBean) {
        a a9;
        String string2 = downloadBean.getSubjectId();
        Object object = downloadBean.getSubjectId();
        int n8 = downloadBean.getEp();
        CharSequence charSequence = new StringBuilder();
        charSequence.append((String)object);
        charSequence.append("_");
        charSequence.append(n8);
        charSequence.append("short");
        String string3 = charSequence.toString();
        charSequence = downloadBean.getName();
        String string4 = downloadBean.getTitleName();
        String string5 = downloadBean.getResourceId();
        int n9 = downloadBean.getEp();
        int n10 = downloadBean.getSe();
        String string6 = downloadBean.getOps();
        object = a9;
        a9 = new a(string2, string3, (String)charSequence, string4, string5, n9, n10, string6);
        return a9;
    }

    public void a(String string2) {
        Intrinsics.h(string2, "subtitleResId");
        n n8 = ShortTvDownloadProvider.p(this.a);
        if (n8 != null) {
            n8.a(string2);
        }
    }

    public void b(DownloadBean object) {
        int n8;
        boolean bl;
        Object object2 = "bean";
        Intrinsics.h(object, (String)object2);
        boolean n82 = ((DownloadBean)object).isShotTV();
        if (!n82) {
            return;
        }
        boolean bl2 = ((DownloadBean)object).isVideo();
        if (bl2 && !(bl = ((DownloadBean)object).isMusic()) && (object2 = ((DownloadBean)object).getResourceId()) != null && (n8 = object2.length()) != 0 && (object2 = ShortTvDownloadProvider.p(this.a)) != null) {
            object = this.d((DownloadBean)object);
            object2.c((a)object);
        }
    }

    public void c(DownloadBean object, boolean bl) {
        int n8;
        Object object2 = "bean";
        Intrinsics.h(object, (String)object2);
        boolean n82 = ((DownloadBean)object).isShotTV();
        if (!n82) {
            return;
        }
        object2 = ((DownloadBean)object).getResourceId();
        if (object2 != null && (n8 = object2.length()) != 0 && (object2 = ShortTvDownloadProvider.p(this.a)) != null) {
            object = this.d((DownloadBean)object);
            object2.b((a)object, bl);
        }
    }
}

