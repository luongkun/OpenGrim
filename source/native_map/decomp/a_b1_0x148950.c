__int64 *__fastcall sub_46EF35C38950(
        __int64 a1,
        __int64 *a2,
        __int64 *a3,
        __int64 a4,
        void *a5,
        __int64 (__fastcall *a6)(),
        void *a7,
        void *a8,
        __int64 (__fastcall *a9)(),
        void *a10,
        void *a11,
        __int64 (__fastcall *a12)(),
        void *a13,
        void *a14,
        __int64 (__fastcall *a15)(),
        void *a16,
        void *a17,
        __int64 (__fastcall *a18)(),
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
        void *a42,
        void *a43,
        void *a44,
        __int64 (__fastcall *a45)(),
        void *a46,
        void *a47,
        __int64 (__fastcall *a48)(),
        void *a49,
        void *a50,
        void *a51,
        void *a52,
        void *a53,
        void *a54,
        void *a55,
        void *a56,
        void *a57,
        void *a58,
        void *a59,
        __int64 (__fastcall *a60)(),
        void *a61,
        void *a62,
        __int64 (__fastcall *a63)(),
        void *a64)
{
  __int64 *result; // rax
  __int64 v65; // rdx
  __int64 v66; // rsi
  void *v67; // [rsp+338h] [rbp+20h] BYREF

  result = a2;
  v65 = *a3;
  if ( *a3 != 0 )
  {
    v66 = *result;
    if ( *result != 0 )
    {
      *(_OWORD *)&STACK[0x5F8] = 0;
      *(_OWORD *)&STACK[0x608] = 0;
      v67 = &unk_46EF43E2F007;
      a5 = &unk_46EF43E3A0A0;
      a6 = sub_46EF360FBD70;
      a7 = &unk_46EF43E2EDEE;
      a8 = &unk_46EF43E3A0C0;
      a9 = sub_46EF361026B0;
      a10 = &unk_46EF43E2F33E;
      a11 = &unk_46EF43E3A110;
      a12 = sub_46EF36107520;
      a13 = &unk_46EF43E2E1FF;
      a14 = &unk_46EF43E3A12F;
      a15 = sub_46EF36108B10;
      a16 = &unk_46EF43E2E64C;
      a17 = &unk_46EF43E2F019;
      a18 = sub_46EF36108CD0;
      a19 = &unk_46EF43E2F10D;
      a20 = &unk_46EF43E2E564;
      a21 = sub_46EF36109810;
      a22 = &unk_46EF43E2E242;
      a23 = &unk_46EF43E2E23E;
      a24 = sub_46EF3610A2B0;
      a25 = &unk_46EF43E2F344;
      a26 = &unk_46EF43E3A139;
      a27 = sub_46EF3610D870;
      a28 = &unk_46EF43E2E81E;
      a29 = &unk_46EF43E2E210;
      a30 = sub_46EF3610D970;
      a31 = &unk_46EF43E2F33C;
      a32 = &unk_46EF43E2E210;
      a33 = sub_46EF3610EF90;
      a34 = &unk_46EF43E2EDEC;
      a35 = &unk_46EF43E2E23E;
      a36 = sub_46EF361100A0;
      a37 = &unk_46EF43E2E711;
      a38 = &unk_46EF43E2E210;
      a39 = sub_46EF36110250;
      a40 = &unk_46EF43E2E227;
      a41 = &unk_46EF43E2E210;
      a42 = &unk_46EF36110400;
      a43 = &unk_46EF43E2E587;
      a44 = &unk_46EF43E30D80;
      a45 = sub_46EF36110410;
      a46 = &unk_46EF43E394DC;
      a47 = &unk_46EF43E30260;
      a48 = sub_46EF36112A70;
      a49 = &unk_46EF43E311B1;
      a50 = &unk_46EF43E2E23E;
      a51 = &unk_46EF361146D0;
      a52 = &unk_46EF43E2F7E8;
      a53 = &unk_46EF43E2E23E;
      a54 = &unk_46EF361146E0;
      a55 = &unk_46EF43E2E227;
      a56 = &unk_46EF43E2E229;
      a57 = &unk_46EF361146F0;
      a58 = &unk_46EF43E2E227;
      a59 = &unk_46EF43E2E238;
      a60 = sub_46EF36114700;
      a61 = &unk_46EF43E2E227;
      a62 = &unk_46EF43E2E23E;
      a63 = sub_46EF361155C0;
      a64 = &unk_46EF43E2E242;
      STACK[0x520] = (unsigned __int64)&unk_46EF43E2E250;
      STACK[0x528] = (unsigned __int64)sub_46EF36119600;
      STACK[0x530] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x538] = (unsigned __int64)&unk_46EF43E2E270;
      STACK[0x540] = (unsigned __int64)sub_46EF36119DE0;
      STACK[0x548] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x550] = (unsigned __int64)&unk_46EF43E2E270;
      STACK[0x558] = (unsigned __int64)sub_46EF3611A260;
      STACK[0x560] = (unsigned __int64)&unk_46EF43E2E2C0;
      STACK[0x568] = (unsigned __int64)&unk_46EF43E2E2D0;
      STACK[0x570] = (unsigned __int64)sub_46EF3611A640;
      STACK[0x578] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x580] = (unsigned __int64)&unk_46EF43E2E2F0;
      STACK[0x588] = (unsigned __int64)sub_46EF3611C650;
      STACK[0x590] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x598] = (unsigned __int64)&unk_46EF43E2E2F0;
      STACK[0x5A0] = (unsigned __int64)sub_46EF3611CDD0;
      STACK[0x5A8] = (unsigned __int64)&unk_46EF43E2E354;
      STACK[0x5B0] = (unsigned __int64)&unk_46EF43E2E360;
      STACK[0x5B8] = (unsigned __int64)sub_46EF3611D230;
      STACK[0x5C0] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x5C8] = (unsigned __int64)&unk_46EF43E2E380;
      STACK[0x5D0] = (unsigned __int64)sub_46EF36120750;
      STACK[0x5D8] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x5E0] = (unsigned __int64)&unk_46EF43E2E420;
      STACK[0x5E8] = (unsigned __int64)sub_46EF361225A0;
      STACK[0x5F0] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x5F8] = (unsigned __int64)&unk_46EF43E2E4C0;
      STACK[0x600] = (unsigned __int64)sub_46EF36122C20;
      STACK[0x608] = (unsigned __int64)&unk_46EF43E3A150;
      STACK[0x610] = (unsigned __int64)&unk_46EF43E2E23E;
      STACK[0x618] = (unsigned __int64)sub_46EF36123DD0;
      result = (__int64 *)(*(__int64 (__fastcall **)(__int64, __int64, void **, __int64))(*(_QWORD *)v66 + 1720LL))(
                            v66,
                            v65,
                            &v67,
                            31);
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
