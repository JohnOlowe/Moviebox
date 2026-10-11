/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.premium;

import com.blankj.utilcode.util.o;
import com.tencent.mmkv.MMKV;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.member.a;
import com.transsion.member.c0;
import com.transsion.member.premium.PremiumProvider;
import com.transsion.memberapi.EntitlementsBean;
import com.transsion.memberapi.MemberDetail;
import com.transsion.memberapi.PremiumConsumeDto;
import com.transsion.memberapi.PropertiesBean;
import java.util.Iterator;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import okhttp3.RequestBody;
import vm.a$a;

final class PremiumProvider$consume$5
extends SuspendLambda
implements Function2 {
    final /* synthetic */ RequestBody $body;
    Object L$0;
    int label;
    final /* synthetic */ PremiumProvider this$0;

    PremiumProvider$consume$5(PremiumProvider premiumProvider, RequestBody requestBody, Continuation continuation) {
        this.this$0 = premiumProvider;
        this.$body = requestBody;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        PremiumProvider premiumProvider = this.this$0;
        RequestBody requestBody = this.$body;
        object = new PremiumProvider$consume$5(premiumProvider, requestBody, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (PremiumProvider$consume$5)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((PremiumProvider$consume$5)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object object) {
        Iterator iterator;
        Throwable throwable2;
        Object object2;
        Object object3;
        block14: {
            Object object4;
            Object object5;
            boolean bl;
            Iterator iterator2;
            Object object6;
            boolean bl2;
            boolean bl3;
            block13: {
                block15: {
                    object3 = IntrinsicsKt.f();
                    bl3 = this.label;
                    bl2 = true;
                    if (bl3) {
                        if (bl3 != bl2) {
                            object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            throw object;
                        }
                        object3 = (PremiumProvider)this.L$0;
                        try {
                            ResultKt.b(object);
                            break block13;
                        }
                        finally {
                            break block14;
                        }
                    }
                    ResultKt.b(object);
                    object = this.this$0;
                    object6 = this.$body;
                    try {
                        object2 = Result.Companion;
                        iterator2 = PremiumProvider.B((PremiumProvider)object);
                        this.L$0 = object;
                        this.label = bl2;
                        bl = false;
                        object5 = null;
                        int n8 = 1;
                        object4 = this;
                        object2 = a$a.a((vm.a)((Object)iterator2), null, (RequestBody)object6, this, n8, null);
                        if (object2 != object3) break block15;
                        return object3;
                    }
                    catch (Throwable throwable2) {}
                }
                object3 = object;
                object = object2;
            }
            object = (BaseDto)object;
            object = ((BaseDto)object).getData();
            object = (PremiumConsumeDto)object;
            if (object != null) {
                object2 = ((PremiumConsumeDto)object).getSuccess();
                bl3 = Intrinsics.c(object2, iterator = Boxing.a(bl2));
                if (bl3 && (object2 = ((PremiumProvider)object3).b()) != null && (iterator = ((MemberDetail)object2).getEntitlements()) != null) {
                    boolean bl4;
                    iterator = (Iterable)((Object)iterator);
                    iterator = iterator.iterator();
                    while (bl4 = iterator.hasNext()) {
                        iterator2 = iterator.next();
                        object5 = ((EntitlementsBean)((Object)(iterator2 = (EntitlementsBean)((Object)iterator2)))).getEntitlementKey();
                        bl = Intrinsics.c(object5, object6 = "subject_download");
                        if (!bl || (iterator2 = ((EntitlementsBean)((Object)iterator2)).getProperties()) == null) continue;
                        iterator2 = (Iterable)((Object)iterator2);
                        iterator2 = iterator2.iterator();
                        while (bl = iterator2.hasNext()) {
                            object5 = iterator2.next();
                            object6 = ((PropertiesBean)(object5 = (PropertiesBean)object5)).getKey();
                            boolean bl5 = Intrinsics.c(object6, object4 = "free_download_count");
                            if (!bl5) continue;
                            object6 = ((PremiumConsumeDto)object).getRemaining();
                            ((PropertiesBean)object5).setRemaining((Integer)object6);
                            object5 = c0.a;
                            object5 = ((c0)object5).b();
                            object6 = "a81j4vNmh4ta13ST";
                            object4 = o.j(object2);
                            ((MMKV)object5).putString((String)object6, (String)object4);
                            PremiumProvider.D((PremiumProvider)object3, (MemberDetail)object2);
                        }
                    }
                }
                object = Unit.a;
                return Result.constructor-impl(object);
            } else {
                object = null;
            }
            return Result.constructor-impl(object);
        }
        object3 = Result.Companion;
        object = Result.constructor-impl(ResultKt.a(throwable2));
        object = Result.exceptionOrNull-impl(object);
        if (object == null) {
            return Unit.a;
        }
        object3 = a.a;
        object2 = new StringBuilder();
        iterator = "PremiumProvider --> checkMemberRights() ---> getOrElse() --> it = ";
        ((StringBuilder)object2).append((String)((Object)iterator));
        ((StringBuilder)object2).append(object);
        object = ((StringBuilder)object2).toString();
        ((a)object3).b((String)object);
        return Unit.a;
    }
}

