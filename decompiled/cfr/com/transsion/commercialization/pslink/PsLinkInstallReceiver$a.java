/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.commercialization.pslink;

import com.transsion.baselib.report.l$a;
import com.transsion.commercialization.pslink.PsLinkInstallReceiver;
import com.transsion.commercialization.pslink.PsLinkInstallReceiver$b;

public final class PsLinkInstallReceiver$a
implements l$a {
    PsLinkInstallReceiver$a() {
    }

    public void onBackgroundStatusChange(boolean bl) {
        if (!bl) {
            PsLinkInstallReceiver$b psLinkInstallReceiver$b = PsLinkInstallReceiver.a;
            PsLinkInstallReceiver$b.a(psLinkInstallReceiver$b);
        }
    }
}

