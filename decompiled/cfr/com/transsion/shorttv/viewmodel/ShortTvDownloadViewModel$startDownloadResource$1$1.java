/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.viewmodel;

import bh.b;
import bh.b$a;
import com.blankj.utilcode.util.o;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.shorttv.bean.DownloadItem;
import com.transsion.shorttv.bean.StartDownloadBean;
import com.transsion.shorttv.bean.StartRequestBean;
import com.transsion.shorttv.viewmodel.ShortTvDownloadViewModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.c;
import okhttp3.RequestBody;
import vg.a;

final class ShortTvDownloadViewModel$startDownloadResource$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ List $beanList;
    final /* synthetic */ String $subjectId;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ ShortTvDownloadViewModel this$0;

    ShortTvDownloadViewModel$startDownloadResource$1$1(List list2, ShortTvDownloadViewModel shortTvDownloadViewModel, String string2, Continuation continuation) {
        this.$beanList = list2;
        this.this$0 = shortTvDownloadViewModel;
        this.$subjectId = string2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        List list2 = this.$beanList;
        ShortTvDownloadViewModel shortTvDownloadViewModel = this.this$0;
        String string2 = this.$subjectId;
        ShortTvDownloadViewModel$startDownloadResource$1$1 shortTvDownloadViewModel$startDownloadResource$1$1 = new ShortTvDownloadViewModel$startDownloadResource$1$1(list2, shortTvDownloadViewModel, string2, continuation);
        shortTvDownloadViewModel$startDownloadResource$1$1.L$0 = object;
        return shortTvDownloadViewModel$startDownloadResource$1$1;
    }

    public final Object invoke(c object, Continuation object2) {
        object = (ShortTvDownloadViewModel$startDownloadResource$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((ShortTvDownloadViewModel$startDownloadResource$1$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        block6: {
            Object object2;
            int n8;
            int n9;
            Object object3;
            block7: {
                Object object4;
                Object object5;
                boolean bl;
                block3: {
                    block4: {
                        block5: {
                            object3 = IntrinsicsKt.f();
                            int n10 = this.label;
                            n9 = 2;
                            n8 = 1;
                            if (n10 == 0) break block3;
                            if (n10 == n8) break block4;
                            if (n10 != n9) break block5;
                            ResultKt.b(object);
                            break block6;
                        }
                        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw object;
                    }
                    object2 = (c)this.L$0;
                    ResultKt.b(object);
                    break block7;
                }
                ResultKt.b(object);
                object2 = object = this.L$0;
                object2 = (c)object;
                object = new ArrayList();
                Object object6 = this.$beanList;
                String string2 = this.$subjectId;
                object6 = object6.iterator();
                while (bl = object6.hasNext()) {
                    object5 = (DownloadItem)object6.next();
                    String string3 = ((DownloadItem)object5).getResourceId();
                    object5 = ((DownloadItem)object5).getEpse();
                    object4 = new StartDownloadBean(string2, string3, (Integer)object5);
                    object.add(object4);
                }
                object6 = ShortTvDownloadViewModel.e(this.this$0);
                string2 = a.a.a();
                object5 = b.a;
                object4 = new StartRequestBean((List)object);
                object = o.j(object4);
                object4 = "toJson(...)";
                Intrinsics.g(object, (String)object4);
                object = ((b$a)object5).a(object);
                this.L$0 = object2;
                this.label = n8;
                object = object6.d(string2, (RequestBody)object, this);
                if (object == object3) {
                    return object3;
                }
            }
            object = ((BaseDto)object).getData();
            n8 = 0;
            this.L$0 = null;
            this.label = n9;
            object = object2.emit(object, this);
            if (object == object3) {
                return object3;
            }
        }
        return Unit.a;
    }
}

