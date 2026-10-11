/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subroom.deeplink;

import android.net.Uri;
import android.text.TextUtils;
import com.transsion.subroom.deeplink.ILaunchApi$UrlBean;
import com.transsion.subroom.deeplink.d;
import kotlin.jvm.functions.Function0;
import sg.a;

public final class d$b
extends a {
    final /* synthetic */ d d;
    final /* synthetic */ Uri e;
    final /* synthetic */ Function0 f;

    d$b(d d9, Uri uri, Function0 function0) {
        this.d = d9;
        this.e = uri;
        this.f = function0;
    }

    public void a(String object, String object2) {
        object = this.d;
        object2 = this.e;
        Function0 function0 = this.f;
        com.transsion.subroom.deeplink.d.d((d)object, (Uri)object2, (Uri)object2, null, function0);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void e(ILaunchApi$UrlBean object) {
        Exception exception2;
        block5: {
            boolean bl;
            block4: {
                super.c(object);
                if (object != null) {
                    try {
                        object = ((ILaunchApi$UrlBean)object).getUrl();
                        if (object != null) break block4;
                    }
                    catch (Exception exception2) {
                        break block5;
                    }
                }
                object = "";
            }
            if (bl = TextUtils.isEmpty((CharSequence)object)) {
                object = this.d;
                Uri uri = this.e;
                Function0 function0 = this.f;
                com.transsion.subroom.deeplink.d.d((d)object, uri, uri, null, function0);
                return;
            }
            d d9 = this.d;
            Uri uri = this.e;
            object = Uri.parse((String)object);
            Function0 function0 = this.f;
            com.transsion.subroom.deeplink.d.d(d9, uri, (Uri)object, null, function0);
            return;
        }
        exception2.printStackTrace();
    }
}

