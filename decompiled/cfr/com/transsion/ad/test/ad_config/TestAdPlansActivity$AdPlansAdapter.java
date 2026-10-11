/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.test.ad_config;

import com.blankj.utilcode.util.o;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.gson.reflect.TypeToken;
import com.transsion.ad.R$id;
import com.transsion.ad.R$layout;
import com.transsion.ad.db.plan.MbAdDbPlans;
import com.transsion.ad.monopoly.model.AdMaterialList;
import com.transsion.ad.test.ad_config.TestAdPlansActivity$AdPlansAdapter$convert$adMaterialList$1;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import ti.p;

public final class TestAdPlansActivity$AdPlansAdapter
extends BaseQuickAdapter {
    public TestAdPlansActivity$AdPlansAdapter() {
        int n8 = R$layout.test_item_ad_plan_layout;
        super(n8, null, 2, null);
    }

    protected void B1(BaseViewHolder baseViewHolder, MbAdDbPlans object) {
        String string2;
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(object, "mbAdDbPlans");
        CharSequence charSequence = new StringBuilder();
        Object object2 = ((MbAdDbPlans)object).getAdMaterialList();
        Object object3 = new TestAdPlansActivity$AdPlansAdapter$convert$adMaterialList$1();
        object3 = ((TypeToken)object3).getType();
        object2 = (List)o.e((String)object2, (Type)object3);
        Intrinsics.e(object2);
        object3 = object2;
        object3 = (Collection)object2;
        boolean bl = object3.isEmpty();
        String string3 = "\n";
        if (!bl) {
            bl = false;
            object2 = ((AdMaterialList)object2.get(0)).getType();
            object3 = new StringBuilder();
            string2 = "type = ";
            ((StringBuilder)object3).append(string2);
            ((StringBuilder)object3).append((String)object2);
            ((StringBuilder)object3).append(string3);
            object2 = ((StringBuilder)object3).toString();
            charSequence.append((String)object2);
        }
        object2 = ((MbAdDbPlans)object).getId();
        object3 = new StringBuilder();
        ((StringBuilder)object3).append("id = ");
        ((StringBuilder)object3).append((String)object2);
        ((StringBuilder)object3).append(string3);
        object2 = ((StringBuilder)object3).toString();
        charSequence.append((String)object2);
        object2 = ((MbAdDbPlans)object).getName();
        object3 = new StringBuilder();
        ((StringBuilder)object3).append("name = ");
        ((StringBuilder)object3).append((String)object2);
        ((StringBuilder)object3).append(string3);
        object2 = ((StringBuilder)object3).toString();
        charSequence.append((String)object2);
        object2 = p.a;
        object3 = ((MbAdDbPlans)object).getStartTime();
        string2 = null;
        if (object3 != null) {
            long l8 = Long.parseLong((String)object3);
            object3 = l8;
        } else {
            bl = false;
            object3 = null;
        }
        int n8 = 2;
        object3 = p.b((p)object2, (Long)object3, null, n8, null);
        StringBuilder stringBuilder = new StringBuilder();
        String string4 = "startTime = ";
        stringBuilder.append(string4);
        stringBuilder.append((String)object3);
        stringBuilder.append(string3);
        object3 = stringBuilder.toString();
        charSequence.append((String)object3);
        object3 = ((MbAdDbPlans)object).getEndTime();
        if (object3 != null) {
            long l9 = Long.parseLong((String)object3);
            object3 = l9;
        } else {
            bl = false;
            object3 = null;
        }
        object2 = p.b((p)object2, (Long)object3, null, n8, null);
        object3 = new StringBuilder();
        ((StringBuilder)object3).append("endTime = ");
        ((StringBuilder)object3).append((String)object2);
        ((StringBuilder)object3).append(string3);
        object2 = ((StringBuilder)object3).toString();
        charSequence.append((String)object2);
        object2 = ((MbAdDbPlans)object).getDispatchTimeStart();
        object3 = new StringBuilder();
        ((StringBuilder)object3).append("dispatchTimeStart = ");
        ((StringBuilder)object3).append((String)object2);
        ((StringBuilder)object3).append(string3);
        object2 = ((StringBuilder)object3).toString();
        charSequence.append((String)object2);
        object2 = ((MbAdDbPlans)object).getDispatchTimeEnd();
        object3 = new StringBuilder();
        ((StringBuilder)object3).append("dispatchTimeEnd = ");
        ((StringBuilder)object3).append((String)object2);
        ((StringBuilder)object3).append(string3);
        object2 = ((StringBuilder)object3).toString();
        charSequence.append((String)object2);
        object2 = ((MbAdDbPlans)object).getDisplayTimes();
        object3 = new StringBuilder();
        ((StringBuilder)object3).append("displayTimes = ");
        ((StringBuilder)object3).append(object2);
        ((StringBuilder)object3).append(string3);
        object2 = ((StringBuilder)object3).toString();
        charSequence.append((String)object2);
        object2 = ((MbAdDbPlans)object).getShowedTimes();
        object3 = new StringBuilder();
        ((StringBuilder)object3).append("showedTimes = ");
        ((StringBuilder)object3).append(object2);
        ((StringBuilder)object3).append(string3);
        object2 = ((StringBuilder)object3).toString();
        charSequence.append((String)object2);
        object2 = ((MbAdDbPlans)object).getShowDate();
        object3 = new StringBuilder();
        ((StringBuilder)object3).append("showDate = ");
        ((StringBuilder)object3).append((String)object2);
        ((StringBuilder)object3).append(string3);
        object2 = ((StringBuilder)object3).toString();
        charSequence.append((String)object2);
        object2 = ((MbAdDbPlans)object).getBrand();
        object3 = new StringBuilder();
        ((StringBuilder)object3).append("brand = ");
        ((StringBuilder)object3).append(object2);
        ((StringBuilder)object3).append(string3);
        object2 = ((StringBuilder)object3).toString();
        charSequence.append((String)object2);
        object2 = ((MbAdDbPlans)object).getDenyBrand();
        object3 = new StringBuilder();
        ((StringBuilder)object3).append("denyBrand = ");
        ((StringBuilder)object3).append(object2);
        ((StringBuilder)object3).append(string3);
        object2 = ((StringBuilder)object3).toString();
        charSequence.append((String)object2);
        object2 = ((MbAdDbPlans)object).getModel();
        object3 = new StringBuilder();
        ((StringBuilder)object3).append("model = ");
        ((StringBuilder)object3).append(object2);
        ((StringBuilder)object3).append(string3);
        object2 = ((StringBuilder)object3).toString();
        charSequence.append((String)object2);
        object2 = ((MbAdDbPlans)object).getDenyModel();
        object3 = new StringBuilder();
        ((StringBuilder)object3).append("denyModel = ");
        ((StringBuilder)object3).append(object2);
        ((StringBuilder)object3).append(string3);
        object2 = ((StringBuilder)object3).toString();
        charSequence.append((String)object2);
        object2 = ((MbAdDbPlans)object).getCountry();
        object3 = new StringBuilder();
        ((StringBuilder)object3).append("country = ");
        ((StringBuilder)object3).append(object2);
        ((StringBuilder)object3).append(string3);
        object2 = ((StringBuilder)object3).toString();
        charSequence.append((String)object2);
        object2 = ((MbAdDbPlans)object).getAdSource();
        object3 = new StringBuilder();
        ((StringBuilder)object3).append("adSource = ");
        ((StringBuilder)object3).append((String)object2);
        ((StringBuilder)object3).append(string3);
        object2 = ((StringBuilder)object3).toString();
        charSequence.append((String)object2);
        object2 = ((MbAdDbPlans)object).getExtAdSlot();
        object3 = new StringBuilder();
        ((StringBuilder)object3).append("extAdSlot = ");
        ((StringBuilder)object3).append((String)object2);
        ((StringBuilder)object3).append(string3);
        object2 = ((StringBuilder)object3).toString();
        charSequence.append((String)object2);
        object2 = ((MbAdDbPlans)object).getSort();
        object3 = new StringBuilder();
        ((StringBuilder)object3).append("sort = ");
        ((StringBuilder)object3).append(object2);
        ((StringBuilder)object3).append(string3);
        object2 = ((StringBuilder)object3).toString();
        charSequence.append((String)object2);
        object2 = ((MbAdDbPlans)object).getBidEcpmCent();
        object3 = new StringBuilder();
        ((StringBuilder)object3).append("bidEcpmCent = ");
        ((StringBuilder)object3).append(object2);
        ((StringBuilder)object3).append(string3);
        object2 = ((StringBuilder)object3).toString();
        charSequence.append((String)object2);
        object2 = ((MbAdDbPlans)object).getEcpmCent();
        object3 = new StringBuilder();
        ((StringBuilder)object3).append("ecpmCent = ");
        ((StringBuilder)object3).append(object2);
        ((StringBuilder)object3).append(string3);
        object2 = ((StringBuilder)object3).toString();
        charSequence.append((String)object2);
        boolean bl2 = ((MbAdDbPlans)object).getH5LinkPreload();
        object3 = new StringBuilder();
        ((StringBuilder)object3).append("h5LinkPreload = ");
        ((StringBuilder)object3).append(bl2);
        ((StringBuilder)object3).append(string3);
        object2 = ((StringBuilder)object3).toString();
        charSequence.append((String)object2);
        boolean n9 = ((MbAdDbPlans)object).getH5LinkOpenByCct();
        object2 = new StringBuilder();
        ((StringBuilder)object2).append("h5LinkOpenByCct = ");
        ((StringBuilder)object2).append(n9);
        ((StringBuilder)object2).append(string3);
        object = ((StringBuilder)object2).toString();
        charSequence.append((String)object);
        int n10 = R$id.tvConfig;
        charSequence = charSequence.toString();
        baseViewHolder.setText(n10, charSequence);
    }
}

