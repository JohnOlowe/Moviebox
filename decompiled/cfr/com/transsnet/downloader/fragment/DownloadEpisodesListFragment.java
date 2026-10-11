/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import android.content.Context;
import android.os.BaseBundle;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.b0;
import com.blankj.utilcode.util.Utils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tn.lib.widget.R$string;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.db.download.DownloadBean$a;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsnet.downloader.DownloadManagerApi;
import com.transsnet.downloader.R$id;
import com.transsnet.downloader.adapter.k;
import com.transsnet.downloader.api.DownloadPageType;
import com.transsnet.downloader.fragment.DownloadEpisodesListFragment$a;
import com.transsnet.downloader.fragment.DownloadEpisodesListFragment$b;
import com.transsnet.downloader.fragment.DownloadListBaseFragment;
import com.transsnet.downloader.fragment.DownloadedBaseFragment;
import com.transsnet.downloader.fragment.x;
import com.transsnet.downloader.fragment.y;
import com.transsnet.downloader.viewmodel.DownloadViewModel;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.a2;
import kotlinx.coroutines.y0;
import my.a;
import uh.b;
import uh.b$a;

public final class DownloadEpisodesListFragment
extends DownloadedBaseFragment {
    public static final DownloadEpisodesListFragment$a m;
    private String k;
    private int l = -1;

    static {
        DownloadEpisodesListFragment$a downloadEpisodesListFragment$a;
        m = downloadEpisodesListFragment$a = new DownloadEpisodesListFragment$a(null);
    }

    public static /* synthetic */ Unit i1(DownloadEpisodesListFragment downloadEpisodesListFragment, List list2) {
        return DownloadEpisodesListFragment.m1(downloadEpisodesListFragment, list2);
    }

    public static /* synthetic */ Unit j1(DownloadEpisodesListFragment downloadEpisodesListFragment, a a9) {
        return DownloadEpisodesListFragment.l1(downloadEpisodesListFragment, a9);
    }

    private final void k1() {
        y y8 = new y(this);
        FlowEventBus flowEventBus = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
        String string2 = a.class.getName();
        Intrinsics.g(string2, "getName(...)");
        Lifecycle$State lifecycle$State = Lifecycle$State.CREATED;
        a2 a22 = y0.c().d();
        flowEventBus.observeEvent(this, string2, lifecycle$State, a22, false, y8);
    }

    private static final Unit l1(DownloadEpisodesListFragment object, a object2) {
        String string2 = "it";
        Intrinsics.h(object2, string2);
        object2 = ((DownloadListBaseFragment)object).s0();
        object = ((DownloadEpisodesListFragment)object).k;
        try {
            ((DownloadViewModel)object2).U((String)object);
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
        return Unit.a;
    }

    private static final Unit m1(DownloadEpisodesListFragment downloadEpisodesListFragment, List list2) {
        boolean bl;
        Collection collection = list2;
        collection = list2;
        if (collection != null && !(bl = collection.isEmpty())) {
            downloadEpisodesListFragment.D0(list2);
            return Unit.a;
        }
        return Unit.a;
    }

    private final void n1() {
        boolean bl;
        Object object = this.r0();
        Object object2 = null;
        if (object != null) {
            object = ((BaseQuickAdapter)object).getData();
        } else {
            bl = false;
            object = null;
        }
        object = (Collection)object;
        if (object != null && !(bl = object.isEmpty())) {
            int n8;
            int n9;
            Object object3;
            Object object4;
            int n10;
            object = this.r0();
            if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null) {
                object = ((Iterable)object).iterator();
                while ((n10 = (int)(object.hasNext() ? 1 : 0)) != 0) {
                    object3 = object4 = object.next();
                    object3 = (DownloadBean)object4;
                    n9 = ((DownloadBean)object3).getStatus();
                    if (n9 > (n8 = 7)) continue;
                    object2 = object4;
                    break;
                }
                object2 = (DownloadBean)object2;
            }
            if (object2 == null) {
                object = b.a;
                object2 = Utils.a();
                n10 = R$string.no_error_content;
                object2 = ((Context)object2).getString(n10);
                ((b$a)object).e((CharSequence)object2);
                return;
            }
            object4 = object;
            int n11 = -1 >>> 5;
            n8 = 0;
            Object object5 = null;
            String string2 = null;
            String string3 = null;
            String string4 = null;
            int n12 = 0;
            long l8 = 0L;
            long l9 = 0L;
            int n13 = -1;
            object = new Object(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, null, null, null, null, null, false, false, null, null, 0, false, false, l8, null, null, l9, null, 0, false, null, 0, null, null, null, null, null, 0, null, null, null, null, null, null, n13, n11, null);
            object4 = ((DownloadBean)object2).getSubjectId();
            ((Subject)object).setSubjectId((String)object4);
            object4 = ((DownloadBean)object2).getOps();
            ((Subject)object).setOps((String)object4);
            object4 = ((DownloadBean)object2).getSubjectName();
            ((Subject)object).setTitle((String)object4);
            object4 = DownloadBean.Companion;
            n9 = ((DownloadBean)object2).getType();
            object3 = n9;
            object4 = ((DownloadBean$a)object4).a((Integer)object3);
            ((Subject)object).setSubjectType((Integer)object4);
            n10 = ((DownloadBean)object2).isShotTV() ? 1 : 0;
            if (n10 != 0) {
                object4 = DownloadManagerApi.j.a();
                object2 = this.getContext();
                Intrinsics.f(object2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                object3 = object2;
                object3 = (FragmentActivity)object2;
                object5 = DownloadPageType.SERIES.getPageName();
                string3 = ((Subject)object).getOps();
                DownloadManagerApi.e0((DownloadManagerApi)object4, (FragmentActivity)object3, (String)object5, "", string3, "download_subject", true, object, null, null, 384, null);
                return;
            }
            object4 = DownloadManagerApi.j.a();
            object3 = this.requireActivity();
            Intrinsics.g(object3, "requireActivity(...)");
            object5 = DownloadPageType.SERIES;
            string2 = object5.getPageName();
            string3 = ((DownloadBean)object2).getGroupId();
            string4 = ((DownloadBean)object2).getOps();
            object2 = ((DownloadBean)object2).getSourceUrl();
            if (object2 == null) {
                object2 = "";
            }
            n12 = 960;
            object5 = object;
            DownloadManagerApi.M((DownloadManagerApi)object4, (FragmentActivity)object3, object, string2, string3, string4, (String)object2, null, null, null, false, n12, null);
        }
    }

    public void A0(k k8, View view, int n8) {
        Intrinsics.h(k8, "adapter");
        String string2 = "view";
        Intrinsics.h(view, string2);
        super.A0(k8, view, n8);
        int n9 = view.getId();
        int n10 = R$id.v_all_ep_btn;
        if (n9 == n10) {
            this.n1();
        }
    }

    public int e1() {
        return this.l;
    }

    public String getPageName() {
        return DownloadPageType.SERIES.getPageName();
    }

    public void initViewModel() {
        super.initViewModel();
        b0 b02 = this.s0().V();
        x x8 = new x(this);
        DownloadEpisodesListFragment$b downloadEpisodesListFragment$b = new DownloadEpisodesListFragment$b(x8);
        b02.j(this, downloadEpisodesListFragment$b);
    }

    public void o0(k k8) {
        Intrinsics.h(k8, "adapter");
        super.o0(k8);
        int n8 = R$id.v_all_ep_btn;
        int[] nArray = new int[]{n8};
        k8.l(nArray);
    }

    public void onCreate(Bundle object) {
        int n8;
        String string2;
        super.onCreate((Bundle)object);
        object = this.getArguments();
        if (object != null) {
            string2 = "extra_subject_id";
            object = ((BaseBundle)object).getString(string2);
        } else {
            n8 = 0;
            object = null;
        }
        this.k = object;
        object = this.getArguments();
        if (object != null) {
            string2 = "extra_parent_position";
            n8 = ((BaseBundle)object).getInt(string2);
        } else {
            n8 = -1;
        }
        this.l = n8;
        object = this.s0();
        string2 = this.k;
        ((DownloadViewModel)object).U(string2);
        this.k1();
    }
}

