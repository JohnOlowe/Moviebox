/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.ps.distribute;

import android.text.TextUtils;
import com.hisavana.common.bean.TAdErrorCode;
import com.transsion.ad.ps.PSReportUtil;
import com.transsion.ad.ps.PSReportUtil$PSRequestState;
import com.transsion.ad.ps.distribute.PSDistributionRequestManager$getPsLinkListV2$1;
import com.transsion.ad.ps.distribute.a;
import com.transsion.ad.ps.model.PsLinkDto;
import com.transsion.ad.ps.model.RecommendInfo;
import hi.f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.RequestBody;
import org.json.JSONObject;
import qi.a$a;
import qi.b;
import zg.c;

public final class PSDistributionRequestManager {
    public static final PSDistributionRequestManager a;
    private static final Lazy b;

    static {
        Object object = new PSDistributionRequestManager();
        a = object;
        object = new a();
        b = LazyKt.b((Function0)object);
    }

    private PSDistributionRequestManager() {
    }

    public static /* synthetic */ qi.a a() {
        return PSDistributionRequestManager.f();
    }

    private final String b() {
        String string2 = PSDistributionRequestManager.class.getSimpleName();
        Intrinsics.g(string2, "getSimpleName(...)");
        return string2;
    }

    private final JSONObject c(int n8, int n9, String string2) {
        JSONObject jSONObject = new JSONObject();
        String string3 = "mb";
        jSONObject.put("bu", string3);
        String string4 = "pageIndex";
        jSONObject.put(string4, n8);
        jSONObject.put("pageSize", n9);
        Iterator iterator = "recommendCode";
        Object object = "mb_apps";
        jSONObject.put((String)((Object)iterator), object);
        n8 = TextUtils.isEmpty(string2) ? 1 : 0;
        if (n8 == 0) {
            iterator = "pushModel";
            jSONObject.put((String)((Object)iterator), string2);
        }
        iterator = qi.a.a;
        long l8 = System.currentTimeMillis();
        iterator = ((a$a)((Object)iterator)).a(l8).entrySet().iterator();
        while ((n9 = (int)(iterator.hasNext() ? 1 : 0)) != 0) {
            object = iterator.next();
            string2 = (String)object.getKey();
            object = object.getValue();
            jSONObject.put(string2, object);
        }
        return jSONObject;
    }

    private final qi.a e() {
        return (qi.a)b.getValue();
    }

