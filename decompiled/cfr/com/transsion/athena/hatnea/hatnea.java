/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.athena.hatnea;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseArray;
import com.transsion.athena.config.data.model.TidConfigBean;
import com.transsion.athena.config.data.model.ehanat;
import com.transsion.athena.data.AppIdData;
import com.transsion.athena.data.anateh.aethna$athena;
import com.transsion.athena.data.anehat$athena;
import com.transsion.athena.ehatna.aethna;
import com.transsion.athena.hatnea.aatnhe;
import com.transsion.athena.hatnea.aatnhe$athena;
import com.transsion.athena.hatnea.anateh;
import com.transsion.athena.hatnea.anehat;
import com.transsion.athena.hatnea.athena;
import com.transsion.athena.hatnea.d;
import com.transsion.athena.hatnea.e;
import com.transsion.athena.hatnea.ehatna;
import com.transsion.athena.hatnea.enatha;
import com.transsion.athena.hatnea.hatnea$athena;
import com.transsion.ga.AthenaAnalytics;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import java.util.TimeZone;
import org.json.JSONArray;
import org.json.JSONObject;
import yi.a;

public class hatnea
extends enatha {
    private final boolean c;
    private final String d;
    private final List e;
    private final SparseArray f;
    boolean g = false;

    public hatnea(Handler handler, String string2, List list2, boolean bl, SparseArray sparseArray) {
        super(handler);
        this.d = string2;
        this.e = list2;
        this.c = bl;
        this.f = sparseArray;
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private Pair a(long l8, String string2) {
        int n8;
        Object object;
        int n9;
        hatnea hatnea2 = this;
        int n10 = 2000;
        char c9 = '\u0001';
        LinkedList<Object> linkedList = new LinkedList<Object>();
        Object[] objectArray = this.e.iterator();
        int n11 = 0;
        Object object2 = null;
        int n12 = 0;
        Object object3 = null;
        block4: while (true) {
            int n13;
            Object object4;
            Object object5;
            block21: {
                int n14;
                Object object6;
                int n15;
                block20: {
                    block18: {
                        Object[] objectArray2;
                        block19: {
                            boolean bl;
                            if (!(bl = objectArray.hasNext())) break block18;
                            object5 = (AppIdData)objectArray.next();
                            object4 = ((AppIdData)object5).f;
                            objectArray2 = hatnea2.d;
                            n13 = TextUtils.equals((CharSequence)object4, (CharSequence)objectArray2);
                            if (n13 == 0) continue;
                            object4 = com.transsion.athena.aethna.athena.c();
                            n15 = ((AppIdData)object5).a;
                            if ((object4 = ((com.transsion.athena.aethna.athena)object4).b(n15)) != null) {
                                object4 = ((com.transsion.athena.config.data.model.athena)object4).j();
                            } else {
                                n13 = 0;
                                object4 = null;
                            }
                            n15 = com.transsion.athena.config.data.model.anehat.b((Collection)object4) ? 1 : 0;
                            if (n15 == 0) break block19;
                            object4 = object4.iterator();
                            n15 = n12;
                            n12 = n11;
                            break block20;
                        }
                        n9 = 0;
                        object6 = null;
                        n13 = ((AppIdData)object5).a;
                        object4 = n13;
                        objectArray2 = new Object[c9];
                        objectArray2[0] = object4;
                        object4 = "Appid [%d] checkUpload tid config is null.";
                        com.transsion.athena.taaneh.aethna.b((String)object4, objectArray2);
                        break block21;
                    }
                    n9 = 0;
                    object6 = null;
                    break;
                }
                while ((n11 = (int)(object4.hasNext() ? 1 : 0)) != 0) {
                    Object object7 = object2 = object4.next();
                    object7 = (TidConfigBean)object2;
                    n11 = ((TidConfigBean)object7).allowUpload(l8) ? 1 : 0;
                    if (n11 == 0) {
                        n14 = n12;
                    } else {
                        int n16;
                        Object object8;
                        long l9;
                        int n17;
                        block16: {
                            n11 = hatnea2.c ? 1 : 0;
                            if (n11 != 0) {
                                block17: {
                                    object2 = AthenaAnalytics.J();
                                    object2 = com.transsion.athena.data.anateh.aethna.a((Context)object2);
                                    n17 = n12;
                                    try {
                                        l9 = ((TidConfigBean)object7).getTid();
                                        object8 = new d();
                                        ((com.transsion.athena.data.anateh.aethna)object2).a(l9, (aethna$athena)object8);
                                        break block16;
                                    }
                                    catch (Exception exception) {
                                        break block17;
                                    }
                                    catch (Exception exception) {
                                        n17 = n12;
                                    }
                                }
                                object6 = ((Throwable)object2).getMessage();
                                object3 = new Object[c9];
                                object8 = null;
                                object3[0] = object6;
                                com.transsion.athena.taaneh.aethna.b("Upload 1.x events exception : %s", (Object[])object3);
                                object6 = "checkUploadFile";
                                com.transsion.ga.anateh.a((String)object6, (Throwable)object2);
                            } else {
                                n17 = n12;
                            }
                        }
                        object2 = AthenaAnalytics.J();
                        object8 = com.transsion.athena.data.anateh.aethna.a((Context)object2);
                        l9 = ((TidConfigBean)object7).getTid();
                        n11 = 921600;
                        int n18 = n11 - n15;
                        n14 = n17;
                        n9 = n16 = 2000 - n17;
                        object6 = ((com.transsion.athena.data.anateh.aethna)object8).a(l9, l8, string2, n18, n16);
                        if (object6 != null && ((n12 = (int)(linkedList.contains(object5) ? 1 : 0)) != 0 || (n12 = (int)(linkedList.add(object5) ? 1 : 0)) != 0)) {
                            object3 = ((AppIdData)object5).e;
                            object3.add(object6);
                            n12 = ((com.transsion.athena.data.anehat)object6).f + n14;
                            n9 = ((com.transsion.athena.data.anehat)object6).g;
                            if (n12 < n10 && (n15 += n9) < n11) continue;
                            object2 = n15;
                            object = n12;
                            n8 = 2;
                            objectArray = new Object[n8];
                            n9 = 0;
                            object6 = null;
                            objectArray[0] = object2;
                            objectArray[c9] = object;
                            object2 = "Packet size out of limit, packetSize [%d], eventCount [%d]";
                            com.transsion.athena.taaneh.aethna.c((String)object2, objectArray);
                            break block4;
                        }
                    }
                    n9 = 0;
                    object6 = null;
                    n12 = n14;
                }
                n14 = n12;
                n9 = 0;
                object6 = null;
                n12 = n15;
                n11 = n14;
            }
            if ((n13 = (int)(com.transsion.athena.config.data.model.anehat.a((Collection)(object4 = ((AppIdData)object5).e)) ? 1 : 0)) == 0) continue;
            object4 = com.transsion.athena.data.anateh.aethna.a(AthenaAnalytics.J());
            object5 = Collections.singletonList(object5);
            ((com.transsion.athena.data.anateh.aethna)object4).a((List)object5);
        }
        n11 = TextUtils.isEmpty(string2);
        if (n11 != 0) {
            object2 = new Random();
            object = new StringBuilder();
            while (n9 < (n8 = 8)) {
                n8 = ((Random)object2).nextInt(36);
                object3 = "0123456789abcdefghijklmnopqrstuvwxyz";
                n8 = ((String)object3).charAt(n8);
                ((StringBuilder)object).append((char)n8);
                n9 += c9;
            }
            object2 = ((StringBuilder)object).toString();
            object = com.transsion.athena.data.anateh.aethna.a(AthenaAnalytics.J());
            ((com.transsion.athena.data.anateh.aethna)object).a(linkedList, (String)object2);
            return new Pair(object2, linkedList);
        } else {
            object2 = string2;
        }
        return new Pair(object2, linkedList);
    }

    private static /* synthetic */ void a(SparseArray sparseArray) {
        int n8;
        for (int i8 = 0; i8 < (n8 = sparseArray.size()); ++i8) {
            Object object = (com.transsion.athena.data.enatha)sparseArray.valueAt(i8);
            Bundle bundle = new Bundle();
            int n9 = ((com.transsion.athena.data.enatha)object).a;
            bundle.putInt("appid", n9);
            String string2 = ((com.transsion.athena.data.enatha)object).b;
            bundle.putString("date", string2);
            n9 = ((com.transsion.athena.data.enatha)object).c;
            bundle.putInt("count", n9);
            n8 = ((com.transsion.athena.data.enatha)object).d;
            bundle.putInt("packet", n8);
            String string3 = "day_up_record";
            object = new a(string3, 9999);
            n9 = 0;
            string2 = null;
            object = ((a)object).c(bundle, null);
            ((a)object).b();
            n8 = com.transsion.athena.data.athena.b();
            if (n8 <= 0) continue;
            int n10 = com.transsion.athena.data.athena.b();
            object = new a(string3, n10);
            object = ((a)object).c(bundle, null);
            ((a)object).b();
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a(com.transsion.athena.config.data.model.athena athena2, String object, boolean bl) {
        Object object2;
        block7: {
            if (bl) {
                object2 = com.transsion.athena.taaneh.anehat.a();
                int n8 = TextUtils.isEmpty((CharSequence)object2);
                if (n8 != 0) {
                    object2 = AthenaAnalytics.J();
                    object2 = com.transsion.athena.taaneh.athena.b((Context)object2);
                }
                if ((n8 = TextUtils.isEmpty((CharSequence)object2)) == 0 && (n8 = ((String)object2).hashCode()) != 0) {
                    bl = ((String)object2).hashCode();
                    bl = Math.abs(bl ? 1 : 0);
                    bl %= 30;
                    n8 = 60000;
                    bl *= n8;
                    break block7;
                } else {
                    bl = 1800000;
                }
                break block7;
            }
            bl = false;
            object2 = null;
        }
        try {
            athena2.d((String)object);
            long l8 = 0L;
            athena2.c(l8);
            l8 = System.currentTimeMillis();
            long l9 = (long)bl;
            athena2.b(l8 += l9);
            object = AthenaAnalytics.J();
            object = com.transsion.athena.data.anateh.aethna.a((Context)object);
            ((com.transsion.athena.data.anateh.aethna)object).a(athena2, false);
            return;
        }
        catch (Exception exception) {}
        object = exception.getMessage();
        bl = true;
        object2 = new Object[bl];
        object2[0] = object;
        com.transsion.athena.taaneh.aethna.b("Handle pull config exception after upload : %s", (Object[])object2);
        object = "handlePullConfig";
        com.transsion.ga.anateh.a((String)object, exception);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a(aatnhe aatnhe2, List list2, long l8, int n8) {
        int n9;
        Object object;
        Iterator iterator;
        int n10;
        int n11;
        int n12;
        Object object2;
        int n13;
        int n14;
        Object object3;
        Object object4;
        Object object5;
        hatnea hatnea2;
        block19: {
            Exception exception2;
            block18: {
                hatnea2 = this;
                object5 = aatnhe2;
                object4 = Calendar.getInstance(TimeZone.getTimeZone(com.transsion.athena.aethna.athena.c().f()));
                object3 = new StringBuilder();
                n14 = 1;
                n13 = ((Calendar)object4).get(n14);
                ((StringBuilder)object3).append(n13);
                object2 = "-";
                ((StringBuilder)object3).append((String)object2);
                n12 = 2;
                n11 = ((Calendar)object4).get(n12) + n14;
                ((StringBuilder)object3).append(n11);
                ((StringBuilder)object3).append((String)object2);
                n13 = 5;
                n10 = ((Calendar)object4).get(n13);
                ((StringBuilder)object3).append(n10);
                String string2 = ((StringBuilder)object3).toString();
                iterator = com.transsion.athena.data.anateh.aethna.a(AthenaAnalytics.J());
                e e9 = new e();
                object = list2;
                ((com.transsion.athena.data.anateh.aethna)((Object)iterator)).a(list2, l8, string2, e9);
                object4 = AthenaAnalytics.J();
                n10 = com.transsion.athena.taaneh.anehat.b((Context)object4) ? 1 : 0;
                if (n10 != 0) {
                    object4 = k4.a.a(AthenaAnalytics.J());
                    object3 = "first_launch";
                    object2 = "false";
                    ((k4.a)object4).g((String)object3, (String)object2);
                }
                try {
                    object4 = new JSONObject();
                    object3 = "requestId";
                    n13 = n8;
                    ((JSONObject)object4).put((String)object3, n8);
                    object3 = "code";
                    n13 = ((aatnhe)object5).a;
                    ((JSONObject)object4).put((String)object3, n13);
                    object3 = "message";
                    object2 = ((aatnhe)object5).b;
                    ((JSONObject)object4).put((String)object3, object2);
                    object3 = "app";
                    object2 = ((aatnhe)object5).c;
                    ((JSONObject)object4).put((String)object3, object2);
                    object3 = new JSONArray();
                    object2 = list2.iterator();
                    while ((n11 = (int)(object2.hasNext() ? 1 : 0)) != 0) {
                        int n15;
                        iterator = object2.next();
                        iterator = (AppIdData)((Object)iterator);
                        iterator = ((AppIdData)((Object)iterator)).e;
                        iterator = iterator.iterator();
                        while ((n15 = iterator.hasNext()) != 0) {
                            object = iterator.next();
                            object = (com.transsion.athena.data.anehat)object;
                            JSONObject jSONObject = new JSONObject();
                            String string3 = "tid";
                            long l9 = ((com.transsion.athena.data.anehat)object).a;
                            jSONObject.put(string3, l9);
                            string3 = "event";
                            string2 = ((com.transsion.athena.data.anehat)object).b;
                            jSONObject.put(string3, string2);
                            string3 = "count";
                            n15 = ((com.transsion.athena.data.anehat)object).f;
                            jSONObject.put(string3, n15);
                            ((JSONArray)object3).put(jSONObject);
                        }
                    }
                }
                catch (Exception exception2) {
                    break block18;
                }
                object2 = "events";
                ((JSONObject)object4).put((String)object2, object3);
                object3 = "<-- upload success:%s";
                object4 = ((JSONObject)object4).toString();
                object2 = new Object[n14];
                object2[0] = object4;
                com.transsion.athena.taaneh.aethna.c((String)object3, (Object[])object2);
                break block19;
            }
            object4 = exception2.getMessage();
            object3 = new Object[n14];
            object3[0] = object4;
            object4 = "exception when print upload events success: ";
            com.transsion.athena.taaneh.aethna.b((String)object4, (Object[])object3);
        }
        n10 = hatnea2.g ? 1 : 0;
        if (n10 != 0) {
            object4 = list2.iterator();
            while ((n9 = object4.hasNext()) != 0) {
                object3 = (AppIdData)object4.next();
                object2 = hatnea2.f;
                n9 = ((AppIdData)object3).a;
                n13 = ((SparseArray)object2).indexOfKey(n9);
                if (n13 < 0) continue;
                object2 = hatnea2.f;
                iterator = "";
                ((SparseArray)object2).put(n9, iterator);
                object2 = new StringBuilder();
                object = "first_page_enter_";
                ((StringBuilder)object2).append((String)object);
                ((StringBuilder)object2).append(n9);
                object3 = ((StringBuilder)object2).toString();
                object2 = k4.a.a(AthenaAnalytics.J());
                ((k4.a)object2).g((String)object3, (String)((Object)iterator));
            }
        }
        object4 = list2.iterator();
        while (true) {
            long l10;
            if ((n9 = object4.hasNext()) != 0) {
                object3 = ((AppIdData)object4.next()).e.iterator();
            } else {
                object4 = ((aatnhe)object5).c;
                if (object4 == null) return;
                object5 = object4.iterator();
                break;
            }
            while ((n13 = (int)(object3.hasNext() ? 1 : 0)) != 0) {
                object2 = (com.transsion.athena.data.anehat)object3.next();
                n11 = ((com.transsion.athena.data.anehat)object2).h ? 1 : 0;
                if (n11 != 0 && (object2 = ((com.transsion.athena.aethna.athena)((Object)(iterator = com.transsion.athena.aethna.athena.c()))).b(l10 = ((com.transsion.athena.data.anehat)object2).a)) != null) {
                    iterator = ((TidConfigBean)object2).getTidConfig();
                    l10 = l8;
                    ((com.transsion.athena.config.data.model.aatnhe)((Object)iterator)).c(l8);
                    object2 = ((TidConfigBean)object2).getTidConfig();
                    ((com.transsion.athena.config.data.model.aatnhe)object2).a(0);
                    continue;
                }
                l10 = l8;
            }
            l10 = l8;
        }
        while ((n10 = (int)(object5.hasNext() ? 1 : 0)) != 0) {
            object4 = (aatnhe$athena)object5.next();
            object3 = com.transsion.athena.aethna.athena.c();
            n13 = ((aatnhe$athena)object4).a;
            if ((object3 = ((com.transsion.athena.aethna.athena)object3).b(n13)) == null || (n13 = (int)(TextUtils.equals((CharSequence)(object2 = ((com.transsion.athena.config.data.model.athena)object3).f()), iterator = ((aatnhe$athena)object4).a()) ? 1 : 0)) != 0) continue;
            n13 = ((aatnhe$athena)object4).b;
            if (n13 == n14) {
                object4 = ((aatnhe$athena)object4).a();
                try {
                    object2 = AthenaAnalytics.J();
                    n13 = ((com.transsion.athena.data.anateh.aethna)(object2 = com.transsion.athena.data.anateh.aethna.a((Context)object2))).a(n11 = ((com.transsion.athena.config.data.model.athena)object3).b());
                    if (n13 == 0) continue;
                    ((com.transsion.athena.config.data.model.athena)object3).d((String)object4);
                    long l11 = 0L;
                    ((com.transsion.athena.config.data.model.athena)object3).c(l11);
                    l11 = -1;
                    ((com.transsion.athena.config.data.model.athena)object3).b(l11);
                    object4 = AthenaAnalytics.J();
                    object4 = com.transsion.athena.data.anateh.aethna.a((Context)object4);
                    ((com.transsion.athena.data.anateh.aethna)object4).a((com.transsion.athena.config.data.model.athena)object3, false);
                }
                catch (Exception exception) {
                    object3 = exception.getMessage();
                    object2 = new Object[n14];
                    object2[0] = object3;
                    com.transsion.athena.taaneh.aethna.b("Handle cleanup data exception : %s", (Object[])object2);
                    object3 = "handleCleanupData";
                    com.transsion.ga.anateh.a((String)object3, exception);
                }
                continue;
            }
            if (n13 == n12) {
                object4 = ((aatnhe$athena)object4).a();
                this.a((com.transsion.athena.config.data.model.athena)object3, (String)object4, n14 != 0);
                continue;
            }
            n11 = 3;
            if (n13 != n11) continue;
            object4 = ((aatnhe$athena)object4).a();
            this.a((com.transsion.athena.config.data.model.athena)object3, (String)object4, false);
        }
    }

    private static /* synthetic */ void a(anateh anateh2) {
        athena.a().a(anateh2);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a(List var1_1, String var2_2, long var3_3, long var5_4, int var7_5) {
        var8_6 = this;
        var9_7 = 0;
        var10_8 = null;
        var11_9 = 1;
        var12_10 = "requestId";
        var13_11 = "opid";
        var14_12 = "app_active";
        var15_13 = var3_3;
        var17_14 = var5_4;
        var19_15 = var7_5;
        block40: while (true) {
            if ((var21_37 = com.transsion.athena.taaneh.aatnhe.c((Context)(var20_16 /* !! */  = AthenaAnalytics.J()))) == 0) {
                var20_16 /* !! */  = new Object[var11_9];
                var20_16 /* !! */ [0] = "network unavailable";
                var22_38 = "tryUploadEvents interrupted : %s";
                com.transsion.athena.taaneh.aethna.a((String)var22_38, var20_16 /* !! */ );
                return;
            }
            var20_16 /* !! */  = AthenaAnalytics.J();
            var23_39 = com.transsion.athena.taaneh.anehat.b((Context)var20_16 /* !! */ );
            var24_40 /* !! */  = new LinkedList();
            var25_41 = new JSONArray();
            var26_42 = var1_1.iterator();
            var27_43 = 0;
            while (true) {
                block101: {
                    block100: {
                        block95: {
                            block96: {
                                block102: {
                                    block93: {
                                        block94: {
                                            block91: {
                                                block92: {
                                                    var21_37 = var26_42.hasNext();
                                                    var10_8 = "events";
                                                    var28_44 = -1;
                                                    var22_38 = "net";
                                                    var29_45 = "Assemble events packet exception : %s";
                                                    var3_3 = var17_14;
                                                    var30_46 = "tid";
                                                    var31_47 = "event";
                                                    var5_4 = var15_13;
                                                    var32_48 = "";
                                                    if (var21_37 != 0) break block102;
                                                    var48_63 /* !! */  = var22_38;
                                                    var33_49 = var10_8;
                                                    var34_50 = var12_10;
                                                    var38_54 = var13_11;
                                                    var13_11 = var32_48;
                                                    var7_5 = var19_15;
                                                    var22_38 = var24_40 /* !! */ ;
                                                    var12_10 = var25_41;
                                                    var23_39 = var27_43;
                                                    var19_15 = 0;
                                                    var37_53 /* !! */  = null;
                                                    var20_16 /* !! */  = com.transsion.athena.taaneh.athena.a(AthenaAnalytics.J(), 0);
                                                    var10_8 = new JSONObject();
                                                    var32_48 = "channel";
                                                    var37_53 /* !! */  = ehanat.g();
                                                    if (var37_53 /* !! */  == null) {
                                                        var37_53 /* !! */  = var13_11;
                                                    }
                                                    var10_8 = var10_8.put((String)var32_48, var37_53 /* !! */ );
                                                    var32_48 = AthenaAnalytics.J();
                                                    var37_53 /* !! */  = var38_54;
                                                    var32_48 = com.transsion.athena.taaneh.anehat.b((Context)var32_48, (String)var38_54);
                                                    if (var32_48 == null) {
                                                        var32_48 = var13_11;
                                                    }
                                                    var10_8 = var10_8.put((String)var37_53 /* !! */ , var32_48);
                                                    var32_48 = "tsid";
                                                    var24_40 /* !! */  = AthenaAnalytics.J();
                                                    var25_41 = "oneid";
                                                    if ((var24_40 /* !! */  = com.transsion.athena.taaneh.anehat.b((Context)var24_40 /* !! */ , (String)var25_41)) == null) {
                                                        var24_40 /* !! */  = var13_11;
                                                    }
                                                    var10_8 = var10_8.put((String)var32_48, var24_40 /* !! */ );
                                                    var32_48 = "vaid";
                                                    AthenaAnalytics.J();
                                                    var24_40 /* !! */  = com.transsion.athena.taaneh.ehatna.a();
                                                    if (var24_40 /* !! */  == null) {
                                                        var24_40 /* !! */  = var13_11;
                                                    }
                                                    var10_8 = var10_8.put((String)var32_48, var24_40 /* !! */ );
                                                    var32_48 = ehanat.h();
                                                    var24_40 /* !! */  = "ossv";
                                                    var25_41 = AthenaAnalytics.J();
                                                    var25_41 = com.transsion.athena.taaneh.hatnea.a((Context)var25_41);
                                                    var32_48.put((String)var24_40 /* !! */ , var25_41);
                                                    var47_62 = var32_48.length();
                                                    if (var47_62 <= 0) ** GOTO lbl128
                                                    var24_40 /* !! */  = var32_48.toString();
                                                    var25_41 = StandardCharsets.UTF_8;
                                                    var24_40 /* !! */  = var24_40 /* !! */ .getBytes((Charset)var25_41);
                                                    var47_62 = var24_40 /* !! */ .length;
                                                    var61_74 = 2000;
                                                    var41_57 = var13_11;
                                                    var13_11 = "cparam";
                                                    if (var47_62 <= var61_74) ** GOTO lbl117
                                                    var32_48 = Locale.getDefault();
                                                    var25_41 = "custom param is too long, limit is 2000 bytes(now is %d bytes)";
                                                    var24_40 /* !! */  = var47_62;
                                                    var26_42 = var14_12;
                                                    var38_54 = var37_53 /* !! */ ;
                                                    var62_75 = 1;
                                                    {
                                                        catch (Exception var20_27) {}
                                                    }
                                                    try {
                                                        block103: {
                                                            var37_53 /* !! */  = new Object[var62_75];
                                                            var27_43 = 0;
                                                            var37_53 /* !! */ [0] = var24_40 /* !! */ ;
                                                            var32_48 = String.format((Locale)var32_48, (String)var25_41, var37_53 /* !! */ );
                                                            var37_53 /* !! */  = "%s";
                                                            var24_40 /* !! */  = new Object[var62_75];
                                                            var24_40 /* !! */ [0] = var32_48;
                                                            com.transsion.athena.taaneh.aethna.b((String)var37_53 /* !! */ , var24_40 /* !! */ );
                                                            var14_12 = new JSONObject();
                                                            var37_53 /* !! */  = "errorMsg";
                                                            var14_12.put((String)var37_53 /* !! */ , var32_48);
                                                            var14_12 = var14_12.toString();
                                                            var10_8.put((String)var13_11, var14_12);
                                                            break block103;
                                                            ** GOTO lbl-1000
lbl117:
                                                            // 1 sources

                                                            var26_42 = var14_12;
                                                            var38_54 = var37_53 /* !! */ ;
                                                            var14_12 = var32_48.toString();
                                                            var10_8.put((String)var13_11, var14_12);
                                                            break block103;
                                                            catch (Exception var20_28) {
                                                                var41_57 = var13_11;
                                                            }
lbl-1000:
                                                            // 2 sources

                                                            {
                                                                var26_42 = var14_12;
                                                                var38_54 = var37_53 /* !! */ ;
                                                                ** GOTO lbl-1000
                                                            }
lbl128:
                                                            // 1 sources

                                                            var41_57 = var13_11;
                                                            var26_42 = var14_12;
                                                            var38_54 = var37_53 /* !! */ ;
                                                        }
                                                        var13_11 = new JSONObject();
                                                        var14_12 = "actype";
                                                        var59_72 = ehanat.c();
                                                        var13_11 = var13_11.put((String)var14_12, var59_72);
                                                        var14_12 = "aver";
                                                        var32_48 = Build.VERSION.RELEASE;
                                                        if (var32_48 == null) {
                                                            var32_48 = var41_57;
                                                        }
                                                        var13_11 = var13_11.put((String)var14_12, var32_48);
                                                        var14_12 = "appids";
                                                        var12_10 = var13_11.put((String)var14_12, var12_10);
                                                        var13_11 = "brand";
                                                        var14_12 = Build.BRAND;
                                                        if (var14_12 == null) {
                                                            var14_12 = var41_57;
                                                        }
                                                        var12_10 = var12_10.put((String)var13_11, var14_12);
                                                        var13_11 = "build";
                                                        var14_12 = Build.DISPLAY;
                                                        if (var14_12 == null) {
                                                            var14_12 = var41_57;
                                                        }
                                                        var12_10 = var12_10.put((String)var13_11, var14_12);
                                                        var13_11 = "ekey";
                                                        var10_8 = var10_8.toString();
                                                        var10_8 = var12_10.put((String)var13_11, var10_8);
                                                        var12_10 = "gaid";
                                                        var13_11 = AthenaAnalytics.J();
                                                        if ((var13_11 = com.transsion.athena.taaneh.anehat.a((Context)var13_11)) == null) {
                                                            var13_11 = var41_57;
                                                        }
                                                        var10_8 = var10_8.put((String)var12_10, var13_11);
                                                        var12_10 = "lang";
                                                        var13_11 = Locale.getDefault();
                                                        if ((var13_11 = var13_11.getLanguage()) == null) {
                                                            var13_11 = var41_57;
                                                        }
                                                        var10_8 = var10_8.put((String)var12_10, var13_11);
                                                        var12_10 = "mcc";
                                                        var13_11 = AthenaAnalytics.J();
                                                        if ((var13_11 = com.transsion.athena.taaneh.athena.f((Context)var13_11)) == null) {
                                                            var13_11 = var41_57;
                                                        }
                                                        var10_8 = var10_8.put((String)var12_10, var13_11);
                                                        var12_10 = "mnc";
                                                        var13_11 = AthenaAnalytics.J();
                                                        if ((var13_11 = com.transsion.athena.taaneh.athena.g((Context)var13_11)) == null) {
                                                            var13_11 = var41_57;
                                                        }
                                                        var10_8 = var10_8.put((String)var12_10, var13_11);
                                                        var12_10 = "model";
                                                        var13_11 = Build.MODEL;
                                                        if (var13_11 == null) {
                                                            var13_11 = var41_57;
                                                        }
                                                        var10_8 = var10_8.put((String)var12_10, var13_11);
                                                        var12_10 = AthenaAnalytics.J();
                                                        var63_76 = com.transsion.athena.taaneh.aatnhe.b((Context)var12_10);
                                                        var13_11 = var48_63 /* !! */ ;
                                                        var10_8 = var10_8.put((String)var48_63 /* !! */ , var63_76);
                                                        var12_10 = "osver";
                                                        var13_11 = com.transsion.athena.taaneh.hatnea.a();
                                                        if (var13_11 == null) {
                                                            var13_11 = var41_57;
                                                        }
                                                        var10_8 = var10_8.put((String)var12_10, var13_11);
                                                        var12_10 = "tuid";
                                                        var13_11 = ehanat.b();
                                                        if (var13_11 == null) {
                                                            var13_11 = var41_57;
                                                        }
                                                        var10_8 = var10_8.put((String)var12_10, var13_11);
                                                        var12_10 = "try";
                                                        var60_73 = var7_5;
                                                    }
                                                    catch (Exception var20_26) {}
                                                    ** GOTO lbl-1000
                                                    try {
                                                        var10_8 = var10_8.put((String)var12_10, var7_5);
                                                        var12_10 = "tz";
                                                        var14_12 = com.transsion.athena.taaneh.athena.b();
                                                        if (var14_12 == null) {
                                                            var14_12 = var41_57;
                                                        }
                                                        var10_8 = var10_8.put((String)var12_10, var14_12);
                                                        var12_10 = "uts";
                                                        var64_77 = System.currentTimeMillis();
                                                        var10_8 = var10_8.put((String)var12_10, var64_77);
                                                        var63_76 = (int)AthenaAnalytics.T();
                                                        if (var63_76 != 0) {
                                                            var12_10 = "iid";
                                                            if (var20_16 /* !! */  == null) {
                                                                var20_16 /* !! */  = var41_57;
                                                            }
                                                            var10_8.put((String)var12_10, var20_16 /* !! */ );
                                                        }
                                                        var20_16 /* !! */  = var10_8.toString();
                                                        var10_8 = StandardCharsets.UTF_8;
                                                        var20_16 /* !! */  = var20_16 /* !! */ .getBytes((Charset)var10_8);
                                                        var20_16 /* !! */  = hatnea$athena.a((byte[])var20_16 /* !! */ , var23_39, (List)var22_38, var60_73);
                                                        var53_68 = 0;
                                                        var22_38 = null;
                                                        break block91;
                                                    }
                                                    catch (Exception var20_29) {
                                                        break block92;
                                                    }
                                                    catch (Exception var20_30) {
                                                        var41_57 = var13_11;
                                                        var26_42 = var14_12;
                                                    }
lbl-1000:
                                                    // 3 sources

                                                    {
                                                        var60_73 = var7_5;
                                                    }
                                                }
                                                var20_16 /* !! */  = var20_16 /* !! */ .getMessage();
                                                var10_8 = new Object[1];
                                                var53_68 = 0;
                                                var22_38 = null;
                                                var10_8[0] = var20_16 /* !! */ ;
                                                com.transsion.athena.taaneh.aethna.b((String)var29_45, (Object[])var10_8);
                                                var21_37 = 0;
                                                var20_16 /* !! */  = null;
                                            }
                                            var10_8 = var8_6.d;
                                            var29_45 = var20_16 /* !! */ .a;
                                            var63_76 = var20_16 /* !! */ .b;
                                            var20_16 /* !! */  = var20_16 /* !! */ .c;
                                            var14_12 = AthenaAnalytics.J();
                                            var32_48 = com.transsion.athena.taaneh.athena.a(AthenaAnalytics.J(), 0);
                                            var59_72 = TextUtils.isEmpty((CharSequence)var32_48);
                                            var32_48 = var59_72 != 0 ? com.transsion.athena.taaneh.anehat.a() : com.transsion.athena.taaneh.athena.a(AthenaAnalytics.J(), 0);
                                            var19_15 = (int)TextUtils.isEmpty((CharSequence)var32_48);
                                            if (var19_15 != 0) {
                                                var32_48 = com.transsion.athena.taaneh.athena.b((Context)var14_12);
                                            }
                                            var14_12 = Locale.getDefault();
                                            var19_15 = com.transsion.athena.data.athena.b();
                                            var37_53 /* !! */  = var19_15;
                                            var23_39 = 2;
                                            var24_40 /* !! */  = new Object[var23_39];
                                            var24_40 /* !! */ [0] = var32_48;
                                            var53_68 = 1;
                                            var24_40 /* !! */ [var53_68] = var37_53 /* !! */ ;
                                            var50_65 = String.format((Locale)var14_12, "%s_%d", var24_40 /* !! */ );
                                            var42_58 /* !! */  = var10_8;
                                            var43_59 = var29_45;
                                            var49_64 = var20_16 /* !! */ ;
                                            var22_38 = ehatna.a((String)var10_8, (byte[])var29_45, var63_76, (List)var20_16 /* !! */ , (String)var2_2, (String)var50_65);
                                            var20_16 /* !! */  = new JSONObject();
                                            var10_8 = "host";
                                            var29_45 = var8_6.d;
                                            var20_16 /* !! */ .put((String)var10_8, var29_45);
                                            var9_7 = var22_38.hashCode();
                                            var29_45 = var34_50;
                                            var20_16 /* !! */ .put(var34_50, var9_7);
                                            var10_8 = "packetId";
                                            var12_10 = var2_2;
                                            try {
                                                var20_16 /* !! */ .put((String)var10_8, var2_2);
                                                var10_8 = new JSONArray();
                                                var14_12 = var1_1.iterator();
                                                while ((var59_72 = (int)var14_12.hasNext()) != 0) {
                                                    var32_48 = var14_12.next();
                                                    var32_48 = (AppIdData)var32_48;
                                                    var32_48 = var32_48.e;
                                                    var32_48 = var32_48.iterator();
                                                    while ((var19_15 = (int)var32_48.hasNext()) != 0) {
                                                        var37_53 /* !! */  = var32_48.next();
                                                        var37_53 /* !! */  = (com.transsion.athena.data.anehat)var37_53 /* !! */ ;
                                                        var66_78 = new JSONObject();
                                                        var44_60 = var37_53 /* !! */ .a;
                                                        var66_78.put((String)var30_46, var44_60);
                                                        var24_40 /* !! */  = var37_53 /* !! */ .b;
                                                        var66_78.put((String)var31_47, var24_40 /* !! */ );
                                                        var24_40 /* !! */  = "count";
                                                        var19_15 = var37_53 /* !! */ .f;
                                                        var66_78.put((String)var24_40 /* !! */ , var19_15);
                                                        var10_8.put(var66_78);
                                                    }
                                                }
                                                var20_16 /* !! */ .put((String)var33_49, var10_8);
                                                var10_8 = "%s:%s";
                                                if (var60_73 > 0) {
                                                    var14_12 = Locale.getDefault();
                                                    var32_48 = "--> retry [%d] times upload";
                                                    var33_49 = var60_73;
                                                    var58_71 = 1;
                                                    var31_47 = new Object[var58_71];
                                                    var58_71 = 0;
                                                    var30_46 = null;
                                                    var31_47[0] = var33_49;
                                                    var14_12 = String.format((Locale)var14_12, (String)var32_48, var31_47);
                                                } else {
                                                    var14_12 = "--> upload";
                                                }
                                                var20_16 /* !! */  = var20_16 /* !! */ .toString();
                                                var59_72 = 2;
                                            }
                                            catch (Exception var20_31) {}
                                            ** GOTO lbl-1000
                                            try {
                                                var33_49 = new Object[var59_72];
                                                var58_71 = 0;
                                                var30_46 = null;
                                                var33_49[0] = var14_12;
                                                var62_75 = 1;
                                                var33_49[var62_75] = var20_16 /* !! */ ;
                                                com.transsion.athena.taaneh.aethna.c((String)var10_8, var33_49);
                                                break block93;
                                            }
                                            catch (Exception var20_32) {
                                                break block94;
                                            }
                                            catch (Exception var20_33) {
                                                var12_10 = var2_2;
                                                ** GOTO lbl-1000
                                            }
                                            catch (Exception var20_34) {
                                                var12_10 = var2_2;
                                                var29_45 = var34_50;
                                            }
lbl-1000:
                                            // 3 sources

                                            {
                                                var59_72 = 2;
                                            }
                                        }
                                        var20_16 /* !! */  = var20_16 /* !! */ .getMessage();
                                        var14_12 = new Object[1];
                                        var9_7 = 0;
                                        var10_8 = null;
                                        var14_12[0] = var20_16 /* !! */ ;
                                        var20_16 /* !! */  = "exception when print upload events : ";
                                        com.transsion.athena.taaneh.aethna.b((String)var20_16 /* !! */ , (Object[])var14_12);
                                    }
                                    var33_49 = var22_38.a;
                                    var30_46 = var22_38.b;
                                    var52_67 = var22_38.c;
                                    var37_53 /* !! */  = var22_38.d;
                                    var66_78 = var22_38.e;
                                    var24_40 /* !! */  = var22_38.f;
                                    var20_16 /* !! */  = anehat.a((String)var33_49, (byte[])var30_46, var52_67, (List)var37_53 /* !! */ , (String)var66_78, (String)var24_40 /* !! */ );
                                    var9_7 = var20_16 /* !! */ .a;
                                    if (var9_7 == 0) {
                                        var20_16 /* !! */  = (aatnhe)var20_16 /* !! */ .b;
                                        var53_68 = var22_38.hashCode();
                                        var2_2 = this;
                                        var7_5 = var53_68;
                                        this.a((aatnhe)var20_16 /* !! */ , var1_1, var5_4, var53_68);
                                        var20_16 /* !! */  = var8_6.a;
                                        var53_68 = 298;
                                        var21_37 = (int)var20_16 /* !! */ .hasMessages(var53_68);
                                        if (var21_37 != 0) return;
                                        var20_16 /* !! */  = var8_6.a;
                                        var67_80 = 0L;
                                        var20_16 /* !! */ .sendEmptyMessageDelayed(var53_68, var67_80);
                                        return;
                                    }
                                    try {
                                        var20_16 /* !! */  = var20_16 /* !! */ .b;
                                        var20_16 /* !! */  = (aatnhe)var20_16 /* !! */ ;
                                        var10_8 = new JSONObject();
                                        var53_68 = var22_38.hashCode();
                                        var10_8.put((String)var29_45, var53_68);
                                        var22_38 = "code";
                                        var62_75 = var20_16 /* !! */ .a;
                                        if (var62_75 == 0) {
                                            var62_75 = var28_44;
                                        }
                                        var10_8.put((String)var22_38, var62_75);
                                        var22_38 = "message";
                                        var14_12 = var20_16 /* !! */ .b;
                                        var62_75 = (int)TextUtils.isEmpty((CharSequence)var14_12);
                                        var14_12 = var62_75 != 0 ? var41_57 : var20_16 /* !! */ .b;
                                        var10_8.put((String)var22_38, var14_12);
                                        var22_38 = "ex";
                                        var20_16 /* !! */  = var20_16 /* !! */ .d;
                                        var10_8.put((String)var22_38, var20_16 /* !! */ );
                                        var20_16 /* !! */  = "<-- upload failed:%s";
                                        var22_38 = var10_8.toString();
                                        var9_7 = 1;
                                        var14_12 = new Object[var9_7];
                                        var9_7 = 0;
                                        var10_8 = null;
                                        var14_12[0] = var22_38;
                                        com.transsion.athena.taaneh.aethna.c((String)var20_16 /* !! */ , (Object[])var14_12);
                                        var53_68 = 1;
                                    }
                                    catch (Exception v0) {
                                        var20_16 /* !! */  = v0.getMessage();
                                        var53_68 = 1;
                                        var10_8 = new Object[var53_68];
                                        var62_75 = 0;
                                        var14_12 = null;
                                        var10_8[0] = var20_16 /* !! */ ;
                                        var20_16 /* !! */  = "exception when print upload events success: ";
                                        com.transsion.athena.taaneh.aethna.b((String)var20_16 /* !! */ , (Object[])var10_8);
                                    }
                                    var19_15 = var60_73 + 1;
                                    var20_16 /* !! */  = com.transsion.athena.data.anateh.aethna.a(AthenaAnalytics.J());
                                    var22_38 = var1_1;
                                    var20_16 /* !! */ .a(var1_1, var19_15);
                                    var20_16 /* !! */  = AthenaAnalytics.J();
                                    var21_37 = (int)com.transsion.athena.config.data.model.anehat.c((Context)var20_16 /* !! */ );
                                    if (var21_37 == 0) {
                                        return;
                                    }
                                    try {
                                        Thread.sleep(var3_3);
                                    }
                                    catch (InterruptedException var20_35) {
                                        var22_38 = var20_35;
                                        var20_36 = var20_35.getMessage();
                                        var53_68 = 1;
                                        var22_38 = new Object[var53_68];
                                        var9_7 = 0;
                                        var10_8 = null;
                                        var22_38[0] = var20_36;
                                        var20_36 = "Retry upload interrupted!! : %s";
                                        com.transsion.athena.taaneh.aethna.a(var20_36, (Object[])var22_38);
                                    }
                                    var17_14 = Math.min(var3_3 * (long)2 + 1000L, 1800000L);
                                    var20_16 /* !! */  = aethna.b();
                                    var69_79 = System.currentTimeMillis();
                                    var56_70 = SystemClock.elapsedRealtime();
                                    var69_79 = var20_16 /* !! */ .a(var69_79, var56_70);
                                    var12_10 = var29_45;
                                    var15_13 = var69_79;
                                    var14_12 = var26_42;
                                    var13_11 = var38_54;
                                    var9_7 = 0;
                                    var10_8 = null;
                                    var11_9 = 1;
                                    continue block40;
                                    return;
                                }
                                var20_16 /* !! */  = var26_42.next();
                                var33_49 = var20_16 /* !! */ ;
                                var33_49 = (AppIdData)var20_16 /* !! */ ;
                                var34_50 = var12_10;
                                var12_10 = new JSONArray();
                                var20_16 /* !! */  = var33_49.e;
                                var35_51 = var20_16 /* !! */ .iterator();
                                var36_52 = 0;
                                while (true) {
                                    block105: {
                                        block107: {
                                            block106: {
                                                block104: {
                                                    var21_37 = var35_51.hasNext();
                                                    var7_5 = var19_15;
                                                    var37_53 /* !! */  = "eparam";
                                                    if (var21_37 == 0) break block104;
                                                    var20_16 /* !! */  = var35_51.next();
                                                    var38_54 = var13_11;
                                                    var13_11 = var20_16 /* !! */ ;
                                                    var13_11 = (com.transsion.athena.data.anehat)var20_16 /* !! */ ;
                                                    var20_16 /* !! */  = var13_11.c;
                                                    var39_55 = var20_16 /* !! */ .iterator();
                                                    break block105;
                                                }
                                                var49_64 = var10_8;
                                                var38_54 = var13_11;
                                                var41_57 = var32_48;
                                                var42_58 /* !! */  = var33_49;
                                                var50_65 = var31_47;
                                                var51_66 = var23_39;
                                                var40_56 = var24_40 /* !! */ ;
                                                var43_59 = var25_41;
                                                var20_16 /* !! */  = var8_6.f;
                                                var22_38 = var33_49;
                                                var9_7 = var33_49.a;
                                                var13_11 = var32_48;
                                                var20_16 /* !! */  = (String)var20_16 /* !! */ .get(var9_7, var32_48);
                                                var9_7 = (int)TextUtils.isEmpty((CharSequence)var20_16 /* !! */ );
                                                var32_48 = "appid";
                                                if (var9_7 != 0) break block95;
                                                var10_8 = new JSONObject((String)var20_16 /* !! */ );
                                                var21_37 = (int)var10_8.has((String)var37_53 /* !! */ );
                                                var20_16 /* !! */  = var21_37 != 0 ? var10_8.getString((String)var37_53 /* !! */ ) : var41_57;
                                                var46_61 = TextUtils.isEmpty((CharSequence)var20_16 /* !! */ );
                                                if (var46_61 != 0) {
                                                    var20_16 /* !! */  = new JSONObject();
                                                } else {
                                                    var33_49 = new JSONObject((String)var20_16 /* !! */ );
                                                    var20_16 /* !! */  = var33_49;
                                                }
                                                var33_49 = ehanat.l();
                                                var8_6.a((JSONObject)var10_8, (JSONObject)var20_16 /* !! */ , (JSONObject)var33_49);
                                                var54_69 = var10_8.getLong((String)var30_46);
                                                var56_70 = 9999L;
                                                var21_37 = var54_69 == var56_70 ? 0 : (var54_69 < var56_70 ? -1 : 1);
                                                if (var21_37 >= 0) break block106;
                                                var20_16 /* !! */  = com.transsion.athena.aethna.athena.c();
                                                var46_61 = var22_38.a;
                                                var31_47 = var50_65;
                                                var37_53 /* !! */  = var10_8.getString((String)var50_65);
                                                if ((var20_16 /* !! */  = var20_16 /* !! */ .a(var46_61, (String)var37_53 /* !! */ )) != null) {
                                                    var54_69 = var20_16 /* !! */ .getTid();
                                                    var10_8.put((String)var30_46, var54_69);
                                                    var12_10.put(var10_8);
                                                    break block107;
                                                } else {
                                                    var20_16 /* !! */  = new JSONObject();
                                                    var46_61 = var22_38.a;
                                                    var20_16 /* !! */ .put((String)var32_48, var46_61);
                                                    var10_8 = var10_8.getString((String)var50_65);
                                                    var20_16 /* !! */ .put((String)var50_65, var10_8);
                                                    var10_8 = "invalid or not registered:%s";
                                                    var20_16 /* !! */  = var20_16 /* !! */ .toString();
                                                    var46_61 = 1;
                                                    var30_46 = new Object[var46_61];
                                                    var46_61 = 0;
                                                    var33_49 = null;
                                                    var30_46[0] = var20_16 /* !! */ ;
                                                    com.transsion.athena.taaneh.aethna.b((String)var10_8, var30_46);
                                                    var9_7 = 1;
                                                    break block96;
                                                }
                                            }
                                            var12_10.put(var10_8);
                                        }
                                        var9_7 = 1;
                                        ++var36_52;
                                        break block96;
                                    }
                                    while ((var21_37 = var39_55.hasNext()) != 0) {
                                        block98: {
                                            block99: {
                                                block97: {
                                                    var20_16 /* !! */  = (anehat$athena)var39_55.next();
                                                    var40_56 = var24_40 /* !! */ ;
                                                    var24_40 /* !! */  = new JSONObject();
                                                    var41_57 = var32_48;
                                                    var42_58 /* !! */  = var33_49;
                                                    var15_13 = var13_11.a;
                                                    var32_48 = var24_40 /* !! */ .put((String)var30_46, var15_13);
                                                    var33_49 = var20_16 /* !! */ .a;
                                                    if (var33_49 == null) {
                                                        var33_49 = var41_57;
                                                    }
                                                    var32_48 = var32_48.put((String)var31_47, var33_49);
                                                    var33_49 = "ts";
                                                    var43_59 = var25_41;
                                                    var44_60 = var20_16 /* !! */ .b;
                                                    var32_48 = var32_48.put((String)var33_49, var44_60);
                                                    var46_61 = var20_16 /* !! */ .d;
                                                    var32_48 = var32_48.put((String)var22_38, var46_61);
                                                    var33_49 = var20_16 /* !! */ .c;
                                                    if (var33_49 == null) {
                                                        var33_49 = var41_57;
                                                    }
                                                    if ((var24_40 /* !! */  = var20_16 /* !! */ .a) == null) {
                                                        var24_40 /* !! */  = var41_57;
                                                    }
                                                    var47_62 = (int)var24_40 /* !! */ .equals(var14_12);
                                                    var25_41 = "app_heartbeat";
                                                    var48_63 /* !! */  = var22_38;
                                                    var22_38 = "app_launch";
                                                    var49_64 = var10_8;
                                                    var10_8 = "page_enter";
                                                    if (var47_62 != 0) ** GOTO lbl592
                                                    try {
                                                        block108: {
                                                            var24_40 /* !! */  = var20_16 /* !! */ .a;
                                                            if (var24_40 /* !! */  == null) {
                                                                var24_40 /* !! */  = var41_57;
                                                            }
                                                            if ((var47_62 = (int)var24_40 /* !! */ .equals(var10_8)) != 0) break block108;
                                                            var24_40 /* !! */  = var20_16 /* !! */ .a;
                                                            if (var24_40 /* !! */  == null) {
                                                                var24_40 /* !! */  = var41_57;
                                                            }
                                                            if ((var47_62 = (int)var24_40 /* !! */ .equals(var22_38)) != 0) break block108;
                                                            var24_40 /* !! */  = var20_16 /* !! */ .a;
                                                            if (var24_40 /* !! */  == null) {
                                                                var24_40 /* !! */  = var41_57;
                                                            }
                                                            if ((var47_62 = (int)var24_40 /* !! */ .equals(var25_41)) != 0) break block108;
                                                            var32_48.put((String)var37_53 /* !! */ , var33_49);
                                                            var50_65 = var31_47;
                                                            var51_66 = var23_39;
                                                            ** GOTO lbl656
                                                        }
                                                        if ((var47_62 = (int)TextUtils.isEmpty((CharSequence)var33_49)) != 0) {
                                                            var33_49 = new JSONObject();
                                                        } else {
                                                            var24_40 /* !! */  = new JSONObject((String)var33_49);
                                                            var33_49 = var24_40 /* !! */ ;
                                                        }
                                                        var20_16 /* !! */  = var20_16 /* !! */ .a;
                                                        if (var20_16 /* !! */  == null) {
                                                            var20_16 /* !! */  = var41_57;
                                                        }
                                                        var47_62 = var20_16 /* !! */ .hashCode();
                                                        var51_66 = var23_39;
                                                        var23_39 = -1801031586;
                                                        var50_65 = var31_47;
                                                        var52_67 = 3;
                                                        if (var47_62 == var23_39) ** GOTO lbl631
                                                        var23_39 = 753371876;
                                                        if (var47_62 == var23_39) ** GOTO lbl626
                                                        var23_39 = 1066479505;
                                                        if (var47_62 == var23_39) ** GOTO lbl622
                                                        var53_68 = 1616733480;
                                                        if (var47_62 == var53_68) break block97;
                                                        ** GOTO lbl-1000
                                                    }
                                                    catch (Exception var20_17) {}
                                                    ** GOTO lbl-1000
                                                }
                                                try {
                                                    block112: {
                                                        block110: {
                                                            block111: {
                                                                block109: {
                                                                    var21_37 = (int)var20_16 /* !! */ .equals(var10_8);
                                                                    if (var21_37 == 0) ** GOTO lbl-1000
                                                                    var21_37 = 1;
                                                                    break block109;
lbl622:
                                                                    // 1 sources

                                                                    var21_37 = (int)var20_16 /* !! */ .equals(var22_38);
                                                                    if (var21_37 == 0) ** GOTO lbl-1000
                                                                    var21_37 = 2;
                                                                    break block109;
lbl626:
                                                                    // 1 sources

                                                                    var21_37 = (int)var20_16 /* !! */ .equals(var14_12);
                                                                    if (var21_37 == 0) ** GOTO lbl-1000
                                                                    var21_37 = 0;
                                                                    var20_16 /* !! */  = null;
                                                                    break block109;
lbl631:
                                                                    // 1 sources

                                                                    var21_37 = (int)var20_16 /* !! */ .equals(var25_41);
                                                                    if (var21_37 != 0) {
                                                                        var21_37 = var52_67;
                                                                    } else lbl-1000:
                                                                    // 5 sources

                                                                    {
                                                                        var21_37 = var28_44;
                                                                    }
                                                                }
                                                                if (var21_37 == 0) break block110;
                                                                var53_68 = 1;
                                                                if (var21_37 == var53_68) break block111;
                                                                var53_68 = 2;
                                                                if (var21_37 != var53_68) {
                                                                    if (var21_37 == var52_67) {
                                                                        var20_16 /* !! */  = ehanat.e();
                                                                        var8_6.a((JSONObject)var32_48, (JSONObject)var33_49, (JSONObject)var20_16 /* !! */ );
                                                                    }
                                                                    break block112;
                                                                } else {
                                                                    var20_16 /* !! */  = ehanat.f();
                                                                    var8_6.a((JSONObject)var32_48, (JSONObject)var33_49, (JSONObject)var20_16 /* !! */ );
                                                                }
                                                                break block112;
                                                            }
                                                            var20_16 /* !! */  = ehanat.l();
                                                            var8_6.a((JSONObject)var32_48, (JSONObject)var33_49, (JSONObject)var20_16 /* !! */ );
                                                            break block112;
                                                        }
                                                        var20_16 /* !! */  = ehanat.d();
                                                        var8_6.a((JSONObject)var32_48, (JSONObject)var33_49, (JSONObject)var20_16 /* !! */ );
                                                    }
                                                    var12_10.put(var32_48);
                                                    break block98;
                                                }
                                                catch (Exception var20_18) {
                                                    break block99;
                                                }
                                                catch (Exception var20_19) {
                                                    var48_63 /* !! */  = var22_38;
                                                    var49_64 = var10_8;
                                                }
lbl-1000:
                                                // 2 sources

                                                {
                                                    var50_65 = var31_47;
                                                    var51_66 = var23_39;
                                                    break block99;
                                                }
                                                catch (Exception var20_20) {
                                                    block113: {
                                                        var48_63 /* !! */  = var22_38;
                                                        var49_64 = var10_8;
                                                        break block113;
                                                        catch (Exception var20_21) {
                                                            var48_63 /* !! */  = var22_38;
                                                            var49_64 = var10_8;
                                                            var41_57 = var32_48;
                                                            var42_58 /* !! */  = var33_49;
                                                        }
                                                    }
                                                    var50_65 = var31_47;
                                                    var51_66 = var23_39;
                                                    var43_59 = var25_41;
                                                }
                                            }
                                            var20_16 /* !! */  = var20_16 /* !! */ .getMessage();
                                            var10_8 = new Object[1];
                                            var53_68 = 0;
                                            var22_38 = null;
                                            var10_8[0] = var20_16 /* !! */ ;
                                            com.transsion.athena.taaneh.aethna.b((String)var29_45, (Object[])var10_8);
                                        }
                                        var24_40 /* !! */  = var40_56;
                                        var32_48 = var41_57;
                                        var33_49 = var42_58 /* !! */ ;
                                        var25_41 = var43_59;
                                        var22_38 = var48_63 /* !! */ ;
                                        var10_8 = var49_64;
                                        var23_39 = var51_66;
                                        var31_47 = var50_65;
                                    }
                                    var48_63 /* !! */  = var22_38;
                                    var49_64 = var10_8;
                                    var41_57 = var32_48;
                                    var42_58 /* !! */  = var33_49;
                                    var50_65 = var31_47;
                                    var51_66 = var23_39;
                                    var40_56 = var24_40 /* !! */ ;
                                    var43_59 = var25_41;
                                    var21_37 = var13_11.f;
                                    var36_52 += var21_37;
                                    var19_15 = var7_5;
                                    var13_11 = var38_54;
                                }
                                catch (Exception var20_22) {}
                                var20_16 /* !! */  = var20_22.getMessage();
                                var9_7 = 1;
                                var33_49 = new Object[var9_7];
                                var58_71 = 0;
                                var30_46 = null;
                                var33_49[0] = var20_16 /* !! */ ;
                                var20_16 /* !! */  = "Insert FPE event exception : %s";
                                com.transsion.athena.taaneh.aethna.b((String)var20_16 /* !! */ , var33_49);
                            }
                            var8_6.g = var9_7;
                        }
                        var9_7 = var36_52;
                        try {
                            var20_16 /* !! */  = var22_38.b;
                            var21_37 = (int)TextUtils.isEmpty((CharSequence)var20_16 /* !! */ );
                            if (var21_37 != 0) {
                                var20_16 /* !! */  = new JSONObject();
                            } else {
                                var33_49 = var22_38.b;
                                var20_16 /* !! */  = new JSONObject((String)var33_49);
                            }
                            var33_49 = new JSONObject();
                            var58_71 = var22_38.a;
                            var32_48 = var33_49.put((String)var32_48, var58_71);
                            var33_49 = "hostid";
                            var58_71 = com.transsion.athena.data.athena.b();
                            var32_48 = var32_48.put((String)var33_49, var58_71);
                            var33_49 = "pkg";
                            var30_46 = AthenaAnalytics.J();
                            var30_46 = com.transsion.athena.taaneh.athena.h((Context)var30_46);
                            var32_48 = var32_48.put((String)var33_49, var30_46);
                            var33_49 = "vn";
                            var30_46 = AthenaAnalytics.J();
                            var30_46 = com.transsion.athena.taaneh.athena.j((Context)var30_46);
                            var32_48 = var32_48.put((String)var33_49, var30_46);
                            var33_49 = "vc";
                            var30_46 = AthenaAnalytics.J();
                            var58_71 = com.transsion.athena.taaneh.athena.i((Context)var30_46);
                            var30_46 = String.valueOf(var58_71);
                            var32_48 = var32_48.put((String)var33_49, var30_46);
                            var33_49 = "sdkv";
                            var30_46 = "3.1.1.4";
                            var32_48 = var32_48.put((String)var33_49, var30_46);
                            var33_49 = "ins";
                            var30_46 = "installer";
                            var20_16 /* !! */  = var20_16 /* !! */ .optString((String)var30_46);
                            if (var20_16 /* !! */  == null) {
                                var20_16 /* !! */  = var13_11;
                            }
                            var20_16 /* !! */  = var32_48.put((String)var33_49, var20_16 /* !! */ );
                            var13_11 = "isfl";
                            var59_72 = var51_66;
                        }
                        catch (Exception var20_23) {
                            var12_10 = var43_59;
                            var59_72 = var51_66;
                            break block100;
                        }
                        var20_16 /* !! */  = var20_16 /* !! */ .put((String)var13_11, (boolean)var51_66);
                        var13_11 = "cnt";
                        var20_16 /* !! */  = var20_16 /* !! */ .put((String)var13_11, var9_7);
                        var33_49 = var49_64;
                        var20_16 /* !! */  = var20_16 /* !! */ .put((String)var49_64, var12_10);
                        var12_10 = var43_59;
                        try {
                            var43_59.put(var20_16 /* !! */ );
                            var23_39 = var27_43;
                            var19_15 = 0;
                            var37_53 /* !! */  = null;
                            break block101;
                        }
                        catch (Exception var20_24) {
                            break block100;
                        }
                        catch (Exception var20_25) {
                            var12_10 = var43_59;
                        }
                    }
                    var20_16 /* !! */  = var20_16 /* !! */ .getMessage();
                    var60_73 = 1;
                    var33_49 = new Object[var60_73];
                    var19_15 = 0;
                    var37_53 /* !! */  = null;
                    var33_49[0] = var20_16 /* !! */ ;
                    com.transsion.athena.taaneh.aethna.b((String)var29_45, var33_49);
                    var23_39 = var27_43;
                }
                var27_43 = var23_39 + var9_7;
                var21_37 = var22_38.a;
                var20_16 /* !! */  = var21_37;
                var22_38 = var40_56;
                var40_56.add(var20_16 /* !! */ );
                var17_14 = var3_3;
                var24_40 /* !! */  = var40_56;
                var25_41 = var12_10;
                var23_39 = var59_72;
                var9_7 = 0;
                var10_8 = null;
                var12_10 = var34_50;
                var13_11 = var38_54;
                var11_9 = 1;
                var15_13 = var5_4;
                var19_15 = var7_5;
            }
            break;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a(JSONObject jSONObject, JSONObject objectArray, JSONObject object) {
        Exception exception2;
        int n8;
        block8: {
            block6: {
                n8 = 1;
                String string2 = "_ext";
                if (jSONObject == null) return;
                if (object != null) {
                    Object[] objectArray2;
                    boolean bl;
                    int n9;
                    Object object2;
                    block7: {
                        try {
                            int n10 = ((JSONObject)object).length();
                            if (n10 <= 0) break block6;
                            object2 = new JSONObject();
                            n9 = objectArray.has(string2);
                            if (n9 == 0) break block7;
                            object2 = objectArray.getJSONObject(string2);
                        }
                        catch (Exception exception2) {
                            break block8;
                        }
                    }
                    Object object3 = ((JSONObject)object).keys();
                    while (bl = object3.hasNext()) {
                        objectArray2 = object3.next();
                        CharSequence charSequence = new StringBuilder();
                        String string3 = "_";
                        charSequence.append(string3);
                        charSequence.append((String)objectArray2);
                        charSequence = charSequence.toString();
                        objectArray2 = ((JSONObject)object).get((String)objectArray2);
                        boolean bl2 = ((JSONObject)object2).has((String)charSequence);
                        if (bl2) continue;
                        ((JSONObject)object2).putOpt((String)charSequence, objectArray2);
                    }
                    object = ((JSONObject)object2).toString();
                    object3 = StandardCharsets.UTF_8;
                    int n11 = ((Object)(object = (Object)((String)object).getBytes((Charset)object3))).length;
                    if (n11 > (n9 = 2000)) {
                        object2 = Locale.getDefault();
                        object3 = "custom param is too long,limit is 2000 bytes(now is %d bytes)";
                        object = n11;
                        objectArray2 = new Object[n8];
                        objectArray2[0] = object;
                        object = String.format((Locale)object2, (String)object3, objectArray2);
                        com.transsion.athena.taaneh.aethna.b((String)object);
                        object2 = new JSONObject();
                        object3 = "errorMsg";
                        ((JSONObject)object2).put((String)object3, object);
                        objectArray.put(string2, object2);
                    } else {
                        objectArray.put(string2, object2);
                    }
                }
            }
            object = "eparam";
            objectArray = objectArray.toString();
            jSONObject.put((String)object, objectArray);
            return;
        }
        String string4 = exception2.getMessage();
        objectArray = new Object[n8];
        objectArray[0] = string4;
        string4 = "Insert common params exception : %s";
        com.transsion.athena.taaneh.aethna.b(string4, objectArray);
    }

    public static /* synthetic */ void d(anateh anateh2) {
        hatnea.a(anateh2);
    }

    public static /* synthetic */ void e(SparseArray sparseArray) {
        hatnea.a(sparseArray);
    }

    public void a() {
        int n8;
        Object object;
        Object object2;
        Object object3;
        boolean bl;
        Object object4 = aethna.b();
        long l8 = System.currentTimeMillis();
        long l9 = SystemClock.elapsedRealtime();
        long l10 = ((aethna)object4).a(l8, l9);
        object4 = this.e.iterator();
        boolean bl2 = false;
        String string2 = null;
        int n9 = 0;
        Object object5 = null;
        boolean bl3 = false;
        Object object6 = null;
        while (bl = object4.hasNext()) {
            object3 = (AppIdData)object4.next();
            object2 = ((AppIdData)object3).c;
            boolean bl4 = TextUtils.isEmpty((CharSequence)object2);
            if (bl4 || !(bl4 = TextUtils.equals((CharSequence)(object2 = ((AppIdData)object3).f), (CharSequence)(object = this.d)))) continue;
            if (object6 == null) {
                ++n9;
                object6 = object3;
                continue;
            }
            object2 = ((AppIdData)object6).c;
            object3 = ((AppIdData)object3).c;
            bl = TextUtils.equals((CharSequence)object2, (CharSequence)object3);
            if (bl) continue;
            ++n9;
            break;
        }
        if (n9 != (n8 = 1)) {
            if (n9 > n8) {
                object4 = new ArrayList();
                object5 = this.e.iterator();
                while (bl3 = object5.hasNext()) {
                    object6 = (AppIdData)object5.next();
                    object3 = ((AppIdData)object6).c;
                    bl = TextUtils.isEmpty((CharSequence)object3);
                    if (bl || !(bl = TextUtils.equals((CharSequence)(object3 = ((AppIdData)object6).f), (CharSequence)(object2 = this.d)))) continue;
                    ((ArrayList)object4).add(object6);
                }
                object5 = com.transsion.athena.data.anateh.aethna.a(AthenaAnalytics.J());
                ((com.transsion.athena.data.anateh.aethna)object5).a((List)object4);
            }
            bl3 = false;
            object6 = null;
        }
        object4 = com.transsion.athena.aethna.athena.c();
        n8 = ((com.transsion.athena.aethna.athena)object4).e();
        long l11 = n8;
        long l12 = 1000L;
        long l13 = l11 * l12;
        if (object6 != null) {
            object4 = ((AppIdData)object6).c;
            l8 = 0L;
            object4 = this.a(l8, (String)object4);
            string2 = (String)((Pair)object4).second;
            object = string2;
            object = (List)((Object)string2);
            bl2 = com.transsion.athena.config.data.model.anehat.b((Collection)object);
            if (bl2) {
                Object object7 = object4 = ((Pair)object4).first;
                object7 = (String)object4;
                int n10 = ((AppIdData)object6).d;
                object2 = this;
                this.a((List)object, (String)object7, l10, l13, n10);
            }
        } else {
            object4 = this.a(l10, null);
            String string3 = string2 = (String)((Pair)object4).first;
            string3 = string2;
            object = object4 = ((Pair)object4).second;
            object = (List)object4;
            n8 = com.transsion.athena.config.data.model.anehat.b((Collection)object) ? 1 : 0;
            if (n8 != 0) {
                boolean bl5 = false;
                object2 = this;
                this.a((List)object, string3, l10, l13, 0);
            }
        }
    }

    protected String c() {
        String string2;
        block8: {
            String string3 = null;
            int n8 = 1;
            Object object = this.d;
            boolean bl = TextUtils.isEmpty((CharSequence)object);
            string2 = "Default";
            if (bl) {
                return string2;
            }
            object = this.d;
            String string4 = "//";
            object = ((String)object).split(string4);
            int n9 = ((String[])object).length;
            if (n9 <= 0) break block8;
            object = object[n8];
            string4 = "\\.";
            object = ((String)object).split(string4);
            try {
                return object[0];
            }
            catch (Exception exception) {
                object = exception.getMessage();
                Object[] objectArray = new Object[n8];
                objectArray[0] = object;
                string3 = "get domain exception : %s";
                com.transsion.athena.taaneh.aethna.b(string3, objectArray);
            }
        }
        return string2;
    }
}

