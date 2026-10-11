/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.util;

import com.transsnet.downloader.DownloadManagerApi;
import com.transsnet.downloader.manager.DownloadEsHelper;
import com.transsnet.downloader.util.LocalVideoNotExistUtil;
import com.transsnet.downloader.util.LocalVideoNotExistUtil$delete$2$2;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.flow.event.sync.event.DownloadRefreshEvent;
import java.io.File;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.u0;
import kotlinx.coroutines.y0;
import lg.a;
import lg.a$a;
import my.e;

final class LocalVideoNotExistUtil$delete$2
extends SuspendLambda
implements Function2 {
    final /* synthetic */ boolean $isSeries;
    final /* synthetic */ String $path;
    final /* synthetic */ String $resourceId;
    final /* synthetic */ int $seriesPosition;
    final /* synthetic */ String $subjectId;
    int label;

    LocalVideoNotExistUtil$delete$2(String string2, String string3, boolean bl, int n8, String string4, Continuation continuation) {
        this.$resourceId = string2;
        this.$path = string3;
        this.$isSeries = bl;
        this.$seriesPosition = n8;
        this.$subjectId = string4;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        String string2 = this.$resourceId;
        String string3 = this.$path;
        boolean bl = this.$isSeries;
        int n8 = this.$seriesPosition;
        String string4 = this.$subjectId;
        object = new LocalVideoNotExistUtil$delete$2(string2, string3, bl, n8, string4, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (LocalVideoNotExistUtil$delete$2)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((LocalVideoNotExistUtil$delete$2)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        String string2;
        boolean bl;
        String string3;
        int n8;
        String string4;
        Object object2;
        Object object3;
        int n9;
        Object object4;
        block11: {
            int bl4;
            block12: {
                int bl3;
                block13: {
                    int n10;
                    block14: {
                        block6: {
                            block7: {
                                block8: {
                                    block9: {
                                        block10: {
                                            object4 = IntrinsicsKt.f();
                                            int bl6 = this.label;
                                            bl4 = 4;
                                            bl3 = 3;
                                            n10 = 2;
                                            n9 = 1;
                                            if (bl6 == 0) break block6;
                                            if (bl6 == n9) break block7;
                                            if (bl6 == n10) break block8;
                                            if (bl6 == bl3) break block9;
                                            if (bl6 != bl4) break block10;
                                            ResultKt.b(object);
                                            break block11;
                                        }
                                        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                        throw object;
                                    }
                                    ResultKt.b(object);
                                    break block12;
                                }
                                ResultKt.b(object);
                                break block13;
                            }
                            ResultKt.b(object);
                            break block14;
                        }
                        ResultKt.b(object);
                        object3 = a.a;
                        object = this.$resourceId;
                        object2 = new StringBuilder();
                        ((StringBuilder)object2).append("2 delete, resourceId = ");
                        ((StringBuilder)object2).append((String)object);
                        string4 = ((StringBuilder)object2).toString();
                        n8 = 4;
                        string3 = "LocalVideoNotExistUtil";
                        a$a.f((a$a)object3, string3, string4, false, n8, null);
                        object = DownloadEsHelper.m.a();
                        object2 = this.$resourceId;
                        this.label = n9;
                        object = ((DownloadEsHelper)object).l((String)object2, null, null, this);
                        if (object == object4) {
                            return object4;
                        }
                    }
                    object = this.$path;
                    if (object != null && (bl = ((File)(object2 = new File((String)object))).exists())) {
                        ((File)object2).delete();
                    }
                    object = LocalVideoNotExistUtil.h(LocalVideoNotExistUtil.a);
                    object2 = this.$resourceId;
                    this.label = n10;
                    if ((object = object.b((String)object2, this)) == object4) {
                        return object4;
                    }
                }
                object = y0.c();
                string2 = this.$resourceId;
                object2 = new LocalVideoNotExistUtil$delete$2$2(string2, null);
                this.label = bl3;
                object = i.g((CoroutineContext)object, (Function2)object2, this);
                if (object == object4) {
                    return object4;
                }
            }
            this.label = bl4;
            long l8 = 200L;
            object = u0.a(l8, this);
            if (object == object4) {
                return object4;
            }
        }
        object3 = a.a;
        n8 = 4;
        string3 = "LocalVideoNotExistUtil";
        string4 = "2 delete, \u5237\u65b0\u5217\u8868";
        a$a.f((a$a)object3, string3, string4, false, n8, null);
        bl = this.$isSeries;
        if (bl) {
            object = LocalVideoNotExistUtil.a;
            int n11 = this.$seriesPosition;
            LocalVideoNotExistUtil.j((LocalVideoNotExistUtil)object, n11);
        }
        object = new e(n9 != 0, false);
        object4 = AppScopeVMlProvider.INSTANCE;
        object2 = FlowEventBus.class;
        Object object5 = (FlowEventBus)((AppScopeVMlProvider)object4).getApplicationScopeViewModel((Class)object2);
        String string5 = e.class.getName();
        string2 = "getName(...)";
        Intrinsics.g(string5, string2);
        long l9 = 0L;
        ((FlowEventBus)object5).postEvent(string5, object, l9);
        object3 = object;
        object = new DownloadRefreshEvent("", "", false, false, 12, null);
        object4 = (FlowEventBus)((AppScopeVMlProvider)object4).getApplicationScopeViewModel((Class)object2);
        object2 = DownloadRefreshEvent.class.getName();
        Intrinsics.g(object2, string2);
        ((FlowEventBus)object4).postEvent((String)object2, object, l9);
        object4 = DownloadManagerApi.j.a();
        object2 = this.$subjectId;
        object5 = this.$resourceId;
        boolean bl2 = this.$isSeries;
        DownloadManagerApi.B0((DownloadManagerApi)object4, (String)object2, (String)object5, bl2, false, false, 24, null);
        return Unit.a;
    }
}

