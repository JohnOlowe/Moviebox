/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import android.content.Context;
import android.os.BaseBundle;
import android.os.Bundle;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.b0;
import androidx.lifecycle.v;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.report.e;
import com.transsnet.downloader.fragment.DownloadReDetectorBaseFragment;
import com.transsnet.downloader.fragment.DownloadReDetectorSingleResBaseFragment$a;
import com.transsnet.downloader.fragment.DownloadReDetectorSingleResBaseFragment$initViewModel$1$1;
import com.transsnet.downloader.fragment.r4;
import com.transsnet.downloader.fragment.s4;
import com.transsnet.downloader.manager.StartDownloadHelper;
import com.transsnet.downloader.viewmodel.DownloadListManager;
import com.transsnet.downloader.viewmodel.DownloadListManager$a;
import com.transsnet.downloader.viewmodel.DownloadResourcesDetectorViewModel;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import lg.a;
import lg.a$a;
import oh.b;

public abstract class DownloadReDetectorSingleResBaseFragment
extends DownloadReDetectorBaseFragment {
    private DownloadBean l;
    private boolean m;
    private String n;
    private final Lazy o;

    public DownloadReDetectorSingleResBaseFragment() {
        Object object = new s4();
        this.o = object = LazyKt.b((Function0)object);
    }

    public static /* synthetic */ Unit H0(DownloadReDetectorSingleResBaseFragment downloadReDetectorSingleResBaseFragment, DownloadBean downloadBean) {
        return DownloadReDetectorSingleResBaseFragment.M0(downloadReDetectorSingleResBaseFragment, downloadBean);
    }

    public static /* synthetic */ StartDownloadHelper I0() {
        return DownloadReDetectorSingleResBaseFragment.S0();
    }

    private final void J0(String object, String object2, String object3, String string2, String object4, String string3, String string4) {
        HashMap<String, String> hashMap = new HashMap<String, String>();
        hashMap.put("page_from", (String)object2);
        object2 = "subject_id";
        hashMap.put((String)object2, (String)object3);
        String string5 = "post_id";
        hashMap.put(string5, string2);
        hashMap.put("ops", (String)object4);
        string2 = "resource_id";
        hashMap.put(string2, string3);
        hashMap.put("task_id", string4);
        string4 = this.n;
        hashMap.put("module_name", string4);
        object4 = hj.i.a;
        string4 = "download_click";
        if (object == null) {
            object = string4;
        }
        ((hj.i)object4).s((String)object, string4, hashMap);
        object = new Bundle();
        ((BaseBundle)object).putString(string2, string3);
        ((BaseBundle)object).putString((String)object2, (String)object3);
        object2 = e.a;
        object3 = this.getContext();
        ((e)object2).l(string4, (Bundle)object, (Context)object3);
    }

    private final StartDownloadHelper L0() {
        return (StartDownloadHelper)this.o.getValue();
    }

    private static final Unit M0(DownloadReDetectorSingleResBaseFragment downloadReDetectorSingleResBaseFragment, DownloadBean downloadBean) {
        LifecycleCoroutineScope lifecycleCoroutineScope = v.a(downloadReDetectorSingleResBaseFragment);
        DownloadReDetectorSingleResBaseFragment$initViewModel$1$1 downloadReDetectorSingleResBaseFragment$initViewModel$1$1 = new DownloadReDetectorSingleResBaseFragment$initViewModel$1$1(downloadBean, downloadReDetectorSingleResBaseFragment, null);
        i.d(lifecycleCoroutineScope, null, null, downloadReDetectorSingleResBaseFragment$initViewModel$1$1, 3, null);
        return Unit.a;
    }

    private static final StartDownloadHelper S0() {
        StartDownloadHelper startDownloadHelper = new StartDownloadHelper();
        return startDownloadHelper;
    }

    protected final DownloadBean K0() {
        return this.l;
    }

    protected final void N0(DownloadBean downloadBean) {
        this.l = downloadBean;
    }

    protected final void O0(boolean bl) {
        this.m = bl;
    }

    protected final void P0(String string2) {
        this.n = string2;
    }

    public void Q0(DownloadBean downloadBean) {
        Intrinsics.h(downloadBean, "item");
    }

    protected final void R0() {
        Object object = null;
        int n8 = 1;
        Object object2 = this.l;
        long l8 = object2 != null && (object2 = ((DownloadBean)object2).getSize()) != null ? (Long)object2 : 0L;
        boolean bl = this.u0(l8);
        if (bl) {
            return;
        }
        object2 = this.l;
        if (object2 != null) {
            Object object3 = a.a;
            Object object4 = ((DownloadBean)object2).getSubjectId();
            Object object5 = ((DownloadBean)object2).getResourceId();
            Object object6 = ((DownloadBean)object2).getTotalTitleName();
            CharSequence charSequence = new StringBuilder();
            charSequence.append("\u5355\u8d44\u6e90\uff0c\u4e0b\u8f7d\u70b9\u51fb\uff0c\u5f00\u59cb\u4e0b\u8f7d:subjectId = ");
            charSequence.append((String)object4);
            charSequence.append(", resourceId = ");
            charSequence.append((String)object5);
            charSequence.append(", name = ");
            charSequence.append((String)object6);
            object4 = charSequence.toString();
            object4 = new String[]{object4};
            object5 = "download";
            ((a$a)object3).p((String)object5, (String[])object4, n8 != 0);
            charSequence = ((DownloadBean)object2).getPageFrom();
            String string2 = ((DownloadBean)object2).getLastPageFrom();
            String string3 = ((DownloadBean)object2).getSubjectId();
            String string4 = ((DownloadBean)object2).getPostId();
            String string5 = ((DownloadBean)object2).getOps();
            String string6 = ((DownloadBean)object2).getResourceId();
            String string7 = ((DownloadBean)object2).getTaskId();
            object6 = this;
            this.J0((String)charSequence, string2, string3, string4, string5, string6, string7);
            this.p0().p((DownloadBean)object2);
            object3 = this.L0();
            object4 = new DownloadBean[n8];
            object4[0] = object2;
            object2 = CollectionsKt.h((Object[])object4);
            ((StartDownloadHelper)object3).f((List)object2);
            object2 = this.l;
            if (object2 != null) {
                long l9;
                object3 = ((DownloadBean)object2).getSize();
                if (object3 == null || (object3 = b.a(l9 = ((Number)object3).longValue(), n8)) == null) {
                    object3 = "";
                }
                if ((object4 = this.s0()) != null && (object4 = ((DownloadResourcesDetectorViewModel)object4).i()) != null) {
                    object5 = new com.transsnet.downloader.viewmodel.b(n8, (String)object3, (DownloadBean)object2, false);
                    ((b0)object4).q(object5);
                }
            }
            if ((object = this.s0()) != null && (object = ((DownloadResourcesDetectorViewModel)object).p()) != null) {
                n8 = 3;
                Integer n9 = n8;
                ((b0)object).q(n9);
            }
        }
    }

    public void initViewModel() {
        boolean bl = this.m;
        if (!bl) {
            return;
        }
        b0 b02 = DownloadListManager.m.a().D();
        if (b02 != null) {
            r4 r42 = new r4(this);
            DownloadReDetectorSingleResBaseFragment$a downloadReDetectorSingleResBaseFragment$a = new DownloadReDetectorSingleResBaseFragment$a(r42);
            b02.j(this, downloadReDetectorSingleResBaseFragment$a);
        }
    }

    public void onDestroy() {
        super.onDestroy();
        DownloadListManager$a downloadListManager$a = DownloadListManager.m;
        downloadListManager$a.a().Y(null);
        downloadListManager$a.a().Z(null);
        downloadListManager$a.a().b0(null);
    }
}

