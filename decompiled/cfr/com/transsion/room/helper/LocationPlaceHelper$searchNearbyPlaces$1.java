/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.helper;

import ak.s;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import com.transsion.room.api.bean.LocationPlace;
import com.transsion.room.helper.LocationPlaceHelper$searchNearbyPlaces$1$1;
import com.transsion.room.helper.LocationPlaceHelper$searchNearbyPlaces$1$2;
import java.io.IOException;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;
import lg.a;
import lg.a$a;
import okhttp3.Call;
import okhttp3.OkHttpClient$Builder;
import okhttp3.Request;
import okhttp3.Request$Builder;
import okhttp3.Response;
import org.json.JSONObject;

final class LocationPlaceHelper$searchNearbyPlaces$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $apiKey;
    final /* synthetic */ Function1 $callback;
    final /* synthetic */ Double $curLat;
    final /* synthetic */ Double $curLon;
    final /* synthetic */ String $location;
    final /* synthetic */ int $radius;
    Object L$0;
    Object L$1;
    int label;

    LocationPlaceHelper$searchNearbyPlaces$1(String string2, int n8, String string3, Double d9, Double d10, Function1 function1, Continuation continuation) {
        this.$location = string2;
        this.$radius = n8;
        this.$apiKey = string3;
        this.$curLat = d9;
        this.$curLon = d10;
        this.$callback = function1;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        String string2 = this.$location;
        int n8 = this.$radius;
        String string3 = this.$apiKey;
        Double d9 = this.$curLat;
        Double d10 = this.$curLon;
        Function1 function1 = this.$callback;
        object = new LocationPlaceHelper$searchNearbyPlaces$1(string2, n8, string3, d9, d10, function1, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (LocationPlaceHelper$searchNearbyPlaces$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((LocationPlaceHelper$searchNearbyPlaces$1)object).invokeSuspend(object2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object var1_1) {
        block31: {
            block28: {
                block27: {
                    block30: {
                        block29: {
                            block33: {
                                var2_2 = this;
                                var3_3 = IntrinsicsKt.f();
                                var4_4 = this.label;
                                var5_5 = 2 != 0;
                                var6_6 = true;
                                if (!var4_4) break block33;
                                if (var4_4 != var6_6) {
                                    if (var4_4 != var5_5) {
                                        var7_9 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                        throw var7_9;
                                    }
                                    var7_7 = (Throwable)this.L$1;
                                    var3_3 = (Response)this.L$0;
                                    ResultKt.b(var1_1);
                                    ** GOTO lbl-1000
                                } else {
                                    var8_21 = var7_10 = this.L$0;
                                    var8_21 = (Response)var7_10;
                                    try {
                                        ResultKt.b(var1_1);
                                        break block27;
                                    }
                                    catch (Throwable var7_11) {
                                        var9_23 = var8_21;
                                        break block28;
                                    }
                                }
                            }
                            ResultKt.b(var1_1);
                            var7_12 = this.$location;
                            var10_25 = this.$radius;
                            var11_26 = this.$apiKey;
                            var12_27 = new ArrayList<Object>();
                            var12_27.append("https://maps.googleapis.com/maps/api/place/nearbysearch/json?location=");
                            var12_27.append((String)var7_12);
                            var12_27.append("&radius=");
                            var12_27.append(var10_25);
                            var12_27.append("&key=");
                            var12_27.append((String)var11_26);
                            var7_12 = var12_27.toString();
                            var13_28 = new OkHttpClient$Builder();
                            var11_26 = TimeUnit.MILLISECONDS;
                            var14_29 = 10000L;
                            var13_28 = var13_28.connectTimeout(var14_29, (TimeUnit)var11_26).writeTimeout(var14_29, (TimeUnit)var11_26).readTimeout(var14_29, (TimeUnit)var11_26).build();
                            var11_26 = new Request$Builder();
                            var11_26 = var11_26.url((String)var7_12).build();
                            var12_27 = a.a;
                            var16_30 /* !! */  = new StringBuilder();
                            var16_30 /* !! */ .append("searchNearbyPlaces url: ");
                            var16_30 /* !! */ .append((String)var7_12);
                            var17_31 = var16_30 /* !! */ .toString();
                            var18_32 = 4;
                            var19_33 = null;
                            var16_30 /* !! */  = "LocationP";
                            var20_34 = null;
                            a$a.f((a$a)var12_27, (String)var16_30 /* !! */ , var17_31, false, var18_32, null);
                            var7_12 = var13_28.newCall((Request)var11_26);
                            var13_28 = FirebasePerfOkHttpClient.execute((Call)var7_12);
                            try {
                                var4_4 = var13_28.isSuccessful();
                                if (var4_4) {
                                    var7_12 = var13_28.body();
                                    if (var7_12 == null || (var7_12 = var7_12.string()) == null) break block29;
                                    var11_26 = new JSONObject((String)var7_12);
                                    var7_12 = "results";
                                    var11_26 = var11_26.getJSONArray((String)var7_12);
                                    var12_27 = new ArrayList<Object>();
                                    var21_35 = var11_26.length();
                                    var4_4 = false;
                                    var7_12 = null;
                                    var17_31 = null;
                                    break block30;
                                }
                                ** GOTO lbl88
                            }
                            catch (Throwable var7_17) {
                                var9_23 = var13_28;
                                break block28;
                            }
                        }
                        var9_23 = var13_28;
                        var31_43 = "Response null";
                        var7_12 = new IOException(var31_43);
                        throw var7_12;
lbl88:
                        // 1 sources

                        var9_24 = var13_28;
                        var31_44 /* !! */  = new StringBuilder();
                        var8_22 = "Unexpected code ";
                        var31_44 /* !! */ .append(var8_22);
                        var31_44 /* !! */ .append(var13_28);
                        var31_44 /* !! */  = var31_44 /* !! */ .toString();
                        var7_12 = new IOException((String)var31_44 /* !! */ );
                        throw var7_12;
                        catch (Throwable var7_18) {
                            var9_23 = null;
                        }
                        break block28;
                        catch (Throwable var7_8) {
                            break block31;
                        }
                    }
                    for (var22_36 = 0; var22_36 < var21_35; ++var22_36) {
                        block32: {
                            var7_12 = var11_26.getJSONObject(var22_36);
                            var20_34 = "name";
                            var20_34 = var7_12.getString((String)var20_34);
                            var23_37 = "vicinity";
                            var23_37 = var7_12.getString(var23_37);
                            var19_33 = "geometry";
                            var7_12 = var7_12.getJSONObject((String)var19_33);
                            var19_33 = "location";
                            var7_12 = var7_12.getJSONObject((String)var19_33);
                            var19_33 = "lat";
                            var24_38 = var7_12.getDouble((String)var19_33);
                            var26_39 = "lng";
                            var1_1 = var13_28;
                            try {
                                var27_40 = var7_12.getDouble((String)var26_39);
                                var7_12 = s.a;
                                var26_39 = var2_2.$curLat;
                                var29_41 = var26_39.doubleValue();
                                var31_42 = var2_2.$curLon;
                                var32_45 = var31_42.doubleValue();
                                var34_46 = var7_12;
                                var7_12 = var7_12.a(var29_41, var32_45, var24_38, var27_40);
                                var35_47 = 15;
                                var34_46 = null;
                                var36_48 = 0;
                                var26_39 = null;
                                var37_49 = null;
                                var19_33 = var31_42;
                                var31_42 = new LocationPlace(null, null, null, null, var35_47, null);
                                var31_42.setName((String)var20_34);
                                var31_42.setAddress(var23_37);
                                var31_42.setDistance((String)var7_12);
                                var19_33 = Boxing.b(var24_38);
                                var31_42.setLat((Double)var19_33);
                                var19_33 = Boxing.b(var27_40);
                                var31_42.setLon((Double)var19_33);
                                var34_46 = a.a;
                                var26_39 = "LocationP";
                                var19_33 = new StringBuilder();
                                var9_23 = "====place list name: ";
                                var19_33.append((String)var9_23);
                                var19_33.append((String)var20_34);
                                var9_23 = ", distance: ";
                                var19_33.append((String)var9_23);
                                var19_33.append((String)var7_12);
                                var7_12 = ", address: ";
                                var19_33.append((String)var7_12);
                                var19_33.append(var23_37);
                                var7_12 = ", lat:";
                                var19_33.append((String)var7_12);
                                var19_33.append(var24_38);
                                var7_12 = ", lng:";
                                var19_33.append((String)var7_12);
                                var19_33.append(var27_40);
                                var7_12 = ")";
                                var19_33.append((String)var7_12);
                                var37_49 = var19_33.toString();
                                var35_47 = 4;
                                a$a.v((a$a)var34_46, (String)var26_39, var37_49, false, var35_47, null);
                                var4_4 = var12_27.add(var31_42);
                                Boxing.a(var4_4);
                                ** GOTO lbl200
                            }
                            catch (Throwable var7_13) {
                                break block32;
                            }
                            catch (Throwable var7_14) {
                                var1_1 = var13_28;
                            }
                        }
                        try {
                            var20_34 = a.a;
                            var23_37 = "LocationP";
                            var31_42 = new StringBuilder();
                            var9_23 = "place error2: ";
                            var31_42.append((String)var9_23);
                            var31_42.append(var7_12);
                            var19_33 = var31_42.toString();
                            var36_48 = 4;
                            var37_49 = null;
                            var34_46 = null;
                            a$a.l((a$a)var20_34, var23_37, (String)var19_33, false, var36_48, null);
                            var7_12.printStackTrace();
lbl200:
                            // 2 sources

                            var13_28 = var1_1;
                            var5_5 = 2 != 0;
                            var6_6 = true;
                            continue;
                        }
                        catch (Throwable var7_15) {
                            var9_23 = var1_1;
                            break block28;
                        }
                    }
                    var1_1 = var13_28;
                    var7_12 = y0.c();
                    var9_23 = var2_2.$callback;
                    var6_6 = false;
                    var8_21 = null;
                    var31_42 = new LocationPlaceHelper$searchNearbyPlaces$1$1((Function1)var9_23, var12_27, null);
                    var9_23 = var13_28;
                    try {
                        var2_2.L$0 = var13_28;
                        var6_6 = true;
                        var2_2.label = var6_6;
                        var7_12 = i.g((CoroutineContext)var7_12, (Function2)var31_42, var2_2);
                        if (var7_12 == var3_3) {
                            return var3_3;
                        }
                        var8_21 = var13_28;
                    }
                    catch (Throwable var7_16) {}
                }
                if (var8_21 == null) return Unit.a;
                var8_21.close();
                return Unit.a;
            }
            try {
                var31_42 = y0.c();
                var13_28 = var2_2.$callback;
                var38_50 = 0;
                var11_26 = null;
                var8_21 = new LocationPlaceHelper$searchNearbyPlaces$1$2((Function1)var13_28, null);
                var2_2.L$0 = var9_23;
                var2_2.L$1 = var7_7;
                var2_2.label = var10_25 = 2;
                var31_42 = i.g((CoroutineContext)var31_42, (Function2)var8_21, var2_2);
                if (var31_42 == var3_3) {
                    return var3_3;
                }
                var3_3 = var9_23;
            }
            catch (Throwable var7_19) {
                var3_3 = var9_23;
            }
lbl-1000:
            // 2 sources

            {
                var31_42 = a.a;
                var9_23 = "LocationP";
                var8_21 = new StringBuilder();
                var13_28 = "place error: ";
                var8_21.append((String)var13_28);
                var8_21.append(var7_7);
                var8_21 = var8_21.toString();
                var38_50 = 4;
                var12_27 = null;
                var10_25 = 0;
                var13_28 = null;
                a$a.l((a$a)var31_42, (String)var9_23, (String)var8_21, false, var38_50, null);
                var7_7.printStackTrace();
                if (var3_3 == null) return Unit.a;
                var3_3.close();
            }
            return Unit.a;
        }
        if (var3_3 == null) throw var7_20;
        var3_3.close();
        throw var7_20;
    }
}

