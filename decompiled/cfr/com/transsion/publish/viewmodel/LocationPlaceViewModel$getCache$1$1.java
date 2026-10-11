/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.viewmodel;

import com.transsion.baselib.db.place.PlaceDBBean;
import com.transsion.publish.viewmodel.LocationPlaceViewModel;
import com.transsion.room.api.bean.LocationPlace;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.c;

final class LocationPlaceViewModel$getCache$1$1
extends SuspendLambda
implements Function2 {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ LocationPlaceViewModel this$0;

    LocationPlaceViewModel$getCache$1$1(LocationPlaceViewModel locationPlaceViewModel, Continuation continuation) {
        this.this$0 = locationPlaceViewModel;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        LocationPlaceViewModel locationPlaceViewModel = this.this$0;
        LocationPlaceViewModel$getCache$1$1 locationPlaceViewModel$getCache$1$1 = new LocationPlaceViewModel$getCache$1$1(locationPlaceViewModel, continuation);
        locationPlaceViewModel$getCache$1$1.L$0 = object;
        return locationPlaceViewModel$getCache$1$1;
    }

    public final Object invoke(c object, Continuation object2) {
        object = (LocationPlaceViewModel$getCache$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((LocationPlaceViewModel$getCache$1$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        block9: {
            Object object2;
            int n8;
            int n9;
            int n10;
            Object object3;
            block10: {
                block6: {
                    block7: {
                        block8: {
                            object3 = IntrinsicsKt.f();
                            int n11 = this.label;
                            n10 = 3;
                            n9 = 2;
                            n8 = 1;
                            if (n11 == 0) break block6;
                            if (n11 == n8) break block7;
                            if (n11 != n9 && n11 != n10) break block8;
                            ResultKt.b(object);
                            break block9;
                        }
                        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw object;
                    }
                    object2 = (c)this.L$0;
                    ResultKt.b(object);
                    break block10;
                }
                ResultKt.b(object);
                object2 = object = this.L$0;
                object2 = (c)object;
                object = LocationPlaceViewModel.f(this.this$0);
                this.L$0 = object2;
                this.label = n8;
                object = object.d(this);
                if (object == object3) {
                    return object3;
                }
            }
            Object object4 = object = (List)object;
            object4 = (Collection)object;
            if (object4 != null && (n8 = (int)(object4.isEmpty() ? 1 : 0)) == 0) {
                ArrayList<LocationPlace> arrayList = new ArrayList<LocationPlace>();
                object = ((Iterable)object).iterator();
                while ((n8 = (int)(object.hasNext() ? 1 : 0)) != 0) {
                    object4 = (PlaceDBBean)object.next();
                    double d9 = ((PlaceDBBean)object4).getLatitude();
                    double d10 = ((PlaceDBBean)object4).getLongitude();
                    String string2 = ((PlaceDBBean)object4).getName();
                    String string3 = ((PlaceDBBean)object4).getAddress();
                    Double d11 = Boxing.b(d9);
                    Double d12 = Boxing.b(d10);
                    LocationPlace locationPlace = new LocationPlace(string2, string3, d11, d12);
                    object4 = ((PlaceDBBean)object4).getDistance();
                    locationPlace.setDistance((String)object4);
                    arrayList.add(locationPlace);
                }
                this.L$0 = null;
                this.label = n10;
                object = object2.emit(arrayList, this);
                if (object == object3) {
                    return object3;
                }
            } else {
                this.L$0 = null;
                this.label = n9;
                object = object2.emit(null, this);
                if (object == object3) {
                    return object3;
                }
            }
        }
        return Unit.a;
    }
}

