/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.fragment;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.tn.lib.widget.R$string;
import com.transsion.memberapi.MemberCheckResult;
import com.transsion.moviedetail.adapter.p;
import com.transsion.moviedetail.fragment.ResourceDetectorFragment;
import com.transsion.moviedetailapi.DownloadItem;
import com.transsion.moviedetailapi.bean.ResourceDetectors;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsnet.downloader.DownloadManagerApi;
import com.transsnet.downloader.DownloadManagerApi$a;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import nh.m;
import uh.b;
import uh.b$a;
import zm.a;
import zm.a$a;

public final class ResourceDetectorFragment$b
implements a {
    final /* synthetic */ ResourceDetectorFragment a;
    final /* synthetic */ int b;
    final /* synthetic */ DownloadItem c;
    final /* synthetic */ List d;
    final /* synthetic */ p e;

    ResourceDetectorFragment$b(ResourceDetectorFragment resourceDetectorFragment, int n8, DownloadItem downloadItem, List list2, p p8) {
        this.a = resourceDetectorFragment;
        this.b = n8;
        this.c = downloadItem;
        this.d = list2;
        this.e = p8;
    }

    public void a(MemberCheckResult memberCheckResult) {
        a$a.f(this, memberCheckResult);
    }

    public void b(MemberCheckResult memberCheckResult) {
        a$a.d(this, memberCheckResult);
    }

    public void c(MemberCheckResult memberCheckResult) {
        a$a.g(this, memberCheckResult);
    }

    public void d(MemberCheckResult memberCheckResult) {
        a$a.e(this, memberCheckResult);
    }

    public void e() {
        a$a.c(this);
        ResourceDetectorFragment resourceDetectorFragment = this.a;
        boolean bl = resourceDetectorFragment.isAdded();
        if (bl && !(bl = (resourceDetectorFragment = this.a).isDetached())) {
            resourceDetectorFragment = this.a;
            int n8 = this.b;
            DownloadItem downloadItem = this.c;
            Integer n9 = ((ResourceDetectors)this.d.get(0)).getTotalEpisode();
            ResourceDetectorFragment.C0(resourceDetectorFragment, n8, downloadItem, n9);
        }
    }

    public void f(MemberCheckResult memberCheckResult) {
        a$a.a(this, memberCheckResult);
    }

    /*
     * Enabled aggressive block sorting
     */
    public void onFail(String object) {
        boolean bl;
        int n8;
        Intrinsics.h(object, "errorMsg");
        a$a.b(this, (String)object);
        Object object2 = lg.a.a;
        Object object3 = new StringBuilder();
        ((StringBuilder)object3).append("ResourceDetectorFragment --> immediateShowList() --> \u5355\u96c6\u591a\u5206\u8fa8\u7387 --> ");
        ((StringBuilder)object3).append((String)object);
        String string2 = ((StringBuilder)object3).toString();
        int n9 = 4;
        String string3 = "co_mem";
        lg.a$a.f((lg.a$a)object2, string3, string2, false, n9, null);
        object = m.a;
        boolean bl2 = ((m)object).e();
        if (!bl2) {
            object = uh.b.a;
            n8 = R$string.no_network_toast;
            ((b$a)object).d(n8);
        }
        if (!(bl2 = ((Fragment)(object = this.a)).isAdded())) return;
        object = this.a;
        bl2 = ((Fragment)object).isDetached();
        if (bl2) {
            return;
        }
        object = DownloadManagerApi.j;
        object3 = ((DownloadManagerApi$a)object).a();
        string3 = this.c.getResourceId();
        object2 = this.e.D1();
        if (object2 != null) {
            bl = ((Subject)object2).isSeries();
        } else {
            bl = false;
            object2 = null;
        }
        boolean bl3 = bl;
        n9 = 8;
        bl = false;
        object2 = null;
        n8 = DownloadManagerApi.x0((DownloadManagerApi)object3, null, string3, bl3, false, n9, null) ? 1 : 0;
        if (n8 == 0) return;
        object3 = this.c.getResourceId();
        if (object3 == null) return;
        object2 = this.e.getContext();
        if (object2 == null) return;
        object = ((DownloadManagerApi$a)object).a();
        string3 = null;
        string2 = "subjectdetail";
        ((DownloadManagerApi)object).y0(null, (Context)object2, string2, (String)object3);
    }
}

