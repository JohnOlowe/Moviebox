/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile.see;

import com.tn.lib.net.bean.BaseDto;
import com.transsion.moviedetailapi.bean.Pager;
import com.transsion.usercenter.profile.see.bean.ProfileSeeData;
import com.transsion.usercenter.profile.see.bean.ProfileSeeItem;
import com.transsion.usercenter.profile.see.bean.ProfileSeeMultiItemData;
import com.transsion.usercenter.profile.see.bean.ProfileSeeTimeItem;
import com.transsion.usercenter.profile.see.h;
import io.reactivex.rxjava3.core.j;
import io.reactivex.rxjava3.core.m;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import n6.a;

final class h$a
implements lz.h {
    final /* synthetic */ h a;

    h$a(h h9) {
        this.a = h9;
    }

    public final m a(BaseDto object) {
        ArrayList arrayList;
        Pager pager;
        Object object2;
        block18: {
            block17: {
                int n8 = 2;
                object2 = null;
                int n9 = 1;
                Intrinsics.h(object, "it");
                Iterator iterator = (ProfileSeeData)((BaseDto)object).getData();
                pager = null;
                if (iterator == null) break block17;
                h h9 = this.a;
                if ((iterator = ((ProfileSeeData)((Object)iterator)).getItems()) != null) {
                    boolean bl;
                    iterator = (Iterable)((Object)iterator);
                    arrayList = new ArrayList();
                    iterator = iterator.iterator();
                    while (bl = iterator.hasNext()) {
                        boolean bl2;
                        Serializable serializable;
                        Object object3 = (ProfileSeeItem)iterator.next();
                        Object object4 = object3.getSubject();
                        object3 = object3.getStaff();
                        long l8 = 0L;
                        if (object4 != null) {
                            object3 = object4.getMySeeTime();
                            if (object3 != null) {
                                l8 = Long.parseLong(object3);
                            }
                            object3 = h.d(h9, l8);
                            serializable = h.f(h9);
                            bl2 = serializable.contains(object3);
                            if (bl2) {
                                object3 = new a[n9];
                                object3[0] = object4;
                                object3 = CollectionsKt.h(object3);
                            } else {
                                h.f(h9).add(object3);
                                serializable = new ProfileSeeTimeItem((String)object3);
                                object3 = new a[n8];
                                object3[0] = serializable;
                                object3[n9] = object4;
                                object3 = CollectionsKt.h(object3);
                            }
                        } else if (object3 != null) {
                            object4 = object3.getMySeeTime();
                            if (object4 != null) {
                                l8 = Long.parseLong((String)object4);
                            }
                            object4 = h.d(h9, l8);
                            serializable = h.f(h9);
                            bl2 = serializable.contains(object4);
                            if (bl2) {
                                object4 = new a[n9];
                                object4[0] = object3;
                                object3 = CollectionsKt.h(object4);
                            } else {
                                h.f(h9).add(object4);
                                serializable = new ProfileSeeTimeItem((String)object4);
                                object4 = new a[n8];
                                object4[0] = serializable;
                                object4[n9] = object3;
                                object3 = CollectionsKt.h(object4);
                            }
                        } else {
                            object3 = Collections.emptyList();
                        }
                        Intrinsics.e(object3);
                        object3 = (Iterable)object3;
                        CollectionsKt.B(arrayList, (Iterable)object3);
                    }
                } else {
                    arrayList = null;
                }
                if (arrayList != null) break block18;
            }
            arrayList = new ArrayList();
        }
        BaseDto baseDto = new BaseDto();
        ProfileSeeData profileSeeData = (ProfileSeeData)((BaseDto)object).getData();
        if (profileSeeData != null) {
            pager = profileSeeData.getPager();
        }
        object2 = new ProfileSeeMultiItemData(pager, arrayList);
        baseDto.setData(object2);
        object2 = ((BaseDto)object).getCode();
        baseDto.setCode((String)object2);
        object2 = ((BaseDto)object).getMsg();
        baseDto.setMsg((String)object2);
        object = ((BaseDto)object).getReason();
        baseDto.setReason((String)object);
        return j.t(baseDto);
    }
}

