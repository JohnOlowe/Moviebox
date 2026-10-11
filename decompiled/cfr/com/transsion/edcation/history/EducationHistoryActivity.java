/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.edcation.history;

import ak.x;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.w;
import com.blankj.utilcode.util.d;
import com.tn.lib.view.TitleLayout;
import com.tn.lib.widget.R$id;
import com.transsion.baseui.activity.BaseActivity;
import com.transsion.edcation.R$string;
import com.transsion.edcation.history.EducationHistoryFragment;
import kotlin.jvm.internal.Intrinsics;
import th.a;

public final class EducationHistoryActivity
extends BaseActivity {
    public a e0() {
        a a9 = a.c(this.getLayoutInflater());
        Intrinsics.g(a9, "inflate(...)");
        return a9;
    }

    public String getPageName() {
        return "Education History";
    }

    public void initView(Bundle object) {
        object = ((a)this.getMViewBinding()).c;
        int n8 = R$string.course_history_title;
        String string2 = this.getString(n8);
        Intrinsics.g(string2, "getString(...)");
        ((TitleLayout)object).setTitleText(string2);
        int n9 = d.c();
        ((View)object).setPadding(0, n9, 0, 0);
        object = this.getSupportFragmentManager().p();
        n8 = R$id.container;
        EducationHistoryFragment educationHistoryFragment = new EducationHistoryFragment();
        ((w)object).s(n8, educationHistoryFragment).k();
    }

    public boolean isStatusDark() {
        return x.a.a() ^ true;
    }

    public boolean isTranslucent() {
        return true;
    }
}

