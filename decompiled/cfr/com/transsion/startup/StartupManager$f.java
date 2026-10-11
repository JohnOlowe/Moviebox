/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.startup;

import bg.b;
import bg.f;
import com.therouter.TheRouter;
import com.therouter.router.RouteItem;
import com.transsion.moviedetailapi.IMovieDetailService;
import com.transsion.postdetailapi.IPostDetailApi;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import lg.a$a;
import xj.a;

public final class StartupManager$f
implements f {
    StartupManager$f() {
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(RouteItem object, b object2) {
        int n8;
        int n9;
        Object[] objectArray;
        Object object3;
        Object object4;
        Object object5;
        block13: {
            Throwable throwable3;
            block11: {
                block10: {
                    block12: {
                        Throwable throwable22;
                        block9: {
                            block8: {
                                block7: {
                                    Intrinsics.h(object, "routeItem");
                                    Intrinsics.h(object2, "callback");
                                    object5 = lg.a.a;
                                    object4 = ((RouteItem)object).getPath();
                                    object3 = ((RouteItem)object).getExtras();
                                    objectArray = new StringBuilder();
                                    objectArray.append("process path :");
                                    objectArray.append((String)object4);
                                    objectArray.append(", extras:");
                                    objectArray.append(object3);
                                    objectArray = objectArray.toString();
                                    n9 = 4;
                                    object3 = "TheRouter-Interceptor";
                                    n8 = 0;
                                    a$a.f((a$a)object5, (String)object3, (String)objectArray, false, n9, null);
                                    object4 = new a((b)object2, (RouteItem)object);
                                    object2 = null;
                                    object5 = null;
                                    try {
                                        object3 = Result.Companion;
                                        object3 = IPostDetailApi.class;
                                        objectArray = new Object[]{};
                                        object3 = TheRouter.d(object3, objectArray);
                                        object3 = (IPostDetailApi)object3;
                                        if (object3 == null) break block7;
                                        object3.a((RouteItem)object, (b)object4);
                                        object3 = Unit.a;
                                        break block8;
                                    }
                                    catch (Throwable throwable22) {
                                        break block9;
                                    }
                                }
                                object3 = null;
                            }
                            Result.constructor-impl(object3);
                            break block12;
                        }
                        objectArray = Result.Companion;
                        object3 = ResultKt.a(throwable22);
                        Result.constructor-impl(object3);
                    }
                    object3 = IMovieDetailService.class;
                    try {
                        object5 = new Object[]{};
                        object5 = TheRouter.d((Class)object3, (Object[])object5);
                        object5 = (IMovieDetailService)object5;
                        if (object5 == null) break block10;
                        object5.a((RouteItem)object, (b)object4);
                        object2 = Unit.a;
                    }
                    catch (Throwable throwable3) {
                        break block11;
                    }
                }
                Result.constructor-impl(object2);
                break block13;
            }
            object2 = Result.Companion;
            object = ResultKt.a(throwable3);
            Result.constructor-impl(object);
        }
        try {
            boolean bl = ((a)object4).b();
            object = bl;
            object = Result.constructor-impl(object);
        }
        catch (Throwable throwable) {
            object2 = Result.Companion;
            object = Result.constructor-impl(ResultKt.a(throwable));
        }
        object = Result.exceptionOrNull-impl(object);
        if (object != null) {
            object4 = lg.a.a;
            object = ((Throwable)object).getMessage();
            object2 = new StringBuilder();
            ((StringBuilder)object2).append("intercepted  ");
            ((StringBuilder)object2).append((String)object);
            object3 = ((StringBuilder)object2).toString();
            n8 = 4;
            n9 = 0;
            object5 = "TheRouter-replace";
            objectArray = null;
            a$a.f((a$a)object4, (String)object5, (String)object3, false, n8, null);
        }
    }
}

