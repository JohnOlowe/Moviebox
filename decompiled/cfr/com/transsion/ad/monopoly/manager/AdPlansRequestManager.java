/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.monopoly.manager;

import android.text.TextUtils;
import com.cloud.hisavana.sdk.common.util.a0;
import com.transsion.ad.MBAd;
import com.transsion.ad.a;
import com.transsion.ad.db.plan.MbAdDbPlans;
import com.transsion.ad.monopoly.manager.AdPlansRequestManager$checkDownloadMaterial$1;
import com.transsion.ad.monopoly.manager.AdPlansRequestManager$checkResult$1;
import com.transsion.ad.monopoly.manager.AdPlansRequestManager$deleteExpireAdPlan$1;
import com.transsion.ad.monopoly.manager.AdPlansRequestManager$handleResponse$1;
import com.transsion.ad.monopoly.manager.AdPlansRequestManager$requestNonAdPlanList$1;
import com.transsion.ad.monopoly.manager.AdPlansRequestManager$saveAndDownload$1;
import com.transsion.ad.monopoly.manager.AdPlansRequestManager$updateAdPlanToDatabase$1;
import com.transsion.ad.monopoly.manager.AdPlansStorageManager;
import com.transsion.ad.monopoly.model.AdMaterialList;
import com.transsion.ad.monopoly.model.AdPlans;
import com.transsion.ad.monopoly.model.CtxAttributeConfig;
import com.transsion.ad.monopoly.model.MbAdImage;
import com.transsion.ad.monopoly.model.MbAdPlansBean;
import com.transsion.ad.monopoly.model.MbAdPlansDto;
import com.transsion.ad.monopoly.model.MbAdVideo;
import com.transsion.ad.monopoly.plan.AdPlanSourceManager;
import com.transsion.ad.monopoly.plan.AdPlansTransform;
import com.transsion.ad.ps.distribute.PSAdPlanRequestManager;
import com.transsion.ad.scene.d;
import com.transsion.ad.strategy.AppManager;
import com.transsion.ad.strategy.f;
import com.transsion.ad.strategy.h;
import com.transsion.ad.strategy.s;
import java.io.File;
import java.io.Serializable;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import pi.a$a;
import ti.p;
import zg.c;

public final class AdPlansRequestManager {
    public static final AdPlansRequestManager a;
    private static final Lazy b;
    private static AtomicBoolean c;

    static {
        Object object = new AdPlansRequestManager();
        a = object;
        object = new com.transsion.ad.monopoly.manager.a();
        b = LazyKt.b((Function0)object);
        c = object = new AtomicBoolean(false);
    }

    private AdPlansRequestManager() {
    }

    public static /* synthetic */ pi.a a() {
        return AdPlansRequestManager.s();
    }

    public static final /* synthetic */ Object b(AdPlansRequestManager adPlansRequestManager, List list2, Continuation continuation) {
        return adPlansRequestManager.h(list2, continuation);
    }

    public static final /* synthetic */ Object c(AdPlansRequestManager adPlansRequestManager, MbAdPlansDto mbAdPlansDto, String string2, Continuation continuation) {
        return adPlansRequestManager.i(mbAdPlansDto, string2, continuation);
    }

    public static final /* synthetic */ Object d(AdPlansRequestManager adPlansRequestManager, String string2, String string3, Continuation continuation) {
        return adPlansRequestManager.j(string2, string3, continuation);
    }

    public static final /* synthetic */ Object e(AdPlansRequestManager adPlansRequestManager, MbAdPlansDto mbAdPlansDto, String string2, Continuation continuation) {
        return adPlansRequestManager.r(mbAdPlansDto, string2, continuation);
    }

    public static final /* synthetic */ Object f(AdPlansRequestManager adPlansRequestManager, MbAdPlansDto mbAdPlansDto, Continuation continuation) {
        return adPlansRequestManager.v(mbAdPlansDto, continuation);
    }

    public static final /* synthetic */ Object g(AdPlansRequestManager adPlansRequestManager, AdPlans adPlans2, Continuation continuation) {
        return adPlansRequestManager.w(adPlans2, continuation);
    }

    /*
     * Unable to fully structure code
     */
    private final Object h(List var1_1, Continuation var2_2) {
        block13: {
            block14: {
                var3_3 = var2_2 instanceof AdPlansRequestManager$checkDownloadMaterial$1;
                if (!var3_3) ** GOTO lbl-1000
                var4_4 = var2_2;
                var4_4 = (AdPlansRequestManager$checkDownloadMaterial$1)var2_2;
                var5_5 = var4_4.label;
                var6_6 = -1 << -1;
                var7_7 = var5_5 & var6_6;
                if (var7_7 != 0) {
                    var4_4.label = var5_5 -= var6_6;
                } else lbl-1000:
                // 2 sources

                {
                    var4_4 = new AdPlansRequestManager$checkDownloadMaterial$1(this, (Continuation)var2_2);
                }
                var2_2 = var4_4.result;
                var8_8 = IntrinsicsKt.f();
                var6_6 = var4_4.label;
                var7_7 = 1;
                if (var6_6 == 0) break block13;
                if (var6_6 != var7_7) break block14;
                var1_1 = (AdPlans)var4_4.L$2;
                var9_9 = (Iterator<T>)var4_4.L$1;
                var10_10 = (Ref$BooleanRef)var4_4.L$0;
                ResultKt.b(var2_2);
                ** GOTO lbl43
            }
            var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            throw var1_1;
        }
        ResultKt.b(var2_2);
        var2_2 = new Ref$BooleanRef();
        var2_2.element = var7_7;
        var1_1 = ((Iterable)var1_1).iterator();
        var9_9 = var1_1;
        var10_10 = var2_2;
        block0: while (var11_11 = var9_9.hasNext()) {
            var1_1 = (AdPlans)var9_9.next();
            var2_2 = AdPlansStorageManager.a;
            var12_12 = var1_1.getId();
            var4_4.L$0 = var10_10;
            var4_4.L$1 = var9_9;
            var4_4.L$2 = var1_1;
            var4_4.label = var7_7;
            if ((var2_2 = var2_2.n(var12_12, var4_4)) == var8_8) {
                return var8_8;
            }
lbl43:
            // 3 sources

            var2_2 = (MbAdDbPlans)var2_2;
            var12_12 = null;
            if (var2_2 != null) {
                var13_13 = AdPlansTransform.a;
                if ((var2_2 = var13_13.b((MbAdDbPlans)var2_2)) != null && (var13_13 = var2_2.getAdMaterialList()) != null && (var14_14 = (var13_13 = (Collection)var13_13).isEmpty() ^ var7_7) == var7_7) {
                    var13_13 = var2_2.getAdMaterialList();
                    if (var13_13 != null) {
                        var13_13 = ((Iterable)var13_13).iterator();
                        var15_15 = 0;
                        while (var16_16 = var13_13.hasNext()) {
                            var17_17 = var13_13.next();
                            var18_18 = var15_15 + 1;
                            if (var15_15 < 0) {
                                CollectionsKt.u();
                            }
                            if ((var15_15 = (int)(var17_17 = (AdMaterialList)var17_17).getDownloadMaterialSuccess()) == 0) {
                                var10_10.element = false;
                                continue block0;
                            }
                            var15_15 = var18_18;
                        }
                    }
                    if (!(var11_11 = (var13_13 = AdPlanSourceManager.a).b((AdPlans)var1_1)) || (var1_1 = var2_2.getExtImage()) == null) continue;
                    var1_1 = var2_2.getExtImage();
                    var14_14 = 0;
                    var13_13 = null;
                    if (var1_1 != null) {
                        var1_1 = var1_1.getUrl();
                    } else {
                        var11_11 = false;
                        var1_1 = null;
                    }
                    if (var11_11 = TextUtils.isEmpty((CharSequence)var1_1)) continue;
                    var1_1 = var2_2.getExtImage();
                    if (var1_1 != null) {
                        var13_13 = var1_1.getPath();
                    }
                    if (!(var11_11 = TextUtils.isEmpty(var13_13))) continue;
                    var10_10.element = false;
                    continue;
                }
                var10_10.element = false;
                continue;
            }
            var10_10.element = false;
        }
        return Boxing.a(var10_10.element);
    }

