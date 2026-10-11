package com.transsion.room.helper;

import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.libraries.places.api.net.FindCurrentPlaceRequest;
import com.google.android.libraries.places.api.net.FindCurrentPlaceResponse;
import com.google.android.libraries.places.api.net.PlacesClient;
import com.transsion.room.api.bean.LocationPlace;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import lg.a;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/n0;", "", "Lcom/transsion/room/api/bean/LocationPlace;", "<anonymous>", "(Lkotlinx/coroutines/n0;)Ljava/util/List;"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.room.helper.LocationPlaceHelper$getNearbyPlacesWithDetailApi$1$result$1", f = "LocationPlaceHelper.kt", l = {411}, m = "invokeSuspend")
/* compiled from: source */
final class LocationPlaceHelper$getNearbyPlacesWithDetailApi$1$result$1 extends SuspendLambda implements Function2<n0, Continuation<? super List<LocationPlace>>, Object> {
    final /* synthetic */ LatLng $currentLatLng;
    final /* synthetic */ FindCurrentPlaceRequest $request;
    Object L$0;
    Object L$1;
    int label;

    /* compiled from: source */
    static final class a implements OnCompleteListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Continuation f60469a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ LatLng f60470b;

        a(Continuation continuation, LatLng latLng) {
            this.f60469a = continuation;
            this.f60470b = latLng;
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v13, resolved type: java.util.Iterator<com.google.android.libraries.places.api.model.PlaceLikelihood>} */
        /* JADX WARNING: type inference failed for: r4v4, types: [java.util.Iterator] */
        /* JADX WARNING: type inference failed for: r4v6 */
        /* JADX WARNING: Multi-variable type inference failed */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void onComplete(com.google.android.gms.tasks.Task r24) {
            /*
                r23 = this;
                r1 = r23
                java.lang.String r0 = "task"
                r2 = r24
                kotlin.jvm.internal.Intrinsics.h(r2, r0)
                boolean r0 = r24.isSuccessful()
                r3 = 0
                if (r0 != 0) goto L_0x003f
                java.lang.Exception r0 = r24.getException()
                if (r0 == 0) goto L_0x003e
                kotlin.coroutines.Continuation r2 = r1.f60469a
                lg.a$a r4 = lg.a.f27369a
                java.lang.String r0 = r0.getMessage()
                java.lang.StringBuilder r5 = new java.lang.StringBuilder
                r5.<init>()
                java.lang.String r6 = "place fail: "
                r5.append(r6)
                r5.append(r0)
                java.lang.String r6 = r5.toString()
                r8 = 4
                r9 = 0
                java.lang.String r5 = "LocationP"
                r7 = 0
                lg.a.C0299a.f(r4, r5, r6, r7, r8, r9)
                java.lang.Object r0 = kotlin.Result.m1constructorimpl(r3)
                r2.resumeWith(r0)
            L_0x003e:
                return
            L_0x003f:
                java.lang.Object r0 = r24.getResult()
                com.google.android.libraries.places.api.net.FindCurrentPlaceResponse r0 = (com.google.android.libraries.places.api.net.FindCurrentPlaceResponse) r0
                if (r0 != 0) goto L_0x005d
                lg.a$a r4 = lg.a.f27369a
                r8 = 4
                r9 = 0
                java.lang.String r5 = "LocationP"
                java.lang.String r6 = "place fail:response null"
                r7 = 0
                lg.a.C0299a.f(r4, r5, r6, r7, r8, r9)
                kotlin.coroutines.Continuation r0 = r1.f60469a
                java.lang.Object r2 = kotlin.Result.m1constructorimpl(r3)
                r0.resumeWith(r2)
                return
            L_0x005d:
                java.util.ArrayList r2 = new java.util.ArrayList     // Catch:{ all -> 0x0168 }
                r2.<init>()     // Catch:{ all -> 0x0168 }
                lg.a$a r4 = lg.a.f27369a     // Catch:{ all -> 0x0168 }
                java.lang.String r5 = "LocationP"
                java.util.List r6 = r0.getPlaceLikelihoods()     // Catch:{ all -> 0x0168 }
                int r6 = r6.size()     // Catch:{ all -> 0x0168 }
                java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ all -> 0x0168 }
                r7.<init>()     // Catch:{ all -> 0x0168 }
                java.lang.String r8 = "getNearbyPlaces --size:"
                r7.append(r8)     // Catch:{ all -> 0x0168 }
                r7.append(r6)     // Catch:{ all -> 0x0168 }
                java.lang.String r6 = r7.toString()     // Catch:{ all -> 0x0168 }
                r8 = 4
                r9 = 0
                r7 = 0
                lg.a.C0299a.f(r4, r5, r6, r7, r8, r9)     // Catch:{ all -> 0x0168 }
                java.util.List r0 = r0.getPlaceLikelihoods()     // Catch:{ all -> 0x0168 }
                java.util.Iterator r4 = r0.iterator()     // Catch:{ all -> 0x0168 }
            L_0x008d:
                boolean r0 = r4.hasNext()     // Catch:{ all -> 0x0168 }
                if (r0 == 0) goto L_0x016a
                java.lang.Object r0 = r4.next()     // Catch:{ all -> 0x0168 }
                com.google.android.libraries.places.api.model.PlaceLikelihood r0 = (com.google.android.libraries.places.api.model.PlaceLikelihood) r0     // Catch:{ all -> 0x0168 }
                com.google.android.libraries.places.api.model.Place r0 = r0.getPlace()     // Catch:{ all -> 0x00c5 }
                com.google.android.gms.maps.model.LatLng r5 = r0.getLatLng()     // Catch:{ all -> 0x00c5 }
                java.lang.String r6 = r0.getName()     // Catch:{ all -> 0x00c5 }
                java.lang.String r0 = r0.getAddress()     // Catch:{ all -> 0x00c5 }
                if (r5 == 0) goto L_0x00ca
                ak.s r7 = ak.s.f50109a     // Catch:{ all -> 0x00c5 }
                com.google.android.gms.maps.model.LatLng r8 = r1.f60470b     // Catch:{ all -> 0x00c5 }
                double r9 = r8.latitude     // Catch:{ all -> 0x00c5 }
                double r11 = r8.longitude     // Catch:{ all -> 0x00c5 }
                double r13 = r5.latitude     // Catch:{ all -> 0x00c5 }
                r24 = r4
                double r3 = r5.longitude     // Catch:{ all -> 0x00c2 }
                r8 = r9
                r10 = r11
                r12 = r13
                r14 = r3
                java.lang.String r3 = r7.a(r8, r10, r12, r14)     // Catch:{ all -> 0x00c2 }
                goto L_0x00ce
            L_0x00c2:
                r0 = move-exception
                goto L_0x0149
            L_0x00c5:
                r0 = move-exception
                r24 = r4
                goto L_0x0149
            L_0x00ca:
                r24 = r4
                java.lang.String r3 = "<0.1m"
            L_0x00ce:
                lg.a$a r7 = lg.a.f27369a     // Catch:{ all -> 0x00c2 }
                java.lang.String r8 = "LocationP"
                if (r5 == 0) goto L_0x00db
                double r9 = r5.latitude     // Catch:{ all -> 0x00c2 }
                java.lang.Double r4 = java.lang.Double.valueOf(r9)     // Catch:{ all -> 0x00c2 }
                goto L_0x00dc
            L_0x00db:
                r4 = 0
            L_0x00dc:
                java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch:{ all -> 0x00c2 }
                r9.<init>()     // Catch:{ all -> 0x00c2 }
                java.lang.String r10 = "place list 名称: "
                r9.append(r10)     // Catch:{ all -> 0x00c2 }
                r9.append(r6)     // Catch:{ all -> 0x00c2 }
                java.lang.String r10 = ", 距离: "
                r9.append(r10)     // Catch:{ all -> 0x00c2 }
                r9.append(r3)     // Catch:{ all -> 0x00c2 }
                java.lang.String r10 = ", 地址: "
                r9.append(r10)     // Catch:{ all -> 0x00c2 }
                r9.append(r0)     // Catch:{ all -> 0x00c2 }
                java.lang.String r10 = ",lat:"
                r9.append(r10)     // Catch:{ all -> 0x00c2 }
                r9.append(r4)     // Catch:{ all -> 0x00c2 }
                java.lang.String r9 = r9.toString()     // Catch:{ all -> 0x00c2 }
                r11 = 4
                r12 = 0
                r10 = 0
                lg.a.C0299a.f(r7, r8, r9, r10, r11, r12)     // Catch:{ all -> 0x00c2 }
                com.transsion.room.api.bean.LocationPlace r4 = new com.transsion.room.api.bean.LocationPlace     // Catch:{ all -> 0x00c2 }
                r21 = 15
                r22 = 0
                r17 = 0
                r18 = 0
                r19 = 0
                r20 = 0
                r16 = r4
                r16.<init>(r17, r18, r19, r20, r21, r22)     // Catch:{ all -> 0x00c2 }
                r4.setName(r6)     // Catch:{ all -> 0x00c2 }
                r4.setAddress(r0)     // Catch:{ all -> 0x00c2 }
                r4.setDistance(r3)     // Catch:{ all -> 0x00c2 }
                if (r5 == 0) goto L_0x0130
                double r6 = r5.latitude     // Catch:{ all -> 0x00c2 }
                java.lang.Double r0 = java.lang.Double.valueOf(r6)     // Catch:{ all -> 0x00c2 }
                goto L_0x0131
            L_0x0130:
                r0 = 0
            L_0x0131:
                r4.setLat(r0)     // Catch:{ all -> 0x00c2 }
                if (r5 == 0) goto L_0x013d
                double r5 = r5.longitude     // Catch:{ all -> 0x00c2 }
                java.lang.Double r0 = java.lang.Double.valueOf(r5)     // Catch:{ all -> 0x00c2 }
                goto L_0x013e
            L_0x013d:
                r0 = 0
            L_0x013e:
                r4.setLon(r0)     // Catch:{ all -> 0x00c2 }
                r2.add(r4)     // Catch:{ all -> 0x00c2 }
            L_0x0144:
                r4 = r24
                r3 = 0
                goto L_0x008d
            L_0x0149:
                lg.a$a r3 = lg.a.f27369a     // Catch:{ all -> 0x0168 }
                java.lang.String r4 = "LocationP"
                java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ all -> 0x0168 }
                r5.<init>()     // Catch:{ all -> 0x0168 }
                java.lang.String r6 = "place error2 :"
                r5.append(r6)     // Catch:{ all -> 0x0168 }
                r5.append(r0)     // Catch:{ all -> 0x0168 }
                java.lang.String r5 = r5.toString()     // Catch:{ all -> 0x0168 }
                r7 = 4
                r8 = 0
                r6 = 0
                lg.a.C0299a.l(r3, r4, r5, r6, r7, r8)     // Catch:{ all -> 0x0168 }
                r0.printStackTrace()     // Catch:{ all -> 0x0168 }
                goto L_0x0144
            L_0x0168:
                r0 = move-exception
                goto L_0x0174
            L_0x016a:
                kotlin.coroutines.Continuation r0 = r1.f60469a     // Catch:{ all -> 0x0168 }
                java.lang.Object r2 = kotlin.Result.m1constructorimpl(r2)     // Catch:{ all -> 0x0168 }
                r0.resumeWith(r2)     // Catch:{ all -> 0x0168 }
                goto L_0x0199
            L_0x0174:
                lg.a$a r2 = lg.a.f27369a
                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                r3.<init>()
                java.lang.String r4 = "place error1 :"
                r3.append(r4)
                r3.append(r0)
                java.lang.String r4 = r3.toString()
                r6 = 4
                r7 = 0
                java.lang.String r3 = "LocationP"
                r5 = 0
                lg.a.C0299a.l(r2, r3, r4, r5, r6, r7)
                kotlin.coroutines.Continuation r0 = r1.f60469a
                r2 = 0
                java.lang.Object r2 = kotlin.Result.m1constructorimpl(r2)
                r0.resumeWith(r2)
            L_0x0199:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.room.helper.LocationPlaceHelper$getNearbyPlacesWithDetailApi$1$result$1.a.onComplete(com.google.android.gms.tasks.Task):void");
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    LocationPlaceHelper$getNearbyPlacesWithDetailApi$1$result$1(FindCurrentPlaceRequest findCurrentPlaceRequest, LatLng latLng, Continuation<? super LocationPlaceHelper$getNearbyPlacesWithDetailApi$1$result$1> continuation) {
        super(2, continuation);
        this.$request = findCurrentPlaceRequest;
        this.$currentLatLng = latLng;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LocationPlaceHelper$getNearbyPlacesWithDetailApi$1$result$1(this.$request, this.$currentLatLng, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Task<FindCurrentPlaceResponse> task;
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            FindCurrentPlaceRequest findCurrentPlaceRequest = this.$request;
            LatLng latLng = this.$currentLatLng;
            this.L$0 = findCurrentPlaceRequest;
            this.L$1 = latLng;
            this.label = 1;
            SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.c(this));
            PlacesClient i12 = LocationPlaceHelper.f60466b;
            if (i12 != null) {
                task = i12.findCurrentPlace(findCurrentPlaceRequest);
            } else {
                task = null;
            }
            a.C0299a.f(lg.a.f27369a, "LocationP", "getNearbyPlaces --findCurrentPlace", false, 4, (Object) null);
            if (task != null) {
                task.addOnCompleteListener(new a(safeContinuation, latLng));
            }
            obj = safeContinuation.a();
            if (obj == IntrinsicsKt.f()) {
                DebugProbesKt.c(this);
            }
            if (obj == f11) {
                return f11;
            }
        } else if (i11 == 1) {
            LatLng latLng2 = (LatLng) this.L$1;
            FindCurrentPlaceRequest findCurrentPlaceRequest2 = (FindCurrentPlaceRequest) this.L$0;
            ResultKt.b(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return obj;
    }

    public final Object invoke(n0 n0Var, Continuation<? super List<LocationPlace>> continuation) {
        return ((LocationPlaceHelper$getNearbyPlacesWithDetailApi$1$result$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
