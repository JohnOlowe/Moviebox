package com.transsion.member;

import com.transsion.member.i;
import com.transsion.memberapi.MemberFeatureData;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.text.StringsKt;

/* compiled from: source */
public final class g {

    /* renamed from: a  reason: collision with root package name */
    public static final g f55474a = new g();

    private g() {
    }

    public final List a(List<MemberFeatureData> list) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        if (list == null) {
            list = CollectionsKt.l();
        }
        ArrayList arrayList = new ArrayList();
        for (MemberFeatureData memberFeatureData : list) {
            String featureIcon = memberFeatureData.getFeatureIcon();
            h hVar = null;
            if (featureIcon != null) {
                str = StringsKt.n1(featureIcon).toString();
            } else {
                str = null;
            }
            if (str == null) {
                str2 = "";
            } else {
                str2 = str;
            }
            String featureName = memberFeatureData.getFeatureName();
            if (featureName != null) {
                str3 = StringsKt.n1(featureName).toString();
            } else {
                str3 = null;
            }
            if (str3 == null) {
                str4 = "";
            } else {
                str4 = str3;
            }
            if (!(str2.length() == 0 || str4.length() == 0)) {
                String featureLink = memberFeatureData.getFeatureLink();
                if (featureLink == null) {
                    str5 = "";
                } else {
                    str5 = featureLink;
                }
                i.a aVar = i.f55496a;
                hVar = new h(str2, str4, str5, aVar.a(memberFeatureData.getBasic()), aVar.a(memberFeatureData.getPro()));
            }
            if (hVar != null) {
                arrayList.add(hVar);
            }
        }
        return arrayList;
    }
}
