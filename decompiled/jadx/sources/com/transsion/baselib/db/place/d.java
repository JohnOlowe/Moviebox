package com.transsion.baselib.db.place;

import androidx.room.RoomDatabase;
import androidx.room.e;
import androidx.room.g;
import androidx.room.util.k;
import com.google.android.libraries.places.api.model.PlaceTypes;
import com.transsion.baselib.db.place.PlaceDao;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* compiled from: source */
public final class d implements PlaceDao {

    /* renamed from: a  reason: collision with root package name */
    private final RoomDatabase f52356a;

    /* renamed from: b  reason: collision with root package name */
    private final g f52357b = new a();

    /* renamed from: c  reason: collision with root package name */
    private final e f52358c = new b();

    /* compiled from: source */
    class a extends g {
        a() {
        }

        /* access modifiers changed from: protected */
        public String b() {
            return "INSERT OR REPLACE INTO `place_list` (`latitude`,`longitude`,`name`,`address`,`distance`) VALUES (?,?,?,?,?)";
        }

        /* access modifiers changed from: protected */
        /* renamed from: f */
        public void a(z3.e eVar, PlaceDBBean placeDBBean) {
            eVar.a(1, placeDBBean.getLatitude());
            eVar.a(2, placeDBBean.getLongitude());
            if (placeDBBean.getName() == null) {
                eVar.g(3);
            } else {
                eVar.j(3, placeDBBean.getName());
            }
            if (placeDBBean.getAddress() == null) {
                eVar.g(4);
            } else {
                eVar.j(4, placeDBBean.getAddress());
            }
            if (placeDBBean.getDistance() == null) {
                eVar.g(5);
            } else {
                eVar.j(5, placeDBBean.getDistance());
            }
        }
    }

    /* compiled from: source */
    class b extends e {
        b() {
        }

        /* access modifiers changed from: protected */
        public String b() {
            return "DELETE FROM `place_list` WHERE `latitude` = ? AND `longitude` = ?";
        }

        /* access modifiers changed from: protected */
        /* renamed from: d */
        public void a(z3.e eVar, PlaceDBBean placeDBBean) {
            eVar.a(1, placeDBBean.getLatitude());
            eVar.a(2, placeDBBean.getLongitude());
        }
    }

    public d(RoomDatabase roomDatabase) {
        this.f52356a = roomDatabase;
    }

    public static List h() {
        return Collections.emptyList();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Unit i(z3.b bVar) {
        z3.e D0 = bVar.D0("DELETE FROM place_list");
        try {
            D0.A0();
            return Unit.f74408a;
        } finally {
            D0.close();
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ List j(z3.b bVar) {
        String str;
        String str2;
        String str3;
        z3.e D0 = bVar.D0("SELECT * FROM place_list");
        try {
            int d11 = k.d(D0, "latitude");
            int d12 = k.d(D0, "longitude");
            int d13 = k.d(D0, "name");
            int d14 = k.d(D0, PlaceTypes.ADDRESS);
            int d15 = k.d(D0, "distance");
            ArrayList arrayList = new ArrayList();
            while (D0.A0()) {
                double d16 = D0.getDouble(d11);
                double d17 = D0.getDouble(d12);
                if (D0.isNull(d13)) {
                    str = null;
                } else {
                    str = D0.n0(d13);
                }
                if (D0.isNull(d14)) {
                    str2 = null;
                } else {
                    str2 = D0.n0(d14);
                }
                if (D0.isNull(d15)) {
                    str3 = null;
                } else {
                    str3 = D0.n0(d15);
                }
                arrayList.add(new PlaceDBBean(d16, d17, str, str2, str3));
            }
            return arrayList;
        } finally {
            D0.close();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Unit k(List list, z3.b bVar) {
        this.f52357b.c(bVar, list);
        return Unit.f74408a;
    }

    public Object a(Continuation continuation) {
        return androidx.room.util.b.f(this.f52356a, false, true, new a(), continuation);
    }

    public Object b(List list, Continuation continuation) {
        list.getClass();
        return androidx.room.util.b.f(this.f52356a, false, true, new c(this, list), continuation);
    }

    public Object c(List list, Continuation continuation) {
        return PlaceDao.DefaultImpls.a(this, list, continuation);
    }

    public Object d(Continuation continuation) {
        return androidx.room.util.b.f(this.f52356a, true, false, new b(), continuation);
    }
}
