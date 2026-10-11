package com.transsion.lib_web.zip.db;

import a4.d;
import androidx.room.RoomDatabase;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import y3.c;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b'\u0018\u0000 \u00042\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Lcom/transsion/lib_web/zip/db/WebResDatabase;", "Landroidx/room/RoomDatabase;", "<init>", "()V", "p", "b", "lib_web_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* compiled from: source */
public abstract class WebResDatabase extends RoomDatabase {

    /* renamed from: p  reason: collision with root package name */
    public static final b f55148p = new b((DefaultConstructorMarker) null);

    /* renamed from: q  reason: collision with root package name */
    private static final a f55149q = new a();

    /* compiled from: source */
    public static final class a extends c {
        a() {
            super(1, 2);
        }

        public void a(d dVar) {
            Intrinsics.h(dVar, "database");
            dVar.E("ALTER TABLE DOWNLOAD_TABLE ADD COLUMN postId TEXT");
            dVar.E("ALTER TABLE AUDIO ADD COLUMN ops TEXT");
        }
    }

    /* compiled from: source */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }
}
