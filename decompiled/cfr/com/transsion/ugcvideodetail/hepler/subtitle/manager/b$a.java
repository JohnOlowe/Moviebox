/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.hepler.subtitle.manager;

import com.transsion.ugcvideodetail.hepler.subtitle.manager.UGCVideoSubtitleManagerImp;
import com.transsion.ugcvideodetail.hepler.subtitle.manager.a;
import com.transsion.ugcvideodetail.hepler.subtitle.manager.b;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;

public final class b$a {
    static final /* synthetic */ b$a a;
    private static final String b;
    private static final Lazy c;

    static {
        Object object = new b$a();
        a = object;
        b = "UGCVideoSubtitleManager";
        object = new a();
        c = LazyKt.b((Function0)object);
    }

    private b$a() {
    }

    public static /* synthetic */ UGCVideoSubtitleManagerImp a() {
        return b$a.d();
    }

    private static final UGCVideoSubtitleManagerImp d() {
        UGCVideoSubtitleManagerImp uGCVideoSubtitleManagerImp = new UGCVideoSubtitleManagerImp();
        return uGCVideoSubtitleManagerImp;
    }

    public final b b() {
        return (b)c.getValue();
    }

    public final String c() {
        return b;
    }
}

