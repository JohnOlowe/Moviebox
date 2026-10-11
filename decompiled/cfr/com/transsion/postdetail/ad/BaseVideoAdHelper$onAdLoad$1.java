/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ad;

import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.postdetail.ad.BaseVideoAdHelper;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class BaseVideoAdHelper$onAdLoad$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ BiddingIntermediateMaterialBean $maxEcpmObject;
    final /* synthetic */ String $sceneId;
    int label;
    final /* synthetic */ BaseVideoAdHelper this$0;

    BaseVideoAdHelper$onAdLoad$1(String string2, BaseVideoAdHelper baseVideoAdHelper, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean, Continuation continuation) {
        this.$sceneId = string2;
        this.this$0 = baseVideoAdHelper;
        this.$maxEcpmObject = biddingIntermediateMaterialBean;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        String string2 = this.$sceneId;
        BaseVideoAdHelper baseVideoAdHelper = this.this$0;
        BiddingIntermediateMaterialBean biddingIntermediateMaterialBean = this.$maxEcpmObject;
        object = new BaseVideoAdHelper$onAdLoad$1(string2, baseVideoAdHelper, biddingIntermediateMaterialBean, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (BaseVideoAdHelper$onAdLoad$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((BaseVideoAdHelper$onAdLoad$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            object = this.$sceneId;
            n8 = ((String)object).hashCode();
            switch (n8) {
                default: {
                    break;
                }
                case 2049503279: {
                    String string2 = "VideoEndBidScene";
                    boolean bl = ((String)object).equals(string2);
                    if (!bl) break;
                    object = this.this$0;
                    string2 = this.$sceneId;
                    BiddingIntermediateMaterialBean biddingIntermediateMaterialBean = this.$maxEcpmObject;
                    BaseVideoAdHelper.C((BaseVideoAdHelper)object, string2, biddingIntermediateMaterialBean);
                    break;
                }
                case 354873452: {
                    Object object2 = "VerticalPauseScene";
                    boolean bl = ((String)object).equals(object2);
                    if (!bl) break;
                    object = this.this$0;
                    object2 = this.$maxEcpmObject;
                    BaseVideoAdHelper.D((BaseVideoAdHelper)object, (BiddingIntermediateMaterialBean)object2);
                    break;
                }
                case -73588874: {
                    String string3 = "VideoStartBidScene";
                    boolean bl = ((String)object).equals(string3);
                    if (!bl) break;
                    object = this.this$0;
                    String string4 = this.$sceneId;
                    BiddingIntermediateMaterialBean biddingIntermediateMaterialBean = this.$maxEcpmObject;
                    BaseVideoAdHelper.C((BaseVideoAdHelper)object, string4, biddingIntermediateMaterialBean);
                    object = this.this$0;
                    ((BaseVideoAdHelper)object).F1(string3);
                    break;
                }
                case -1994104145: {
                    Object object3 = "LandscapePauseSceneNew";
                    boolean bl = ((String)object).equals(object3);
                    if (!bl) break;
                    object = this.this$0;
                    object3 = this.$maxEcpmObject;
                    BaseVideoAdHelper.B((BaseVideoAdHelper)object, (BiddingIntermediateMaterialBean)object3);
                }
            }
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

