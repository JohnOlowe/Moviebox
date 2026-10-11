/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.viewmodel;

import com.transsion.baselib.db.place.PlaceDBBean;
import com.transsion.publish.viewmodel.LocationPlaceViewModel;
import com.transsion.room.api.bean.LocationPlace;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import lg.a;
import lg.a$a;

final class LocationPlaceViewModel$insertCache$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ List $list;
    int label;
    final /* synthetic */ LocationPlaceViewModel this$0;

    LocationPlaceViewModel$insertCache$1(List list2, LocationPlaceViewModel locationPlaceViewModel, Continuation continuation) {
        this.$list = list2;
        this.this$0 = locationPlaceViewModel;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        List list2 = this.$list;
        LocationPlaceViewModel locationPlaceViewModel = this.this$0;
        object = new LocationPlaceViewModel$insertCache$1(list2, locationPlaceViewModel, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (LocationPlaceViewModel$insertCache$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((LocationPlaceViewModel$insertCache$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        LocationPlaceViewModel$insertCache$1 locationPlaceViewModel$insertCache$1 = this;
        Object object2 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 1;
        if (n8 != 0) {
            if (n8 == n9) {
                ResultKt.b(object);
                return Unit.a;
            }
            object2 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            throw object2;
        }
        ResultKt.b(object);
        Object object3 = new ArrayList();
        Object object4 = ((Iterable)this.$list).iterator();
        while (true) {
            PlaceDBBean placeDBBean;
            double d9;
            boolean bl;
            if (!(bl = object4.hasNext())) {
                object4 = LocationPlaceViewModel.f(locationPlaceViewModel$insertCache$1.this$0);
                locationPlaceViewModel$insertCache$1.label = n9;
                if ((object3 = object4.c((List)object3, locationPlaceViewModel$insertCache$1)) != object2) return Unit.a;
                return object2;
            }
            Object object5 = (LocationPlace)object4.next();
            Object object6 = ((LocationPlace)object5).getLat();
            double d10 = 0.0;
            double d11 = object6 != null ? (Double)object6 : d10;
            object6 = ((LocationPlace)object5).getLon();
            double d12 = object6 != null ? (d9 = ((Double)object6).doubleValue()) : d10;
            Object object7 = ((LocationPlace)object5).getName();
            String string2 = ((LocationPlace)object5).getAddress();
            object5 = ((LocationPlace)object5).getDistance();
            object6 = placeDBBean;
            d10 = d11;
            d11 = d12;
            String string3 = object7;
            object7 = object5;
            placeDBBean = new PlaceDBBean(d10, d12, string3, string2, (String)object5);
            a$a a$a = a.a;
            double d13 = placeDBBean.getLatitude();
            d10 = placeDBBean.getLongitude();
            String string4 = placeDBBean.getName();
            StringBuilder stringBuilder = new StringBuilder();
            string3 = "insertCache latitude:";
            stringBuilder.append(string3);
            stringBuilder.append(d13);
            stringBuilder.append(", longitude:");
            stringBuilder.append(d10);
            object5 = ", name:";
            stringBuilder.append((String)object5);
            stringBuilder.append(string4);
            String string5 = stringBuilder.toString();
            int n10 = 4;
            String string6 = "SelectLocation";
            a$a.f(a$a, string6, string5, false, n10, null);
            object3.add(placeDBBean);
        }
    }
}

