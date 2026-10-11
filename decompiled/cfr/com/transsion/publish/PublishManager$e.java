/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish;

import android.text.TextUtils;
import com.blankj.utilcode.util.ImageUtils;
import com.transsion.publish.PublishManager;
import com.transsion.publish.api.bean.MediaCoverEntity;
import com.transsion.publish.api.bean.RequestPostEntity;
import com.transsion.publish.api.bean.RequestPostMediaEntity;
import com.transsion.publish.bean.PublishValue;
import com.transsion.upload.bean.UploadFileType;
import cw.a;
import cw.c;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import lg.a$a;
import mp.h$b;

public final class PublishManager$e
implements h$b {
    final /* synthetic */ PublishManager a;
    final /* synthetic */ Ref$ObjectRef b;
    final /* synthetic */ boolean c;
    final /* synthetic */ RequestPostEntity d;

    PublishManager$e(PublishManager publishManager, Ref$ObjectRef ref$ObjectRef, boolean bl, RequestPostEntity requestPostEntity) {
        this.a = publishManager;
        this.b = ref$ObjectRef;
        this.c = bl;
        this.d = requestPostEntity;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(String object) {
        Exception exception2;
        int n8;
        boolean bl;
        int n9;
        Object object2;
        Object object3;
        Object object4;
        block9: {
            block8: {
                int n10;
                object4 = "path";
                Intrinsics.h(object, (String)object4);
                try {
                    boolean bl2 = TextUtils.isEmpty((CharSequence)object);
                    if (bl2) break block8;
                    object4 = this.a;
                    bl2 = ((ConcurrentHashMap)(object4 = PublishManager.access$getPublishQueue$p((PublishManager)object4))).contains(object);
                    if (bl2) break block8;
                    object4 = this.a;
                    bl2 = PublishManager.access$isUploadSucceed((PublishManager)object4, (String)object);
                    if (bl2) {
                        object = this.a;
                        object4 = this.b;
                        object4 = ((Ref$ObjectRef)object4).element;
                        object4 = (RequestPostMediaEntity)object4;
                        object4 = ((RequestPostMediaEntity)object4).getVideo();
                        boolean bl3 = this.c;
                        PublishManager.access$disposeVideo((PublishManager)object, (List)object4, bl3);
                        return;
                    }
                    object4 = this.d;
                    if ((object4 = ((RequestPostEntity)object4).getMedia()) != null) {
                        object4 = ((RequestPostMediaEntity)object4).getCover();
                    } else {
                        bl2 = false;
                        object4 = null;
                    }
                    if (object4 == null) {
                        object4 = new MediaCoverEntity();
                        object3 = this.d;
                        if ((object3 = ((RequestPostEntity)object3).getMedia()) != null) {
                            ((RequestPostMediaEntity)object3).setCover((MediaCoverEntity)object4);
                        }
                    }
                    ((MediaCoverEntity)object4).setUrl((String)object);
                    object3 = ImageUtils.d((String)object);
                    n10 = false;
                    object2 = null;
                    n9 = object3[0];
                    bl = true;
                    n8 = object3[bl];
                }
                catch (Exception exception2) {}
                long l8 = n9 *= n8;
                ((MediaCoverEntity)object4).setSize(l8);
                n10 = object3[0];
                ((MediaCoverEntity)object4).setWidth(n10);
                Object object5 = object3[bl];
                ((MediaCoverEntity)object4).setHeight((int)object5);
                object4 = this.a;
                object4 = PublishManager.access$getPublishQueue$p((PublishManager)object4);
                object3 = new PublishValue(bl ? 1 : 0);
                object4.put(object, object3);
                object4 = cw.c.a;
                object3 = UploadFileType.OBJECT_NAME_IMAGE;
                object2 = this.a;
                object2 = PublishManager.access$uploadCallback((PublishManager)object2);
                ((c)object4).f((String)object, (UploadFileType)((Object)object3), bl, (a)object2);
                object = this.a;
                object4 = this.b;
                object4 = ((Ref$ObjectRef)object4).element;
                object4 = (RequestPostMediaEntity)object4;
                object4 = ((RequestPostMediaEntity)object4).getVideo();
                object5 = this.c;
                PublishManager.access$disposeVideo((PublishManager)object, (List)object4, (boolean)object5);
                return;
                break block9;
            }
            object = this.a;
            object4 = this.b;
            object4 = ((Ref$ObjectRef)object4).element;
            object4 = (RequestPostMediaEntity)object4;
            object4 = ((RequestPostMediaEntity)object4).getVideo();
            boolean bl4 = this.c;
            PublishManager.access$disposeVideo((PublishManager)object, (List)object4, bl4);
            return;
        }
        object4 = lg.a.a;
        String string2 = exception2.getMessage();
        object3 = new StringBuilder();
        ((StringBuilder)object3).append("onFirstFrame ext:");
        ((StringBuilder)object3).append(string2);
        object2 = ((StringBuilder)object3).toString();
        bl = 4 != 0;
        n8 = false;
        object3 = "TNPublish";
        n9 = false;
        a$a.f((a$a)object4, (String)object3, (String)object2, false, bl ? 1 : 0, null);
    }
}

