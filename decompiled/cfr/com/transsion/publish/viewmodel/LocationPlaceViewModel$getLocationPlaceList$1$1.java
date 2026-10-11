/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.viewmodel;

import ak.s;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.publish.api.bean.LocationPlaceBean;
import com.transsion.publish.viewmodel.LocationPlaceViewModel;
import com.transsion.room.api.bean.LocationPlace;
import java.io.Serializable;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.c;
import vg.a;

final class LocationPlaceViewModel$getLocationPlaceList$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Double $lat;
    final /* synthetic */ Double $lon;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ LocationPlaceViewModel this$0;

    LocationPlaceViewModel$getLocationPlaceList$1$1(LocationPlaceViewModel locationPlaceViewModel, Double d9, Double d10, Continuation continuation) {
        this.this$0 = locationPlaceViewModel;
        this.$lat = d9;
        this.$lon = d10;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        LocationPlaceViewModel locationPlaceViewModel = this.this$0;
        Double d9 = this.$lat;
        Double d10 = this.$lon;
        LocationPlaceViewModel$getLocationPlaceList$1$1 locationPlaceViewModel$getLocationPlaceList$1$1 = new LocationPlaceViewModel$getLocationPlaceList$1$1(locationPlaceViewModel, d9, d10, continuation);
        locationPlaceViewModel$getLocationPlaceList$1$1.L$0 = object;
        return locationPlaceViewModel$getLocationPlaceList$1$1;
    }

    public final Object invoke(c object, Continuation object2) {
        object = (LocationPlaceViewModel$getLocationPlaceList$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((LocationPlaceViewModel$getLocationPlaceList$1$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        block10: {
            Serializable serializable;
            Double d9;
            String string2;
            Object object2;
            Object object3;
            Object object4;
            int n8;
            int n9;
            Object object5;
            LocationPlaceViewModel$getLocationPlaceList$1$1 locationPlaceViewModel$getLocationPlaceList$1$1;
            block11: {
                int n10;
                block8: {
                    block9: {
                        locationPlaceViewModel$getLocationPlaceList$1$1 = this;
                        object5 = IntrinsicsKt.f();
                        int n11 = this.label;
                        n9 = 3;
                        n8 = 2;
                        n10 = 1;
                        if (n11 == 0) break block8;
                        if (n11 == n10) break block9;
                        if (n11 != n8 && n11 != n9) {
                            object5 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            throw object5;
                        }
                        ResultKt.b(object);
                        break block10;
                    }
                    object4 = (c)this.L$0;
                    ResultKt.b(object);
                    object3 = object;
                    break block11;
                }
                ResultKt.b(object);
                object4 = (c)this.L$0;
                object2 = LocationPlaceViewModel.g(this.this$0);
                string2 = a.a.a();
                d9 = this.$lat;
                serializable = this.$lon;
                this.L$0 = object4;
                this.label = n10;
                object3 = object2.a(string2, d9, (Double)serializable, this);
                if (object3 == object5) {
                    return object5;
                }
            }
            object3 = (BaseDto)object3;
            object2 = ((BaseDto)object3).getCode();
            boolean bl = Intrinsics.c(object2, "0");
            string2 = null;
            if (!bl) {
                locationPlaceViewModel$getLocationPlaceList$1$1.L$0 = null;
                locationPlaceViewModel$getLocationPlaceList$1$1.label = n8;
                if ((object4 = object4.emit(null, locationPlaceViewModel$getLocationPlaceList$1$1)) == object5) {
                    return object5;
                }
            } else {
                Object object6 = locationPlaceViewModel$getLocationPlaceList$1$1.$lat;
                if (object6 != null && (object6 = locationPlaceViewModel$getLocationPlaceList$1$1.$lon) != null && (object6 = (LocationPlaceBean)((BaseDto)object3).getData()) != null && (object6 = ((LocationPlaceBean)object6).getItems()) != null) {
                    boolean bl2;
                    object6 = (Iterable)object6;
                    object2 = locationPlaceViewModel$getLocationPlaceList$1$1.$lat;
                    d9 = locationPlaceViewModel$getLocationPlaceList$1$1.$lon;
                    object6 = object6.iterator();
                    while (bl2 = object6.hasNext()) {
                        serializable = (LocationPlace)object6.next();
                        Object object7 = ((LocationPlace)serializable).getLat();
                        if (object7 == null || (object7 = ((LocationPlace)serializable).getLon()) == null) continue;
                        s s8 = s.a;
                        double d10 = (Double)object2;
                        double d11 = d9;
                        object7 = ((LocationPlace)serializable).getLat();
                        Intrinsics.e(object7);
                        double d12 = (Double)object7;
                        object7 = ((LocationPlace)serializable).getLon();
                        Intrinsics.e(object7);
                        double d13 = (Double)object7;
                        object7 = s8.a(d10, d11, d12, d13);
                        ((LocationPlace)serializable).setDistance((String)object7);
                    }
                }
                object6 = ((BaseDto)object3).getData();
                locationPlaceViewModel$getLocationPlaceList$1$1.L$0 = null;
                locationPlaceViewModel$getLocationPlaceList$1$1.label = n9;
                if ((object4 = object4.emit(object6, locationPlaceViewModel$getLocationPlaceList$1$1)) == object5) {
                    return object5;
                }
            }
        }
        return Unit.a;
    }
}

