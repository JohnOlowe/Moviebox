/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.activity;

import ak.x;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.w;
import bl.g;
import com.blankj.utilcode.util.d;
import com.therouter.TheRouter;
import com.tn.lib.view.TitleLayout;
import com.transsion.baseui.activity.BaseActivity;
import com.transsion.home.R$id;
import com.transsion.home.fragment.hashtag.UGCHashTagFragment;
import com.transsion.home.fragment.hashtag.UGCHashTagFragment$a;
import com.transsion.home.fragment.hashtag.UGCHashTagFragment$b;
import com.transsion.ugcvideodetail.api.bean.UGCVideoHashTag;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import th.a;

public final class UGCHashTagActivity
extends BaseActivity
implements com.transsion.baselib.report.g,
UGCHashTagFragment$b {
    public UGCVideoHashTag a;
    public ArrayList b;
    public String c = "";
    public String d;
    public int e;
    public String f;
    private String g;

    public static /* synthetic */ void e0(UGCHashTagActivity uGCHashTagActivity, View view) {
        UGCHashTagActivity.h0(uGCHashTagActivity, view);
    }

    private final void g0() {
        Object object;
        int n8;
        Object object2 = this.f;
        if (object2 != null && (n8 = object2.length()) != 0) {
            object2 = UGCHashTagFragment.i;
            object = this.f;
            String string2 = this.c;
            String string3 = this.d;
            int n9 = this.e;
            object2 = ((UGCHashTagFragment$a)object2).b((String)object, string2, string3, n9);
        } else {
            object = UGCHashTagFragment.i;
            UGCVideoHashTag uGCVideoHashTag = this.a;
            ArrayList arrayList = this.b;
            String string4 = this.c;
            String string5 = this.d;
            int n10 = this.e;
            object2 = ((UGCHashTagFragment$a)object).a(uGCVideoHashTag, arrayList, string4, string5, n10);
        }
        object = this.getSupportFragmentManager().p();
        int n11 = R$id.container;
        ((w)object).s(n11, (Fragment)object2).k();
    }

    private static final void h0(UGCHashTagActivity uGCHashTagActivity, View view) {
        uGCHashTagActivity.finish();
    }

    public a f0() {
        a a9 = th.a.c(this.getLayoutInflater());
        Intrinsics.g(a9, "inflate(...)");
        return a9;
    }

    public String getPageName() {
        return "/home/hashtag";
    }

    public void initView(Bundle object) {
        object = ((a)this.getMViewBinding()).c;
        g g9 = new g(this);
        ((TitleLayout)object).setLeftOnclick(g9);
        ((TitleLayout)object).setTitleText("");
        int n8 = com.blankj.utilcode.util.d.c();
        ((View)object).setPadding(0, n8, 0, 0);
        this.g0();
    }

    public boolean isStatusDark() {
        return x.a.a() ^ true;
    }

    public boolean isTranslucent() {
        return true;
    }

    public void l(String string2) {
        this.g = string2;
        TitleLayout titleLayout = ((a)this.getMViewBinding()).c;
        if (string2 == null) {
            string2 = "";
        }
        titleLayout.setTitleText(string2);
    }

    protected void onCreate(Bundle bundle) {
        TheRouter.l(this);
        super.onCreate(bundle);
    }

    public void retryLoadData() {
    }
}

