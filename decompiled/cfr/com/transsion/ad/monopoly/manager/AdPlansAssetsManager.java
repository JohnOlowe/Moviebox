/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.monopoly.manager;

import android.content.Context;
import android.text.TextUtils;
import com.blankj.utilcode.util.Utils;
import com.transsion.ad.a;
import com.transsion.ad.db.plan.MbAdDbPlans;
import com.transsion.ad.monopoly.manager.AdPlansAssetsManager$innerCopy$2;
import com.transsion.ad.monopoly.manager.AdPlansStorageManager;
import com.transsion.ad.monopoly.manager.c;
import com.transsion.ad.monopoly.model.AdMaterialList;
import com.transsion.ad.monopoly.model.AdPlans;
import com.transsion.ad.monopoly.model.MbAdImage;
import com.transsion.ad.monopoly.model.MbAdPlansBean;
import com.transsion.ad.monopoly.model.MbAdPlansDto;
import com.transsion.ad.monopoly.model.MbAdVideo;
import com.transsion.ad.monopoly.plan.AdPlansTransform;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.y0;
import ti.f;

public final class AdPlansAssetsManager
extends c {
    public static final AdPlansAssetsManager b;

    static {
        AdPlansAssetsManager adPlansAssetsManager;
        b = adPlansAssetsManager = new AdPlansAssetsManager();
    }

    private AdPlansAssetsManager() {
    }

    public static final /* synthetic */ MbAdPlansDto c(AdPlansAssetsManager adPlansAssetsManager, MbAdPlansDto mbAdPlansDto) {
        return adPlansAssetsManager.e(mbAdPlansDto);
    }

    public static final /* synthetic */ Object d(AdPlansAssetsManager adPlansAssetsManager, MbAdPlansDto mbAdPlansDto, Continuation continuation) {
        return adPlansAssetsManager.f(mbAdPlansDto, continuation);
    }

    private final MbAdPlansDto e(MbAdPlansDto mbAdPlansDto) {
        Object object = mbAdPlansDto.getData();
        if (object != null && (object = ((MbAdPlansBean)object).getAdPlans()) != null) {
            boolean bl;
            object = ((Iterable)object).iterator();
            while (bl = object.hasNext()) {
                boolean bl2;
                boolean bl3;
                Iterator iterator = (AdPlans)object.next();
                Object object2 = b;
                Object object3 = ((AdPlans)((Object)iterator)).getAdvertiserAvatar();
                String string2 = "";
                if (object3 == null) {
                    object3 = string2;
                }
                if (!(bl3 = TextUtils.isEmpty((CharSequence)(object2 = ((AdPlansAssetsManager)object2).g((String)object3))))) {
                    ((AdPlans)((Object)iterator)).setAdvertiserAvatarPath((String)object2);
                }
                if ((iterator = ((AdPlans)((Object)iterator)).getAdMaterialList()) == null) continue;
                iterator = ((Iterable)((Object)iterator)).iterator();
                while (bl2 = iterator.hasNext()) {
                    boolean bl4;
                    String string3;
                    Object object4;
                    object2 = (AdMaterialList)iterator.next();
                    object3 = ((AdMaterialList)object2).getVideo();
                    boolean bl5 = true;
                    if (object3 != null) {
                        object4 = b;
                        string3 = ((MbAdVideo)object3).getUrl();
                        if (string3 == null) {
                            string3 = string2;
                        }
                        if (!(bl4 = TextUtils.isEmpty((CharSequence)(object4 = ((AdPlansAssetsManager)object4).g(string3))))) {
                            ((MbAdVideo)object3).setPath((String)object4);
                            ((AdMaterialList)object2).setDownloadMaterialSuccess(bl5);
                        }
                    }
                    if ((object3 = ((AdMaterialList)object2).getImage()) == null) continue;
                    object4 = b;
                    string3 = ((MbAdImage)object3).getUrl();
                    if (string3 == null) {
                        string3 = string2;
                    }
                    if (bl4 = TextUtils.isEmpty((CharSequence)(object4 = super.g(string3)))) continue;
                    ((MbAdImage)object3).setPath((String)object4);
                    ((AdMaterialList)object2).setDownloadMaterialSuccess(bl5);
                }
            }
        }
        return mbAdPlansDto;
    }

    private final Object f(MbAdPlansDto object, Continuation object2) {
        if ((object = ((MbAdPlansDto)object).getData()) != null) {
            ArrayList<Object> arrayList = new ArrayList<Object>();
            Object object3 = ((MbAdPlansBean)object).getAdPlans();
            if (object3 != null) {
                boolean bl;
                object3 = ((Iterable)object3).iterator();
                while (bl = object3.hasNext()) {
                    Object object4 = (AdPlans)object3.next();
                    object4 = AdPlansTransform.a.a((AdPlans)object4);
                    String string2 = ((MbAdPlansBean)object).getVersion();
                    ((MbAdDbPlans)object4).setVersion(string2);
                    arrayList.add(object4);
                }
            }
            if ((object = AdPlansStorageManager.a.q(arrayList, (Continuation)object2)) == (object2 = IntrinsicsKt.f())) {
                return object;
            }
        }
        return Unit.a;
    }

    private final String g(String string2) {
        Object object = a.a.b();
        long l8 = System.currentTimeMillis();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(l8);
        stringBuilder.append(".mineType");
        Object object2 = stringBuilder.toString();
        File file = new File((String)object, (String)object2);
        object = f.a;
        object2 = Utils.a();
        String string3 = "getApp(...)";
        Intrinsics.g(object2, string3);
        boolean bl = ((f)object).a((Context)object2, string2, file);
        if (bl) {
            string2 = file.getAbsolutePath();
        } else {
            bl = false;
            string2 = null;
        }
        return string2;
    }

    public Object b(Continuation object) {
        Object object2 = y0.b();
        AdPlansAssetsManager$innerCopy$2 adPlansAssetsManager$innerCopy$2 = new AdPlansAssetsManager$innerCopy$2(null);
        if ((object = i.g((CoroutineContext)object2, adPlansAssetsManager$innerCopy$2, (Continuation)object)) == (object2 = IntrinsicsKt.f())) {
            return object;
        }
        return Unit.a;
    }
}

