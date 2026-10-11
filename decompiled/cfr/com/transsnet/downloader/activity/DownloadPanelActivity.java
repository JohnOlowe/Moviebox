/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.activity;

import ak.x;
import android.content.Intent;
import android.os.Bundle;
import android.view.MotionEvent;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.w;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.b0;
import com.therouter.TheRouter;
import com.tn.lib.widget.R$color;
import com.transsion.baselib.report.l;
import com.transsion.baseui.activity.BaseActivity;
import com.transsnet.downloader.R$id;
import com.transsnet.downloader.activity.DownloadPanelActivity$onCreate$$inlined$viewModels$default$1;
import com.transsnet.downloader.activity.DownloadPanelActivity$onCreate$$inlined$viewModels$default$2;
import com.transsnet.downloader.activity.DownloadPanelActivity$onCreate$$inlined$viewModels$default$3;
import com.transsnet.downloader.fragment.DownloadMainFragment;
import com.transsnet.downloader.fragment.DownloadMainFragment$a;
import com.transsnet.downloader.manager.DownloadStatusIconManager;
import com.transsnet.downloader.viewmodel.DownloadViewModel;
import hj.i;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import py.b;

public final class DownloadPanelActivity
extends BaseActivity {
    private final String a;
    private final List b;
    public int c;
    public String d;

    public DownloadPanelActivity() {
        ArrayList arrayList;
        this.a = "download_panel_activity";
        this.b = arrayList = new ArrayList();
    }

    private final void e0(Intent object) {
        String string2 = "from_page";
        HashMap<String, Object> hashMap = null;
        int n8 = ((Intent)object).getIntExtra(string2, 0);
        String string3 = "download_status";
        int n9 = ((Intent)object).getIntExtra(string3, 0);
        if (n8 > 0) {
            hashMap = new HashMap<String, Object>();
            String string4 = String.valueOf(n8);
            hashMap.put(string2, string4);
            object = String.valueOf(n9);
            hashMap.put(string3, object);
            object = i.a;
            string2 = this.a;
            ((i)object).p(string2, hashMap);
        }
    }

    private static final DownloadViewModel g0(Lazy lazy) {
        return (DownloadViewModel)lazy.getValue();
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int n8;
        if (motionEvent != null && (n8 = motionEvent.getAction()) == 0) {
            boolean bl;
            Iterator iterator = ((Iterable)this.b).iterator();
            while (bl = iterator.hasNext()) {
                Function0 function0 = (Function0)iterator.next();
                function0.invoke();
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public b f0() {
        b b9 = py.b.c(this.getLayoutInflater());
        Intrinsics.g(b9, "inflate(...)");
        return b9;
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
        int n8;
        TheRouter.l(this);
        super.onCreate((Bundle)object);
        if (object == null) {
            object = new DownloadPanelActivity$onCreate$$inlined$viewModels$default$1(this);
            KClass kClass = Reflection.b(DownloadViewModel.class);
            DownloadPanelActivity$onCreate$$inlined$viewModels$default$2 downloadPanelActivity$onCreate$$inlined$viewModels$default$2 = new DownloadPanelActivity$onCreate$$inlined$viewModels$default$2(this);
            DownloadPanelActivity$onCreate$$inlined$viewModels$default$3 downloadPanelActivity$onCreate$$inlined$viewModels$default$3 = new DownloadPanelActivity$onCreate$$inlined$viewModels$default$3(null, this);
            Object object2 = new ViewModelLazy(kClass, downloadPanelActivity$onCreate$$inlined$viewModels$default$2, (Function0)object, downloadPanelActivity$onCreate$$inlined$viewModels$default$3);
            object = DownloadPanelActivity.g0((Lazy)object2).R();
            object2 = this.d;
            ((b0)object).q(object2);
            object = DownloadMainFragment.h;
            n8 = this.c;
            object = ((DownloadMainFragment$a)object).a(n8);
            object2 = this.getSupportFragmentManager().p();
            int n9 = R$id.container;
            object = ((w)object2).s(n9, (Fragment)object);
            ((w)object).k();
        }
        object = DownloadStatusIconManager.h.a();
        n8 = 1;
        ((DownloadStatusIconManager)object).w(n8 != 0);
        l.a.x(n8, this);
    }

    protected void onDestroy() {
        super.onDestroy();
        this.b.clear();
    }

    protected void onNewIntent(Intent intent) {
        Intrinsics.h(intent, "intent");
        super.onNewIntent(intent);
        this.e0(intent);
    }

    public int statusColor() {
        return R$color.text_01;
    }
}

