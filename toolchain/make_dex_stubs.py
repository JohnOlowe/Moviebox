import struct, sys, time, zipfile
from collections import defaultdict

def read_uleb128(data, pos):
    result = 0
    shift = 0
    while True:
        b = data[pos]
        pos += 1
        result |= (b & 0x7f) << shift
        if (b & 0x80) == 0:
            break
        shift += 7
    return result, pos

def read_encoded_int(data, pos, size):
    val = 0
    for i in range(size):
        val |= data[pos + i] << (8 * i)
    return val, pos + size

def extract_signature(data, ann_set_off, types, strings):
    if ann_set_off == 0:
        return None
    sz, = struct.unpack_from("<I", data, ann_set_off)
    for i in range(sz):
        ann_off, = struct.unpack_from("<I", data, ann_set_off + 4 + i * 4)
        pos = ann_off + 1  # skip visibility
        type_idx, pos = read_uleb128(data, pos)
        if types[type_idx] != "Ldalvik/annotation/Signature;":
            continue
        num_elems, pos = read_uleb128(data, pos)
        if num_elems < 1:
            continue
        _name_idx, pos = read_uleb128(data, pos)
        vhdr = data[pos]
        pos += 1
        if (vhdr & 0x1f) != 0x1c:  # VALUE_ARRAY
            continue
        arr_sz, pos = read_uleb128(data, pos)
        parts = []
        ok = True
        for _ in range(arr_sz):
            eb = data[pos]
            pos += 1
            if (eb & 0x1f) != 0x17:  # VALUE_STRING
                ok = False
                break
            byte_cnt = (eb >> 5) + 1
            sidx, pos = read_encoded_int(data, pos, byte_cnt)
            parts.append(strings[sidx])
        if ok and parts:
            return "".join(parts)
    return None

def parse_dex_classes(data):
    (string_ids_size, string_ids_off,
     type_ids_size, type_ids_off,
     proto_ids_size, proto_ids_off,
     field_ids_size, field_ids_off,
     method_ids_size, method_ids_off,
     class_defs_size, class_defs_off) = struct.unpack_from("<12I", data, 56)

    strings = []
    for i in range(string_ids_size):
        off, = struct.unpack_from("<I", data, string_ids_off + i * 4)
        _, pos = read_uleb128(data, off)
        end = data.find(0, pos)
        strings.append(data[pos:end].decode("utf-8", "replace"))

    types = [strings[struct.unpack_from("<I", data, type_ids_off + i * 4)[0]]
             for i in range(type_ids_size)]

    protos = []
    for i in range(proto_ids_size):
        _, return_type_idx, parameters_off = struct.unpack_from("<3I", data, proto_ids_off + i * 12)
        ret = types[return_type_idx]
        if parameters_off == 0:
            params = ""
        else:
            sz, = struct.unpack_from("<I", data, parameters_off)
            params = "".join(types[t] for t in struct.unpack_from(f"<{sz}H", data, parameters_off + 4))
        protos.append(f"({params}){ret}")

    fields = []
    for i in range(field_ids_size):
        class_idx, type_idx, name_idx = struct.unpack_from("<HHI", data, field_ids_off + i * 8)
        fields.append((strings[name_idx], types[type_idx]))

    methods = []
    for i in range(method_ids_size):
        class_idx, proto_idx, name_idx = struct.unpack_from("<HHI", data, method_ids_off + i * 8)
        methods.append((strings[name_idx], protos[proto_idx]))

    classes = {}
    for i in range(class_defs_size):
        (class_idx, access_flags, superclass_idx, interfaces_off,
         source_file_idx, annotations_off, class_data_off, static_values_off) = struct.unpack_from(
            "<8I", data, class_defs_off + i * 32)
        cname = types[class_idx][1:-1]
        sname = types[superclass_idx][1:-1] if superclass_idx != 0xFFFFFFFF else "java/lang/Object"
        if interfaces_off == 0:
            ifaces = []
        else:
            isz, = struct.unpack_from("<I", data, interfaces_off)
            ifaces = [types[t][1:-1] for t in struct.unpack_from(f"<{isz}H", data, interfaces_off + 4)]

        cls_sig = None
        field_sigs = {}
        method_sigs = {}
        if annotations_off != 0:
            cls_ann_off, f_ann_sz, m_ann_sz, _ = struct.unpack_from("<4I", data, annotations_off)
            cls_sig = extract_signature(data, cls_ann_off, types, strings)
            apos = annotations_off + 16
            for _ in range(f_ann_sz):
                fi, fo = struct.unpack_from("<2I", data, apos)
                apos += 8
                s = extract_signature(data, fo, types, strings)
                if s:
                    field_sigs[fi] = s
            for _ in range(m_ann_sz):
                mi, mo = struct.unpack_from("<2I", data, apos)
                apos += 8
                s = extract_signature(data, mo, types, strings)
                if s:
                    method_sigs[mi] = s

        c_fields = []
        c_methods = []
        if class_data_off != 0:
            pos = class_data_off
            sf_sz, pos = read_uleb128(data, pos)
            if_sz, pos = read_uleb128(data, pos)
            dm_sz, pos = read_uleb128(data, pos)
            vm_sz, pos = read_uleb128(data, pos)

            fidx = 0
            for _ in range(sf_sz):
                diff, pos = read_uleb128(data, pos)
                facc, pos = read_uleb128(data, pos)
                fidx += diff
                c_fields.append((facc, fields[fidx][0], fields[fidx][1], field_sigs.get(fidx)))
            fidx = 0
            for _ in range(if_sz):
                diff, pos = read_uleb128(data, pos)
                facc, pos = read_uleb128(data, pos)
                fidx += diff
                c_fields.append((facc, fields[fidx][0], fields[fidx][1], field_sigs.get(fidx)))

            midx = 0
            for _ in range(dm_sz):
                diff, pos = read_uleb128(data, pos)
                macc, pos = read_uleb128(data, pos)
                _, pos = read_uleb128(data, pos)
                midx += diff
                c_methods.append((macc, methods[midx][0], methods[midx][1], method_sigs.get(midx)))
            midx = 0
            for _ in range(vm_sz):
                diff, pos = read_uleb128(data, pos)
                macc, pos = read_uleb128(data, pos)
                _, pos = read_uleb128(data, pos)
                midx += diff
                c_methods.append((macc, methods[midx][0], methods[midx][1], method_sigs.get(midx)))

        classes[cname] = (access_flags, sname, ifaces, c_fields, c_methods, cls_sig)
    return classes

