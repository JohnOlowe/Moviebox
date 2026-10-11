/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.helper;

import ak.s;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.libraries.places.api.model.PlaceLikelihood;
import com.google.android.libraries.places.api.net.FindCurrentPlaceResponse;
import com.transsion.room.api.bean.LocationPlace;
import java.util.ArrayList;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import lg.a$a;

final class LocationPlaceHelper$getNearbyPlacesWithDetailApi$1$result$1$a
implements OnCompleteListener {
    final /* synthetic */ Continuation a;
    final /* synthetic */ LatLng b;

    LocationPlaceHelper$getNearbyPlacesWithDetailApi$1$result$1$a(Continuation continuation, LatLng latLng) {
        this.a = continuation;
        this.b = latLng;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void onComplete(Task var1_1) {
        block19: {
            block18: {
                block21: {
                    block22: {
                        block20: {
                            block17: {
                                var2_2 = this;
                                var3_3 = "task";
                                var4_8 = var1_1;
                                Intrinsics.h(var1_1, (String)var3_3);
                                var5_9 = var1_1.isSuccessful();
                                var6_10 = null;
                                if (!var5_9) {
                                    var3_3 = var1_1.getException();
                                    if (var3_3 == null) return;
                                    var4_8 = this.a;
                                    var7_11 = lg.a.a;
                                    var3_3 = var3_3.getMessage();
                                    var8_13 /* !! */  = new StringBuilder();
                                    var8_13 /* !! */ .append("place fail: ");
                                    var8_13 /* !! */ .append((String)var3_3);
                                    var9_15 = var8_13 /* !! */ .toString();
                                    var10_17 = 4;
                                    var11_19 = null;
                                    var8_13 /* !! */  = "LocationP";
                                    var12_21 = false;
                                    var13_23 = null;
                                    a$a.f(var7_11, (String)var8_13 /* !! */ , var9_15, false, var10_17, null);
                                    var3_3 = Result.constructor-impl(null);
                                    var4_8.resumeWith(var3_3);
                                    return;
                                }
                                var3_3 = (FindCurrentPlaceResponse)var1_1.getResult();
                                if (var3_3 == null) {
                                    a$a.f(lg.a.a, "LocationP", "place fail:response null", false, 4, null);
                                    var3_3 = this.a;
                                    var4_8 = Result.constructor-impl(null);
                                    var3_3.resumeWith(var4_8);
                                    return;
                                }
                                try {
                                    var4_8 = new ArrayList();
                                    var7_12 = lg.a.a;
                                    var8_14 = "LocationP";
                                    var9_16 = var3_3.getPlaceLikelihoods();
                                    var14_25 = var9_16.size();
                                    var13_24 = new StringBuilder();
                                    var15_26 = "getNearbyPlaces --size:";
                                    var13_24.append((String)var15_26);
                                    var13_24.append(var14_25);
                                    var9_16 = var13_24.toString();
                                    var10_18 = 4;
                                    var11_20 /* !! */  = null;
                                    var12_22 = 0;
                                    var13_24 = null;
                                    a$a.f((a$a)var7_12, (String)var8_14, (String)var9_16, false, var10_18, null);
                                    var3_3 = var3_3.getPlaceLikelihoods();
                                    var7_12 = var3_3.iterator();
lbl55:
                                    // 2 sources

                                    while (var5_9 = var7_12.hasNext()) {
                                        var3_3 = var7_12.next();
                                        var3_3 = (PlaceLikelihood)var3_3;
                                        break block17;
                                    }
                                    break block18;
                                }
                                catch (Throwable var3_6) {
                                    break block19;
                                }
                            }
                            var3_3 = var3_3.getPlace();
                            var8_14 = var3_3.getLatLng();
                            var9_16 = var3_3.getName();
                            var3_3 = var3_3.getAddress();
                            if (var8_14 == null) break block20;
                            var13_24 = s.a;
                            var15_26 = var2_2.b;
                            var16_27 = var15_26.latitude;
                            var18_28 = var15_26.longitude;
                            var20_29 = var8_14.latitude;
                            var1_1 = var7_12;
                            {
                                catch (Throwable var3_5) {
                                    var1_1 = var7_12;
                                    break block21;
                                }
                                ** try [egrp 2[TRYBLOCK] [25 : 370->677)] { 
lbl80:
                                // 1 sources

                                var22_30 = var8_14.longitude;
                                var6_10 = var13_24.a(var16_27, var18_28, var20_29, var22_30);
                                break block22;
                            }
lbl83:
                            // 1 sources

                            catch (Throwable var3_4) {
                                break block21;
                            }
                        }
                        var1_1 = var7_12;
                        var6_10 = "<0.1m";
                    }
                    var13_24 = lg.a.a;
                    var15_26 = "LocationP";
                    if (var8_14 != null) {
                        var16_27 = var8_14.latitude;
                        var7_12 = var16_27;
                    } else {
                        var7_12 = null;
                    }
                    var11_20 /* !! */  = new StringBuilder();
                    var24_31 = "place list \u540d\u79f0: ";
                    var11_20 /* !! */ .append(var24_31);
                    var11_20 /* !! */ .append((String)var9_16);
                    var24_31 = ", \u8ddd\u79bb: ";
                    var11_20 /* !! */ .append(var24_31);
                    var11_20 /* !! */ .append((String)var6_10);
                    var24_31 = ", \u5730\u5740: ";
                    var11_20 /* !! */ .append(var24_31);
                    var11_20 /* !! */ .append((String)var3_3);
                    var24_31 = ",lat:";
                    var11_20 /* !! */ .append(var24_31);
                    var11_20 /* !! */ .append(var7_12);
                    var11_20 /* !! */  = var11_20 /* !! */ .toString();
                    var25_32 = 4;
                    var24_31 = null;
                    a$a.f((a$a)var13_24, (String)var15_26, (String)var11_20 /* !! */ , false, var25_32, null);
                    var26_33 = 15;
                    var7_12 = new LocationPlace(null, null, null, null, var26_33, null);
                    var7_12.setName((String)var9_16);
                    var7_12.setAddress((String)var3_3);
                    var7_12.setDistance((String)var6_10);
                    if (var8_14 != null) {
                        var27_34 = var8_14.latitude;
                        var3_3 = var27_34;
                    } else {
                        var5_9 = false;
                        var3_3 = null;
                    }
                    var7_12.setLat((Double)var3_3);
                    if (var8_14 != null) {
                        var29_35 = var8_14.longitude;
                        var3_3 = var29_35;
                    } else {
                        var5_9 = false;
                        var3_3 = null;
                    }
                    var7_12.setLon((Double)var3_3);
                    var4_8.add(var7_12);
lbl142:
                    // 2 sources

                    while (true) {
                        var7_12 = var1_1;
                        var6_10 = null;
                        ** GOTO lbl55
                        break;
                    }
                }
                var6_10 = lg.a.a;
                var7_12 = "LocationP";
                var8_14 = new StringBuilder();
                var9_16 = "place error2 :";
                var8_14.append((String)var9_16);
                var8_14.append(var3_3);
                var8_14 = var8_14.toString();
                var12_22 = 4;
                var10_18 = 0;
                var15_26 = null;
                var14_25 = 0;
                var9_16 = null;
                a$a.l((a$a)var6_10, (String)var7_12, (String)var8_14, false, var12_22, null);
                var3_3.printStackTrace();
                ** while (true)
            }
            var3_3 = var2_2.a;
            var4_8 = Result.constructor-impl(var4_8);
            var3_3.resumeWith(var4_8);
            return;
        }
        var4_8 = lg.a.a;
        var6_10 = new StringBuilder();
        var6_10.append("place error1 :");
        var6_10.append(var3_6);
        var7_12 = var6_10.toString();
        var14_25 = 4;
        var12_22 = 0;
        var13_24 = null;
        var6_10 = "LocationP";
        var8_14 = null;
        a$a.l((a$a)var4_8, (String)var6_10, (String)var7_12, false, var14_25, null);
        var3_7 = var2_2.a;
        var4_8 = Result.constructor-impl(null);
        var3_7.resumeWith(var4_8);
    }
}

