package com.transsion.lib_web.zip.db;

import androidx.room.InvalidationTracker;
import androidx.room.d0;
import androidx.room.util.o;
import com.cloud.tmc.kernel.framework.FrameworkConstants;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import pm.b;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\b\u0010\tJ)\u0010\r\u001a\u001c\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000b\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000b0\f0\nH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0011\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00100\u000b0\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J1\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\f2\u001a\u0010\u0013\u001a\u0016\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00100\u000b\u0012\u0004\u0012\u00020\u00100\nH\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00180\u00178\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/transsion/lib_web/zip/db/WebResDatabase_Impl;", "Lcom/transsion/lib_web/zip/db/WebResDatabase;", "<init>", "()V", "Landroidx/room/d0;", "j0", "()Landroidx/room/d0;", "Landroidx/room/InvalidationTracker;", "q", "()Landroidx/room/InvalidationTracker;", "", "Lkotlin/reflect/KClass;", "", "D", "()Ljava/util/Map;", "", "Ly3/b;", "B", "()Ljava/util/Set;", "autoMigrationSpecs", "Ly3/c;", "n", "(Ljava/util/Map;)Ljava/util/List;", "Lkotlin/Lazy;", "Lpm/a;", "r", "Lkotlin/Lazy;", "_webResDao", "lib_web_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* compiled from: source */
public final class WebResDatabase_Impl extends WebResDatabase {

    /* renamed from: r  reason: collision with root package name */
    private final Lazy f55150r = LazyKt.b(new b(this));

    /* compiled from: source */
    public static final class a extends d0 {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ WebResDatabase_Impl f55151d;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(WebResDatabase_Impl webResDatabase_Impl) {
            super(1, "8fb9548e62ef8b007d7fa7c9d6d00479", "a675d4e34806d9830871c01a4db0b4d7");
            this.f55151d = webResDatabase_Impl;
        }

        public void a(z3.b bVar) {
            Intrinsics.h(bVar, "connection");
            z3.a.a(bVar, "CREATE TABLE IF NOT EXISTS `mb_web_res_db` (`scene` TEXT NOT NULL, `htmlUrl` TEXT NOT NULL, `zipUrl` TEXT NOT NULL, `zipMd5` TEXT NOT NULL, `sourceType` INTEGER NOT NULL, `updateTime` TEXT, PRIMARY KEY(`scene`))");
            z3.a.a(bVar, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            z3.a.a(bVar, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '8fb9548e62ef8b007d7fa7c9d6d00479')");
        }

        public void b(z3.b bVar) {
            Intrinsics.h(bVar, "connection");
            z3.a.a(bVar, "DROP TABLE IF EXISTS `mb_web_res_db`");
        }

        public void f(z3.b bVar) {
            Intrinsics.h(bVar, "connection");
        }

        public void g(z3.b bVar) {
            Intrinsics.h(bVar, "connection");
            this.f55151d.Q(bVar);
        }

        public void h(z3.b bVar) {
            Intrinsics.h(bVar, "connection");
        }

        public void i(z3.b bVar) {
            Intrinsics.h(bVar, "connection");
            androidx.room.util.b.b(bVar);
        }

        public d0.a j(z3.b bVar) {
            z3.b bVar2 = bVar;
            Intrinsics.h(bVar2, "connection");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(FrameworkConstants.GLOBAL_DATA_KEY_SCENE, new o.a(FrameworkConstants.GLOBAL_DATA_KEY_SCENE, "TEXT", true, 1, (String) null, 1));
            linkedHashMap.put("htmlUrl", new o.a("htmlUrl", "TEXT", true, 0, (String) null, 1));
            linkedHashMap.put("zipUrl", new o.a("zipUrl", "TEXT", true, 0, (String) null, 1));
            linkedHashMap.put("zipMd5", new o.a("zipMd5", "TEXT", true, 0, (String) null, 1));
            linkedHashMap.put("sourceType", new o.a("sourceType", "INTEGER", true, 0, (String) null, 1));
            linkedHashMap.put("updateTime", new o.a("updateTime", "TEXT", false, 0, (String) null, 1));
            o oVar = new o("mb_web_res_db", linkedHashMap, new LinkedHashSet(), new LinkedHashSet());
            o b11 = o.f16008e.b(bVar2, "mb_web_res_db");
            if (oVar.equals(b11)) {
                return new d0.a(true, (String) null);
            }
            return new d0.a(false, "mb_web_res_db(com.transsion.lib_web.zip.db.WebViewCacheConfigData).\n Expected:\n" + oVar + "\n Found:\n" + b11);
        }
    }

    /* access modifiers changed from: private */
    public static final a h0(WebResDatabase_Impl webResDatabase_Impl) {
        return new a(webResDatabase_Impl);
    }

    public Set B() {
        return new LinkedHashSet();
    }

    /* access modifiers changed from: protected */
    public Map D() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(Reflection.b(pm.a.class), a.f55152e.a());
        return linkedHashMap;
    }

    /* access modifiers changed from: protected */
    /* renamed from: j0 */
    public d0 r() {
        return new a(this);
    }

    public List n(Map map) {
        Intrinsics.h(map, "autoMigrationSpecs");
        return new ArrayList();
    }

    /* access modifiers changed from: protected */
    public InvalidationTracker q() {
        return new InvalidationTracker(this, new LinkedHashMap(), new LinkedHashMap(), "mb_web_res_db");
    }
}
