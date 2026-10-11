package com.transsion.spwaitkiller;

import java.util.LinkedList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0015\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0002\u0010\u0007J\u0015\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u000bJ\r\u0010\f\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0007J\u0015\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u000bJ\b\u0010\u000e\u001a\u00020\tH\u0016R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002X\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/transsion/spwaitkiller/ProxyFinishersList;", "T", "Ljava/util/LinkedList;", "sFinishers", "<init>", "(Ljava/util/LinkedList;)V", "poll", "()Ljava/lang/Object;", "add", "", "t", "(Ljava/lang/Object;)Z", "remove", "element", "isEmpty", "SpWaitKiller_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class ProxyFinishersList<T> extends LinkedList<T> {
    private final LinkedList<T> sFinishers;

    public ProxyFinishersList(LinkedList<T> linkedList) {
        Intrinsics.h(linkedList, "sFinishers");
        this.sFinishers = linkedList;
    }

    public boolean add(T t11) {
        return this.sFinishers.add(t11);
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    public boolean isEmpty() {
        return true;
    }

    public T poll() {
        return null;
    }

    public final /* bridge */ T remove(int i11) {
        return removeAt(i11);
    }

    public /* bridge */ Object removeAt(int i11) {
        return super.remove(i11);
    }

    public final /* bridge */ int size() {
        return getSize();
    }

    public T remove() {
        return super.remove();
    }

    public boolean remove(Object obj) {
        return this.sFinishers.remove(obj);
    }
}
