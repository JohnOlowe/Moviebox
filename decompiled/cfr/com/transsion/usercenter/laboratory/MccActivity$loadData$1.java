/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.laboratory;

import android.text.TextUtils;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$m;
import bh.a;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tencent.mmkv.MMKV;
import com.transsion.ad.db.mcc.LocalMcc;
import com.transsion.ad.strategy.NationalInformationManager;
import com.transsion.usercenter.laboratory.MccActivity;
import com.transsion.usercenter.laboratory.g1;
import fw.h;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.u0;

final class MccActivity$loadData$1
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ MccActivity this$0;

    MccActivity$loadData$1(MccActivity mccActivity, Continuation continuation) {
        this.this$0 = mccActivity;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        MccActivity mccActivity = this.this$0;
        object = new MccActivity$loadData$1(mccActivity, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (MccActivity$loadData$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((MccActivity$loadData$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        Object object2;
        block12: {
            boolean bl;
            String string2;
            boolean bl2;
            boolean bl3;
            block13: {
                block9: {
                    block10: {
                        block11: {
                            object2 = IntrinsicsKt.f();
                            boolean bl4 = this.label;
                            bl3 = 2 != 0;
                            bl2 = true;
                            if (!bl4) break block9;
                            if (bl4 == bl2) break block10;
                            if (bl4 != bl3) break block11;
                            ResultKt.b(object);
                            break block12;
                        }
                        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw object;
                    }
                    ResultKt.b(object);
                    break block13;
                }
                ResultKt.b(object);
                object = NationalInformationManager.a;
                this.label = bl2;
                object = ((NationalInformationManager)object).c(this);
                if (object == object2) {
                    return object2;
                }
            }
            object = (List)object;
            ArrayList<Object> arrayList = new ArrayList<Object>();
            Object object3 = a.a.c();
            Object object4 = "";
            if (object3 != null && (object3 = ((MMKV)object3).getString(string2 = "sp_code", (String)object4)) != null) {
                object4 = object3;
            }
            MccActivity.Z(this.this$0, null);
            object = (Iterable)object;
            object3 = this.this$0;
            object = object.iterator();
            string2 = null;
            int n8 = 0;
            g1 g12 = null;
            while (bl = object.hasNext()) {
                Object object5;
                boolean bl5;
                Object object6 = object.next();
                int n9 = n8 + 1;
                if (n8 < 0) {
                    CollectionsKt.u();
                }
                if (bl5 = TextUtils.equals((CharSequence)(object5 = ((LocalMcc)(object6 = (LocalMcc)object6)).getMcc()), (CharSequence)object4)) {
                    object5 = new g1(bl2, (LocalMcc)object6);
                    arrayList.add(object5);
                    MccActivity.Z((MccActivity)object3, (LocalMcc)object6);
                    MccActivity.Y((MccActivity)object3, n8);
                } else {
                    g12 = new g1(false, (LocalMcc)object6);
                    n8 = arrayList.add(g12) ? 1 : 0;
                    Boxing.a(n8 != 0);
                }
                n8 = n9;
            }
            object = MccActivity.X(this.this$0);
            if (object != null) {
                ((BaseQuickAdapter)object).n1(arrayList);
            }
            this.label = bl3;
            long l8 = 2000L;
            object = u0.a(l8, this);
            if (object == object2) {
                return object2;
            }
        }
        object = MccActivity.V(this.this$0);
        if (object != null && (object = ((h)object).f) != null && (object = ((RecyclerView)object).getLayoutManager()) != null) {
            object2 = this.this$0;
            int n10 = MccActivity.W((MccActivity)object2);
            ((RecyclerView$m)object).scrollToPosition(n10);
        }
        return Unit.a;
    }
}

