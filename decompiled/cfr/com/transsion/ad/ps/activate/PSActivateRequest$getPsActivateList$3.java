/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.ps.activate;

import android.os.SystemClock;
import bh.b$a;
import com.transsion.ad.ps.PSReportUtil;
import com.transsion.ad.ps.PSReportUtil$PSRequestState;
import com.transsion.ad.ps.PSReportUtil$PsDistributeSceneEnum;
import com.transsion.ad.ps.activate.PSActivateManager;
import com.transsion.ad.ps.activate.PSActivateRequest;
import com.transsion.ad.ps.activate.PsActivateDto;
import hi.f;
import ih.b;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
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
import oi.a;
import okhttp3.RequestBody;
import org.json.JSONObject;

final class PSActivateRequest$getPsActivateList$3
extends SuspendLambda
implements Function2 {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;

    PSActivateRequest$getPsActivateList$3(Continuation continuation) {
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        object = new PSActivateRequest$getPsActivateList$3(continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (PSActivateRequest$getPsActivateList$3)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((PSActivateRequest$getPsActivateList$3)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object object) {
        Throwable throwable2;
        Object object2;
        Object object3;
        Object object4;
        int n8;
        int n9;
        int n10;
        Object object5;
        Object object6;
        block24: {
            block23: {
                String string2;
                String string3;
                PSReportUtil$PSRequestState pSReportUtil$PSRequestState;
                Object object7;
                PSReportUtil$PSRequestState pSReportUtil$PSRequestState2;
                int n11;
                int n12;
                PSActivateRequest$getPsActivateList$3 pSActivateRequest$getPsActivateList$3;
                block27: {
                    int n13;
                    String string4;
                    Object object8;
                    Object object9;
                    block25: {
                        block26: {
                            pSActivateRequest$getPsActivateList$3 = this;
                            object6 = IntrinsicsKt.f();
                            n12 = this.label;
                            object5 = " --> getPsActivateList() --> url = ";
                            n11 = 3;
                            n10 = 2;
                            n9 = 1;
                            n8 = 0;
                            if (n12 != 0) {
                                if (n12 != n9) {
                                    if (n12 != n10) {
                                        if (n12 != n11) {
                                            object6 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                            throw object6;
                                        }
                                        try {
                                            ResultKt.b(object);
                                            break block23;
                                        }
                                        finally {
                                            break block24;
                                        }
                                    }
                                    object4 = (String)this.L$0;
                                    ResultKt.b(object);
                                    object3 = object4;
                                    object4 = object;
                                    break block25;
                                }
                                object4 = (JSONObject)this.L$2;
                                object3 = (String)this.L$1;
                                object2 = (JSONObject)this.L$0;
                                ResultKt.b(object);
                                object9 = object2;
                                object2 = object3;
                                object3 = object;
                                break block26;
                            }
                            ResultKt.b(object);
                            try {
                                object4 = Result.Companion;
                                object4 = new JSONObject();
                                object2 = "gaid";
                                object9 = b.a;
                                object9 = ((b)object9).i();
                                ((JSONObject)object4).put((String)object2, object9);
                                object2 = "pkgList";
                                object9 = PSActivateManager.a;
                                this.L$0 = object4;
                                this.L$1 = object2;
                                this.L$2 = object4;
                                this.label = n9;
                                object3 = ((PSActivateManager)object9).c(this);
                                if (object3 == object6) {
                                    return object6;
                                }
                                object9 = object4;
                            }
                            catch (Throwable throwable2) {}
                        }
                        ((JSONObject)object4).put((String)object2, object3);
                        object4 = f.a;
                        n9 = ((f)object4).e() ? 1 : 0;
                        object3 = n9 != 0 ? "https://feature-api.palmplaystore.com" : "https://test-feature-api.palmplaystore.com";
                        n12 = ((f)object4).b() ? 1 : 0;
                        if (n12 != 0) {
                            object8 = a.a;
                            object4 = PSActivateRequest.a;
                            object4 = PSActivateRequest.b((PSActivateRequest)object4);
                            object2 = new StringBuilder();
                            ((StringBuilder)object2).append((String)object4);
                            ((StringBuilder)object2).append((String)object5);
                            ((StringBuilder)object2).append((String)object3);
                            object4 = " --> jsonObject = ";
                            ((StringBuilder)object2).append((String)object4);
                            ((StringBuilder)object2).append(object9);
                            string4 = ((StringBuilder)object2).toString();
                            int n14 = 6;
                            pSReportUtil$PSRequestState2 = null;
                            n13 = 0;
                            a.m((a)object8, string4, 0, false, n14, null);
                        }
                        object7 = PSReportUtil.a;
                        pSReportUtil$PSRequestState = PSReportUtil$PSRequestState.REQUEST_TRIGGER;
                        String string5 = "";
                        object4 = PSReportUtil$PsDistributeSceneEnum.PS_DISTRIBUTE_SCENE_ACTIVATE;
                        String string6 = ((PSReportUtil$PsDistributeSceneEnum)((Object)object4)).getValue();
                        string3 = null;
                        string2 = null;
                        ((PSReportUtil)object7).d(pSReportUtil$PSRequestState, null, null, string5, string6);
                        object4 = PSActivateRequest.a;
                        object4 = PSActivateRequest.c((PSActivateRequest)object4);
                        object2 = bh.b.a;
                        object9 = ((JSONObject)object9).toString();
                        object8 = "toString(...)";
                        Intrinsics.g(object9, (String)object8);
                        object2 = ((b$a)object2).a(object9);
                        pSActivateRequest$getPsActivateList$3.L$0 = object3;
                        pSActivateRequest$getPsActivateList$3.L$1 = null;
                        pSActivateRequest$getPsActivateList$3.L$2 = null;
                        pSActivateRequest$getPsActivateList$3.label = n10;
                        object4 = object4.a((RequestBody)object2, (String)object3, pSActivateRequest$getPsActivateList$3);
                        if (object4 != object6) break block25;
                        return object6;
                    }
                    object4 = (PsActivateDto)object4;
                    Object object10 = f.a;
                    n10 = ((f)object10).b() ? 1 : 0;
                    if (n10 == 0) break block27;
                    object2 = a.a;
                    object10 = PSActivateRequest.a;
                    object10 = PSActivateRequest.b((PSActivateRequest)object10);
                    if (object4 != null && (object9 = ((PsActivateDto)object4).getData()) != null) {
                        int n15 = object9.size();
                        object9 = Boxing.d(n15);
                    } else {
                        boolean bl = false;
                        object9 = null;
                    }
                    object8 = new StringBuilder();
                    ((StringBuilder)object8).append((String)object10);
                    ((StringBuilder)object8).append((String)object5);
                    ((StringBuilder)object8).append((String)object3);
                    object5 = " --> postPsRecommendList = ";
                    ((StringBuilder)object8).append((String)object5);
                    ((StringBuilder)object8).append(object9);
                    object9 = ((StringBuilder)object8).toString();
                    n13 = 6;
                    object8 = null;
                    string4 = null;
                    a.m((a)object2, (String)object9, 0, false, n13, null);
                }
                PSReportUtil pSReportUtil = PSReportUtil.a;
                pSReportUtil$PSRequestState2 = PSReportUtil$PSRequestState.REQUEST_SUCCESS;
                if (object4 != null && (object5 = ((PsActivateDto)object4).getData()) != null) {
                    int n16 = object5.size();
                    object7 = object5 = Boxing.d(n16);
                } else {
                    object7 = null;
                }
                string3 = "";
                object5 = PSReportUtil$PsDistributeSceneEnum.PS_DISTRIBUTE_SCENE_ACTIVATE;
                string2 = ((PSReportUtil$PsDistributeSceneEnum)((Object)object5)).getValue();
                pSReportUtil$PSRequestState = null;
                pSReportUtil.d(pSReportUtil$PSRequestState2, (Integer)object7, null, string3, string2);
                object5 = PSActivateManager.a;
                if (object4 != null) {
                    object4 = ((PsActivateDto)object4).getData();
                } else {
                    n12 = 0;
                    object4 = null;
                }
                pSActivateRequest$getPsActivateList$3.L$0 = null;
                pSActivateRequest$getPsActivateList$3.label = n11;
                object4 = ((PSActivateManager)object5).g((List)object4, pSActivateRequest$getPsActivateList$3);
                if (object4 == object6) {
                    return object6;
                }
            }
            object6 = PSActivateRequest.d();
            ((AtomicBoolean)object6).set(false);
            object6 = Unit.a;
            return Result.constructor-impl(object6);
        }
        object4 = Result.Companion;
        object6 = Result.constructor-impl(ResultKt.a(throwable2));
        object6 = Result.exceptionOrNull-impl(object6);
        if (object6 == null) {
            return Unit.a;
        }
        object5 = a.a;
        object4 = PSActivateRequest.b(PSActivateRequest.a);
        CharSequence charSequence = new StringBuilder();
        charSequence.append((String)object4);
        object4 = " --> getPsActivateList() --> it = ";
        charSequence.append((String)object4);
        charSequence.append(object6);
        charSequence = charSequence.toString();
        n8 = 4;
        object2 = null;
        n10 = 6;
        n9 = 0;
        object3 = null;
        a.m((a)object5, (String)charSequence, n10, false, n8, null);
        object6 = PSActivateRequest.d();
        ((AtomicBoolean)object6).set(false);
        long l8 = SystemClock.elapsedRealtime();
        long l9 = 6900000L;
        PSActivateRequest.e(l8 -= l9);
        return Unit.a;
    }
}

