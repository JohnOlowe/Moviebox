package com.transsion.athena.hatnea;

import com.transsion.athena.aethna.aethna;
import com.transsion.athena.config.data.model.anehat;
import com.transsion.athena.config.data.model.athena;
import com.transsion.athena.config.data.model.ehanat;
import com.transsion.ga.AthenaAnalytics;
import org.json.JSONObject;

/* compiled from: source */
public class athaen extends anateh {

    /* renamed from: c  reason: collision with root package name */
    private final athena f52067c;

    /* renamed from: d  reason: collision with root package name */
    private long f52068d;

    /* renamed from: e  reason: collision with root package name */
    private final int f52069e;

    /* renamed from: f  reason: collision with root package name */
    private final aethna f52070f;

    public athaen(athena athena, long j11, aethna aethna) {
        int b11 = anehat.b(AthenaAnalytics.J());
        this.f52069e = b11;
        if (athena.k() > 0 && b11 != athena.d()) {
            com.transsion.athena.taaneh.aethna.c("dimensionChanged, so set appConfig version to 0");
            athena.c(0);
        }
        this.f52067c = athena;
        this.f52068d = j11;
        this.f52070f = aethna;
    }

    /* access modifiers changed from: protected */
    public void a() {
        String str;
        boolean z10 = false;
        try {
            JSONObject a11 = anehat.a(AthenaAnalytics.J());
            a11.put("sname", String.valueOf(this.f52067c.b()));
            a11.put("sdkver", ehanat.a(this.f52067c.b()));
            str = a11.toString();
        } catch (Exception e11) {
            com.transsion.athena.taaneh.aethna.b(e11.getMessage());
            str = "";
        }
        ehanat<String> a12 = anehat.a(ehanat.a(this.f52067c.c()), str, this.f52067c.k(), this.f52067c.b());
        int i11 = a12.f52077a;
        if (i11 == 0) {
            String str2 = (String) a12.f52078b;
            com.transsion.athena.taaneh.aethna.c("<-- appIdConfig:%s", str2);
            com.transsion.athena.aethna.athena.c().a(this.f52067c, str2);
            this.f52067c.b(this.f52069e);
            if (this.f52067c.e() > 0) {
                this.f52068d = ((long) this.f52067c.e()) * 3600000;
            }
            this.f52067c.b(System.currentTimeMillis() + this.f52068d);
            z10 = true;
        } else if (i11 != 1) {
            athena athena = this.f52067c;
            athena.e(athena.g() + 1);
        } else {
            com.transsion.athena.taaneh.aethna.c("<-- appIdConfig:%s", "NOT_MODIFIED");
            this.f52067c.b(this.f52069e);
            this.f52067c.b(System.currentTimeMillis() + this.f52068d);
        }
        aethna aethna = this.f52070f;
        if (aethna != null) {
            aethna.a(this.f52067c.b(), z10);
        }
    }

    /* access modifiers changed from: protected */
    public String c() {
        return "Retrieve-" + this.f52067c.b() + "-Config";
    }
}
