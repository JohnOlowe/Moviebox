package com.transsion.lib_web.zip.db;

import androidx.room.RoomDatabase;
import androidx.room.e;
import androidx.room.g;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class a implements pm.a {

    /* renamed from: e  reason: collision with root package name */
    public static final d f55152e = new d((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final RoomDatabase f55153a;

    /* renamed from: b  reason: collision with root package name */
    private final g f55154b = new C0684a();

    /* renamed from: c  reason: collision with root package name */
    private final e f55155c = new b();

    /* renamed from: d  reason: collision with root package name */
    private final e f55156d = new c();

    /* renamed from: com.transsion.lib_web.zip.db.a$a  reason: collision with other inner class name */
    /* compiled from: source */
    public static final class C0684a extends g {
        C0684a() {
        }

        /* access modifiers changed from: protected */
        public String b() {
            return "INSERT OR REPLACE INTO `mb_web_res_db` (`scene`,`htmlUrl`,`zipUrl`,`zipMd5`,`sourceType`,`updateTime`) VALUES (?,?,?,?,?,?)";
        }

        /* access modifiers changed from: protected */
        /* renamed from: f */
        public void a(z3.e eVar, WebViewCacheConfigData webViewCacheConfigData) {
            Intrinsics.h(eVar, "statement");
            Intrinsics.h(webViewCacheConfigData, "entity");
            eVar.j(1, webViewCacheConfigData.getScene());
            eVar.j(2, webViewCacheConfigData.getHtmlUrl());
            eVar.j(3, webViewCacheConfigData.getZipUrl());
            eVar.j(4, webViewCacheConfigData.getZipMd5());
            eVar.c(5, (long) webViewCacheConfigData.getSourceType());
            String updateTime = webViewCacheConfigData.getUpdateTime();
            if (updateTime == null) {
                eVar.g(6);
            } else {
                eVar.j(6, updateTime);
            }
        }
    }

    /* compiled from: source */
    public static final class b extends e {
        b() {
        }

        /* access modifiers changed from: protected */
        public String b() {
            return "DELETE FROM `mb_web_res_db` WHERE `scene` = ?";
        }

        /* access modifiers changed from: protected */
        /* renamed from: d */
        public void a(z3.e eVar, WebViewCacheConfigData webViewCacheConfigData) {
            Intrinsics.h(eVar, "statement");
            Intrinsics.h(webViewCacheConfigData, "entity");
            eVar.j(1, webViewCacheConfigData.getScene());
        }
    }

    /* compiled from: source */
    public static final class c extends e {
        c() {
        }

        /* access modifiers changed from: protected */
        public String b() {
            return "UPDATE OR ABORT `mb_web_res_db` SET `scene` = ?,`htmlUrl` = ?,`zipUrl` = ?,`zipMd5` = ?,`sourceType` = ?,`updateTime` = ? WHERE `scene` = ?";
        }

        /* access modifiers changed from: protected */
        /* renamed from: d */
        public void a(z3.e eVar, WebViewCacheConfigData webViewCacheConfigData) {
            Intrinsics.h(eVar, "statement");
            Intrinsics.h(webViewCacheConfigData, "entity");
            eVar.j(1, webViewCacheConfigData.getScene());
            eVar.j(2, webViewCacheConfigData.getHtmlUrl());
            eVar.j(3, webViewCacheConfigData.getZipUrl());
            eVar.j(4, webViewCacheConfigData.getZipMd5());
            eVar.c(5, (long) webViewCacheConfigData.getSourceType());
            String updateTime = webViewCacheConfigData.getUpdateTime();
            if (updateTime == null) {
                eVar.g(6);
            } else {
                eVar.j(6, updateTime);
            }
            eVar.j(7, webViewCacheConfigData.getScene());
        }
    }

    /* compiled from: source */
    public static final class d {
        public /* synthetic */ d(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final List a() {
            return CollectionsKt.l();
        }

        private d() {
        }
    }

    public a(RoomDatabase roomDatabase) {
        Intrinsics.h(roomDatabase, "__db");
        this.f55153a = roomDatabase;
    }
}
