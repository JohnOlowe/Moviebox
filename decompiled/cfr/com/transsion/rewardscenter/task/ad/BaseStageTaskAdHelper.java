/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.task.ad;

import android.content.Context;
import com.cloud.hisavana.sdk.common.bean.TaNativeInfo;
import com.cloud.hisavana.sdk.data.bean.response.AdsProtocolBean;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.hisavana.common.bean.TAdNativeInfo;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.nativead.BiddingSspNativeManager;
import com.transsion.ad.bidding.nativead.BiddingSspNativeManager$Companion;
import com.transsion.ad.monopoly.model.AdMaterialList;
import com.transsion.ad.monopoly.model.AdPlans;
import com.transsion.ad.ps.model.RecommendInfo;
import com.transsion.ad.scene.d;
import com.transsion.rewardscenter.task.ad.AdTaskState;
import com.transsion.rewardscenter.task.ad.BaseStageTaskAdHelper$a;
import com.transsion.rewardscenter.task.ad.BaseStageTaskAdHelper$b;
import com.transsion.rewardscenter.task.ad.BaseStageTaskAdHelper$fetchMemberAdTaskInfo$2$1;
import com.transsion.rewardscenter.task.ad.BaseStageTaskAdHelper$startClaim$1$1;
import com.transsion.rewardscenter.task.ad.u;
import com.transsion.rewardscenter.task.ad.v;
import com.transsion.rewardscenter.task.ad.v$a;
import com.transsion.rewardscenter.task.ad.v$b;
import com.transsion.rewardscenter.task.ad.v$c;
import com.transsion.rewardscenter.utils.o;
import com.transsion.rewardscenter.utils.p;
import com.transsion.rewardscenterapi.MemberTaskItem;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import lg.a;
import lg.a$a;

public abstract class BaseStageTaskAdHelper {
    public static final BaseStageTaskAdHelper$b e;
    public static final int f;
    private final Context a;
    private final n0 b;
    private long c;
    private BaseStageTaskAdHelper$a d;

    static {
        BaseStageTaskAdHelper$b baseStageTaskAdHelper$b;
        e = baseStageTaskAdHelper$b = new BaseStageTaskAdHelper$b(null);
        f = 8;
    }

    public BaseStageTaskAdHelper(Context context, n0 n02) {
        Intrinsics.h(context, "context");
        this.a = context;
        this.b = n02;
    }

    public static /* synthetic */ void A(BaseStageTaskAdHelper object, v v8, Function0 function0, int n8, Object object2) {
        if (object2 == null) {
            if ((n8 &= 2) != 0) {
                function0 = null;
            }
            ((BaseStageTaskAdHelper)object).z(v8, function0);
            return;
        }
        object = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startClaim");
        throw object;
    }

    public static final /* synthetic */ BaseStageTaskAdHelper$a a(BaseStageTaskAdHelper baseStageTaskAdHelper) {
        return baseStageTaskAdHelper.d;
    }

    public static final /* synthetic */ Context b(BaseStageTaskAdHelper baseStageTaskAdHelper) {
        return baseStageTaskAdHelper.a;
    }

    public void c(v$c v$c) {
        Intrinsics.h(v$c, "data");
    }

    public void d() {
    }

    public final long e(String object) {
        Object object2 = com.transsion.ad.scene.d.a;
        long l8 = (object = ((d)object2).b((String)object)) != null && (object = ((JsonObject)object).get((String)(object2 = "expDuration"))) != null ? ((JsonElement)object).getAsLong() : 30000L;
        return l8;
    }

