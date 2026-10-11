/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.payment.lib.strategy.ui;

import ak.x;
import android.content.Intent;
import android.os.BaseBundle;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.w;
import com.therouter.TheRouter;
import com.transsion.baseui.activity.BaseActivity;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.payment.lib.R$id;
import com.transsion.payment.lib.strategy.ui.PayWebActivity$a;
import com.transsion.payment.lib.strategy.ui.PayWebFragment;
import kotlin.jvm.internal.Intrinsics;
import rn.a;

public final class PayWebActivity
extends BaseActivity {
    public static final PayWebActivity$a d;
    private static final String e;
    private static final String f;
    public String a;
    public String b;
    private PayWebFragment c;

    static {
        PayWebActivity$a payWebActivity$a;
        d = payWebActivity$a = new PayWebActivity$a(null);
        e = "page_from";
        f = "url";
    }

    public static final /* synthetic */ String e0() {
        return f;
    }

    public static final /* synthetic */ String f0() {
        return e;
    }

    private final void initView() {
    }

    public a g0() {
        a a9 = rn.a.c(this.getLayoutInflater());
        Intrinsics.g(a9, "inflate(...)");
        return a9;
    }

    public boolean isChangeStatusBar() {
        return true;
    }

    public boolean isStatusDark() {
        return x.a.a() ^ true;
    }

    public boolean isTranslucent() {
        return true;
    }

    public void onBackPressed() {
        boolean bl;
        boolean bl2;
        PayWebFragment payWebFragment = this.c;
        if (payWebFragment == null || (bl2 = payWebFragment.w0()) != (bl = true)) {
            super.onBackPressed();
        }
    }

    protected void onCreate(Bundle object) {
        super.onCreate((Bundle)object);
        TheRouter.l(this);
        if (object == null) {
            this.c = object = PayWebFragment.l.a();
            object = new Bundle();
            Object object2 = f;
            String string2 = this.a;
            ((BaseBundle)object).putString((String)object2, string2);
            object2 = e;
            string2 = this.getIntent().getStringExtra((String)object2);
            ((BaseBundle)object).putString((String)object2, string2);
            object2 = this.c;
            if (object2 != null) {
                ((Fragment)object2).setArguments((Bundle)object);
            }
            if ((object = this.c) != null) {
                object2 = this.getSupportFragmentManager().p();
                int n8 = R$id.container;
                object = ((w)object2).s(n8, (Fragment)object);
                ((w)object).k();
            }
        }
        this.initView();
    }

    protected void onDestroy() {
        super.onDestroy();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    protected void onNewIntent(Intent intent) {
        Object object = "intent";
        Intrinsics.h(intent, (String)object);
        super.onNewIntent(intent);
        try {
            this.setIntent(intent);
            TheRouter.l(this);
            object = this.c;
            if (object == null) return;
            ((BaseFragment)object).newIntent(intent);
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    public void onPause() {
        super.onPause();
    }

    public void onResume() {
        super.onResume();
    }

    protected void onStop() {
        super.onStop();
    }
}

