/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.ps.attribution;

import com.transsion.ad.db.pslink.AttributionPoint$AttributionType;
import com.transsion.ad.ps.attribution.AttributionConsumeManager;
import com.transsion.ad.ps.attribution.AttributionProduceManager;
import com.transsion.ad.ps.attribution.BaseAttributionProvider;
import com.transsion.ad.ps.model.RecommendInfo;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.n0;

final class AttributionProduceManager$reportUrl$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ RecommendInfo $recommendInfo;
    final /* synthetic */ String $reportUrl;
    final /* synthetic */ AttributionPoint$AttributionType $type;
    int label;

    AttributionProduceManager$reportUrl$1(String string2, RecommendInfo recommendInfo, AttributionPoint$AttributionType attributionPoint$AttributionType, Continuation continuation) {
        this.$reportUrl = string2;
        this.$recommendInfo = recommendInfo;
        this.$type = attributionPoint$AttributionType;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        String string2 = this.$reportUrl;
        RecommendInfo recommendInfo = this.$recommendInfo;
        AttributionPoint$AttributionType attributionPoint$AttributionType = this.$type;
        object = new AttributionProduceManager$reportUrl$1(string2, recommendInfo, attributionPoint$AttributionType, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (AttributionProduceManager$reportUrl$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((AttributionProduceManager$reportUrl$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        block10: {
            long l8;
            boolean bl;
            Object object2;
            Object object3;
            int n8;
            Object object4;
            Object object5;
            block11: {
                int n9;
                int n10;
                block7: {
                    block8: {
                        block9: {
                            object5 = IntrinsicsKt.f();
                            n10 = this.label;
                            n9 = 1;
                            object4 = null;
                            n8 = 2;
                            if (n10 == 0) break block7;
                            if (n10 == n9) break block8;
                            if (n10 != n8) break block9;
                            ResultKt.b(object);
                            break block10;
                        }
                        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw object;
                    }
                    ResultKt.b(object);
                    break block11;
                }
                ResultKt.b(object);
                AttributionConsumeManager.c.n();
                object = this.$reportUrl;
                object3 = "http";
                object2 = null;
                bl = StringsKt.W((String)object, (String)object3, false, n8, null);
                if (!bl) {
                    return Unit.a;
                }
                object = AttributionProduceManager.c;
                object3 = this.$recommendInfo;
                if (object3 != null) {
                    l8 = ((RecommendInfo)object3).getId();
                    object3 = Boxing.e(l8);
                } else {
                    n10 = 0;
                    object3 = null;
                }
                object3 = String.valueOf(object3);
                object2 = this.$type;
                String string2 = this.$reportUrl;
                this.label = n9;
                object = ((BaseAttributionProvider)object).h((String)object3, (AttributionPoint$AttributionType)((Object)object2), string2, this);
                if (object == object5) {
                    return object5;
                }
            }
            object = (Boolean)object;
            bl = (Boolean)object;
            if (bl) {
                return Unit.a;
            }
            object = AttributionProduceManager.c;
            object3 = this.$reportUrl;
            AttributionPoint$AttributionType attributionPoint$AttributionType = this.$type;
            object2 = this.$recommendInfo;
            if (object2 != null) {
                l8 = object2.getId();
                object4 = Boxing.e(l8);
            }
            object4 = String.valueOf(object4);
            this.label = n8;
            if ((object = ((BaseAttributionProvider)object).g((String)object3, attributionPoint$AttributionType, (String)object4, this)) == object5) {
                return object5;
            }
        }
        AttributionConsumeManager.c.n();
        return Unit.a;
    }
}