    /*
     * Unable to fully structure code
     */
    private final Object i(MbAdPlansDto var1_1, String var2_2, Continuation var3_3) {
        block20: {
            block17: {
                block18: {
                    block19: {
                        block13: {
                            block14: {
                                block15: {
                                    block16: {
                                        var4_4 = var3_3 instanceof AdPlansRequestManager$checkResult$1;
                                        if (!var4_4) ** GOTO lbl-1000
                                        var5_5 = var3_3;
                                        var5_5 = (AdPlansRequestManager$checkResult$1)var3_3;
                                        var6_6 = var5_5.label;
                                        var7_7 = -1 << -1;
                                        var8_8 = var6_6 & var7_7;
                                        if (var8_8 != 0) {
                                            var5_5.label = var6_6 -= var7_7;
                                        } else lbl-1000:
                                        // 2 sources

                                        {
                                            var5_5 = new AdPlansRequestManager$checkResult$1(this, (Continuation)var3_3);
                                        }
                                        var3_3 = var5_5.result;
                                        var9_9 = IntrinsicsKt.f();
                                        var7_7 = var5_5.label;
                                        var8_8 = 3;
                                        var10_10 = 2;
                                        var11_11 = 1;
                                        if (var7_7 == 0) break block13;
                                        if (var7_7 == var11_11) break block14;
                                        if (var7_7 == var10_10) break block15;
                                        if (var7_7 != var8_8) break block16;
                                        var1_1 = (String)var5_5.L$3;
                                        var2_2 = (String)var5_5.L$2;
                                        var9_9 = (String)var5_5.L$1;
                                        var5_5 = (oi.a)var5_5.L$0;
                                        ResultKt.b(var3_3);
                                        var12_12 = var5_5;
                                        break block17;
                                    }
                                    var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    throw var1_1;
                                }
                                var1_1 = (String)var5_5.L$2;
                                var2_2 = (String)var5_5.L$1;
                                var13_13 = (MbAdPlansDto)var5_5.L$0;
                                ResultKt.b(var3_3);
                                break block18;
                            }
                            var2_2 = var1_1 = var5_5.L$1;
                            var2_2 = (String)var1_1;
                            var1_1 = (MbAdPlansDto)var5_5.L$0;
                            ResultKt.b(var3_3);
                            break block19;
                        }
                        ResultKt.b(var3_3);
                        if (var1_1 != null && (var3_3 = var1_1.getData()) != null) {
                            var3_3 = var3_3.getAdPlans();
                        } else {
                            var14_14 = false;
                            var3_3 = null;
                        }
                        if (var3_3 != null) {
                            var3_3 = var1_1.getData().getAdPlans();
                            var5_5.L$0 = var1_1;
                            var5_5.L$1 = var2_2;
                            var5_5.label = var11_11;
                            if ((var3_3 = this.h((List)var3_3, (Continuation)var5_5)) == var9_9) {
                                return var9_9;
                            } else {
                                ** GOTO lbl59
                            }
                        }
                        break block20;
                    }
                    var3_3 = (Boolean)var3_3;
                    var14_14 = var3_3.booleanValue();
                    if (!var14_14) break block20;
                    var3_3 = String.valueOf(var1_1.getData().getVersion());
                    ri.c.a.j((String)var2_2, (String)var3_3);
                    var13_13 = f.a.c();
                    var12_12 = "non_ad_plan_version";
                    var13_13.putString((String)var12_12, (String)var3_3);
                    var5_5.L$0 = var1_1;
                    var5_5.L$1 = var2_2;
                    var5_5.L$2 = var3_3;
                    var5_5.label = var10_10;
                    var13_13 = this.j((String)var3_3, (String)var2_2, (Continuation)var5_5);
                    if (var13_13 == var9_9) {
                        return var9_9;
                    }
                    var13_13 = var1_1;
                    var1_1 = var3_3;
                }
                var3_3 = var13_13.getData().getAdPlans();
                this.k((List)var3_3);
                var3_3 = oi.a.a;
                var13_13 = this.p();
                var15_15 = AdPlansStorageManager.a;
                var5_5.L$0 = var3_3;
                var5_5.L$1 = var13_13;
                var5_5.L$2 = var2_2;
                var5_5.L$3 = var1_1;
                var5_5.label = var8_8;
                var5_5 = var15_15.j((Continuation)var5_5);
                if (var5_5 == var9_9) {
                    return var9_9;
                }
                var12_12 = var3_3;
                var3_3 = var5_5;
                var9_9 = var13_13;
            }
            var5_5 = new StringBuilder();
            var5_5.append((String)var9_9);
            var9_9 = " --> checkResult() --> \u66f4\u65b0\u5b8c\u8ba1\u5212\u4e14\u4e0b\u8f7d\u5b8c\u7d20\u6750,\u65b0\u8ba1\u5212\u53ef\u7528 --> lastVersion = ";
            var5_5.append((String)var9_9);
            var5_5.append((String)var2_2);
            var2_2 = " --> newVersion = ";
            var5_5.append((String)var2_2);
            var5_5.append((String)var1_1);
            var5_5.append(" --> size = ");
            var5_5.append(var3_3);
            var16_16 = var5_5.toString();
            var17_17 = 6;
            oi.a.c((oi.a)var12_12, var16_16, 0, false, var17_17, null);
            var1_1 = MBAd.a.c();
            if (var1_1 != null && (var18_18 = var1_1.l()) == var11_11) {
                var1_1 = ti.h.a;
                var2_2 = com.transsion.ad.a.a;
                var3_3 = var2_2.b();
                var3_3 = var1_1.e((String)var3_3);
                var2_2 = var2_2.b();
                var1_1 = var1_1.g((String)var2_2);
                var5_5 = oi.a.a;
                var2_2 = new StringBuilder();
                var2_2.append("fileSizeMap = ");
                var2_2.append(var3_3);
                var3_3 = " --> folderSizeFormatted = ";
                var2_2.append((String)var3_3);
                var2_2.append((String)var1_1);
                var9_9 = var2_2.toString();
                var10_10 = 6;
                var11_11 = 0;
                var7_7 = 0;
                var13_13 = null;
                var8_8 = 0;
                oi.a.c((oi.a)var5_5, (String)var9_9, 0, false, var10_10, null);
            }
        }
        return Unit.a;
    }

