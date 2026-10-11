/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.athena.enatha;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import com.transsion.athena.data.TrackData;
import com.transsion.athena.taaneh.aethna;
import com.transsion.athena.taaneh.athena;
import com.transsion.athena.taaneh.athena$aethna;
import com.transsion.ga.AthenaAnalytics;
import k4.a;

public class anehat
implements Runnable {
    private final Handler a;

    public anehat(Handler handler) {
        this.a = handler;
    }

    public void run() {
        int n8;
        int n9;
        int n10 = 1;
        String string2 = "%s";
        Object object = AthenaAnalytics.J();
        Object object2 = k4.a.a((Context)object);
        Object object3 = "athena_id";
        Object object4 = ((a)object2).i((String)object3);
        Object object5 = athena.a((Context)object);
        try {
            object5 = ((athena$aethna)object5).a();
        }
        catch (Exception exception) {
            object5 = exception.getMessage();
            Object[] objectArray = new Object[n10];
            objectArray[0] = object5;
            aethna.a(string2, objectArray);
            object5 = null;
        }
        int n11 = TextUtils.isEmpty((CharSequence)object5);
        if (n11 == 0 && (n11 = TextUtils.equals((CharSequence)object4, (CharSequence)object5)) == 0) {
            ((a)object2).g((String)object3, (String)object5);
            n9 = TextUtils.isEmpty((CharSequence)object4);
            if (n9 == 0) {
                block18: {
                    block19: {
                        block17: {
                            object2 = "android.permission.READ_PHONE_STATE";
                            try {
                                n9 = com.transsion.athena.taaneh.anehat.a((Context)object, (String)object2);
                                if (n9 != 0) break block17;
                                object2 = "android.permission.READ_PRIVILEGED_PHONE_STATE";
                            }
                            catch (Exception exception) {}
                            n9 = com.transsion.athena.taaneh.anehat.a((Context)object, (String)object2) ? 1 : 0;
                            if (n9 != 0) break block17;
                            n9 = 0;
                            object2 = null;
                            break block18;
                        }
                        n9 = AthenaAnalytics.S() ? 1 : 0;
                        if (n9 != 0) break block19;
                        n9 = com.transsion.athena.taaneh.anehat.c((Context)object) ^ n10;
                    }
                    n9 = n10;
                }
                if (n9 != 0) {
                    object2 = athena.c();
                    n9 = TextUtils.isEmpty((CharSequence)object2) ? 1 : 0;
                    object3 = "device_id_transfer";
                    n11 = 9999;
                    if (n9 != 0) {
                        object2 = new TrackData();
                        int n12 = 2;
                        object2 = ((TrackData)object2).add("en", (String)object3, n12).add("cnt", n10, n10);
                        object3 = AthenaAnalytics.K(n11);
                        object4 = "data_discard";
                        ((AthenaAnalytics)object3).g0((String)object4, (TrackData)object2, n11);
                    } else {
                        object2 = new TrackData();
                        object2 = ((TrackData)object2).add("pre_gaid", (String)object4);
                        object4 = athena.c();
                        String string3 = "sn";
                        object2 = ((TrackData)object2).add(string3, (String)object4);
                        object4 = AthenaAnalytics.K(n11);
                        ((AthenaAnalytics)object4).g0((String)object3, (TrackData)object2, n11);
                    }
                }
            }
            object4 = object5;
        }
        if ((n9 = TextUtils.isEmpty((CharSequence)object4)) == 0) {
            com.transsion.athena.taaneh.anehat.b((String)object4);
        }
        if ((n9 = TextUtils.isEmpty((CharSequence)object4)) != 0 && (n8 = (int)(TextUtils.isEmpty((CharSequence)(object = athena.a((Context)object, 0))) ? 1 : 0)) != 0) {
            n8 = 0;
            object = null;
        } else {
            n8 = n10;
        }
        if (n8 == 0) {
            Object[] objectArray = new Object[n10];
            objectArray[0] = object = "device gaid and iid are null";
            aethna.a(string2, objectArray);
        }
        this.a.postDelayed(this, 0x6DDD00L);
    }
}

