/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.redeem;

import android.content.Context;
import androidx.lifecycle.b0;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.transsion.rewardscenter.R$string;
import com.transsion.rewardscenter.model.RewardsCenterModel;
import com.transsion.rewardscenter.redeem.SkuItemProvider;
import com.transsion.rewardscenter.redeem.g;
import com.transsion.rewardscenter.redeem.h;
import com.transsion.rewardscenter.ui.RewardsCenterFragment;
import com.transsion.rewardscenter.utils.RewardsCenterApiHelper;
import com.transsion.rewardscenter.utils.p;
import com.transsion.rewardscenterapi.RedeemProductResult;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.n0;

final class SkuItemProvider$redeem$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $id;
    int label;
    final /* synthetic */ SkuItemProvider this$0;

    SkuItemProvider$redeem$1$1(SkuItemProvider skuItemProvider, String string2, Continuation continuation) {
        this.this$0 = skuItemProvider;
        this.$id = string2;
        super(2, continuation);
    }

    public static /* synthetic */ Unit a(SkuItemProvider skuItemProvider, String string2, String string3) {
        return SkuItemProvider$redeem$1$1.g(skuItemProvider, string2, string3);
    }

    public static /* synthetic */ Unit d(SkuItemProvider skuItemProvider, RedeemProductResult redeemProductResult) {
        return SkuItemProvider$redeem$1$1.h(skuItemProvider, redeemProductResult);
    }

    private static final Unit g(SkuItemProvider object, String object2, String string2) {
        int n8;
        object2 = SkuItemProvider.z((SkuItemProvider)object).c().o();
        Boolean bl = Boolean.FALSE;
        ((b0)object2).n(bl);
        if (string2 == null || (n8 = StringsKt.q0(string2)) != 0) {
            object = ((BaseItemProvider)object).k();
            n8 = R$string.redeem_failed_tips;
            string2 = ((Context)object).getString(n8);
        }
        Intrinsics.e(string2);
        p.a(false, string2);
        return Unit.a;
    }

    private static final Unit h(SkuItemProvider skuItemProvider, RedeemProductResult object) {
        object = SkuItemProvider.z(skuItemProvider).c().o();
        Boolean bl = Boolean.FALSE;
        ((b0)object).n(bl);
        object = skuItemProvider.k();
        int n8 = R$string.redeem_success;
        object = ((Context)object).getString(n8);
        Intrinsics.g(object, "getString(...)");
        n8 = 1;
        p.a(n8 != 0, (String)object);
        RewardsCenterModel.j(SkuItemProvider.z(skuItemProvider).c(), null, n8, null);
        return Unit.a;
    }

    public final Continuation create(Object object, Continuation continuation) {
        SkuItemProvider skuItemProvider = this.this$0;
        String string2 = this.$id;
        object = new SkuItemProvider$redeem$1$1(skuItemProvider, string2, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (SkuItemProvider$redeem$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((SkuItemProvider$redeem$1$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Object object2 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 1;
        if (n8 != 0) {
            if (n8 == n9) {
                ResultKt.b(object);
                return Unit.a;
            }
            object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            throw object;
        }
        ResultKt.b(object);
        object = (RewardsCenterFragment)SkuItemProvider.z(this.this$0).a().get();
        if (object != null) {
            ((RewardsCenterFragment)object).showLoading();
        }
        object = RewardsCenterApiHelper.a;
        String string2 = this.$id;
        SkuItemProvider skuItemProvider = this.this$0;
        g g9 = new g(skuItemProvider);
        skuItemProvider = this.this$0;
        h h9 = new h(skuItemProvider);
        this.label = n9;
        if ((object = ((RewardsCenterApiHelper)object).s(string2, g9, h9, this)) != object2) return Unit.a;
        return object2;
    }
}

