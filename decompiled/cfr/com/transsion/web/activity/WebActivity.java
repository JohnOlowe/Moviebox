/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.web.activity;

import ak.k;
import ak.x;
import android.content.Intent;
import android.os.BaseBundle;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.w;
import com.therouter.TheRouter;
import com.transsion.baseui.activity.BaseActivity;
import com.transsion.web.R$id;
import com.transsion.web.fragment.WebFragmentV2;
import kotlin.jvm.internal.Intrinsics;
import ux.a;
import yj.a$a;
import yj.c;

public final class WebActivity
extends BaseActivity {
    public String a;
    public String b;
    public boolean c;
    public String d;
    public boolean e;
    private long f;
    private final String g;
    private WebFragmentV2 h;

    public WebActivity() {
        String string2;
        this.g = string2 = WebActivity.class.getSimpleName();
    }

    private final void initView() {
    }

    public a e0() {
        a a9 = ux.a.c(this.getLayoutInflater());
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

    protected void onCreate(Bundle object) {
        super.onCreate((Bundle)object);
        vx.a.a.a();
        TheRouter.l(this);
        Object object2 = lg.a.a;
        String string2 = this.g;
        Intrinsics.g(string2, "TAG");
        boolean bl = this.e;
        String string3 = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        String string4 = "externalBrowser:";
        stringBuilder.append(string4);
        stringBuilder.append(bl);
        stringBuilder.append(" url:");
        stringBuilder.append(string3);
        String string5 = stringBuilder.toString();
        boolean bl2 = true;
        ((lg.a$a)object2).c(string2, string5, bl2);
        boolean bl3 = this.e;
        if (bl3) {
            object2 = this.a;
            if (object2 != null) {
                k.i((String)object2);
            }
            this.finish();
        }
        if (object == null) {
            this.h = object = WebFragmentV2.A.b();
            object = new Bundle();
            object2 = this.getIntent();
            string2 = "item";
            object2 = ((Intent)object2).getParcelableExtra(string2);
            ((Bundle)object).putParcelable(string2, (Parcelable)object2);
            string2 = this.a;
            ((BaseBundle)object).putString("url", string2);
            string2 = this.b;
            ((BaseBundle)object).putString("deeplink", string2);
            int n8 = this.c;
            ((BaseBundle)object).putBoolean("load_url_only", n8 != 0);
            object2 = this.getIntent();
            string2 = "page_from";
            object2 = ((Intent)object2).getStringExtra(string2);
            ((BaseBundle)object).putString(string2, (String)object2);
            object2 = this.h;
            if (object2 != null) {
                ((Fragment)object2).setArguments((Bundle)object);
            }
            if ((object = this.h) != null) {
                object2 = this.getSupportFragmentManager().p();
                n8 = R$id.container;
                object = ((w)object2).s(n8, (Fragment)object);
                ((w)object).k();
            }
        }
        this.initView();
    }

    protected void onDestroy() {
        super.onDestroy();
        vx.a.a.b();
        Object object = this.getIntent();
        Class<c> clazz = "fromTask";
        boolean bl = ((Intent)object).getBooleanExtra((String)((Object)clazz), false);
        if (bl) {
            object = yj.a.a;
            clazz = c.class;
            if ((object = (c)((a$a)object).a(clazz)) != null) {
                long l8 = System.currentTimeMillis();
                long l9 = this.f;
                object.c(l8 -= l9);
            }
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    protected void onNewIntent(Intent intent) {
        String string2 = "intent";
        Intrinsics.h(intent, string2);
        super.onNewIntent(intent);
        try {
            this.setIntent(intent);
            TheRouter.l(this);
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    public void onPause() {
        super.onPause();
        vx.a.a.a();
    }

    public void onResume() {
        long l8;
        super.onResume();
        vx.a.a.a();
        this.f = l8 = System.currentTimeMillis();
    }

    protected void onStop() {
        super.onStop();
        vx.a.a.a();
    }
}

