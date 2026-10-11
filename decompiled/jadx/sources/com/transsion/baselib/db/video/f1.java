package com.transsion.baselib.db.video;

import androidx.room.RoomDatabase;
import androidx.room.g;
import java.util.Collections;
import java.util.List;
import z3.e;

/* compiled from: source */
public final class f1 implements e1 {

    /* renamed from: a  reason: collision with root package name */
    private final RoomDatabase f52407a;

    /* renamed from: b  reason: collision with root package name */
    private final g f52408b = new a();

    /* compiled from: source */
    class a extends g {
        a() {
        }

        /* access modifiers changed from: protected */
        public String b() {
            return "INSERT OR REPLACE INTO `video_land_ad` (`resourceId`,`startAdDayKey`,`endAdDayKey`) VALUES (?,?,?)";
        }

        /* access modifiers changed from: protected */
        /* renamed from: f */
        public void a(e eVar, VideoLandAdBean videoLandAdBean) {
            if (videoLandAdBean.getResourceId() == null) {
                eVar.g(1);
            } else {
                eVar.j(1, videoLandAdBean.getResourceId());
            }
            eVar.c(2, (long) videoLandAdBean.getStartAdDayKey());
            eVar.c(3, (long) videoLandAdBean.getEndAdDayKey());
        }
    }

    public f1(RoomDatabase roomDatabase) {
        this.f52407a = roomDatabase;
    }

    public static List a() {
        return Collections.emptyList();
    }
}
