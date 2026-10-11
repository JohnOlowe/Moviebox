/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.hepler;

import android.view.View;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.hepler.h;
import com.transsion.ugcvideodetail.viewmodel.UGCVideoDetailViewModel;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import sj.a;

public final class g$a
implements a {
    final /* synthetic */ Function1 a;
    final /* synthetic */ UGCVideoDetailViewModel b;
    final /* synthetic */ String c;
    final /* synthetic */ String d;
    final /* synthetic */ String e;
    final /* synthetic */ String f;
    final /* synthetic */ Boolean g;

    g$a(Function1 function1, UGCVideoDetailViewModel uGCVideoDetailViewModel, String string2, String string3, String string4, String string5, Boolean bl) {
        this.a = function1;
        this.b = uGCVideoDetailViewModel;
        this.c = string2;
        this.d = string3;
        this.e = string4;
        this.f = string5;
        this.g = bl;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(int n8, long l8, View object) {
        Throwable throwable2;
        block3: {
            block2: {
                object = this.a;
                UGCVideoDetailViewModel uGCVideoDetailViewModel = this.b;
                String string2 = this.c;
                String string3 = this.d;
                String string4 = this.e;
                String string5 = this.f;
                Boolean bl = this.g;
                try {
                    boolean bl2;
                    Object object2 = Result.Companion;
                    object2 = n8;
                    Object object3 = object = object.invoke(object2);
                    object3 = (UGCVideo)object;
                    if (object3 == null || (object = ((UGCVideo)object3).getUgcVideoId()) == null || (bl2 = uGCVideoDetailViewModel.a0((String)object))) break block2;
                    uGCVideoDetailViewModel.e0((String)object);
                    if (string2 == null) break block2;
                    object2 = h.a;
                    ((h)object2).g(string2, (UGCVideo)object3, n8, l8, string3, string4, string5, bl);
                }
                catch (Throwable throwable2) {
                    break block3;
                }
            }
            Unit unit = Unit.a;
            Result.constructor-impl(unit);
            return;
        }
        Object object4 = ResultKt.a(throwable2);
        Result.constructor-impl(object4);
    }
}

