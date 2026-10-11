/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.mediasession;

import android.content.Context;
import android.support.v4.media.MediaBrowserCompat;
import android.support.v4.media.MediaBrowserCompat$c;
import android.support.v4.media.MediaBrowserCompat$n;
import android.support.v4.media.session.MediaControllerCompat;
import android.support.v4.media.session.MediaControllerCompat$a;
import android.support.v4.media.session.MediaSessionCompat$Token;
import android.util.Log;
import com.blankj.utilcode.util.Utils;
import com.transsion.player.mediasession.MediaBrowserCompatHelper;
import com.transsion.player.mediasession.i;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

public final class MediaBrowserCompatHelper$b
extends MediaBrowserCompat$c {
    final /* synthetic */ MediaBrowserCompatHelper c;

    MediaBrowserCompatHelper$b(MediaBrowserCompatHelper mediaBrowserCompatHelper) {
        this.c = mediaBrowserCompatHelper;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a() {
        Object object;
        block11: {
            boolean bl;
            Object object2;
            Object object3;
            Object object4;
            block9: {
                Throwable throwable2;
                block10: {
                    super.a();
                    try {
                        object = this.c;
                        object = MediaBrowserCompatHelper.i((MediaBrowserCompatHelper)object);
                        if (object != null && (object = ((MediaBrowserCompat)object).c()) != null) {
                            object4 = this.c;
                            object3 = MediaBrowserCompatHelper.i((MediaBrowserCompatHelper)object4);
                            if (object3 != null) {
                                ((MediaBrowserCompat)object3).g((String)object);
                            }
                            if ((object3 = MediaBrowserCompatHelper.i((MediaBrowserCompatHelper)object4)) != null) {
                                object4 = MediaBrowserCompatHelper.l((MediaBrowserCompatHelper)object4);
                                ((MediaBrowserCompat)object3).f((String)object, (MediaBrowserCompat$n)object4);
                            }
                        }
                        object = this.c;
                        object3 = Utils.a();
                        object2 = this.c;
                        object2 = MediaBrowserCompatHelper.i((MediaBrowserCompatHelper)object2);
                        Intrinsics.e(object2);
                        object2 = ((MediaBrowserCompat)object2).d();
                        object4 = new MediaControllerCompat((Context)object3, (MediaSessionCompat$Token)object2);
                        MediaBrowserCompatHelper.o((MediaBrowserCompatHelper)object, (MediaControllerCompat)object4);
                        object = this.c;
                        object = MediaBrowserCompatHelper.j((MediaBrowserCompatHelper)object);
                        if (object != null) {
                            object4 = this.c;
                            object4 = MediaBrowserCompatHelper.k((MediaBrowserCompatHelper)object4);
                            ((MediaControllerCompat)object).c((MediaControllerCompat$a)object4);
                        }
                        object = this.c;
                        object = MediaBrowserCompatHelper.g((MediaBrowserCompatHelper)object);
                        object = (Iterable)object;
                        object4 = this.c;
                        object = object.iterator();
                        break block9;
                    }
                    catch (Throwable throwable2) {
                        break block10;
                    }
                    catch (Exception exception) {}
                    exception.printStackTrace();
                    i i8 = i.a;
                    object = Log.getStackTraceString(exception);
                    StringBuilder stringBuilder = new StringBuilder();
                    String string2 = "mediaSource --> connectionCallback --> e = ";
                    stringBuilder.append(string2);
                    stringBuilder.append((String)object);
                    object = stringBuilder.toString();
                    i8.a((String)object);
                    break block11;
                }
                MediaBrowserCompatHelper.m(this.c, false);
                throw throwable2;
            }
            while (bl = object.hasNext()) {
                object3 = object.next();
                object3 = (Function1)object3;
                object2 = MediaBrowserCompatHelper.j((MediaBrowserCompatHelper)object4);
                object2 = object2 != null ? ((MediaControllerCompat)object2).b() : null;
                object3.invoke(object2);
            }
            object = this.c;
            object = MediaBrowserCompatHelper.g((MediaBrowserCompatHelper)object);
            object.clear();
        }
        object = this.c;
        MediaBrowserCompatHelper.m((MediaBrowserCompatHelper)object, false);
    }

    public void b() {
        super.b();
        MediaBrowserCompatHelper.m(this.c, false);
    }

    public void c() {
        super.c();
    }
}

