/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.impl.client;

import com.transsion.transfer.impl.TaskState;
import com.transsion.transfer.impl.client.o;
import com.transsion.transfer.impl.entity.FileData;
import com.transsion.transfer.impl.f;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import java.io.File;
import jv.e;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

public final class o$c
implements Function3 {
    final /* synthetic */ o a;

    o$c(o o8) {
        this.a = o8;
    }

    /*
     * Enabled aggressive block sorting
     */
    public void a(FileData fileData, Integer n8, Exception exception) {
        o$c o$c;
        block15: {
            Object object;
            int n9;
            Object object2;
            long l8;
            Object object3;
            Object object4;
            Object object5;
            block16: {
                int n10;
                block17: {
                    String string2;
                    Object object6;
                    o$c = this;
                    object5 = n8;
                    object4 = fileData;
                    Intrinsics.h(fileData, "data");
                    long l9 = System.currentTimeMillis();
                    object3 = o.e(this.a);
                    long l10 = 0L;
                    long l11 = object3 != null ? (Long)object3 : l10;
                    l8 = l9 - l11;
                    object3 = o$c.a;
                    int n11 = 0;
                    object2 = null;
                    o.m((o)object3, null);
                    if (exception != null) break block17;
                    n10 = 200;
                    int n12 = 299;
                    object3 = new IntRange(n10, n12);
                    if (object5 == null || (n9 = ((IntRange)object3).o(n10 = n8.intValue())) == 0) break block17;
                    object5 = ((Iterable)o.j(o$c.a)).iterator();
                    while ((n9 = object5.hasNext()) != 0) {
                        object6 = object3 = object5.next();
                        object6 = ((FileData)object3).getFileRemotePath();
                        n10 = Intrinsics.c(object6, string2 = fileData.getFileRemotePath()) ? 1 : 0;
                        if (n10 == 0) continue;
                        object2 = object3;
                        break;
                    }
                    if ((object2 = (FileData)object2) != null) {
                        object5 = ((FileData)object2).getFinalFile();
                        object3 = o.j(o$c.a);
                        object3.remove(object2);
                        n9 = ((FileData)object2).verifyFile() ? 1 : 0;
                        if (n9 != 0) {
                            object3 = new e((FileData)object2);
                            object4 = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
                            object6 = e.class.getName();
                            string2 = "getName(...)";
                            Intrinsics.g(object6, string2);
                            ((FlowEventBus)object4).postEvent((String)object6, object3, l10);
                            o.a(o$c.a).add(object2);
                            f f9 = o.g(o$c.a);
                            String string3 = ((FileData)object2).getFileRemotePath();
                            TaskState taskState = TaskState.FINISH;
                            long l12 = ((File)object5).length();
                            long l13 = ((FileData)object2).getFileSize();
                            Object var30_35 = null;
                            f9.I(string3, taskState, l12, l13, l8, null);
                            object5 = o.b(o$c.a);
                            object3 = o.a(o$c.a);
                            n11 = CollectionsKt.v((Iterable)object3, 10);
                            object4 = new Object(n11);
                            object3 = object3.iterator();
                            while ((n11 = (int)(object3.hasNext() ? 1 : 0)) != 0) {
                                object2 = ((FileData)object3.next()).getFileRemotePath();
                                object4.add(object2);
                            }
                            object3 = CollectionsKt.U0(object4);
                            boolean bl = o.k(o$c.a).isEmpty();
                            object4 = bl;
                            object5.invoke(object3, object4);
                            break block15;
                        } else {
                            object3 = o.h(o$c.a);
                            object4 = ((FileData)object2).getFileRemotePath();
                            if ((object3 = (Integer)object3.get(object4)) != null) {
                                n9 = (Integer)object3;
                            } else {
                                n9 = 0;
                                object3 = null;
                            }
                            int n13 = 1;
                            if (n9 > n13) {
                                f f10 = o.g(o$c.a);
                                String string4 = ((FileData)object2).getFileRemotePath();
                                TaskState taskState = TaskState.ERROR;
                                long l14 = ((FileData)object2).getDownloadedSize();
                                long l15 = ((FileData)object2).getFileSize();
                                String string5 = "verify file failed";
                                f10.I(string4, taskState, l14, l15, l8, string5);
                                long l16 = ((FileData)object2).getFileSize();
                                long l17 = ((File)object5).length();
                                object5 = new StringBuilder();
                                String string6 = "invoke: verify file fail\uff0cfileSize:";
                                ((StringBuilder)object5).append(string6);
                                ((StringBuilder)object5).append(l16);
                                ((StringBuilder)object5).append(", saveFile.size:");
                                ((StringBuilder)object5).append(l17);
                                object3 = ", and delete cache file ,and retry";
                                ((StringBuilder)object5).append((String)object3);
                                ((FileData)object2).clearFile();
                                break block15;
                            } else {
                                object5 = o.h(o$c.a);
                                object6 = ((FileData)object2).getFileRemotePath();
                                object3 = n9 += n13;
                                object5.put(object6, object3);
                                object5 = o.j(o$c.a);
                                object5.add(object2);
                            }
                        }
                    }
                    break block15;
                }
                object3 = ((Iterable)o.j(o$c.a)).iterator();
                while ((n10 = (int)(object3.hasNext() ? 1 : 0)) != 0) {
                    String string7;
                    object = object3.next();
                    Object t8 = object;
                    String string8 = ((FileData)object).getFileRemotePath();
                    boolean bl = Intrinsics.c(string8, string7 = fileData.getFileRemotePath());
                    if (!bl) continue;
                    break block16;
                }
                n10 = 0;
                object = null;
            }
            object = (FileData)object;
            if (object != null) {
                int n14;
                object3 = o$c.a;
                o.j((o)object3).remove(object);
                object4 = o.d((o)object3);
                object4.add(object);
                f f11 = o.g((o)object3);
                String string9 = ((FileData)object).getFileRemotePath();
                object3 = object5 != null && (n9 = n8.intValue()) == (n14 = 404) ? TaskState.NO_FILE : TaskState.ERROR;
                Object object7 = object3;
                object4 = ((FileData)object).getFileReceiveCachePath();
                object3 = new File((String)object4);
                long l18 = ((File)object3).length();
                long l19 = ((FileData)object).getFileSize();
                if (exception != null) {
                    object3 = exception.getMessage();
                } else {
                    n9 = 0;
                    object3 = null;
                }
                object4 = new Object();
                object = "errorCode:";
                ((StringBuilder)object4).append((String)object);
                ((StringBuilder)object4).append(object5);
                object5 = ", errorMsg:";
                ((StringBuilder)object4).append((String)object5);
                ((StringBuilder)object4).append((String)object3);
                String string10 = ((StringBuilder)object4).toString();
                f11.I(string9, (TaskState)((Object)object7), l18, l19, l8, string10);
            }
            if (exception != null) {
                exception.printStackTrace();
            }
            if (exception != null) {
                object2 = exception.getMessage();
            }
            object5 = new StringBuilder();
            ((StringBuilder)object5).append("invoke: send file error:");
            ((StringBuilder)object5).append((String)object2);
            object3 = ", skip it and send next";
            ((StringBuilder)object5).append((String)object3);
        }
        o.l(o$c.a);
    }
}

