__int64 *__fastcall sub_46EF35BE10E0(
        __int64 a1,
        __int64 *a2,
        __int64 *a3,
        __int64 a4,
        void *a5,
        void *a6,
        void *a7,
        void *a8,
        void *a9,
        void *a10,
        void *a11,
        __int64 (__fastcall *a12)(),
        void *a13,
        void *a14,
        void *a15,
        void *a16,
        void *a17,
        void *a18,
        void *a19,
        void *a20,
        __int64 (__fastcall *a21)(),
        void *a22,
        void *a23,
        __int64 (__fastcall *a24)(),
        void *a25,
        void *a26,
        __int64 (__fastcall *a27)(),
        void *a28,
        void *a29,
        __int64 (__fastcall *a30)(),
        void *a31,
        void *a32,
        __int64 (__fastcall *a33)(),
        void *a34,
        void *a35,
        __int64 (__fastcall *a36)(),
        void *a37,
        void *a38,
        __int64 (__fastcall *a39)(),
        void *a40,
        void *a41,
        __int64 (__fastcall *a42)(),
        void *a43,
        void *a44,
        __int64 (__fastcall *a45)(),
        void *a46,
        void *a47,
        __int64 (__fastcall *a48)(),
        void *a49,
        void *a50,
        __int64 (__fastcall *a51)(),
        void *a52,
        void *a53,
        __int64 (__fastcall *a54)(),
        void *a55,
        void *a56,
        __int64 (__fastcall *a57)(),
        void *a58,
        void *a59,
        void *a60,
        void *a61,
        void *a62,
        __int64 (__fastcall *a63)(),
        void *a64)
{
  __int64 *result; // rax
  __int64 v65; // rdx
  __int64 v66; // rsi
  void *v67; // [rsp+348h] [rbp+20h] BYREF

  result = a2;
  v65 = *a3;
  if ( *a3 != 0 )
  {
    v66 = *result;
    if ( *result != 0 )
    {
      *(_OWORD *)&STACK[0x608] = 0;
      *(_OWORD *)&STACK[0x618] = 0;
      *(_OWORD *)&STACK[0x628] = 0;
      *(_OWORD *)&STACK[0x638] = 0;
      v67 = &unk_46EF43E2E711;
      a5 = &unk_46EF43E2EFA9;
      a6 = &unk_46EF36125A40;
      a7 = &unk_46EF43E2E56C;
      a8 = &unk_46EF43E2E564;
      a9 = &unk_46EF36125A50;
      a10 = &unk_46EF43E2E81E;
      a11 = &unk_46EF43E2EFF2;
      a12 = sub_46EF36125A60;
      a13 = &unk_46EF43E2E56A;
      a14 = &unk_46EF43E2E564;
      a15 = &unk_46EF36127720;
      a16 = &unk_46EF43E2EFFB;
      a17 = &unk_46EF43E2E564;
      a18 = &unk_46EF36127730;
      a19 = &unk_46EF43E2EDE8;
      a20 = &unk_46EF43E2EFFD;
      a21 = sub_46EF36127740;
      a22 = &unk_46EF43E2E64C;
      a23 = &unk_46EF43E2EFFD;
      a24 = sub_46EF361290F0;
      a25 = &unk_46EF43E2EDEA;
      a26 = &unk_46EF43E2E564;
      a27 = sub_46EF3612AAA0;
      a28 = &unk_46EF43E2E719;
      a29 = &unk_46EF43E2E713;
      a30 = sub_46EF3612D000;
      a31 = &unk_46EF43E2E612;
      a32 = &unk_46EF43E2E713;
      a33 = sub_46EF3612D970;
      a34 = &unk_46EF43E2F007;
      a35 = &unk_46EF43E2E564;
      a36 = sub_46EF3612E2E0;
      a37 = &unk_46EF43E2EDFF;
      a38 = &unk_46EF43E2E564;
      a39 = sub_46EF36130B40;
      a40 = &unk_46EF43E2F007;
      a41 = &unk_46EF43E2E23E;
      a42 = sub_46EF36134780;
      a43 = &unk_46EF43E2E85E;
      a44 = &unk_46EF43E2F009;
      a45 = sub_46EF36136790;
      a46 = &unk_46EF43E2E64C;
      a47 = &unk_46EF43E2E564;
      a48 = sub_46EF36136A00;
      a49 = &unk_46EF43E2E997;
      a50 = &unk_46EF43E2F00E;
      a51 = sub_46EF36138A00;
      a52 = &unk_46EF43E2E2C0;
      a53 = &unk_46EF43E2E564;
      a54 = sub_46EF3613D060;
      a55 = &unk_46EF43E2E242;
      a56 = &unk_46EF43E2F019;
      a57 = sub_46EF3613F5F0;
      a58 = &unk_46EF43E2E242;
      a59 = &unk_46EF43E2E229;
      a60 = &unk_46EF36143D50;
      a61 = &unk_46EF43E2E227;
      a62 = &unk_46EF43E2E238;
      a63 = sub_46EF36143D60;
      a64 = &unk_46EF43E2E227;
      STACK[0x530] = (unsigned __int64)&unk_46EF43E2E23E;
      STACK[0x538] = (unsigned __int64)sub_46EF36144C20;
      STACK[0x540] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x548] = (unsigned __int64)&unk_46EF43E2E250;
      STACK[0x550] = (unsigned __int64)sub_46EF36148E50;
      STACK[0x558] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x560] = (unsigned __int64)&unk_46EF43E2E270;
      STACK[0x568] = (unsigned __int64)sub_46EF36149630;
      STACK[0x570] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x578] = (unsigned __int64)&unk_46EF43E2E270;
      STACK[0x580] = (unsigned __int64)sub_46EF36149AB0;
      STACK[0x588] = (unsigned __int64)&unk_46EF43E2E2C0;
      STACK[0x590] = (unsigned __int64)&unk_46EF43E2E2D0;
      STACK[0x598] = (unsigned __int64)sub_46EF36149E90;
      STACK[0x5A0] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x5A8] = (unsigned __int64)&unk_46EF43E2E2F0;
      STACK[0x5B0] = (unsigned __int64)sub_46EF3614BEA0;
      STACK[0x5B8] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x5C0] = (unsigned __int64)&unk_46EF43E2E2F0;
      STACK[0x5C8] = (unsigned __int64)sub_46EF3614C620;
      STACK[0x5D0] = (unsigned __int64)&unk_46EF43E2E354;
      STACK[0x5D8] = (unsigned __int64)&unk_46EF43E2E360;
      STACK[0x5E0] = (unsigned __int64)sub_46EF3614CA80;
      STACK[0x5E8] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x5F0] = (unsigned __int64)&unk_46EF43E2E380;
      STACK[0x5F8] = (unsigned __int64)sub_46EF3614FFA0;
      STACK[0x600] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x608] = (unsigned __int64)&unk_46EF43E2E420;
      STACK[0x610] = (unsigned __int64)sub_46EF36151DC0;
      STACK[0x618] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x620] = (unsigned __int64)&unk_46EF43E2E4C0;
      STACK[0x628] = (unsigned __int64)sub_46EF36152470;
      STACK[0x630] = (unsigned __int64)&unk_46EF43E2F020;
      STACK[0x638] = (unsigned __int64)&unk_46EF43E2E23E;
      STACK[0x640] = (unsigned __int64)sub_46EF36153620;
      result = (__int64 *)(*(__int64 (__fastcall **)(__int64, __int64, void **, __int64))(*(_QWORD *)v66 + 1720LL))(
                            v66,
                            v65,
                            &v67,
                            32);
      if ( (int)result < 0 )
      {
        result = (__int64 *)(*(__int64 (__fastcall **)(__int64))(*(_QWORD *)v66 + 1824LL))(v66);
        if ( (_BYTE)result != 0 )
          return (__int64 *)(*(__int64 (__fastcall **)(__int64))(*(_QWORD *)v66 + 128LL))(v66);
      }
    }
  }
  return result;
}
