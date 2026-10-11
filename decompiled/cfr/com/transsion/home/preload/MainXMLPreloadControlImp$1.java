/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.preload;

import android.app.Activity;
import android.os.Build;
import android.view.View;
import com.transsion.home.preload.MainXMLPreloadControlImp;
import com.transsion.home.preload.MainXMLPreloadControlImp$1$opMovieRankResult$1;
import com.transsion.home.preload.MainXMLPreloadControlImp$1$postListResult$1;
import com.transsion.home.preload.MainXMLPreloadControlImp$1$rankingResult$1;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import lg.a;
import lg.a$a;

final class MainXMLPreloadControlImp$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Activity $activity;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ MainXMLPreloadControlImp this$0;

    MainXMLPreloadControlImp$1(MainXMLPreloadControlImp mainXMLPreloadControlImp, Activity activity, Continuation continuation) {
        this.this$0 = mainXMLPreloadControlImp;
        this.$activity = activity;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        MainXMLPreloadControlImp mainXMLPreloadControlImp = this.this$0;
        Activity activity = this.$activity;
        MainXMLPreloadControlImp$1 mainXMLPreloadControlImp$1 = new MainXMLPreloadControlImp$1(mainXMLPreloadControlImp, activity, continuation);
        mainXMLPreloadControlImp$1.L$0 = object;
        return mainXMLPreloadControlImp$1;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (MainXMLPreloadControlImp$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((MainXMLPreloadControlImp$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        CharSequence charSequence;
        Object object2;
        Object object3;
        block11: {
            int n8;
            Object object4;
            Object object5;
            int n9;
            Object object6;
            Object object7;
            int n10;
            int n11;
            block12: {
                MainXMLPreloadControlImp$1$postListResult$1 mainXMLPreloadControlImp$1$postListResult$1;
                int n12;
                block13: {
                    block7: {
                        block8: {
                            block9: {
                                block10: {
                                    object3 = IntrinsicsKt.f();
                                    int n13 = this.label;
                                    n11 = 3;
                                    n10 = 2;
                                    n12 = 1;
                                    if (n13 == 0) break block7;
                                    if (n13 == n12) break block8;
                                    if (n13 == n10) break block9;
                                    if (n13 != n11) break block10;
                                    object3 = (n0)this.L$0;
                                    ResultKt.b(object);
                                    break block11;
                                }
                                object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                throw object;
                            }
                            object2 = (n0)this.L$0;
                            ResultKt.b(object);
                            break block12;
                        }
                        object2 = (n0)this.L$0;
                        ResultKt.b(object);
                        break block13;
                    }
                    ResultKt.b(object);
                    object2 = object = this.L$0;
                    object2 = (n0)object;
                    int n14 = Build.VERSION.SDK_INT;
                    int n15 = 30;
                    if (n14 == n15 && (n14 = (int)(StringsKt.H((String)(object = Build.MANUFACTURER), (String)(object7 = "TCL"), n12 != 0) ? 1 : 0)) != 0) {
                        return Unit.a;
                    }
                    object6 = y0.b();
                    object = this.$activity;
                    mainXMLPreloadControlImp$1$postListResult$1 = new MainXMLPreloadControlImp$1$postListResult$1((Activity)object, null);
                    n9 = 2;
                    object5 = null;
                    object7 = object2;
                    object = i.b((n0)object2, (CoroutineContext)object6, null, mainXMLPreloadControlImp$1$postListResult$1, n9, null);
                    this.L$0 = object2;
                    this.label = n12;
                    if ((object = object.i(this)) == object3) {
                        return object3;
                    }
                }
                object = (View)object;
                n12 = o0.g((n0)object2) ? 1 : 0;
                if (n12 == 0) {
                    return Unit.a;
                }
                MainXMLPreloadControlImp.i(this.this$0, (View)object);
                object7 = a.a;
                object = Thread.currentThread().getName();
                object4 = new StringBuilder();
                ((StringBuilder)object4).append("---- postListView preload success, ThreadName = ");
                ((StringBuilder)object4).append((String)object);
                object5 = ((StringBuilder)object4).toString();
                mainXMLPreloadControlImp$1$postListResult$1 = null;
                a$a.f((a$a)object7, "MainXMLPreload", (String)object5, false, 4, null);
                object7 = y0.b();
                object = this.$activity;
                object5 = new MainXMLPreloadControlImp$1$rankingResult$1((Activity)object, null);
                n8 = 2;
                n9 = 0;
                object6 = null;
                object4 = object2;
                object = i.b((n0)object2, (CoroutineContext)object7, null, (Function2)object5, n8, null);
                this.L$0 = object2;
                this.label = n10;
                object = object.i(this);
                if (object == object3) {
                    return object3;
                }
            }
            object = (View)object;
            n10 = o0.g((n0)object2) ? 1 : 0;
            if (n10 == 0) {
                return Unit.a;
            }
            MainXMLPreloadControlImp.h(this.this$0, (View)object);
            object4 = a.a;
            object = Thread.currentThread().getName();
            charSequence = new StringBuilder();
            charSequence.append("---- itemRanking preload success, ThreadName = ");
            charSequence.append((String)object);
            object6 = charSequence.toString();
            n9 = 0;
            a$a.f((a$a)object4, "MainXMLPreload", (String)object6, false, 4, null);
            object7 = y0.b();
            object = this.$activity;
            object5 = new MainXMLPreloadControlImp$1$opMovieRankResult$1((Activity)object, null);
            n8 = 2;
            object6 = null;
            object4 = object2;
            object = i.b((n0)object2, (CoroutineContext)object7, null, (Function2)object5, n8, null);
            this.L$0 = object2;
            this.label = n11;
            object = object.i(this);
            if (object == object3) {
                return object3;
            }
            object3 = object2;
        }
        object = (View)object;
        boolean bl = o0.g((n0)object3);
        if (!bl) {
            return Unit.a;
        }
        MainXMLPreloadControlImp.g(this.this$0, (View)object);
        object2 = a.a;
        object = Thread.currentThread().getName();
        object3 = new StringBuilder();
        ((StringBuilder)object3).append("---- itemSubjectOpView preload success, ThreadName = ");
        ((StringBuilder)object3).append((String)object);
        charSequence = ((StringBuilder)object3).toString();
        a$a.f((a$a)object2, "MainXMLPreload", (String)charSequence, false, 4, null);
        return Unit.a;
    }
}

