/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.impl.client;

import com.transsion.transfer.impl.TaskState;
import com.transsion.transfer.impl.client.TransferClient;
import com.transsion.transfer.impl.entity.FileData;
import com.transsion.transfer.impl.entity.FileData$a;
import com.transsion.transfer.impl.f;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import mv.a;

public final class TransferClient$h
implements f {
    final /* synthetic */ TransferClient a;

    TransferClient$h(TransferClient transferClient) {
        this.a = transferClient;
    }

    public void B(String string2, long l8, long l9) {
        Object object;
        Object object2;
        boolean bl;
        Iterator iterator;
        block3: {
            Intrinsics.h(string2, "remoteFilePath");
            iterator = ((Iterable)mv.a.a.d()).iterator();
            while (bl = iterator.hasNext()) {
                object2 = iterator.next();
                object = object2;
                object = ((FileData)object2).getFileRemotePath();
                boolean bl2 = Intrinsics.c(string2, object);
                if (!bl2) continue;
                break block3;
            }
            bl = false;
            object2 = null;
        }
        object2 = (FileData)object2;
        if (object2 != null) {
            int n8 = 2;
            ((FileData)object2).setState(n8);
            ((FileData)object2).setDownloadSize(l8);
            ((FileData)object2).setFileSize(l9);
        }
        iterator = TransferClient.I(this.a).iterator();
        while (bl = iterator.hasNext()) {
            object2 = iterator.next();
            object = object2;
            object = (f)object2;
            object.B(string2, l8, l9);
        }
    }

    public void I(String string2, TaskState taskState, long l8, long l9, long l10, String string3) {
        int n8;
        int n9;
        Object object;
        Object object2;
        Object object3;
        TaskState taskState2;
        String string4;
        TransferClient$h transferClient$h;
        block4: {
            boolean bl;
            transferClient$h = this;
            string4 = string2;
            taskState2 = taskState;
            Intrinsics.h(string2, "remoteFilePath");
            Intrinsics.h((Object)taskState, "state");
            object3 = ((Iterable)mv.a.a.d()).iterator();
            while (bl = object3.hasNext()) {
                object2 = object3.next();
                object = object2;
                object = ((FileData)object2).getFileRemotePath();
                n9 = Intrinsics.c(string4, object);
                if (n9 == 0) continue;
                break block4;
            }
            bl = false;
            object2 = null;
        }
        object2 = (FileData)object2;
        int n10 = 7;
        if (object2 != null && (n8 = ((FileData)object2).getState()) != (n9 = 5) && (n8 = ((FileData)object2).getState()) != (n9 = 6) && (n8 = ((FileData)object2).getState()) != (n9 = 3) && (n8 = ((FileData)object2).getState()) != (n9 = 4) && (n8 = ((FileData)object2).getState()) != n10) {
            object3 = FileData.Companion;
            n8 = ((FileData$a)object3).a(taskState2);
            ((FileData)object2).setState(n8);
            ((FileData)object2).setDownloadSize(l8);
            ((FileData)object2).setFileSize(l9);
        }
        object3 = TransferClient.I(transferClient$h.a);
        Iterator iterator = object3.iterator();
        while ((n8 = (int)(iterator.hasNext() ? 1 : 0)) != 0) {
            object3 = (f)iterator.next();
            object2 = string2;
            object = taskState;
            object3.I(string2, taskState, l8, l9, l10, string3);
        }
        object3 = TaskState.SPACE_LIMIT;
        if (taskState2 == object3) {
            object3 = transferClient$h.a;
            TransferClient.J((TransferClient)object3, string4, n10);
        }
    }

    public void M() {
        Object object;
        boolean bl;
        Iterator iterator = ((Iterable)mv.a.a.d()).iterator();
        while (bl = iterator.hasNext()) {
            int n8;
            object = (FileData)iterator.next();
            int n9 = ((FileData)object).getState();
            if (n9 == (n8 = 4) || (n9 = ((FileData)object).getState()) == (n8 = 3) || (n9 = ((FileData)object).getState()) == (n8 = 7)) continue;
            n9 = 5;
            ((FileData)object).setState(n9);
        }
        iterator = TransferClient.I(this.a).iterator();
        while (bl = iterator.hasNext()) {
            object = (f)iterator.next();
            object.M();
        }
    }

    public void j(int n8) {
        boolean bl;
        Iterator iterator = TransferClient.I(this.a).iterator();
        while (bl = iterator.hasNext()) {
            f f9 = (f)iterator.next();
            f9.j(n8);
        }
    }

    public void o(String string2) {
        boolean bl;
        Intrinsics.h(string2, "remoteFilePath");
        Iterator iterator = TransferClient.I(this.a).iterator();
        while (bl = iterator.hasNext()) {
            f f9 = (f)iterator.next();
            f9.o(string2);
        }
    }
}

