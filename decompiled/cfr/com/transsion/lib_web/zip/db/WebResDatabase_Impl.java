/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.lib_web.zip.db;

import androidx.room.InvalidationTracker;
import androidx.room.d0;
import com.transsion.lib_web.zip.db.WebResDatabase;
import com.transsion.lib_web.zip.db.WebResDatabase_Impl$a;
import com.transsion.lib_web.zip.db.a;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import pm.b;

public final class WebResDatabase_Impl
extends WebResDatabase {
    private final Lazy r;

    public WebResDatabase_Impl() {
        Object object = new b(this);
        this.r = object = LazyKt.b((Function0)object);
    }

    public static /* synthetic */ a g0(WebResDatabase_Impl webResDatabase_Impl) {
        return WebResDatabase_Impl.h0(webResDatabase_Impl);
    }

    private static final a h0(WebResDatabase_Impl webResDatabase_Impl) {
        a a9 = new a(webResDatabase_Impl);
        return a9;
    }

    public static final /* synthetic */ void i0(WebResDatabase_Impl webResDatabase_Impl, z3.b b9) {
        webResDatabase_Impl.Q(b9);
    }

    public Set B() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        return linkedHashSet;
    }

    protected Map D() {
        LinkedHashMap<KClass, List> linkedHashMap = new LinkedHashMap<KClass, List>();
        KClass kClass = Reflection.b(pm.a.class);
        List list2 = com.transsion.lib_web.zip.db.a.e.a();
        linkedHashMap.put(kClass, list2);
        return linkedHashMap;
    }

    protected d0 j0() {
        WebResDatabase_Impl$a webResDatabase_Impl$a = new WebResDatabase_Impl$a(this);
        return webResDatabase_Impl$a;
    }

    public List n(Map arrayList) {
        Intrinsics.h(arrayList, "autoMigrationSpecs");
        arrayList = new ArrayList();
        return arrayList;
    }

    protected InvalidationTracker q() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        String[] stringArray = new String[]{"mb_web_res_db"};
        InvalidationTracker invalidationTracker = new InvalidationTracker(this, linkedHashMap, linkedHashMap2, stringArray);
        return invalidationTracker;
    }
}