def build_class_bytes(cname, info, children_map, all_classes):
    access_flags, sname, ifaces, c_fields, c_methods, cls_sig = info
    cp_utf8 = {}
    cp_class = {}
    cp_int = {}
    cp_pool = [b""]

    def utf8_idx(s):
        idx = cp_utf8.get(s)
        if idx is None:
            b = s.encode("utf-8", "surrogatepass")
            idx = len(cp_pool)
            cp_pool.append(struct.pack(">BH", 1, len(b)) + b)
            cp_utf8[s] = idx
        return idx

    def int_idx(v):
        idx = cp_int.get(v)
        if idx is None:
            idx = len(cp_pool)
            cp_pool.append(struct.pack(">BI", 3, v))
            cp_int[v] = idx
        return idx

    def class_idx(internal_name):
        idx = cp_class.get(internal_name)
        if idx is None:
            u = utf8_idx(internal_name)
            idx = len(cp_pool)
            cp_pool.append(struct.pack(">BH", 7, u))
            cp_class[internal_name] = idx
        return idx

    cp_mref = {}
    def methodref_idx(cls_name, m_name, m_desc):
        key = (cls_name, m_name, m_desc)
        idx = cp_mref.get(key)
        if idx is None:
            c_i = class_idx(cls_name)
            n_i = utf8_idx(m_name)
            d_i = utf8_idx(m_desc)
            nt_i = len(cp_pool)
            cp_pool.append(struct.pack(">BHH", 12, n_i, d_i))
            idx = len(cp_pool)
            cp_pool.append(struct.pack(">BHH", 10, c_i, nt_i))
            cp_mref[key] = idx
        return idx

    this_ci = class_idx(cname)
    super_ci = 0 if cname == "java/lang/Object" else class_idx(sname)
    iface_cis = [class_idx(i) for i in ifaces]

    is_iface = (access_flags & 0x0200) != 0
    is_annot = (access_flags & 0x2000) != 0
    if is_iface:
        cls_acc = (access_flags & (0x0001 | 0x0200 | 0x0400 | 0x1000 | 0x2000)) | 0x0601
    else:
        cls_acc = (access_flags & (0x0001 | 0x0400 | 0x1000 | 0x4000)) | 0x0021

    seen_fields = {}
    for facc, fname, fdesc, fsig in c_fields:
        clean_acc = (facc & (0x0008 | 0x0040 | 0x0080 | 0x1000 | 0x4000)) | 0x0001
        if is_iface:
            clean_acc |= 0x0019
        if fname not in seen_fields:
            fattrs = b""
            fattr_cnt = 0
            if fsig:
                fattr_cnt = 1
                fattrs = struct.pack(">HIH", utf8_idx("Signature"), 2, utf8_idx(fsig))
            seen_fields[fname] = struct.pack(">4H", clean_acc, utf8_idx(fname), utf8_idx(fdesc), fattr_cnt) + fattrs

    seen_methods = {}
    for macc, mname, mdesc, msig in c_methods:
        if mname == "<clinit>":
            continue
        clean_acc = (macc & (0x0008 | 0x0080 | 0x0400)) | 0x0001
        if mname == "<init>":
            clean_acc &= ~(0x0008 | 0x0400)
        elif is_iface and not (clean_acc & 0x0008):
            clean_acc |= 0x0400
        mattrs = bytearray()
        mattr_cnt = 0
        if cname in ("kotlin/coroutines/jvm/internal/SuspendLambda", "kotlin/coroutines/jvm/internal/BaseContinuationImpl") and mname in ("<init>", "create"):
            msig = None
        elif cname.startswith("kotlin/jvm/functions/Function") and mname == "invoke" and cname[29:].isdigit():
            n_args = int(cname[29:])
            msig = "(" + "".join(f"TP{k+1};" for k in range(n_args)) + ")TR;"
        if msig:
            mattr_cnt += 1
            mattrs += struct.pack(">HIH", utf8_idx("Signature"), 2, utf8_idx(msig))
        if is_annot and mname != "<init>":
            ret = mdesc.split(")", 1)[1]
            ad_body = None
            if ret.startswith("["):
                ad_body = b"[\x00\x00"
            elif ret == "Ljava/lang/String;":
                ad_body = struct.pack(">BH", ord("s"), utf8_idx(""))
            elif ret in ("I", "B", "S", "C", "Z"):
                ad_body = struct.pack(">BH", ord(ret), int_idx(0))
            if ad_body:
                mattr_cnt += 1
                mattrs += struct.pack(">HI", utf8_idx("AnnotationDefault"), len(ad_body)) + ad_body
        if not (clean_acc & 0x0400):
            ret = mdesc.split(")", 1)[1]
            if mname == "<init>" and sname == "java/lang/Object":
                mr = methodref_idx("java/lang/Object", "<init>", "()V")
                code_insns = struct.pack(">BBHB", 0x2a, 0xb7, mr, 0xb1)
            elif cname == "kotlin/jvm/internal/Intrinsics" and mname == "c" and mdesc == "(Ljava/lang/Object;Ljava/lang/Object;)Z":
                mr = methodref_idx("java/util/Objects", "equals", "(Ljava/lang/Object;Ljava/lang/Object;)Z")
                code_insns = struct.pack(">BBBHB", 0x2a, 0x2b, 0xb8, mr, 0xac)
            elif mname == "<init>":
                code_insns = b"\x01\xbf"
            elif ret == "V":
                code_insns = b"\xb1"
            elif ret in ("I", "Z", "B", "S", "C"):
                code_insns = b"\x03\xac"
            elif ret == "J":
                code_insns = b"\x09\xad"
            elif ret == "F":
                code_insns = b"\x0b\xae"
            elif ret == "D":
                code_insns = b"\x0e\xaf"
            else:
                code_insns = b"\x01\xb0"
            code_attr = struct.pack(">HHI", 4, 64, len(code_insns)) + code_insns + struct.pack(">HH", 0, 0)
            mattr_cnt += 1
            mattrs += struct.pack(">HI", utf8_idx("Code"), len(code_attr)) + code_attr
        seen_methods[(mname, mdesc)] = struct.pack(">4H", clean_acc, utf8_idx(mname), utf8_idx(mdesc), mattr_cnt) + bytes(mattrs)

    def is_named_member_class(ic, oc, simple):
        if not simple or simple[0].isdigit() or "$" in simple:
            return False
        # Skip obfuscated Kotlin DefaultImpls ($a on an interface) so implementing classes don't shadow package/imported 'a'
        if len(simple) == 1 and (oc.startswith("androidx/") or oc.startswith("com/transsion/baseui/") or oc.startswith("ou/") or (oc in all_classes and (all_classes[oc][0] & 0x0200))):
            return False
        return True

    inner_entries = []
    cur = cname
    chain = []
    while "$" in cur:
        outer, inner_simple = cur.rsplit("$", 1)
        if outer in all_classes and is_named_member_class(cur, outer, inner_simple):
            chain.append((cur, outer, inner_simple))
            cur = outer
        else:
            break
    for ic, oc, simple in reversed(chain):
        ic_acc = 0x0009
        if ic in all_classes:
            ic_info_acc = all_classes[ic][0]
            if ic_info_acc & 0x0200:
                ic_acc |= 0x0600
            elif ic_info_acc & 0x0400:
                ic_acc |= 0x0400
            if ic_info_acc & 0x4000:
                ic_acc |= 0x4000
        inner_entries.append((class_idx(ic), class_idx(oc), utf8_idx(simple), ic_acc))

    for child in children_map.get(cname, ()):
        _, simple = child.rsplit("$", 1)
        if not is_named_member_class(child, cname, simple):
            continue
        ic_acc = 0x0009
        if child in all_classes:
            ic_info_acc = all_classes[child][0]
            if ic_info_acc & 0x0200:
                ic_acc |= 0x0600
            elif ic_info_acc & 0x0400:
                ic_acc |= 0x0400
            if ic_info_acc & 0x4000:
                ic_acc |= 0x4000
        inner_entries.append((class_idx(child), this_ci, utf8_idx(simple), ic_acc))

    attrs = bytearray()
    attrs_count = 0
    if cls_sig:
        attrs_count += 1
        attrs += struct.pack(">HIH", utf8_idx("Signature"), 2, utf8_idx(cls_sig))
    if inner_entries:
        ic_attr_name = utf8_idx("InnerClasses")
        body = struct.pack(">H", len(inner_entries)) + b"".join(
            struct.pack(">4H", ic, oc, nm, acc) for ic, oc, nm, acc in inner_entries
        )
        attrs += struct.pack(">HI", ic_attr_name, len(body)) + body
        attrs_count += 1

    out = bytearray()
    out += struct.pack(">IHH", 0xCAFEBABE, 0, 52)
    out += struct.pack(">H", len(cp_pool))
    for item in cp_pool[1:]:
        out += item
    out += struct.pack(">3H", cls_acc, this_ci, super_ci)
    out += struct.pack(">H", len(iface_cis))
    for ici in iface_cis:
        out += struct.pack(">H", ici)
    out += struct.pack(">H", len(seen_fields))
    for fbytes in seen_fields.values():
        out += fbytes
    out += struct.pack(">H", len(seen_methods))
    for mbytes in seen_methods.values():
        out += mbytes
    out += struct.pack(">H", attrs_count)
    out += attrs
    return bytes(out)

