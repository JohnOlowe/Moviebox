package com.transsion.athena.hatnea;

import android.os.Handler;
import android.os.Message;
import androidx.annotation.NonNull;
import com.transsion.athena.aethna.aethna;
import com.transsion.athena.aethna.athena;
import com.transsion.athena.config.data.model.anehat;
import com.transsion.athena.config.data.model.ehanat;
import com.transsion.athena.config.data.model.enatha;
import java.util.Collection;

/* compiled from: source */
public class atenha extends anateh {

    /* renamed from: c  reason: collision with root package name */
    private final enatha f52065c;

    /* renamed from: d  reason: collision with root package name */
    private final aethna f52066d;

    public atenha(@NonNull Handler handler, enatha enatha, aethna aethna) {
        super(handler);
        this.f52065c = enatha;
        this.f52066d = aethna;
    }

    /* access modifiers changed from: protected */
    public void a() {
        ehanat<String> a11 = anehat.a(ehanat.i(), "", this.f52065c.i());
        if (a11.f52077a != -1 || !anehat.a((Collection<?>) this.f52065c.b()) || !ehanat.u() || this.f52062a.hasMessages(298)) {
            int i11 = a11.f52077a;
            if (i11 == 0) {
                String str = (String) a11.f52078b;
                com.transsion.athena.taaneh.aethna.c("<-- globalConfig:%s", str);
                athena.c().a(str);
                this.f52065c.b(System.currentTimeMillis() + this.f52065c.c());
                this.f52062a.postAtFrontOfQueue(new a(this));
            } else if (i11 != 1) {
                enatha enatha = this.f52065c;
                enatha.c(enatha.d() + 1);
            } else {
                com.transsion.athena.taaneh.aethna.c("<-- globalConfig:%s", "NOT_MODIFIED");
                this.f52065c.b(System.currentTimeMillis() + this.f52065c.c());
            }
            athena.c().l();
            return;
        }
        Message obtainMessage = this.f52062a.obtainMessage(298);
        obtainMessage.arg1 = 1;
        this.f52062a.sendMessageDelayed(obtainMessage, 300000);
    }

    /* access modifiers changed from: protected */
    public String c() {
        return "Retrieve-Global-Config";
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d() {
        aethna aethna = this.f52066d;
        if (aethna != null) {
            aethna.a(0, false);
        }
    }
}