    public final void f(Function0 function0) {
        block7: {
            n0 n02;
            block6: {
                Object object = u.a.j();
                if (object == null) break block6;
                if (function0 != null) {
                    function0.invoke();
                    object = Unit.a;
                } else {
                    object = null;
                }
                if (object != null) break block7;
            }
            if ((n02 = this.b) != null) {
                BaseStageTaskAdHelper$fetchMemberAdTaskInfo$2$1 baseStageTaskAdHelper$fetchMemberAdTaskInfo$2$1 = new BaseStageTaskAdHelper$fetchMemberAdTaskInfo$2$1(function0, null);
                int n8 = 3;
                i.d(n02, null, null, baseStageTaskAdHelper$fetchMemberAdTaskInfo$2$1, n8, null);
            }
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final String g(BiddingIntermediateMaterialBean object) {
        Intrinsics.h(object, "adBean");
        Object object2 = ((BiddingIntermediateMaterialBean)object).getNativeInfo();
        String string2 = "";
        if (object2 != null) {
            if ((object = ((BiddingIntermediateMaterialBean)object).getNativeInfo()) == null) return string2;
            if ((object = ((TAdNativeInfo)object).getPackageName()) != null) return object;
            return string2;
        } else {
            object2 = ((BiddingIntermediateMaterialBean)object).getSspNativeInfo();
            if (object2 != null) {
                int n8;
                if ((object = ((BiddingIntermediateMaterialBean)object).getSspNativeInfo()) == null) return string2;
                if ((object = ((TaNativeInfo)object).getAdItem()) == null) return string2;
                object2 = ((AdsProtocolBean)object).getPsPackageName();
                object = object2 != null && (n8 = object2.length()) != 0 ? ((AdsProtocolBean)object).getPsPackageName() : ((AdsProtocolBean)object).getPackageName();
                if (object != null) return object;
                return string2;
            } else {
                if ((object = ((BiddingIntermediateMaterialBean)object).getPlans()) == null) return string2;
                if ((object = ((AdPlans)object).getAdMaterialList()) == null) return string2;
                boolean bl = false;
                object2 = null;
                if ((object = (AdMaterialList)object.get(0)) == null) return string2;
                if ((object = ((AdMaterialList)object).getPsRecommendInfo()) == null) return string2;
                if ((object = ((RecommendInfo)object).getPackageName()) != null) return object;
            }
        }
        return string2;
    }

    public final long h() {
        return this.c;
    }

    /*
     * Enabled aggressive block sorting
     */
    public final boolean i(BiddingIntermediateMaterialBean object) {
        Intrinsics.h(object, "adBean");
        Object object2 = ((BiddingIntermediateMaterialBean)object).getSspNativeInfo();
        int n8 = 1;
        if (object2 != null) {
            int n9;
            object2 = ((BiddingIntermediateMaterialBean)object).getSspNativeInfo();
            if (object2 != null && (object2 = ((TaNativeInfo)object2).getAdItem()) != null && (object2 = ((AdsProtocolBean)object2).getPullNewestLive()) != null && (n9 = ((Integer)object2).intValue()) == n8) {
                object2 = o.a;
                Context context = this.a;
                boolean bl = ((o)object2).a(context, (String)(object = this.g((BiddingIntermediateMaterialBean)object)));
                if (bl) return 0 != 0;
                return n8 != 0;
            }
            if ((object = ((BiddingIntermediateMaterialBean)object).getSspNativeInfo()) == null) return 0 != 0;
            if ((object = ((TaNativeInfo)object).getAdItem()) == null) return 0 != 0;
            if ((object = ((AdsProtocolBean)object).getPullNewestLive()) == null) return 0 != 0;
            int n10 = (Integer)object;
            if (n10 != (n9 = 2)) return 0 != 0;
            return n8 != 0;
        } else {
            if ((object = ((BiddingIntermediateMaterialBean)object).getPlans()) == null) return 0 != 0;
            if ((object = ((AdPlans)object).getAdMaterialList()) == null) return 0 != 0;
            object = (AdMaterialList)CollectionsKt.k0((List)object);
            if (object == null) return 0 != 0;
            if ((object = ((AdMaterialList)object).getPsRecommendInfo()) == null) return 0 != 0;
            if ((object = ((RecommendInfo)object).getAdType()) == null) return 0 != 0;
            int n11 = (Integer)object;
            if (n11 == 0) return n8 != 0;
        }
        return 0 != 0;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final boolean j(v$a v$a) {
        long l8;
        int n8;
        AdTaskState adTaskState;
        if (v$a != null) {
            adTaskState = v$a.e();
        } else {
            n8 = 0;
            adTaskState = null;
        }
        AdTaskState adTaskState2 = AdTaskState.DOWNLOADING;
        if (adTaskState != adTaskState2) return 0 != 0;
        long l9 = v$a.g();
        long l10 = l9 - (l8 = 0L);
        n8 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (n8 <= 0) return 0 != 0;
        l9 = System.currentTimeMillis();
        l8 = v$a.g();
        long l11 = (l9 -= l8) - (l8 = 180000L);
        int n9 = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
        if (n9 <= 0) return 0 != 0;
        return 1 != 0;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final boolean k(v$c v$c) {
        long l8;
        int n8;
        AdTaskState adTaskState;
        if (v$c != null) {
            adTaskState = v$c.e();
        } else {
            n8 = 0;
            adTaskState = null;
        }
        AdTaskState adTaskState2 = AdTaskState.DOWNLOADING;
        if (adTaskState != adTaskState2) return 0 != 0;
        long l9 = v$c.g();
        long l10 = l9 - (l8 = 0L);
        n8 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (n8 <= 0) return 0 != 0;
        l9 = System.currentTimeMillis();
        l8 = v$c.g();
        long l11 = (l9 -= l8) - (l8 = 180000L);
        int n9 = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
        if (n9 <= 0) return 0 != 0;
        return 1 != 0;
    }

    public final boolean l(v$c object) {
        AdTaskState adTaskState;
        Object object2 = null;
        if (object == null) {
            return false;
        }
        Object object3 = object.e();
        if (object3 == (adTaskState = AdTaskState.PLAYING)) {
            long l8 = System.currentTimeMillis();
            long l9 = this.c;
            object.q(l8 -= l9);
            Object object4 = lg.a.a;
            l8 = object.j();
            CharSequence charSequence = new StringBuilder();
            charSequence.append("----> onResume playedTime: ");
            charSequence.append(l8);
            String string2 = charSequence.toString();
            int n8 = 4;
            charSequence = "StageTaskAd";
            a$a.f((a$a)object4, (String)charSequence, string2, false, n8, null);
            l8 = object.j();
            object4 = object.c().getSceneId();
            l9 = this.e((String)object4);
            long l10 = l8 == l9 ? 0 : (l8 < l9 ? -1 : 1);
            boolean bl = true;
            if (l10 >= 0) {
                object2 = AdTaskState.PLAYED;
                object.m((AdTaskState)((Object)object2));
                object2 = u.a;
                object3 = object.i();
                object = object.e();
                ((u)object2).v((String)object3, (AdTaskState)((Object)object));
                return bl;
            }
            p.a(false, "Play for 30 seconds to get the reward.");
            object2 = AdTaskState.CLAIMED_STAGE1;
            object.m((AdTaskState)((Object)object2));
            object2 = u.a;
            object3 = object.i();
            object = object.e();
            ((u)object2).v((String)object3, (AdTaskState)((Object)object));
            return bl;
        }
        return false;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public final boolean m(v$a var1_1) {
        var2_2 = false;
        if (var1_1 == null) {
            return false;
        }
        var3_3 = var1_1.e();
        var4_4 /* !! */  = AdTaskState.DOWNLOADING;
        var5_5 = true;
        if (var3_3 != var4_4 /* !! */ ) ** GOTO lbl-1000
        var3_3 = o.a;
        var4_4 /* !! */  = this.a;
        var6_6 = var1_1.i();
        var7_7 = var3_3.a((Context)var4_4 /* !! */ , var6_6);
        if (var7_7) {
            var3_3 = AdTaskState.INSTALLED;
            var1_1.m((AdTaskState)var3_3);
            var3_3 = u.a;
            var4_4 /* !! */  = var1_1.i();
            var1_1 = var1_1.e();
            var3_3.v((String)var4_4 /* !! */ , (AdTaskState)var1_1);
            var7_7 = false;
            var3_3 = null;
            var8_8 = var5_5;
        } else {
            var7_7 = this.j(var1_1);
            if (var7_7) {
                var3_3 = AdTaskState.NORMAL;
                var1_1.m((AdTaskState)var3_3);
                var9_9 = 0L;
                var1_1.o(var9_9);
                var3_3 = u.a;
                var4_4 /* !! */  = var1_1.i();
                var1_1 = var1_1.e();
                var3_3.v((String)var4_4 /* !! */ , (AdTaskState)var1_1);
                var8_8 = false;
                var1_1 = null;
                var7_7 = var5_5;
            } else lbl-1000:
            // 2 sources

            {
                var8_8 = false;
                var1_1 = null;
                var7_7 = false;
                var3_3 = null;
            }
        }
        if (var8_8 || var7_7) {
            var2_2 = var5_5;
        }
        return var2_2;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public final boolean n(v$c var1_1) {
        var2_2 = false;
        if (var1_1 == null) {
            return false;
        }
        var3_3 = var1_1.e();
        var4_4 /* !! */  = AdTaskState.NORMAL;
        var5_5 = true;
        if (var3_3 != var4_4 /* !! */  && (var3_3 = var1_1.e()) != (var6_6 /* !! */  = AdTaskState.DOWNLOADING)) ** GOTO lbl-1000
        var3_3 = o.a;
        var6_6 /* !! */  = this.a;
        var7_7 = var1_1.i();
        var8_8 = var3_3.a((Context)var6_6 /* !! */ , var7_7);
        if (var8_8) {
            var3_3 = AdTaskState.INSTALLED;
            var1_1.m((AdTaskState)var3_3);
            var3_3 = u.a;
            var4_4 /* !! */  = var1_1.i();
            var1_1 = var1_1.e();
            var3_3.v((String)var4_4 /* !! */ , (AdTaskState)var1_1);
            var8_8 = false;
            var3_3 = null;
            var9_9 = var5_5;
        } else {
            var8_8 = this.k(var1_1);
            if (var8_8) {
                var1_1.m(var4_4 /* !! */ );
                var10_10 = 0L;
                var1_1.o(var10_10);
                var3_3 = u.a;
                var4_4 /* !! */  = var1_1.i();
                var1_1 = var1_1.e();
                var3_3.v((String)var4_4 /* !! */ , (AdTaskState)var1_1);
                var9_9 = false;
                var1_1 = null;
                var8_8 = var5_5;
            } else lbl-1000:
            // 2 sources

            {
                var9_9 = false;
                var1_1 = null;
                var8_8 = false;
                var3_3 = null;
            }
        }
        if (var9_9 || var8_8) {
            var2_2 = var5_5;
        }
        return var2_2;
    }

    public final void o() {
        long l8;
        this.c = l8 = System.currentTimeMillis();
    }

    public final void p() {
    }

    public final int q(String object) {
        Object object2 = com.transsion.ad.scene.d.a;
        int n8 = (object = ((d)object2).b((String)object)) != null && (object = ((JsonObject)object).get((String)(object2 = "cooldownDays"))) != null ? ((JsonElement)object).getAsInt() : 3;
        return n8;
    }

    public final void r() {
        String string2;
        BiddingSspNativeManager$Companion biddingSspNativeManager$Companion;
        int n8 = this.v();
        int n9 = 2;
        if (n8 > 0) {
            biddingSspNativeManager$Companion = BiddingSspNativeManager.A;
            string2 = "MemberTaskStageNativeScene";
            BiddingSspNativeManager$Companion.b(biddingSspNativeManager$Companion, string2, null, n9, null);
        }
        if ((n8 = this.u()) > 0 || (n8 = this.t()) > 0) {
            biddingSspNativeManager$Companion = BiddingSspNativeManager.A;
            string2 = "MemberTaskRegularNativeScene";
            BiddingSspNativeManager$Companion.b(biddingSspNativeManager$Companion, string2, null, n9, null);
        }
    }

    public final int s(MemberTaskItem serializable) {
        int n8;
        int n9;
        Integer n10;
        int n11 = 0;
        if (serializable != null && ((n10 = ((MemberTaskItem)serializable).getStatus()) == null || (n9 = n10.intValue()) != (n8 = 3)) && (n10 = ((MemberTaskItem)serializable).getTotalProgress()) != null) {
            n9 = n10;
            if ((serializable = ((MemberTaskItem)serializable).getProgress()) != null) {
                n11 = (Integer)serializable;
            }
            n11 = n9 - n11;
        }
        return n11;
    }

    public final int t() {
        MemberTaskItem memberTaskItem = u.a.g();
        return this.s(memberTaskItem);
    }

    public final int u() {
        MemberTaskItem memberTaskItem = u.a.h();
        return this.s(memberTaskItem);
    }

    public final int v() {
        MemberTaskItem memberTaskItem = u.a.j();
        return this.s(memberTaskItem);
    }

    public final int w() {
        MemberTaskItem memberTaskItem = u.a.k();
        return this.s(memberTaskItem);
    }

    public final void x(BaseStageTaskAdHelper$a baseStageTaskAdHelper$a) {
        this.d = baseStageTaskAdHelper$a;
    }

    public final void y(String string2, Integer n8) {
        Intrinsics.h(string2, "packageName");
        u.a.u(string2, n8);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public final void z(v var1_1, Function0 var2_2) {
        block14: {
            block13: {
                block10: {
                    block11: {
                        block12: {
                            var3_3 /* !! */  = this.d;
                            if (var3_3 /* !! */  != null) {
                                var3_3 /* !! */ .start();
                            }
                            var4_4 = var1_1 instanceof v$c;
                            var5_5 = null;
                            if (var4_4) {
                                var3_3 /* !! */  = var1_1;
                                var3_3 /* !! */  = ((v$c)var1_1).e();
                                var3_3 /* !! */  = var3_3 /* !! */  == (var6_6 /* !! */  = AdTaskState.INSTALLED) ? u.a.j() : u.a.k();
lbl10:
                                // 4 sources

                                while (true) {
                                    var7_7 = var3_3 /* !! */ ;
                                    break block10;
                                    break;
                                }
                            }
                            var4_4 = var1_1 instanceof v$a;
                            if (!var4_4) break block11;
                            var3_3 /* !! */  = var1_1;
                            var3_3 /* !! */  = (v$a)var1_1;
                            var4_4 = var3_3 /* !! */ .k();
                            if (!var4_4) break block12;
                            var3_3 /* !! */  = u.a.h();
                            ** GOTO lbl10
                        }
                        var3_3 /* !! */  = u.a.g();
                        ** GOTO lbl10
                    }
                    var4_4 = var1_1 instanceof v.b;
                    if (var4_4) {
                        var3_3 /* !! */  = u.a.i();
                        ** continue;
                    }
                    var7_7 = null;
                }
                if (var7_7 == null) break block13;
                var3_3 /* !! */  = this.b;
                if (var3_3 /* !! */  != null) {
                    var6_6 /* !! */  = var5_5;
                    var5_5 = new BaseStageTaskAdHelper$startClaim$1$1((MemberTaskItem)var7_7, this, (v)var1_1, (Function0)var2_2, null);
                    var8_8 = 3;
                    var5_5 = i.d((n0)var3_3 /* !! */ , null, null, (Function2)var5_5, var8_8, null);
                }
                if (var5_5 != null) break block14;
            }
            if ((var1_1 = this.d) != null) {
                var1_1.b();
            }
            var2_2 = "Failed to claim points.";
            p.a(false, (String)var2_2);
            var1_1 = Unit.a;
        }
    }
}