if __name__ == "__main__":
    t0 = time.time()
    all_classes = {}
    with zipfile.ZipFile(sys.argv[1], "r") as apk:
        for name in sorted(n for n in apk.namelist() if n.endswith(".dex")):
            if name in ("classes.dex", "classes10.dex"):
                continue
            all_classes.update(parse_dex_classes(apk.read(name)))

    children_map = defaultdict(list)
    for cname in all_classes:
        if "$" in cname:
            outer, _ = cname.rsplit("$", 1)
            if outer in all_classes:
                children_map[outer].append(cname)

    if "kotlin/coroutines/AbstractCoroutineContextElement" in all_classes and "kotlin/coroutines/CoroutineContext" in all_classes:
        acc, sup, intfs, cf, cm, csig = all_classes["kotlin/coroutines/AbstractCoroutineContextElement"]
        cc_cm = all_classes["kotlin/coroutines/CoroutineContext"][4]
        all_classes["kotlin/coroutines/AbstractCoroutineContextElement"] = (acc, sup, intfs, cf, cm + [(0x0001, mn, md, ms) for _, mn, md, ms in cc_cm if mn != "<init>"], csig)
    with zipfile.ZipFile(sys.argv[2], "w", zipfile.ZIP_STORED) as jar:
        for cname, info in all_classes.items():
            jar.writestr(cname + ".class", build_class_bytes(cname, info, children_map, all_classes))
            if "/enum/" in cname:
                alias = cname.replace("/enum/", "/p000enum/")
                acc, sup, intfs, cf, cm, csig = info
                cf2 = [(fa, fn, fd.replace("/enum/", "/p000enum/"), fs.replace("/enum/", "/p000enum/") if fs else None) for fa, fn, fd, fs in cf]
                cm2 = [(ma, mn, md.replace("/enum/", "/p000enum/"), ms.replace("/enum/", "/p000enum/") if ms else None) for ma, mn, md, ms in cm]
                csig2 = csig.replace("/enum/", "/p000enum/") if csig else None
                jar.writestr(alias + ".class", build_class_bytes(alias, (acc, sup, intfs, cf2, cm2, csig2), children_map, all_classes))

    print(f"Wrote {len(all_classes)} stub classes to {sys.argv[2]} in {time.time() - t0:.2f}s")
