package com.transsion.ad.test.ad_config;

import android.os.Bundle;
import android.view.View;
import com.transsion.ad.strategy.d;
import com.transsion.ad.strategy.s;
import com.transsion.ad.test.TestBaseActivity;
import ji.v;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ti.p;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0016\u0010\u000f\u001a\u00020\f8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/transsion/ad/test/ad_config/TestAdOtherConfigActivity;", "Lcom/transsion/ad/test/TestBaseActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "", "getLogTag", "()Ljava/lang/String;", "Lji/v;", "a", "Lji/v;", "binding", "lib_ad_gpRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class TestAdOtherConfigActivity extends TestBaseActivity {

    /* renamed from: a  reason: collision with root package name */
    private v f51615a;

    public String getLogTag() {
        return "ad_";
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        v c11 = v.c(getLayoutInflater());
        this.f51615a = c11;
        v vVar = null;
        if (c11 == null) {
            Intrinsics.z("binding");
            c11 = null;
        }
        setContentView((View) c11.getRoot());
        StringBuilder sb2 = new StringBuilder();
        sb2.append("genre = " + d.f51589a.b());
        sb2.append("\n");
        sb2.append("\n");
        p pVar = p.f63667a;
        s sVar = s.f51602a;
        long currentTimeMillis = System.currentTimeMillis();
        sb2.append("userCreateTime = " + pVar.a(Long.valueOf(sVar.b()), "yyyy-MM-dd HH:mm:ss"));
        sb2.append("\n");
        sb2.append("currentDate = " + pVar.a(Long.valueOf(currentTimeMillis), "yyyy-MM-dd HH:mm:ss"));
        sb2.append("\n");
        sb2.append("newUserAdShieldHour = " + sVar.a() + " h");
        sb2.append("\n");
        sb2.append("相差 = " + pVar.e(sVar.b(), currentTimeMillis));
        sb2.append("\n");
        sb2.append("isNewUser = " + sVar.c());
        sb2.append("\n");
        v vVar2 = this.f51615a;
        if (vVar2 == null) {
            Intrinsics.z("binding");
        } else {
            vVar = vVar2;
        }
        vVar.f62208b.setText(sb2.toString());
    }
}
