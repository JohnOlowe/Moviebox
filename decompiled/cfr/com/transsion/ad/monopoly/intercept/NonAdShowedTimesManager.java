/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.monopoly.intercept;

import android.text.TextUtils;
import com.transsion.ad.db.plan.MbAdDbPlans;
import com.transsion.ad.monopoly.intercept.NonAdShowedTimesManager$saveShowedTimes$3;
import com.transsion.ad.monopoly.intercept.ShowedTimesMemoryBean;
import com.transsion.ad.monopoly.model.AdPlans;
import com.transsion.ad.monopoly.plan.AdPlansTransform;
import java.io.Serializable;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import ti.p;

public final class NonAdShowedTimesManager {
    public static final NonAdShowedTimesManager a;
    private static final ConcurrentHashMap b;

    static {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        a = concurrentHashMap;
        b = concurrentHashMap = new ConcurrentHashMap();
    }

    private NonAdShowedTimesManager() {
    }

    public static final /* synthetic */ ConcurrentHashMap a() {
        return b;
    }

    public final int b(MbAdDbPlans object) {
        int n8 = 0;
        if (object != null) {
            Object object2 = b;
            Object object3 = ((MbAdDbPlans)object).getId();
            if ((object3 = (ShowedTimesMemoryBean)((ConcurrentHashMap)object2).get(object3)) != null) {
                object = ((ShowedTimesMemoryBean)object3).getDate();
                boolean bl = TextUtils.equals((CharSequence)object, (CharSequence)(object2 = p.a.c()));
                if (bl) {
                    n8 = ((ShowedTimesMemoryBean)object3).getShowedTimes();
                }
            } else {
                Object object4;
                Object object5;
                object3 = ((MbAdDbPlans)object).getShowDate();
                boolean bl = TextUtils.equals((CharSequence)object3, (CharSequence)(object5 = ((p)(object4 = p.a)).c()));
                if (bl) {
                    int n9;
                    object3 = ((MbAdDbPlans)object).getId();
                    Integer n10 = ((MbAdDbPlans)object).getShowedTimes();
                    if (n10 != null) {
                        n9 = n10;
                    } else {
                        n9 = 0;
                        n10 = null;
                    }
                    object4 = ((p)object4).c();
                    object5 = new ShowedTimesMemoryBean(n9, (String)object4);
                    object2.put(object3, object5);
                    object = ((MbAdDbPlans)object).getShowedTimes();
                    if (object != null) {
                        n8 = (Integer)object;
                    }
                } else {
                    object = ((MbAdDbPlans)object).getId();
                    object4 = ((p)object4).c();
                    object3 = new ShowedTimesMemoryBean(0, (String)object4);
                    object2.put(object, object3);
                }
            }
        }
        return n8;
    }

    public final void c(AdPlans adPlans2) {
        Object object;
        MbAdDbPlans mbAdDbPlans;
        block12: {
            int n8;
            Object object2;
            Object object3;
            int n9;
            Object object4;
            Serializable serializable;
            block11: {
                if (adPlans2 == null) {
                    return;
                }
                mbAdDbPlans = AdPlansTransform.a.a(adPlans2);
                serializable = b;
                object4 = mbAdDbPlans.getId();
                object4 = (ShowedTimesMemoryBean)((ConcurrentHashMap)serializable).get(object4);
                n9 = 1;
                if (object4 == null) break block11;
                object3 = ((ShowedTimesMemoryBean)object4).getDate();
                int n10 = TextUtils.equals((CharSequence)object3, (CharSequence)(object = ((p)(object2 = p.a)).c()));
                if (n10 != 0) {
                    n10 = ((ShowedTimesMemoryBean)object4).getShowedTimes() + n9;
                    ((ShowedTimesMemoryBean)object4).setShowedTimes(n10);
                    object3 = mbAdDbPlans.getId();
                    object4 = (ShowedTimesMemoryBean)((ConcurrentHashMap)serializable).put(object3, object4);
                } else {
                    object4 = mbAdDbPlans.getId();
                    object2 = ((p)object2).c();
                    object3 = new ShowedTimesMemoryBean(n9, (String)object2);
                    object4 = (ShowedTimesMemoryBean)((ConcurrentHashMap)serializable).put(object4, object3);
                }
                if (object4 != null) break block12;
            }
            if ((n8 = TextUtils.equals((CharSequence)(object4 = mbAdDbPlans.getShowDate()), (CharSequence)(object2 = ((p)(object3 = p.a)).c()))) != 0) {
                object4 = mbAdDbPlans.getShowedTimes();
                if (object4 != null) {
                    n8 = (Integer)object4 + n9;
                    object4 = n8;
                } else {
                    n8 = 0;
                    object4 = null;
                }
                mbAdDbPlans.setShowedTimes((Integer)object4);
                object4 = mbAdDbPlans.getId();
                object = mbAdDbPlans.getShowedTimes();
                if (object != null) {
                    n9 = (Integer)object;
                }
                object3 = ((p)object3).c();
                object2 = new ShowedTimesMemoryBean(n9, (String)object3);
                serializable = (ShowedTimesMemoryBean)((ConcurrentHashMap)serializable).put(object4, object2);
            } else {
                object4 = mbAdDbPlans.getId();
                object3 = ((p)object3).c();
                object2 = new ShowedTimesMemoryBean(n9, (String)object3);
                serializable = (ShowedTimesMemoryBean)((ConcurrentHashMap)serializable).put(object4, object2);
            }
        }
        n0 n02 = o0.a(y0.b());
        object = new NonAdShowedTimesManager$saveShowedTimes$3(mbAdDbPlans, adPlans2, null);
        i.d(n02, null, null, (Function2)object, 3, null);
    }
}

