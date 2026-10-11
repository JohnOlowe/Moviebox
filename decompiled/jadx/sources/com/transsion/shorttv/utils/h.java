package com.transsion.shorttv.utils;

import androidx.lifecycle.b0;
import com.cloud.tmc.kernel.constants.TmcConstants;
import com.tencent.mmkv.MMKV;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class h {

    /* renamed from: a  reason: collision with root package name */
    public static final h f65860a = new h();

    /* renamed from: b  reason: collision with root package name */
    private static final Lazy f65861b = LazyKt.b(new f());

    /* renamed from: c  reason: collision with root package name */
    private static final Lazy f65862c = LazyKt.b(new g());

    /* renamed from: d  reason: collision with root package name */
    private static final int f65863d = 20;

    /* renamed from: e  reason: collision with root package name */
    private static final int f65864e = 3;

    /* renamed from: f  reason: collision with root package name */
    private static CopyOnWriteArrayList f65865f = new CopyOnWriteArrayList();

    /* renamed from: g  reason: collision with root package name */
    private static final b0 f65866g = new b0();

    private h() {
    }

    /* access modifiers changed from: private */
    public static final MMKV g() {
        MMKV I = MMKV.I("short_tv");
        Intrinsics.g(I, "mmkvWithID(...)");
        return I;
    }

    /* access modifiers changed from: private */
    public static final MMKV h() {
        MMKV I = MMKV.I("kv_app");
        Intrinsics.g(I, "mmkvWithID(...)");
        return I;
    }

    public final boolean c() {
        if (System.currentTimeMillis() - d().getLong("k_download_guide_bubble_last_show_time", 0) >= TmcConstants.MINIAPP_TIME_DIFF) {
            return true;
        }
        return false;
    }

    public final MMKV d() {
        return (MMKV) f65861b.getValue();
    }

    public final MMKV e() {
        return (MMKV) f65862c.getValue();
    }

    public final void f() {
        d().putLong("k_download_guide_bubble_last_show_time", System.currentTimeMillis());
    }
}
