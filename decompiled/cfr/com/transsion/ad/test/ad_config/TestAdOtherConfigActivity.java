/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.test.ad_config;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.transsion.ad.strategy.d;
import com.transsion.ad.strategy.s;
import com.transsion.ad.test.TestBaseActivity;
import ji.v;
import kotlin.jvm.internal.Intrinsics;
import ti.p;

public final class TestAdOtherConfigActivity
extends TestBaseActivity {
    private v a;

    public String getLogTag() {
        return "ad_";
    }

    protected void onCreate(Bundle object) {
        super.onCreate((Bundle)object);
        this.a = object = v.c(this.getLayoutInflater());
        Object object2 = null;
        String string2 = "binding";
        if (object == null) {
            Intrinsics.z(string2);
            object = null;
        }
        object = ((v)object).b();
        this.setContentView((View)object);
        object = new StringBuilder();
        Object object3 = d.a.b();
        Object object4 = new StringBuilder();
        ((StringBuilder)object4).append("genre = ");
        ((StringBuilder)object4).append((String)object3);
        object3 = ((StringBuilder)object4).toString();
        ((StringBuilder)object).append((String)object3);
        object3 = "\n";
        ((StringBuilder)object).append((String)object3);
        ((StringBuilder)object).append((String)object3);
        object4 = p.a;
        Object object5 = s.a;
        long l8 = ((s)object5).b();
        Object object6 = l8;
        String string3 = "yyyy-MM-dd HH:mm:ss";
        object6 = ((p)object4).a((Long)object6, string3);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("userCreateTime = ");
        stringBuilder.append((String)object6);
        object6 = stringBuilder.toString();
        long l9 = System.currentTimeMillis();
        Object object7 = l9;
        string3 = ((p)object4).a((Long)object7, string3);
        object7 = new StringBuilder();
        ((StringBuilder)object7).append("currentDate = ");
        ((StringBuilder)object7).append(string3);
        string3 = ((StringBuilder)object7).toString();
        int n8 = ((s)object5).a();
        StringBuilder stringBuilder2 = new StringBuilder();
        String string4 = "newUserAdShieldHour = ";
        stringBuilder2.append(string4);
        stringBuilder2.append(n8);
        stringBuilder2.append(" h");
        object7 = stringBuilder2.toString();
        long l10 = ((s)object5).b();
        object4 = ((p)object4).e(l10, l9);
        stringBuilder = new StringBuilder();
        stringBuilder.append("\u76f8\u5dee = ");
        stringBuilder.append((String)object4);
        object4 = stringBuilder.toString();
        boolean bl = ((s)object5).c();
        stringBuilder = new StringBuilder();
        String string5 = "isNewUser = ";
        stringBuilder.append(string5);
        stringBuilder.append(bl);
        object5 = stringBuilder.toString();
        ((StringBuilder)object).append((String)object6);
        ((StringBuilder)object).append((String)object3);
        ((StringBuilder)object).append(string3);
        ((StringBuilder)object).append((String)object3);
        ((StringBuilder)object).append((String)object7);
        ((StringBuilder)object).append((String)object3);
        ((StringBuilder)object).append((String)object4);
        ((StringBuilder)object).append((String)object3);
        ((StringBuilder)object).append((String)object5);
        ((StringBuilder)object).append((String)object3);
        object3 = this.a;
        if (object3 == null) {
            Intrinsics.z(string2);
        } else {
            object2 = object3;
        }
        object2 = ((v)object2).b;
        object = ((StringBuilder)object).toString();
        ((TextView)object2).setText((CharSequence)object);
    }
}

