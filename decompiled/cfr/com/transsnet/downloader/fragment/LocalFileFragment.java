/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import android.app.Application;
import android.view.View;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.v;
import com.blankj.utilcode.util.Utils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsnet.downloader.R$string;
import com.transsnet.downloader.fragment.LocalFileBaseFragment;
import com.transsnet.downloader.fragment.LocalFileFragment$a;
import com.transsnet.downloader.fragment.LocalFileFragment$b;
import com.transsnet.downloader.fragment.LocalFileFragment$initViewModel$1;
import com.transsnet.downloader.fragment.w6;
import com.transsnet.downloader.manager.g;
import com.transsnet.downloader.manager.p;
import com.transsnet.downloader.manager.p$a;
import com.transsnet.downloader.viewmodel.a0;
import hj.b;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import py.s;
import r6.f;

public final class LocalFileFragment
extends LocalFileBaseFragment {
    public static final LocalFileFragment$a m;
    private final Lazy k;
    private final LocalFileFragment$b l;

    static {
        LocalFileFragment$a localFileFragment$a;
        m = localFileFragment$a = new LocalFileFragment$a(null);
    }

    public LocalFileFragment() {
        Object object = new w6();
        this.k = object = LazyKt.b((Function0)object);
        this.l = object = new LocalFileFragment$b(this);
    }

    public static /* synthetic */ g n1() {
        return LocalFileFragment.o1();
    }

    private static final g o1() {
        p$a p$a = p.a;
        Application application = Utils.a();
        return p$a.a(application);
    }

    private final g p1() {
        return (g)this.k.getValue();
    }

    public boolean T0() {
        return true;
    }

    public String getEmptyDescText() {
        int n8 = R$string.download_no_local_file_tips_2;
        String string2 = this.getString(n8);
        Intrinsics.g(string2, "getString(...)");
        return string2;
    }

    public String getPageName() {
        return "file_manager_tab_all";
    }

    public void initListener() {
        super.initListener();
        g g9 = this.p1();
        LocalFileFragment$b localFileFragment$b = this.l;
        g9.e(localFileFragment$b);
    }

    public void initViewData() {
        int n8;
        super.initViewData();
        Object object = (s)this.getMViewBinding();
        if (object != null && (object = ((s)object).d) != null) {
            n8 = 8;
            ((View)object).setVisibility(n8);
        }
        if ((object = this.F0()) != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
            n8 = 0;
            ((f)object).z(false);
        }
    }

    public void initViewModel() {
        super.initViewModel();
        LifecycleCoroutineScope lifecycleCoroutineScope = v.a(this);
        LocalFileFragment$initViewModel$1 localFileFragment$initViewModel$1 = new LocalFileFragment$initViewModel$1(this, null);
        i.d(lifecycleCoroutineScope, null, null, localFileFragment$initViewModel$1, 3, null);
    }

    public b newLogViewConfig() {
        Object object = this.getPageName();
        b b9 = new b((String)object, false, 2, null);
        object = b9.g();
        Object object2 = a0.a;
        boolean bl = ((a0)object2).a();
        object2 = bl ? "1" : "0";
        object.put("permission", object2);
        b9.g().put("page_from", "");
        return b9;
    }

    public void onDestroy() {
        super.onDestroy();
        g g9 = this.p1();
        LocalFileFragment$b localFileFragment$b = this.l;
        g9.x(localFileFragment$b);
    }

    public void onResume() {
        super.onResume();
    }
}

