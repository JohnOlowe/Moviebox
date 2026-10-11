package com.transsion.ad.monopoly.intercept;

import android.text.TextUtils;
import com.transsion.ad.db.plan.MbAdDbPlans;
import java.util.concurrent.ConcurrentHashMap;
import ti.p;

/* compiled from: source */
public final class NonAdShowedTimesManager {

    /* renamed from: a  reason: collision with root package name */
    public static final NonAdShowedTimesManager f51492a = new NonAdShowedTimesManager();
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public static final ConcurrentHashMap f51493b = new ConcurrentHashMap();

    private NonAdShowedTimesManager() {
    }

    public final int b(MbAdDbPlans mbAdDbPlans) {
        int i11;
        if (mbAdDbPlans == null) {
            return 0;
        }
        ConcurrentHashMap concurrentHashMap = f51493b;
        ShowedTimesMemoryBean showedTimesMemoryBean = (ShowedTimesMemoryBean) concurrentHashMap.get(mbAdDbPlans.getId());
        if (showedTimesMemoryBean == null) {
            String showDate = mbAdDbPlans.getShowDate();
            p pVar = p.f63667a;
            if (TextUtils.equals(showDate, pVar.c())) {
                String id2 = mbAdDbPlans.getId();
                Integer showedTimes = mbAdDbPlans.getShowedTimes();
                if (showedTimes != null) {
                    i11 = showedTimes.intValue();
                } else {
                    i11 = 0;
                }
                concurrentHashMap.put(id2, new ShowedTimesMemoryBean(i11, pVar.c()));
                Integer showedTimes2 = mbAdDbPlans.getShowedTimes();
                if (showedTimes2 != null) {
                    return showedTimes2.intValue();
                }
                return 0;
            }
            concurrentHashMap.put(mbAdDbPlans.getId(), new ShowedTimesMemoryBean(0, pVar.c()));
            return 0;
        } else if (TextUtils.equals(showedTimesMemoryBean.getDate(), p.f63667a.c())) {
            return showedTimesMemoryBean.getShowedTimes();
        } else {
            return 0;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:8:0x004f, code lost:
        if (r2 == null) goto L_0x0051;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void c(com.transsion.ad.monopoly.model.AdPlans r11) {
        /*
            r10 = this;
            if (r11 != 0) goto L_0x0003
            return
        L_0x0003:
            com.transsion.ad.monopoly.plan.AdPlansTransform r0 = com.transsion.ad.monopoly.plan.AdPlansTransform.f51526a
            com.transsion.ad.db.plan.MbAdDbPlans r0 = r0.a(r11)
            java.util.concurrent.ConcurrentHashMap r1 = f51493b
            java.lang.String r2 = r0.getId()
            java.lang.Object r2 = r1.get(r2)
            com.transsion.ad.monopoly.intercept.ShowedTimesMemoryBean r2 = (com.transsion.ad.monopoly.intercept.ShowedTimesMemoryBean) r2
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L_0x0051
            java.lang.String r5 = r2.getDate()
            ti.p r6 = ti.p.f63667a
            java.lang.String r7 = r6.c()
            boolean r5 = android.text.TextUtils.equals(r5, r7)
            if (r5 == 0) goto L_0x003c
            int r5 = r2.getShowedTimes()
            int r5 = r5 + r4
            r2.setShowedTimes(r5)
            java.lang.String r5 = r0.getId()
            java.lang.Object r2 = r1.put(r5, r2)
            com.transsion.ad.monopoly.intercept.ShowedTimesMemoryBean r2 = (com.transsion.ad.monopoly.intercept.ShowedTimesMemoryBean) r2
            goto L_0x004f
        L_0x003c:
            java.lang.String r2 = r0.getId()
            com.transsion.ad.monopoly.intercept.ShowedTimesMemoryBean r5 = new com.transsion.ad.monopoly.intercept.ShowedTimesMemoryBean
            java.lang.String r6 = r6.c()
            r5.<init>(r4, r6)
            java.lang.Object r2 = r1.put(r2, r5)
            com.transsion.ad.monopoly.intercept.ShowedTimesMemoryBean r2 = (com.transsion.ad.monopoly.intercept.ShowedTimesMemoryBean) r2
        L_0x004f:
            if (r2 != 0) goto L_0x00a6
        L_0x0051:
            java.lang.String r2 = r0.getShowDate()
            ti.p r5 = ti.p.f63667a
            java.lang.String r6 = r5.c()
            boolean r2 = android.text.TextUtils.equals(r2, r6)
            if (r2 == 0) goto L_0x0093
            java.lang.Integer r2 = r0.getShowedTimes()
            if (r2 == 0) goto L_0x0071
            int r2 = r2.intValue()
            int r2 = r2 + r4
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            goto L_0x0072
        L_0x0071:
            r2 = r3
        L_0x0072:
            r0.setShowedTimes(r2)
            java.lang.String r2 = r0.getId()
            com.transsion.ad.monopoly.intercept.ShowedTimesMemoryBean r6 = new com.transsion.ad.monopoly.intercept.ShowedTimesMemoryBean
            java.lang.Integer r7 = r0.getShowedTimes()
            if (r7 == 0) goto L_0x0085
            int r4 = r7.intValue()
        L_0x0085:
            java.lang.String r5 = r5.c()
            r6.<init>(r4, r5)
            java.lang.Object r1 = r1.put(r2, r6)
            com.transsion.ad.monopoly.intercept.ShowedTimesMemoryBean r1 = (com.transsion.ad.monopoly.intercept.ShowedTimesMemoryBean) r1
            goto L_0x00a6
        L_0x0093:
            java.lang.String r2 = r0.getId()
            com.transsion.ad.monopoly.intercept.ShowedTimesMemoryBean r6 = new com.transsion.ad.monopoly.intercept.ShowedTimesMemoryBean
            java.lang.String r5 = r5.c()
            r6.<init>(r4, r5)
            java.lang.Object r1 = r1.put(r2, r6)
            com.transsion.ad.monopoly.intercept.ShowedTimesMemoryBean r1 = (com.transsion.ad.monopoly.intercept.ShowedTimesMemoryBean) r1
        L_0x00a6:
            kotlinx.coroutines.i0 r1 = kotlinx.coroutines.y0.b()
            kotlinx.coroutines.n0 r4 = kotlinx.coroutines.o0.a(r1)
            com.transsion.ad.monopoly.intercept.NonAdShowedTimesManager$saveShowedTimes$3 r7 = new com.transsion.ad.monopoly.intercept.NonAdShowedTimesManager$saveShowedTimes$3
            r7.<init>(r0, r11, r3)
            r8 = 3
            r9 = 0
            r5 = 0
            r6 = 0
            kotlinx.coroutines.t1 unused = kotlinx.coroutines.k.d(r4, r5, r6, r7, r8, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ad.monopoly.intercept.NonAdShowedTimesManager.c(com.transsion.ad.monopoly.model.AdPlans):void");
    }
}