    /*
     * Unable to fully structure code
     */
    private final Object j(String var1_1, String var2_2, Continuation var3_3) {
        var4_4 = var3_3 instanceof AdPlansRequestManager$deleteExpireAdPlan$1;
        if (!var4_4) ** GOTO lbl-1000
        var5_5 = var3_3;
        var5_5 = (AdPlansRequestManager$deleteExpireAdPlan$1)var3_3;
        var6_6 = var5_5.label;
        var7_7 = -1 << -1;
        var8_8 = var6_6 & var7_7;
        if (var8_8 != 0) {
            var5_5.label = var6_6 -= var7_7;
        } else lbl-1000:
        // 2 sources

        {
            var5_5 = new AdPlansRequestManager$deleteExpireAdPlan$1(this, (Continuation)var3_3);
        }
        var3_3 = var5_5.result;
        var9_9 = IntrinsicsKt.f();
        var7_7 = var5_5.label;
        var8_8 = 1;
        if (var7_7 == 0) ** GOTO lbl25
        if (var7_7 == var8_8) {
            var2_2 = var1_1 = var5_5.L$1;
            var2_2 = (String)var1_1;
            var1_1 = (String)var5_5.L$0;
            ResultKt.b(var3_3);
        } else {
            var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            throw var1_1;
lbl25:
            // 1 sources

            ResultKt.b(var3_3);
            var10_10 = TextUtils.isEmpty((CharSequence)var1_1);
            if (var10_10) {
                return Unit.a;
            }
            var3_3 = AdPlansStorageManager.a;
            var5_5.L$0 = var1_1;
            var5_5.L$1 = var2_2;
            var5_5.label = var8_8;
            if ((var3_3 = var3_3.f((String)var1_1, (Continuation)var5_5)) == var9_9) {
                return var9_9;
            }
        }
        var5_5 = oi.a.a;
        var3_3 = this.p();
        var9_9 = new StringBuilder();
        var9_9.append((String)var3_3);
        var9_9.append(" --> deleteExpireAdPlan() --> newVersion = ");
        var9_9.append((String)var1_1);
        var9_9.append(" -- lastVersion = ");
        var9_9.append((String)var2_2);
        var9_9.append(" --> \u5220\u9664\u8fc7\u671f\u8ba1\u5212 -- success");
        var9_9 = var9_9.toString();
        oi.a.c((oi.a)var5_5, (String)var9_9, 0, false, 6, null);
        return Unit.a;
    }

    private final void k(List object) {
        String string2;
        Object object2;
        Object object3;
        Object object4;
        char c9;
        Serializable serializable = new HashSet();
        object = ((Iterable)object).iterator();
        while ((c9 = object.hasNext()) != '\u0000') {
            boolean bl;
            object4 = (AdPlans)object.next();
            object3 = ((AdPlans)object4).getAdMaterialList();
            if (object3 != null) {
                boolean bl2;
                object3 = ((Iterable)object3).iterator();
                while (bl2 = object3.hasNext()) {
                    object2 = (AdMaterialList)object3.next();
                    string2 = ((AdMaterialList)object2).getType();
                    boolean bl3 = Intrinsics.c("TextAdMaterial", string2);
                    String string3 = null;
                    if (bl3) {
                        if ((object2 = ((AdMaterialList)object2).getImage()) != null) {
                            string3 = ((MbAdImage)object2).getPath();
                        }
                        ((HashSet)serializable).add(string3);
                        continue;
                    }
                    if ((object2 = ((AdMaterialList)object2).getVideo()) != null) {
                        string3 = ((MbAdVideo)object2).getPath();
                    }
                    ((HashSet)serializable).add(string3);
                }
            }
            if (bl = TextUtils.isEmpty(object3 = ((AdPlans)object4).getAdvertiserAvatarPath())) continue;
            object4 = ((AdPlans)object4).getAdvertiserAvatarPath();
            ((HashSet)serializable).add(object4);
        }
        object = com.transsion.ad.a.a.b();
        c9 = File.separatorChar;
        object3 = new StringBuilder();
        ((StringBuilder)object3).append((String)object);
        ((StringBuilder)object3).append(c9);
        object = ((StringBuilder)object3).toString();
        object4 = ti.h.a;
        object3 = new File((String)object);
        ((ti.h)object4).c((File)object3, (HashSet)serializable);
        object2 = oi.a.a;
        object = this.p();
        serializable = new StringBuilder();
        ((StringBuilder)serializable).append((String)object);
        ((StringBuilder)serializable).append(" --> deleteExpireMaterial() --> \u5220\u9664\u8fc7\u671f\u8d44\u6e90 -- success");
        string2 = ((StringBuilder)serializable).toString();
        oi.a.c((oi.a)object2, string2, 0, false, 6, null);
    }