    private static final qi.a f() {
        return (qi.a)c.e.a().h(qi.a.class);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object d(int var1_1, int var2_2, String var3_3, String var4_4, di.a var5_5, Continuation var6_6) {
        block24: {
            block23: {
                block22: {
                    var7_7 = this;
                    var8_8 = var3_3;
                    var9_9 = var6_6;
                    var10_13 = var6_6 instanceof PSDistributionRequestManager$getPsLinkListV2$1;
                    if (var10_13 == 0) ** GOTO lbl-1000
                    var11_14 = var6_6;
                    var11_14 = (PSDistributionRequestManager$getPsLinkListV2$1)var6_6;
                    var12_15 = var11_14.label;
                    var13_16 = -1 << -1;
                    var14_17 = var12_15 & var13_16;
                    if (var14_17 != 0) {
                        var11_14.label = var12_15 -= var13_16;
                    } else lbl-1000:
                    // 2 sources

                    {
                        var11_14 = new PSDistributionRequestManager$getPsLinkListV2$1(var7_7, (Continuation)var9_9);
                    }
                    var9_9 = var11_14;
                    var11_14 = var11_14.result;
                    var15_18 = IntrinsicsKt.f();
                    var12_15 = var9_9.label;
                    var16_19 = 1;
                    if (var12_15 == 0) ** GOTO lbl32
                    if (var12_15 != var16_19) {
                        var9_9 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw var9_9;
                    }
                    var17_20 = (di.a)var9_9.L$1;
                    var18_21 = var9_9 = var9_9.L$0;
                    var18_21 = (String)var9_9;
                    ResultKt.b(var11_14);
                    break block24;
                    finally {
                        break block22;
                    }
lbl32:
                    // 1 sources

                    ResultKt.b(var11_14);
                    var10_13 = var1_1;
                    var12_15 = var2_2;
                    var18_21 = var4_4;
                    var19_25 = var7_7.c(var1_1, var2_2, (String)var4_4);
                    var11_14 = f.a;
                    var12_15 = (int)var11_14.e();
                    var17_20 = var12_15 != 0 ? "https://feature-api.palmplaystore.com" : "https://test-feature-api.palmplaystore.com";
                    var20_26 = var17_20;
                    var10_13 = (int)var11_14.b();
                    if (var10_13 != 0) {
                        var21_27 = oi.a.a;
                        var11_14 = this.b();
                        var17_20 = new StringBuilder();
                        var17_20.append((String)var11_14);
                        var17_20.append(" --> getPsLinkListBySlot() --> scene = ");
                        var17_20.append(var8_8);
                        var17_20.append(" --> url = ");
                        var17_20.append((String)var20_26);
                        var11_14 = " --> jsonObject = ";
                        var17_20.append((String)var11_14);
                        var17_20.append(var19_25);
                        var22_28 = var17_20.toString();
                        var23_29 = 6;
                        oi.a.i(var21_27, var22_28, 0, false, var23_29, null);
                    }
                    var11_14 = PSReportUtil.a;
                    var17_20 = PSReportUtil$PSRequestState.REQUEST_TRIGGER;
                    var24_22 = "";
                    var25_23 = "";
                    var13_16 = 0;
                    var18_21 = null;
                    var26_24 = var3_3;
                    var11_14.d((PSReportUtil$PSRequestState)var17_20, null, (String)var24_22, (String)var25_23, (String)var3_3);
                    var11_14 = Result.Companion;
                    var11_14 = this.e();
                    var17_20 = bh.b.a;
                    var18_21 = var19_25.toString();
                    var24_22 = "toString(...)";
                    Intrinsics.g(var18_21, (String)var24_22);
                    var17_20 = var17_20.a(var18_21);
                    var9_9.L$0 = var8_8;
                    var18_21 = var5_5;
                    break block23;
                }
lbl84:
                // 2 sources

                while (true) {
                    var11_14 = Result.Companion;
                    var9_9 = Result.constructor-impl(ResultKt.a((Throwable)var9_9));
                    if ((var9_9 = Result.exceptionOrNull-impl(var9_9)) == null) {
                        return Unit.a;
                    }
                    var11_14 = PSReportUtil.a;
                    var24_22 = PSReportUtil$PSRequestState.REQUEST_FAIL;
                    var25_23 = var9_9.getMessage();
                    var26_24 = "";
                    var8_8 = null;
                    var3_3 = null;
                    var4_4 = var25_23;
                    var5_5 = var26_24;
                    var6_6 = var18_21;
                    var11_14.d((PSReportUtil$PSRequestState)var24_22, null, (String)var25_23, (String)var26_24, (String)var18_21);
                    if (var17_20 == null) return Unit.a;
                    var9_9 = String.valueOf(var9_9.getMessage());
                    var13_16 = 0;
                    var18_21 = null;
                    var11_14 = new TAdErrorCode(0, (String)var9_9);
                    var17_20.e((TAdErrorCode)var11_14, null);
                    return Unit.a;
                }
            }
            var9_9.L$1 = var5_5;
            var9_9.label = var16_19;
            var11_14 = var11_14.b((RequestBody)var17_20, (String)var20_26, (Continuation)var9_9);
            if (var11_14 == var15_18) {
                return var15_18;
            }
            var17_20 = var5_5;
            var18_21 = var8_8;
        }
        var11_14 = (PsLinkDto)var11_14;
        var9_9 = PSReportUtil.a;
        var24_22 = PSReportUtil$PSRequestState.REQUEST_SUCCESS;
        if (var11_14 != null && (var25_23 = var11_14.getData()) != null) {
            var27_30 = var25_23.size();
            var25_23 = Boxing.d(var27_30);
        } else {
            var27_30 = 0;
            var25_23 = null;
        }
        var26_24 = "";
        var8_8 = "";
        var3_3 = var25_23;
        var4_4 = var26_24;
        var5_5 = var8_8;
        var6_6 = var18_21;
        var9_9.d((PSReportUtil$PSRequestState)var24_22, (Integer)var25_23, (String)var26_24, var8_8, (String)var18_21);
        var9_9 = new ArrayList();
        if (var11_14 != null && (var11_14 = var11_14.getData()) != null) {
            var11_14 = (Iterable)var11_14;
            var11_14 = var11_14.iterator();
            while ((var14_17 = (int)var11_14.hasNext()) != 0) {
                var24_22 = var11_14.next();
                var24_22 = (RecommendInfo)var24_22;
                var25_23 = qi.b.a;
                var27_30 = (int)var25_23.n();
                if (var27_30 == 0 && (var27_30 = (int)TextUtils.isEmpty((CharSequence)(var25_23 = var24_22.getGpLink()))) != 0) continue;
                var9_9.add(var24_22);
            }
        }
        if (var17_20 != null) {
            var17_20.v((List)var9_9);
            var9_9 = Unit.a;
        } else {
            var9_9 = null;
        }
        var9_9 = Result.constructor-impl(var9_9);
        return var9_9;
        catch (Throwable var9_11) lbl-1000:
        // 2 sources

        {
            while (true) {
                var17_20 = var18_21;
                var18_21 = var8_8;
                ** continue;
                break;
            }
        }
        catch (Throwable var9_12) {
            var18_21 = var5_5;
            ** continue;
        }
    }
}

