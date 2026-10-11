package com.transsion.room.helper;

import com.transsion.room.api.bean.LocationPlace;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.room.helper.LocationPlaceHelper$searchNearbyPlaces$1", f = "LocationPlaceHelper.kt", l = {574, 578}, m = "invokeSuspend")
/* compiled from: source */
final class LocationPlaceHelper$searchNearbyPlaces$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $apiKey;
    final /* synthetic */ Function1<List<LocationPlace>, Unit> $callback;
    final /* synthetic */ Double $curLat;
    final /* synthetic */ Double $curLon;
    final /* synthetic */ String $location;
    final /* synthetic */ int $radius;
    Object L$0;
    Object L$1;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    LocationPlaceHelper$searchNearbyPlaces$1(String str, int i11, String str2, Double d11, Double d12, Function1<? super List<LocationPlace>, Unit> function1, Continuation<? super LocationPlaceHelper$searchNearbyPlaces$1> continuation) {
        super(2, continuation);
        this.$location = str;
        this.$radius = i11;
        this.$apiKey = str2;
        this.$curLat = d11;
        this.$curLon = d12;
        this.$callback = function1;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LocationPlaceHelper$searchNearbyPlaces$1(this.$location, this.$radius, this.$apiKey, this.$curLat, this.$curLon, this.$callback, continuation);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v38, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v11, resolved type: okhttp3.Response} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x021e A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x021f  */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x0240  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r26) {
        /*
            r25 = this;
            r1 = r25
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r0 = r1.label
            r3 = 2
            r5 = 1
            if (r0 == 0) goto L_0x0036
            if (r0 == r5) goto L_0x0028
            if (r0 != r3) goto L_0x0020
            java.lang.Object r0 = r1.L$1
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            java.lang.Object r2 = r1.L$0
            okhttp3.Response r2 = (okhttp3.Response) r2
            kotlin.ResultKt.b(r26)     // Catch:{ all -> 0x001d }
            goto L_0x0220
        L_0x001d:
            r0 = move-exception
            goto L_0x0248
        L_0x0020:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r2)
            throw r0
        L_0x0028:
            java.lang.Object r0 = r1.L$0
            r5 = r0
            okhttp3.Response r5 = (okhttp3.Response) r5
            kotlin.ResultKt.b(r26)     // Catch:{ all -> 0x0032 }
            goto L_0x01d7
        L_0x0032:
            r0 = move-exception
            r4 = r5
            goto L_0x0205
        L_0x0036:
            kotlin.ResultKt.b(r26)
            java.lang.String r0 = r1.$location
            int r6 = r1.$radius
            java.lang.String r7 = r1.$apiKey
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.String r9 = "https://maps.googleapis.com/maps/api/place/nearbysearch/json?location="
            r8.append(r9)
            r8.append(r0)
            java.lang.String r0 = "&radius="
            r8.append(r0)
            r8.append(r6)
            java.lang.String r0 = "&key="
            r8.append(r0)
            r8.append(r7)
            java.lang.String r0 = r8.toString()
            okhttp3.OkHttpClient$Builder r6 = new okhttp3.OkHttpClient$Builder
            r6.<init>()
            java.util.concurrent.TimeUnit r7 = java.util.concurrent.TimeUnit.MILLISECONDS
            r8 = 10000(0x2710, double:4.9407E-320)
            okhttp3.OkHttpClient$Builder r6 = r6.connectTimeout(r8, r7)
            okhttp3.OkHttpClient$Builder r6 = r6.writeTimeout(r8, r7)
            okhttp3.OkHttpClient$Builder r6 = r6.readTimeout(r8, r7)
            okhttp3.OkHttpClient r6 = r6.build()
            okhttp3.Request$Builder r7 = new okhttp3.Request$Builder
            r7.<init>()
            okhttp3.Request$Builder r7 = r7.url((java.lang.String) r0)
            okhttp3.Request r7 = r7.build()
            lg.a$a r8 = lg.a.f27369a
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.String r10 = "searchNearbyPlaces url: "
            r9.append(r10)
            r9.append(r0)
            java.lang.String r10 = r9.toString()
            r12 = 4
            r13 = 0
            java.lang.String r9 = "LocationP"
            r11 = 0
            lg.a.C0299a.f(r8, r9, r10, r11, r12, r13)
            okhttp3.Call r0 = r6.newCall(r7)     // Catch:{ all -> 0x0203 }
            okhttp3.Response r6 = com.google.firebase.perf.network.FirebasePerfOkHttpClient.execute(r0)     // Catch:{ all -> 0x0203 }
            boolean r0 = r6.isSuccessful()     // Catch:{ all -> 0x01df }
            if (r0 == 0) goto L_0x01eb
            okhttp3.ResponseBody r0 = r6.body()     // Catch:{ all -> 0x01df }
            if (r0 == 0) goto L_0x01e2
            java.lang.String r0 = r0.string()     // Catch:{ all -> 0x01df }
            if (r0 == 0) goto L_0x01e2
            org.json.JSONObject r7 = new org.json.JSONObject     // Catch:{ all -> 0x01df }
            r7.<init>(r0)     // Catch:{ all -> 0x01df }
            java.lang.String r0 = "results"
            org.json.JSONArray r7 = r7.getJSONArray(r0)     // Catch:{ all -> 0x01df }
            java.util.ArrayList r8 = new java.util.ArrayList     // Catch:{ all -> 0x01df }
            r8.<init>()     // Catch:{ all -> 0x01df }
            int r9 = r7.length()     // Catch:{ all -> 0x01df }
            r0 = 0
            r10 = r0
        L_0x00d1:
            if (r10 >= r9) goto L_0x01ba
            org.json.JSONObject r0 = r7.getJSONObject(r10)     // Catch:{ all -> 0x018c }
            java.lang.String r11 = "name"
            java.lang.String r11 = r0.getString(r11)     // Catch:{ all -> 0x018c }
            java.lang.String r12 = "vicinity"
            java.lang.String r12 = r0.getString(r12)     // Catch:{ all -> 0x018c }
            java.lang.String r13 = "geometry"
            org.json.JSONObject r0 = r0.getJSONObject(r13)     // Catch:{ all -> 0x018c }
            java.lang.String r13 = "location"
            org.json.JSONObject r0 = r0.getJSONObject(r13)     // Catch:{ all -> 0x018c }
            java.lang.String r13 = "lat"
            double r13 = r0.getDouble(r13)     // Catch:{ all -> 0x018c }
            java.lang.String r15 = "lng"
            r26 = r6
            double r5 = r0.getDouble(r15)     // Catch:{ all -> 0x018a }
            ak.s r0 = ak.s.f50109a     // Catch:{ all -> 0x018a }
            java.lang.Double r15 = r1.$curLat     // Catch:{ all -> 0x018a }
            double r15 = r15.doubleValue()     // Catch:{ all -> 0x018a }
            java.lang.Double r3 = r1.$curLon     // Catch:{ all -> 0x018a }
            double r17 = r3.doubleValue()     // Catch:{ all -> 0x018a }
            r23 = r13
            r14 = r0
            r19 = r23
            r21 = r5
            java.lang.String r0 = r14.a(r15, r17, r19, r21)     // Catch:{ all -> 0x018a }
            com.transsion.room.api.bean.LocationPlace r3 = new com.transsion.room.api.bean.LocationPlace     // Catch:{ all -> 0x018a }
            r18 = 15
            r19 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r13 = r3
            r13.<init>(r14, r15, r16, r17, r18, r19)     // Catch:{ all -> 0x018a }
            r3.setName(r11)     // Catch:{ all -> 0x018a }
            r3.setAddress(r12)     // Catch:{ all -> 0x018a }
            r3.setDistance(r0)     // Catch:{ all -> 0x018a }
            java.lang.Double r13 = kotlin.coroutines.jvm.internal.Boxing.b(r23)     // Catch:{ all -> 0x018a }
            r3.setLat(r13)     // Catch:{ all -> 0x018a }
            java.lang.Double r13 = kotlin.coroutines.jvm.internal.Boxing.b(r5)     // Catch:{ all -> 0x018a }
            r3.setLon(r13)     // Catch:{ all -> 0x018a }
            lg.a$a r14 = lg.a.f27369a     // Catch:{ all -> 0x018a }
            java.lang.String r15 = "LocationP"
            java.lang.StringBuilder r13 = new java.lang.StringBuilder     // Catch:{ all -> 0x018a }
            r13.<init>()     // Catch:{ all -> 0x018a }
            java.lang.String r4 = "====place list name: "
            r13.append(r4)     // Catch:{ all -> 0x018a }
            r13.append(r11)     // Catch:{ all -> 0x018a }
            java.lang.String r4 = ", distance: "
            r13.append(r4)     // Catch:{ all -> 0x018a }
            r13.append(r0)     // Catch:{ all -> 0x018a }
            java.lang.String r0 = ", address: "
            r13.append(r0)     // Catch:{ all -> 0x018a }
            r13.append(r12)     // Catch:{ all -> 0x018a }
            java.lang.String r0 = ", lat:"
            r13.append(r0)     // Catch:{ all -> 0x018a }
            r11 = r23
            r13.append(r11)     // Catch:{ all -> 0x018a }
            java.lang.String r0 = ", lng:"
            r13.append(r0)     // Catch:{ all -> 0x018a }
            r13.append(r5)     // Catch:{ all -> 0x018a }
            java.lang.String r0 = ")"
            r13.append(r0)     // Catch:{ all -> 0x018a }
            java.lang.String r16 = r13.toString()     // Catch:{ all -> 0x018a }
            r18 = 4
            r19 = 0
            r17 = 0
            lg.a.C0299a.v(r14, r15, r16, r17, r18, r19)     // Catch:{ all -> 0x018a }
            boolean r0 = r8.add(r3)     // Catch:{ all -> 0x018a }
            kotlin.coroutines.jvm.internal.Boxing.a(r0)     // Catch:{ all -> 0x018a }
            goto L_0x01ae
        L_0x018a:
            r0 = move-exception
            goto L_0x018f
        L_0x018c:
            r0 = move-exception
            r26 = r6
        L_0x018f:
            lg.a$a r11 = lg.a.f27369a     // Catch:{ all -> 0x01b6 }
            java.lang.String r12 = "LocationP"
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x01b6 }
            r3.<init>()     // Catch:{ all -> 0x01b6 }
            java.lang.String r4 = "place error2: "
            r3.append(r4)     // Catch:{ all -> 0x01b6 }
            r3.append(r0)     // Catch:{ all -> 0x01b6 }
            java.lang.String r13 = r3.toString()     // Catch:{ all -> 0x01b6 }
            r15 = 4
            r16 = 0
            r14 = 0
            lg.a.C0299a.l(r11, r12, r13, r14, r15, r16)     // Catch:{ all -> 0x01b6 }
            r0.printStackTrace()     // Catch:{ all -> 0x01b6 }
        L_0x01ae:
            int r10 = r10 + 1
            r6 = r26
            r3 = 2
            r5 = 1
            goto L_0x00d1
        L_0x01b6:
            r0 = move-exception
            r4 = r26
            goto L_0x0205
        L_0x01ba:
            r26 = r6
            kotlinx.coroutines.a2 r0 = kotlinx.coroutines.y0.c()     // Catch:{ all -> 0x01b6 }
            com.transsion.room.helper.LocationPlaceHelper$searchNearbyPlaces$1$1 r3 = new com.transsion.room.helper.LocationPlaceHelper$searchNearbyPlaces$1$1     // Catch:{ all -> 0x01b6 }
            kotlin.jvm.functions.Function1<java.util.List<com.transsion.room.api.bean.LocationPlace>, kotlin.Unit> r4 = r1.$callback     // Catch:{ all -> 0x01b6 }
            r5 = 0
            r3.<init>(r4, r8, r5)     // Catch:{ all -> 0x01b6 }
            r4 = r26
            r1.L$0 = r4     // Catch:{ all -> 0x01dd }
            r5 = 1
            r1.label = r5     // Catch:{ all -> 0x01dd }
            java.lang.Object r0 = kotlinx.coroutines.i.g(r0, r3, r1)     // Catch:{ all -> 0x01dd }
            if (r0 != r2) goto L_0x01d6
            return r2
        L_0x01d6:
            r5 = r4
        L_0x01d7:
            if (r5 == 0) goto L_0x0243
            r5.close()
            goto L_0x0243
        L_0x01dd:
            r0 = move-exception
            goto L_0x0205
        L_0x01df:
            r0 = move-exception
            r4 = r6
            goto L_0x0205
        L_0x01e2:
            r4 = r6
            java.io.IOException r0 = new java.io.IOException     // Catch:{ all -> 0x01dd }
            java.lang.String r3 = "Response null"
            r0.<init>(r3)     // Catch:{ all -> 0x01dd }
            throw r0     // Catch:{ all -> 0x01dd }
        L_0x01eb:
            r4 = r6
            java.io.IOException r0 = new java.io.IOException     // Catch:{ all -> 0x01dd }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x01dd }
            r3.<init>()     // Catch:{ all -> 0x01dd }
            java.lang.String r5 = "Unexpected code "
            r3.append(r5)     // Catch:{ all -> 0x01dd }
            r3.append(r4)     // Catch:{ all -> 0x01dd }
            java.lang.String r3 = r3.toString()     // Catch:{ all -> 0x01dd }
            r0.<init>(r3)     // Catch:{ all -> 0x01dd }
            throw r0     // Catch:{ all -> 0x01dd }
        L_0x0203:
            r0 = move-exception
            r4 = 0
        L_0x0205:
            kotlinx.coroutines.a2 r3 = kotlinx.coroutines.y0.c()     // Catch:{ all -> 0x0246 }
            com.transsion.room.helper.LocationPlaceHelper$searchNearbyPlaces$1$2 r5 = new com.transsion.room.helper.LocationPlaceHelper$searchNearbyPlaces$1$2     // Catch:{ all -> 0x0246 }
            kotlin.jvm.functions.Function1<java.util.List<com.transsion.room.api.bean.LocationPlace>, kotlin.Unit> r6 = r1.$callback     // Catch:{ all -> 0x0246 }
            r7 = 0
            r5.<init>(r6, r7)     // Catch:{ all -> 0x0246 }
            r1.L$0 = r4     // Catch:{ all -> 0x0246 }
            r1.L$1 = r0     // Catch:{ all -> 0x0246 }
            r6 = 2
            r1.label = r6     // Catch:{ all -> 0x0246 }
            java.lang.Object r3 = kotlinx.coroutines.i.g(r3, r5, r1)     // Catch:{ all -> 0x0246 }
            if (r3 != r2) goto L_0x021f
            return r2
        L_0x021f:
            r2 = r4
        L_0x0220:
            lg.a$a r3 = lg.a.f27369a     // Catch:{ all -> 0x001d }
            java.lang.String r4 = "LocationP"
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ all -> 0x001d }
            r5.<init>()     // Catch:{ all -> 0x001d }
            java.lang.String r6 = "place error: "
            r5.append(r6)     // Catch:{ all -> 0x001d }
            r5.append(r0)     // Catch:{ all -> 0x001d }
            java.lang.String r5 = r5.toString()     // Catch:{ all -> 0x001d }
            r7 = 4
            r8 = 0
            r6 = 0
            lg.a.C0299a.l(r3, r4, r5, r6, r7, r8)     // Catch:{ all -> 0x001d }
            r0.printStackTrace()     // Catch:{ all -> 0x001d }
            if (r2 == 0) goto L_0x0243
            r2.close()
        L_0x0243:
            kotlin.Unit r0 = kotlin.Unit.f74408a
            return r0
        L_0x0246:
            r0 = move-exception
            r2 = r4
        L_0x0248:
            if (r2 == 0) goto L_0x024d
            r2.close()
        L_0x024d:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.room.helper.LocationPlaceHelper$searchNearbyPlaces$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((LocationPlaceHelper$searchNearbyPlaces$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