    private final boolean l(AdPlans object) {
        boolean bl;
        Object object2;
        boolean bl2 = false;
        String string2 = null;
        Object object3 = object != null ? ((AdPlans)object).getAdvertiserAvatar() : null;
        object3 = this.m((String)object3);
        if (object != null) {
            ((AdPlans)object).setAdvertiserAvatarPath((String)object3);
        }
        object3 = object != null ? ((AdPlans)object).getExtImage() : null;
        this.n((MbAdImage)object3);
        object3 = null;
        if (object != null && (object2 = ((AdPlans)object).getAdMaterialList()) != null && (bl = (object2 = ((Iterable)object2).iterator()).hasNext())) {
            long l8;
            long l9;
            long l10;
            Object object4;
            Object object5 = ((AdMaterialList)(object2 = (AdMaterialList)object2.next())).getType();
            bl = Intrinsics.c(object5, object4 = "TextAdMaterial");
            if (bl) {
                object5 = ((AdMaterialList)object2).getImage();
                if (object5 != null) {
                    string2 = ((MbAdImage)object5).getUrl();
                }
            } else {
                object5 = ((AdMaterialList)object2).getVideo();
                if (object5 != null) {
                    string2 = ((MbAdVideo)object5).getUrl();
                }
            }
            object5 = a0.c(string2);
            object4 = com.transsion.ad.a.a.b();
            int n8 = File.separatorChar;
            CharSequence charSequence = new StringBuilder();
            charSequence.append((String)object4);
            charSequence.append((char)n8);
            charSequence.append((String)object5);
            charSequence.append(".");
            charSequence.append("mineType");
            object5 = charSequence.toString();
            object4 = new File((String)object5);
            Object object6 = ((AdMaterialList)object2).getType();
            n8 = Intrinsics.c(object6, "VideoAdMaterial") ? 1 : 0;
            charSequence = " -- localFileSize = ";
            String string3 = " downloadFileSuccess = ";
            long l11 = 0L;
            int n9 = 1;
            if (n8 != 0) {
                long l12;
                long l13;
                long l14;
                long l15;
                long l16;
                object6 = ((AdMaterialList)object2).getVideo();
                n8 = object6 != null && (object6 = ((MbAdVideo)object6).getSize()) != null ? (Integer)object6 : n9;
                boolean bl3 = ((File)object4).isFile();
                if (bl3 && (bl3 = ((File)object4).exists()) && (l16 = (l15 = (l14 = ((File)object4).length()) - l11) == 0L ? 0 : (l15 < 0L ? -1 : 1)) > 0) {
                    object = ((AdMaterialList)object2).getVideo();
                    if (object != null) {
                        ((MbAdVideo)object).setPath((String)object5);
                    }
                    ((AdMaterialList)object2).setDownloadMaterialSuccess(n9 != 0);
                    return n9 != 0;
                }
                h h9 = h.a;
                bl2 = h9.a(string2, (String)object5);
                l11 = ((File)object4).length();
                if (bl2 && (l13 = (l12 = l11 - (l14 = (long)n8)) == 0L ? 0 : (l12 < 0L ? -1 : 1)) >= 0) {
                    object = ((AdMaterialList)object2).getVideo();
                    if (object != null) {
                        ((MbAdVideo)object).setPath((String)object5);
                    }
                    ((AdMaterialList)object2).setDownloadMaterialSuccess(n9 != 0);
                    return n9 != 0;
                }
                object4 = oi.a.a;
                object2 = a.p();
                object = ((AdPlans)object).getId();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append((String)object2);
                stringBuilder.append(" --> downloadAdPlan() --> \u89c6\u9891\u7d20\u6750\u4e0b\u8f7d\u5931\u8d25 -- adPlans.id = ");
                stringBuilder.append((String)object);
                stringBuilder.append(string3);
                stringBuilder.append(bl2);
                stringBuilder.append((String)charSequence);
                stringBuilder.append(l11);
                stringBuilder.append(" -- remoteFileSize = ");
                stringBuilder.append(n8);
                stringBuilder.append(" destination = ");
                stringBuilder.append((String)object5);
                object6 = stringBuilder.toString();
                oi.a.c((oi.a)object4, (String)object6, 6, false, 4, null);
                return false;
            }
            n8 = ((File)object4).isFile() ? 1 : 0;
            if (n8 != 0 && (n8 = (int)(((File)object4).exists() ? 1 : 0)) != 0 && (n8 = (int)((l10 = (l9 = ((File)object4).length()) - l11) == 0L ? 0 : (l10 < 0L ? -1 : 1))) > 0) {
                object = ((AdMaterialList)object2).getImage();
                if (object != null) {
                    ((MbAdImage)object).setPath((String)object5);
                }
                ((AdMaterialList)object2).setDownloadMaterialSuccess(n9 != 0);
                return n9 != 0;
            }
            object6 = h.a;
            bl2 = ((h)object6).a(string2, (String)object5);
            long l17 = ((File)object4).length();
            if (bl2 && (l8 = l17 == l11 ? 0 : (l17 < l11 ? -1 : 1)) > 0) {
                object = ((AdMaterialList)object2).getImage();
                if (object != null) {
                    ((MbAdImage)object).setPath((String)object5);
                }
                ((AdMaterialList)object2).setDownloadMaterialSuccess(n9 != 0);
                return n9 != 0;
            }
            object2 = oi.a.a;
            String string4 = a.p();
            object = ((AdPlans)object).getId();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string4);
            string4 = " --> downloadAdPlan() --> \u56fe\u7247\u7d20\u6750\u4e0b\u8f7d\u5931\u8d25 -- adPlans.id = ";
            stringBuilder.append(string4);
            stringBuilder.append((String)object);
            stringBuilder.append(string3);
            stringBuilder.append(bl2);
            stringBuilder.append((String)charSequence);
            stringBuilder.append(l17);
            object = " -- destination = ";
            stringBuilder.append((String)object);
            stringBuilder.append((String)object5);
            object6 = stringBuilder.toString();
            l8 = 4;
            stringBuilder = null;
            int n10 = 6;
            string3 = null;
            object4 = object2;
            oi.a.c((oi.a)object2, (String)object6, n10, false, (int)l8, null);
        }
        return false;
    }

    private final String m(String string2) {
        String string3 = a0.c(string2);
        Object object = com.transsion.ad.a.a.b();
        char c9 = File.separatorChar;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object);
        stringBuilder.append(c9);
        stringBuilder.append(string3);
        stringBuilder.append(".");
        stringBuilder.append("mineType");
        string3 = stringBuilder.toString();
        object = ti.h.a;
        boolean bl = ((ti.h)object).h(string3);
        if (bl) {
            return string3;
        }
        object = h.a;
        boolean bl2 = ((h)object).a(string2, string3);
        if (!bl2) {
            string3 = "";
        }
        return string3;
    }

    private final void n(MbAdImage mbAdImage) {
        if (mbAdImage == null) {
            return;
        }
        String string2 = mbAdImage.getUrl();
        boolean bl = TextUtils.isEmpty(string2);
        if (bl) {
            return;
        }
        string2 = mbAdImage.getUrl();
        String string3 = a0.c(string2);
        Object object = com.transsion.ad.a.a.b();
        char c9 = File.separatorChar;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object);
        stringBuilder.append(c9);
        stringBuilder.append(string3);
        stringBuilder.append(".");
        stringBuilder.append("mineType");
        string3 = stringBuilder.toString();
        object = ti.h.a;
        boolean bl2 = ((ti.h)object).h(string3);
        if (bl2) {
            mbAdImage.setPath(string3);
            return;
        }
        object = h.a;
        bl = ((h)object).a(string2, string3);
        if (bl) {
            mbAdImage.setPath(string3);
        }
    }

    private final Object o(AdPlans adPlans2, Continuation continuation) {
        boolean bl;
        Object object = adPlans2;
        Object object2 = AdPlanSourceManager.a;
        boolean bl2 = ((AdPlanSourceManager)object2).j(adPlans2);
        if (!(bl2 || (bl2 = ((AdPlanSourceManager)object2).e(adPlans2)) || (bl2 = ((AdPlanSourceManager)object2).g(adPlans2)) || (bl = ((AdPlanSourceManager)object2).l(adPlans2)))) {
            bl = this.l(adPlans2);
            if (bl) {
                object = this.w(adPlans2, continuation);
                if (object == (object2 = IntrinsicsKt.f())) {
                    return object;
                }
                return Unit.a;
            }
            return Unit.a;
        }
        object2 = oi.a.a;
        String string2 = this.p();
        String string3 = adPlans2.getAdSource();
        String string4 = adPlans2.getName();
        String string5 = adPlans2.getId();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> downloadMaterialAndSaveAdPlans() --> PS\u865a\u62df\u8ba1\u5212\u548c\u3001Hi\u865a\u62df\u8ba1\u5212 --> \u4e0d\u9700\u8981\u4e0b\u8f7d\u7d20\u6750\u7684 --> ");
        stringBuilder.append(string3);
        stringBuilder.append(" --> adPlan.name = ");
        stringBuilder.append(string4);
        stringBuilder.append(" --> adPlan.id = ");
        stringBuilder.append(string5);
        string2 = stringBuilder.toString();
        int n8 = 6;
        stringBuilder = null;
        string3 = null;
        string4 = null;
        oi.a.c((oi.a)object2, string2, 0, false, n8, null);
        int n9 = 8191;
        object2 = new AdMaterialList(null, null, null, null, null, null, null, null, null, false, null, null, null, n9, null);
        bl2 = true;
        ((AdMaterialList)object2).setDownloadMaterialSuccess(bl2);
        object2 = CollectionsKt.e(object2);
        ((AdPlans)object).setAdMaterialList((List)object2);
        object = this.w(adPlans2, continuation);
        object2 = IntrinsicsKt.f();
        if (object == object2) {
            return object;
        }
        return Unit.a;
    }

    private final String p() {
        String string2 = AdPlansRequestManager.class.getSimpleName();
        Intrinsics.g(string2, "getSimpleName(...)");
        return string2;
    }

    private final pi.a q() {
        return (pi.a)b.getValue();
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private final Object r(MbAdPlansDto var1_1, String var2_2, Continuation var3_3) {
        block16: {
            block17: {
                block18: {
                    block12: {
                        block13: {
                            block14: {
                                block15: {
                                    var4_4 = this;
                                    var5_5 = var1_1;
                                    var6_6 = var2_2;
                                    var7_7 = var3_3;
                                    var8_8 = var3_3 instanceof AdPlansRequestManager$handleResponse$1;
                                    if (!var8_8) ** GOTO lbl-1000
                                    var9_9 = var3_3;
                                    var9_9 = (AdPlansRequestManager$handleResponse$1)var3_3;
                                    var10_10 = var9_9.label;
                                    var11_11 = -1 << -1;
                                    var12_12 = var10_10 & var11_11;
                                    if (var12_12 != 0) {
                                        var9_9.label = var10_10 -= var11_11;
                                    } else lbl-1000:
                                    // 2 sources

                                    {
                                        var9_9 = new AdPlansRequestManager$handleResponse$1(var4_4, (Continuation)var7_7);
                                    }
                                    var7_7 = var9_9.result;
                                    var13_13 = IntrinsicsKt.f();
                                    var11_11 = var9_9.label;
                                    var12_12 = 3;
                                    var14_14 = 2;
                                    var15_15 = 1;
                                    if (var11_11 == 0) break block12;
                                    if (var11_11 == var15_15) break block13;
                                    if (var11_11 == var14_14) break block14;
                                    if (var11_11 != var12_12) break block15;
                                    ResultKt.b(var7_7);
                                    break block16;
                                }
                                var5_5 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                throw var5_5;
                            }
                            var5_5 = (String)var9_9.L$1;
                            var6_6 = (MbAdPlansDto)var9_9.L$0;
                            ResultKt.b(var7_7);
                            break block17;
                        }
                        var5_5 = (String)var9_9.L$1;
                        var6_6 = (MbAdPlansDto)var9_9.L$0;
                        ResultKt.b(var7_7);
                        var16_16 = var6_6;
                        var6_6 = var5_5;
                        var5_5 = var16_16;
                        break block18;
                    }
                    ResultKt.b(var7_7);
                    var7_7 = null;
                    if (var5_5 == null) {
                        var17_17 = oi.a.a;
                        var5_5 = this.p();
                        var9_9 = new StringBuilder();
                        var9_9.append((String)var5_5);
                        var9_9.append(" --> handleResponse() --> mbAdConfig == null --> lastVersion = ");
                        var9_9.append((String)var6_6);
                        var18_19 = var9_9.toString();
                        oi.a.c(var17_17, var18_19, 6, false, 4, null);
                        return Boxing.a(false);
                    }
                    var19_21 = var1_1.getData();
                    if (var19_21 != null) {
                        var19_21 = var19_21.getVersion();
                    } else {
                        var11_11 = 0;
                        var19_21 = null;
                    }
                    var19_21 = String.valueOf(var19_21);
                    var17_18 = var1_1.getData();
                    if (var17_18 != null && (var17_18 = var17_18.getAdPlans()) != null) {
                        var20_22 = var17_18.size();
                        var17_18 = Boxing.d(var20_22);
                    } else {
                        var20_23 = false;
                        var17_18 = null;
                    }
                    var18_20 = var1_1.getCode();
                    var21_24 = Intrinsics.c(var18_20, "0");
                    var22_25 = " --> newVersion = ";
                    if (!var21_24) {
                        var23_26 = oi.a.a;
                        var5_5 = this.p();
                        var9_9 = new StringBuilder();
                        var9_9.append((String)var5_5);
                        var9_9.append(" --> handleResponse() --> mbAdConfig.code != 0 --> lastVersion = ");
                        var9_9.append((String)var6_6);
                        var9_9.append((String)var22_25);
                        var9_9.append((String)var19_21);
                        var24_28 = var9_9.toString();
                        oi.a.c(var23_26, var24_28, 6, false, 4, null);
                        return Boxing.a(false);
                    }
                    var18_20 = s.a;
                    var23_27 = var1_1.getData();
                    var18_20.d((MbAdPlansBean)var23_27);
                    var18_20 = com.transsion.ad.strategy.d.a;
                    var23_27 = var1_1.getData();
                    var18_20.e((MbAdPlansBean)var23_27);
                    var18_20 = d.a;
                    var18_20.g((MbAdPlansDto)var5_5);
                    var21_24 = TextUtils.equals((CharSequence)var6_6, (CharSequence)var19_21);
                    if (var21_24) {
                        var23_27 = oi.a.a;
                        var5_5 = this.p();
                        var7_7 = new StringBuilder();
                        var7_7.append((String)var5_5);
                        var7_7.append(" --> handleResponse() --> \u7248\u672c\u53f7\u4e00\u81f4\uff0c\u670d\u52a1\u7aef\u4e0d\u4f1a\u4e0b\u53d1list \u7701\u6d41\u91cf --> lastVersion = ");
                        var7_7.append((String)var6_6);
                        var7_7.append((String)var22_25);
                        var7_7.append((String)var19_21);
                        var24_29 = var7_7.toString();
                        oi.a.c((oi.a)var23_27, var24_29, 0, false, 6, null);
                        return Boxing.a((boolean)var15_15);
                    }
                    ri.c.a.i((String)var6_6, (String)var19_21);
                    var18_20 = oi.a.a;
                    var23_27 = this.p();
                    var24_30 /* !! */  = new StringBuilder();
                    var24_30 /* !! */ .append((String)var23_27);
                    var24_30 /* !! */ .append(" --> handleResponse() --> lastVersion = ");
                    var24_30 /* !! */ .append((String)var6_6);
                    var24_30 /* !! */ .append((String)var22_25);
                    var24_30 /* !! */ .append((String)var19_21);
                    var24_30 /* !! */ .append(" --> size = ");
                    var24_30 /* !! */ .append(var17_18);
                    var24_30 /* !! */ .append(" --> \u5f00\u59cb\u589e\u91cf\u66f4\u65b0");
                    var24_30 /* !! */  = var24_30 /* !! */ .toString();
                    var25_31 = 6;
                    var23_27 = var18_20;
                    oi.a.c((oi.a)var18_20, (String)var24_30 /* !! */ , 0, false, var25_31, null);
                    var17_18 = this.p();
                    var22_25 = new StringBuilder();
                    var22_25.append((String)var17_18);
                    var22_25.append(" --> handleResponse() --> \u4fdd\u8bc1\u8ba1\u5212\u5173\u95ed\u7684\u53ca\u65f6\u6027\uff0c\u5c06\u4e0d\u662f\u6700\u65b0\u7248\u672c\u7684\u8ba1\u5212\u6807\u8bb0\u4e3a\u4e0d\u53ef\u7528 --> isValid = false");
                    var24_30 /* !! */  = var22_25.toString();
                    oi.a.c((oi.a)var18_20, (String)var24_30 /* !! */ , 0, false, var25_31, null);
                    var17_18 = AdPlansStorageManager.a;
                    var9_9.L$0 = var5_5;
                    var9_9.L$1 = var6_6;
                    var9_9.label = var15_15;
                    var7_7 = var17_18.u(false, (String)var19_21, (Continuation)var9_9);
                    if (var7_7 == var13_13) {
                        return var13_13;
                    }
                }
                var9_9.L$0 = var5_5;
                var9_9.L$1 = var6_6;
                var9_9.label = var14_14;
                var7_7 = var4_4.v((MbAdPlansDto)var5_5, (Continuation)var9_9);
                if (var7_7 == var13_13) {
                    return var13_13;
                }
                var16_16 = var6_6;
                var6_6 = var5_5;
                var5_5 = var16_16;
            }
            var9_9.L$0 = null;
            var9_9.L$1 = null;
            var9_9.label = var12_12;
            var5_5 = var4_4.i((MbAdPlansDto)var6_6, (String)var5_5, (Continuation)var9_9);
            if (var5_5 == var13_13) {
                return var13_13;
            }
        }
        return Boxing.a((boolean)var15_15);
    }

    private static final pi.a s() {
        return (pi.a)zg.c.e.a().h(pi.a.class);
    }

    public static /* synthetic */ Object u(AdPlansRequestManager adPlansRequestManager, String string2, Function1 function1, Continuation continuation, int n8, Object object) {
        if ((n8 &= 2) != 0) {
            function1 = null;
        }
        return adPlansRequestManager.t(string2, function1, continuation);
    }

    /*
     * Unable to fully structure code
     */
    private final Object v(MbAdPlansDto var1_1, Continuation var2_2) {
        block26: {
            block22: {
                block23: {
                    block24: {
                        block25: {
                            var3_3 = var2_2;
                            var4_4 = var2_2 instanceof AdPlansRequestManager$saveAndDownload$1;
                            if (!var4_4) ** GOTO lbl-1000
                            var5_5 = var2_2;
                            var5_5 = (AdPlansRequestManager$saveAndDownload$1)var2_2;
                            var6_6 = var5_5.label;
                            var7_7 = -1 << -1;
                            var8_8 = var6_6 & var7_7;
                            if (var8_8 != 0) {
                                var5_5.label = var6_6 -= var7_7;
                            } else lbl-1000:
                            // 2 sources

                            {
                                var5_5 = new AdPlansRequestManager$saveAndDownload$1(this, (Continuation)var3_3);
                            }
                            var3_3 = var5_5.result;
                            var9_9 = IntrinsicsKt.f();
                            var8_8 = var5_5.label;
                            var10_10 = 4;
                            var11_11 = 3;
                            var12_12 = 2;
                            var13_13 = 1;
                            if (var8_8 == 0) break block22;
                            if (var8_8 == var13_13) break block23;
                            if (var8_8 == var12_12 || var8_8 == var11_11) break block24;
                            if (var8_8 != var10_10) break block25;
                            var14_14 = (Iterator)var5_5.L$2;
                            var15_15 = (String)var5_5.L$1;
                            var16_16 = (MbAdPlansDto)var5_5.L$0;
                            ResultKt.b(var3_3);
                            ** GOTO lbl220
                        }
                        var3_3 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw var3_3;
                    }
                    var14_14 = (Iterator)var5_5.L$2;
                    var15_15 = (String)var5_5.L$1;
                    var16_16 = (MbAdPlansDto)var5_5.L$0;
                    ResultKt.b(var3_3);
                    ** GOTO lbl156
                }
                var14_14 = (AdPlans)var5_5.L$3;
                var15_15 = (Iterator)var5_5.L$2;
                var16_16 = (String)var5_5.L$1;
                var17_17 = (MbAdPlansDto)var5_5.L$0;
                ResultKt.b(var3_3);
                ** GOTO lbl72
            }
            ResultKt.b(var3_3);
            var3_3 = var1_1 != null && (var3_3 = var1_1.getData()) != null ? var3_3.getVersion() : null;
            var3_3 = String.valueOf(var3_3);
            if (var1_1 == null || (var14_14 = var1_1.getData()) == null || (var14_14 = var14_14.getAdPlans()) == null) break block26;
            var15_15 = ((Iterable)var14_14).iterator();
            var14_14 = var5_5;
            var5_5 = var3_3;
            var3_3 = var1_1;
            while (var18_18 = var15_15.hasNext()) {
                block27: {
                    block28: {
                        var16_16 = (AdPlans)var15_15.next();
                        var17_17 = AdPlansStorageManager.a;
                        var19_19 = var16_16.getId();
                        var14_14.L$0 = var3_3;
                        var14_14.L$1 = var5_5;
                        var14_14.L$2 = var15_15;
                        var14_14.L$3 = var16_16;
                        var14_14.label = var13_13;
                        if ((var17_17 = var17_17.n((String)var19_19, (Continuation)var14_14)) == var9_9) {
                            return var9_9;
                        }
                        var20_20 = var17_17;
                        var17_17 = var3_3;
                        var3_3 = var20_20;
                        var21_21 = var16_16;
                        var16_16 = var5_5;
                        var5_5 = var14_14;
                        var14_14 = var21_21;
lbl72:
                        // 2 sources

                        var3_3 = (MbAdDbPlans)var3_3;
                        var14_14.setVersion((String)var16_16);
                        var14_14.setValid((boolean)var13_13);
                        var19_19 = var17_17.getData().getCtxAttributeConfig();
                        var14_14.setCtxAttributeConfig((CtxAttributeConfig)var19_19);
                        var19_19 = var17_17.getData().getCountryCode();
                        var14_14.setCountryCode((String)var19_19);
                        var19_19 = " --> adPlan.id = ";
                        if (var3_3 == null) break block27;
                        var22_22 = AdPlansTransform.a.b((MbAdDbPlans)var3_3);
                        if (var22_22 != null && (var23_23 = var22_22.getAdMaterialList()) != null) {
                            var23_23 = (AdMaterialList)CollectionsKt.u0((List)var23_23);
                        } else {
                            var24_24 = false;
                            var23_23 = null;
                        }
                        if (var23_23 != null) {
                            var24_24 = var23_23.getDownloadMaterialSuccess();
                        } else {
                            var24_24 = false;
                            var23_23 = null;
                        }
                        if (var22_22 != null) {
                            var25_25 = var14_14.getCtxAttributeConfig();
                            var22_22.setCtxAttributeConfig((CtxAttributeConfig)var25_25);
                        }
                        var25_25 = var14_14.getVersion();
                        var3_3.setVersion((String)var25_25);
                        var13_13 = (int)var14_14.isValid();
                        var3_3.setValid((boolean)var13_13);
                        var25_25 = var3_3.getShowDate();
                        var26_26 = p.a;
                        var27_27 = var26_26.c();
                        var10_10 = TextUtils.equals((CharSequence)var25_25, (CharSequence)var27_27);
                        if (var10_10 != 0) {
                            var27_27 = var3_3.getShowedTimes();
                        } else {
                            var10_10 = 0;
                            var27_27 = null;
                        }
                        var25_25 = var3_3.getShowDate();
                        var14_14.setShowDate((String)var25_25);
                        var14_14.setShowedTimes((Integer)var27_27);
                        if (!var24_24 || (var10_10 = (int)TextUtils.equals((CharSequence)(var27_27 = var3_3.getAdPlanUpdateTime()), (CharSequence)(var25_25 = var14_14.getAdPlanUpdateTime()))) == 0) break block28;
                        if (var22_22 != null) {
                            var27_27 = var22_22.getAdMaterialList();
                        } else {
                            var10_10 = 0;
                            var27_27 = null;
                        }
                        var14_14.setAdMaterialList((List)var27_27);
                        if (var22_22 != null) {
                            var27_27 = var22_22.getAdvertiserAvatarPath();
                        } else {
                            var10_10 = 0;
                            var27_27 = null;
                        }
                        var14_14.setAdvertiserAvatarPath((String)var27_27);
                        var28_28 = oi.a.a;
                        var27_27 = AdPlansRequestManager.a.p();
                        var25_25 = var14_14.getName();
                        var14_14 = var14_14.getId();
                        var22_22 = new StringBuilder();
                        var22_22.append((String)var27_27);
                        var27_27 = " --> saveAndDownload() --> \u5e7f\u544a\u8ba1\u5212\u5df2\u5b58\u5728\u6570\u636e\u5e93 --> \u5185\u5bb9 \u65e0\u65e0\u65e0 \u53d8\u5316 --> \u5c06DB\u6570\u636e\u8d4b\u503c\u7ed9DataBean --> adPlan.name = ";
                        var22_22.append((String)var27_27);
                        var22_22.append((String)var25_25);
                        var22_22.append((String)var19_19);
                        var22_22.append((String)var14_14);
                        var29_29 = var22_22.toString();
                        var30_30 = 2;
                        oi.a.c(var28_28, var29_29, 0, false, var30_30, null);
                        var14_14 = AdPlansStorageManager.a;
                        var5_5.L$0 = var17_17;
                        var5_5.L$1 = var16_16;
                        var5_5.L$2 = var15_15;
                        var5_5.L$3 = null;
                        var5_5.label = var11_11;
                        var3_3 = var14_14.p((MbAdDbPlans)var3_3, (Continuation)var5_5);
                        if (var3_3 == var9_9) {
                            return var9_9;
                        }
                        while (true) {
                            var14_14 = var15_15;
                            var15_15 = var16_16;
                            var16_16 = var17_17;
lbl156:
                            // 2 sources

                            var3_3 = var16_16;
                            var10_10 = 4;
lbl158:
                            // 2 sources

                            while (true) {
                                continue;
                                break;
                            }
                            break;
                        }
                    }
                    var28_28 = oi.a.a;
                    var3_3 = AdPlansRequestManager.a;
                    var27_27 = super.p();
                    var25_25 = var14_14.getName();
                    var22_22 = var14_14.getId();
                    var23_23 = new StringBuilder();
                    var23_23.append((String)var27_27);
                    var27_27 = " --> saveAndDownload() --> \u5e7f\u544a\u8ba1\u5212\u5df2\u5b58\u5728\u6570\u636e\u5e93 --> \u5185\u5bb9 \u6709\u6709\u6709 \u53d8\u5316 --> \u4e0b\u8f7d\u7d20\u6750\u3001\u66f4\u65b0\u6570\u636e\u5e93 --> adPlan.name = ";
                    var23_23.append((String)var27_27);
                    var23_23.append((String)var25_25);
                    var23_23.append((String)var19_19);
                    var23_23.append((String)var22_22);
                    var29_29 = var23_23.toString();
                    var30_30 = 2;
                    oi.a.c(var28_28, var29_29, 0, false, var30_30, null);
                    var5_5.L$0 = var17_17;
                    var5_5.L$1 = var16_16;
                    var5_5.L$2 = var15_15;
                    var5_5.L$3 = null;
                    var5_5.label = var12_12;
                    if ((var3_3 = super.o((AdPlans)var14_14, (Continuation)var5_5)) != var9_9) ** continue;
                    return var9_9;
                }
                var28_28 = oi.a.a;
                var3_3 = AdPlansRequestManager.a;
                var27_27 = super.p();
                var25_25 = var14_14.getName();
                var22_22 = var14_14.getId();
                var23_23 = new StringBuilder();
                var23_23.append((String)var27_27);
                var27_27 = " --> saveAndDownload() --> \u5e7f\u544a\u8ba1\u5212\u4e0d\u5b58\u5728\u6570\u636e\u5e93 --> \u4e0b\u8f7d\u7d20\u6750\u3001\u4fdd\u5b58\u6570\u636e\u5e93 --> adPlan.name = ";
                var23_23.append((String)var27_27);
                var23_23.append((String)var25_25);
                var23_23.append((String)var19_19);
                var23_23.append((String)var22_22);
                var29_29 = var23_23.toString();
                var30_30 = 6;
                oi.a.c(var28_28, var29_29, 0, false, var30_30, null);
                var5_5.L$0 = var17_17;
                var5_5.L$1 = var16_16;
                var5_5.L$2 = var15_15;
                var5_5.L$3 = null;
                var5_5.label = var10_10 = 4;
                var3_3 = super.o((AdPlans)var14_14, (Continuation)var5_5);
                if (var3_3 == var9_9) {
                    return var9_9;
                }
                var14_14 = var15_15;
                var15_15 = var16_16;
                var16_16 = var17_17;
lbl220:
                // 2 sources

                var3_3 = var16_16;
                ** continue;
                var20_20 = var14_14;
                var14_14 = var5_5;
                var5_5 = var15_15;
                var15_15 = var20_20;
                var13_13 = 1;
            }
        }
        return Unit.a;
    }

    /*
     * Unable to fully structure code
     */
    private final Object w(AdPlans var1_1, Continuation var2_2) {
        var3_3 = var2_2 instanceof AdPlansRequestManager$updateAdPlanToDatabase$1;
        if (!var3_3) ** GOTO lbl-1000
        var4_4 = var2_2;
        var4_4 = (AdPlansRequestManager$updateAdPlanToDatabase$1)var2_2;
        var5_5 = var4_4.label;
        var6_6 = -1 << -1;
        var7_7 = var5_5 & var6_6;
        if (var7_7 != 0) {
            var4_4.label = var5_5 -= var6_6;
        } else lbl-1000:
        // 2 sources

        {
            var4_4 = new AdPlansRequestManager$updateAdPlanToDatabase$1(this, (Continuation)var2_2);
        }
        var2_2 = var4_4.result;
        var8_8 = IntrinsicsKt.f();
        var6_6 = var4_4.label;
        var7_7 = 1;
        if (var6_6 == 0) ** GOTO lbl22
        if (var6_6 == var7_7) {
            ResultKt.b(var2_2);
        } else {
            var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            throw var1_1;
lbl22:
            // 1 sources

            ResultKt.b(var2_2);
            var1_1 = AdPlansTransform.a.a((AdPlans)var1_1);
            var2_2 = AdPlansStorageManager.a;
            var4_4.label = var7_7;
            var1_1 = var2_2.p((MbAdDbPlans)var1_1, var4_4);
            if (var1_1 == var8_8) {
                return var8_8;
            }
        }
        return Boxing.a((boolean)var7_7);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object t(String var1_1, Function1 var2_2, Continuation var3_3) {
        block27: {
            block26: {
                block31: {
                    block28: {
                        block30: {
                            block29: {
                                block32: {
                                    var4_4 = var3_3;
                                    var5_8 = "";
                                    var6_9 = var3_3 instanceof AdPlansRequestManager$requestNonAdPlanList$1;
                                    if (!var6_9) ** GOTO lbl-1000
                                    var7_10 = var3_3;
                                    var7_10 = (AdPlansRequestManager$requestNonAdPlanList$1)var3_3;
                                    var8_11 = var7_10.label;
                                    var9_12 = -1 << -1;
                                    var10_13 = var8_11 & var9_12;
                                    if (var10_13 != 0) {
                                        var7_10.label = var8_11 -= var9_12;
                                    } else lbl-1000:
                                    // 2 sources

                                    {
                                        var7_10 = new AdPlansRequestManager$requestNonAdPlanList$1(this, (Continuation)var4_4);
                                    }
                                    var4_4 = var7_10.result;
                                    var11_14 = IntrinsicsKt.f();
                                    var9_12 = var7_10.label;
                                    var12_15 = 3;
                                    var13_16 = 2;
                                    var10_13 = 1;
                                    if (var9_12 == 0) break block32;
                                    if (var9_12 != var10_13) {
                                        if (var9_12 != var13_16) {
                                            if (var9_12 != var12_15) {
                                                var4_4 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                throw var4_4;
                                            }
                                            var5_8 = (Function1)var7_10.L$0;
                                            try {
                                                ResultKt.b(var4_4);
                                                break block26;
                                            }
                                            finally {
                                                break block27;
                                            }
                                        }
                                        var5_8 = (Function1)var7_10.L$0;
                                        ResultKt.b(var4_4);
                                        break block28;
                                    }
                                    var5_8 = (String)var7_10.L$1;
                                    var14_17 = (Function1)var7_10.L$0;
                                    try {
                                        ResultKt.b(var4_4);
                                        var15_18 = var5_8;
                                        var16_21 = var13_16;
                                        ** GOTO lbl-1000
                                    }
                                    catch (Throwable var4_6) {
                                        var5_8 = var14_17;
                                        break block27;
                                    }
                                }
                                ResultKt.b(var4_4);
                                var4_4 = AdPlansRequestManager.c;
                                var17_22 = var4_4.get();
                                if (var17_22) {
                                    var18_23 = oi.a.a;
                                    var4_4 = this.p();
                                    var5_8 = new StringBuilder();
                                    var5_8.append((String)var4_4);
                                    var5_8.append(" --> requestNonAdPlanList() --> \u6b63\u5728\u8bf7\u6c42\u4e2d.... \u7a0d\u540e\u518d\u8bd5");
                                    var19_25 = var5_8.toString();
                                    oi.a.c(var18_23, var19_25, 5, false, 4, null);
                                    return Unit.a;
                                }
                                var4_4 = AdPlansRequestManager.c;
                                var4_4.set((boolean)var10_13);
                                try {
                                    var4_4 = Result.Companion;
                                    var4_4 = f.a;
                                    var14_17 = var4_4.c();
                                    var20_27 = "non_ad_plan_version";
                                    var21_28 = var14_17.getString((String)var20_27, (String)var5_8);
                                    var4_4 = var4_4.c();
                                    var14_17 = "non_ad_scene_version";
                                    var22_29 = var4_4.getString((String)var14_17, (String)var5_8);
                                    var18_24 = oi.a.a;
                                    var4_4 = AdPlansRequestManager.a;
                                    var14_17 = super.p();
                                    var20_27 = new StringBuilder();
                                    var20_27.append((String)var14_17);
                                    var14_17 = " --> requestNonAdPlanList() --> \u5f00\u59cb\u8bf7\u6c42\u5e7f\u544a\u914d\u7f6e\u63a5\u53e3 --> lastVersion = ";
                                    var20_27.append((String)var14_17);
                                    var20_27.append((String)var21_28);
                                    var14_17 = " --> lastSceneVersion = ";
                                    var20_27.append((String)var14_17);
                                    var20_27.append(var22_29);
                                    var14_17 = " --> url = ";
                                    var20_27.append((String)var14_17);
                                    var14_17 = var1_1;
                                    var20_27.append(var1_1);
                                    var19_26 = var20_27.toString();
                                    var23_30 = 6;
                                    var24_31 = 0;
                                    var25_32 = 0.0f;
                                    oi.a.c((oi.a)var18_24, var19_26, 0, false, var23_30, null);
                                    var14_17 = MBAd.a;
                                    var20_27 = var14_17.c();
                                    if (var20_27 == null) break block29;
                                    var20_27 = var20_27.a();
                                    break block30;
                                }
                                catch (Throwable var4_7) {
                                    var5_8 = var2_2;
                                    break block27;
                                }
                            }
                            var26_19 = 0;
                            var20_27 = null;
                        }
                        var26_19 = (int)TextUtils.isEmpty((CharSequence)var20_27);
                        if (var26_19 != 0) {
                            var20_27 = vg.a.a;
                            var20_27 = var20_27.a();
                        } else {
                            var20_27 = var14_17.c();
                            if (var20_27 == null || (var20_27 = var20_27.a()) == null) {
                                var20_27 = var5_8;
                            }
                        }
                        var4_4 = super.q();
                        var14_17 = var14_17.c();
                        var27_20 = var14_17 != null && (var14_17 = var14_17.b()) != null ? var14_17 : var5_8;
                        if (var21_28 != null) {
                            var5_8 = var21_28;
                        }
                        var14_17 = AppManager.a;
                        var18_24 = var14_17.a();
                        var7_10.L$0 = var2_2;
                        var7_10.L$1 = var21_28;
                        var7_10.label = var10_13;
                        var19_26 = null;
                        var24_31 = 16;
                        var25_32 = 2.2E-44f;
                        var14_17 = var4_4;
                        var15_18 = var27_20;
                        var27_20 = var5_8;
                        var4_4 = var21_28;
                        var21_28 = var18_24;
                        var5_8 = null;
                        var16_21 = var13_16;
                        var13_16 = var24_31;
                        var12_15 = 0;
                        var14_17 = a$a.a((pi.a)var14_17, (String)var15_18, (String)var20_27, (String)var27_20, var22_29, false, (String)var18_24, (Continuation)var7_10, var24_31, null);
                        if (var14_17 == var11_14) {
                            return var11_14;
                        }
                        var15_18 = var4_4;
                        var4_4 = var14_17;
                        var14_17 = var2_2;
lbl-1000:
                        // 2 sources

                        {
                            var4_4 = (MbAdPlansDto)var4_4;
                            var20_27 = AdPlansRequestManager.a;
                            var7_10.L$0 = var14_17;
                            var7_10.L$1 = null;
                            var7_10.label = var16_21;
                            var4_4 = super.r((MbAdPlansDto)var4_4, (String)var15_18, (Continuation)var7_10);
                            if (var4_4 == var11_14) {
                                return var11_14;
                            }
                            var5_8 = var14_17;
                        }
                    }
                    try {
                        var4_4 = (Boolean)var4_4;
                        var17_22 = var4_4.booleanValue();
                        if (var5_8 == null) break block31;
                    }
                    catch (Throwable var4_5) {}
                    var4_4 = Boxing.a(var17_22);
                    var4_4 = var5_8.invoke(var4_4);
                    var4_4 = (Unit)var4_4;
                }
                var4_4 = PSAdPlanRequestManager.a;
                var7_10.L$0 = var5_8;
                var7_10.label = var9_12 = 3;
                if ((var4_4 = var4_4.b((Continuation)var7_10)) == var11_14) {
                    return var11_14;
                }
            }
            var4_4 = AdPlansRequestManager.c;
            var6_9 = false;
            var7_10 = null;
            var4_4.set(false);
            var4_4 = Unit.a;
            return Result.constructor-impl(var4_4);
        }
        var7_10 = Result.Companion;
        var4_4 = Result.constructor-impl(ResultKt.a((Throwable)var4_4));
        var4_4 = Result.exceptionOrNull-impl(var4_4);
        if (var4_4 == null) {
            return Unit.a;
        }
        var7_10 = AdPlansRequestManager.c;
        var9_12 = 0;
        var14_17 = null;
        var7_10.set(false);
        if (var5_8 != null) {
            var7_10 = Boxing.a(false);
            var5_8 = (Unit)var5_8.invoke(var7_10);
        }
        var14_17 = oi.a.a;
        var5_8 = AdPlansRequestManager.a.p();
        var7_10 = new StringBuilder();
        var7_10.append((String)var5_8);
        var5_8 = " --> requestNonAdPlanList() --> fail fail fail --> \u8bf7\u6c42\u975e\u6807\u5e7f\u544a\u8ba1\u5212\u5217\u8868\u5931\u8d25 it = ";
        var7_10.append((String)var5_8);
        var7_10.append(var4_4);
        var15_18 = var7_10.toString();
        var28_33 = 4;
        var26_19 = 6;
        var27_20 = null;
        oi.a.c((oi.a)var14_17, (String)var15_18, var26_19, false, var28_33, null);
        return Unit.a;
    }
}

