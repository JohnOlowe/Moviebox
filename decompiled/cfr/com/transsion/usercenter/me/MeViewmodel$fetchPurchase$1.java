/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.me;

import bh.a;
import bh.b$a;
import com.blankj.utilcode.util.o;
import com.tencent.mmkv.MMKV;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.usercenter.me.MeViewmodel;
import com.transsion.usercenter.profile.bean.ZeroBody;
import com.transsion.usercenter.profile.bean.ZeroConfig;
import com.transsion.usercenter.profile.bean.ZeroResponse;
import com.transsnet.loginapi.bean.UserInfo;
import ih.b;
import java.util.Collection;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import lg.a$a;
import okhttp3.RequestBody;

final class MeViewmodel$fetchPurchase$1
extends SuspendLambda
implements Function2 {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ MeViewmodel this$0;

    MeViewmodel$fetchPurchase$1(MeViewmodel meViewmodel, Continuation continuation) {
        this.this$0 = meViewmodel;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        MeViewmodel meViewmodel = this.this$0;
        MeViewmodel$fetchPurchase$1 meViewmodel$fetchPurchase$1 = new MeViewmodel$fetchPurchase$1(meViewmodel, continuation);
        meViewmodel$fetchPurchase$1.L$0 = object;
        return meViewmodel$fetchPurchase$1;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (MeViewmodel$fetchPurchase$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((MeViewmodel$fetchPurchase$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object object) {
        Object object2;
        Object object3;
        Object object4;
        block17: {
            Object object5;
            Object object6;
            String string2;
            int n8;
            Object object7;
            Object object8;
            MeViewmodel$fetchPurchase$1 meViewmodel$fetchPurchase$1 = this;
            object4 = IntrinsicsKt.f();
            int n9 = this.label;
            int n10 = 1;
            if (n9 != 0) {
                if (n9 != n10) {
                    object4 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    throw object4;
                }
                object4 = (MeViewmodel)this.L$0;
                ResultKt.b(object);
                object3 = object;
            } else {
                int n11;
                ZeroBody zeroBody;
                Object object9;
                ResultKt.b(object);
                object2 = (n0)this.L$0;
                object2 = this.this$0;
                object8 = Result.Companion;
                object8 = TimeZone.getDefault();
                object8 = ((TimeZone)object8).getID();
                String string3 = ((String)object8).toString();
                object8 = MeViewmodel.m((MeViewmodel)object2);
                object7 = object8 != null && (object8 = object8.i()) != null ? (object8 = ((UserInfo)object8).getPhone()) : null;
                object8 = MeViewmodel.m((MeViewmodel)object2);
                if (object8 != null && (object8 = object8.i()) != null) {
                    object9 = object8 = ((UserInfo)object8).getUserId();
                } else {
                    n8 = 0;
                    object9 = null;
                }
                object8 = b.a;
                string2 = ((b)object8).i();
                object8 = a.a;
                object8 = ((bh.a$a)object8).c();
                object6 = "";
                if (object8 != null && (object8 = ((MMKV)object8).getString((String)(object5 = "custom_local_iso"), (String)object6)) != null) {
                    object5 = Locale.ROOT;
                    object8 = ((String)object8).toUpperCase((Locale)object5);
                    object5 = "toUpperCase(...)";
                    Intrinsics.g(object8, (String)object5);
                } else {
                    object8 = null;
                }
                b$a b$a = bh.b.a;
                object5 = object8 == null ? object6 : object8;
                int n12 = 96;
                object8 = null;
                object6 = zeroBody;
                Object object10 = b$a;
                b$a = null;
                zeroBody = new ZeroBody((String)object5, (String)object7, (String)object9, string2, string3, 0, null, n12, null);
                object8 = o.j(zeroBody);
                object6 = "toJson(...)";
                Intrinsics.g(object8, (String)object6);
                object8 = ((b$a)object10).a(object8);
                if (object8 == null) {
                    return Unit.a;
                }
                object6 = MeViewmodel.t((MeViewmodel)object2);
                object10 = object6 != null ? ((ZeroConfig)object6).getUrlPath() : null;
                if (object10 == null || (n11 = object10.length()) == 0) {
                    object10 = "campaign/v1/freebuy/campaign/recent";
                }
                object6 = MeViewmodel.o((MeViewmodel)object2);
                meViewmodel$fetchPurchase$1.L$0 = object2;
                meViewmodel$fetchPurchase$1.label = n10;
                object3 = object6.a((RequestBody)object8, (String)object10, meViewmodel$fetchPurchase$1);
                if (object3 == object4) {
                    return object4;
                }
                object4 = object2;
            }
            try {
                object3 = (BaseDto)object3;
                object8 = lg.a.a;
                object6 = "MeViewmodel";
                object2 = new StringBuilder();
                object5 = "zero entrance:";
                ((StringBuilder)object2).append((String)object5);
                ((StringBuilder)object2).append(object3);
                object5 = ((StringBuilder)object2).toString();
                n8 = 4;
                string2 = null;
                object7 = null;
                a$a.f((a$a)object8, (String)object6, (String)object5, false, n8, null);
                object2 = ((BaseDto)object3).getCode();
                object8 = "0";
                n9 = Intrinsics.c(object2, object8) ? 1 : 0;
                if (n9 != 0) {
                    object2 = MeViewmodel.u((MeViewmodel)object4);
                    object2.clear();
                    object2 = MeViewmodel.u((MeViewmodel)object4);
                    object3 = ((BaseDto)object3).getData();
                    object3 = (ZeroResponse)object3;
                    if (object3 == null || (object3 = ((ZeroResponse)object3).getItems()) == null) {
                        object3 = CollectionsKt.l();
                    }
                    object3 = (Collection)object3;
                    object2.addAll(object3);
                    MeViewmodel.v((MeViewmodel)object4);
                }
                object4 = Unit.a;
                object4 = Result.constructor-impl(object4);
                break block17;
            }
            catch (Throwable throwable) {}
            object2 = Result.Companion;
            object4 = Result.constructor-impl(ResultKt.a(throwable));
        }
        object4 = Result.exceptionOrNull-impl(object4);
        if (object4 != null) {
            object2 = new StringBuilder();
            object3 = "error:";
            ((StringBuilder)object2).append((String)object3);
            ((StringBuilder)object2).append(object4);
        }
        return Unit.a;
    }
}

