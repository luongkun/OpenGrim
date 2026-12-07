__int64 *__fastcall sub_46EF35C67930(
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
        void *a39,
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
        __int64 (__fastcall *a51)(),
        void *a52,
        void *a53,
        __int64 (__fastcall *a54)(),
        void *a55,
        void *a56,
        __int64 (__fastcall *a57)(),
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
      v67 = &unk_46EF43E2E978;
      a5 = &unk_46EF43E2E23E;
      a6 = sub_46EF3A430510;
      a7 = &unk_46EF43E2F4EC;
      a8 = &unk_46EF43E2EDDE;
      a9 = sub_46EF3A4309F0;
      a10 = &unk_46EF43E2F2B4;
      a11 = &unk_46EF43E314C6;
      a12 = sub_46EF3A430CB0;
      a13 = &unk_46EF43E2E8D8;
      a14 = &unk_46EF43E2E642;
      a15 = sub_46EF3A430F70;
      a16 = &unk_46EF43E2E58F;
      a17 = &unk_46EF43E3E56C;
      a18 = sub_46EF3A437160;
      a19 = &unk_46EF43E2F340;
      a20 = &unk_46EF43E323B9;
      a21 = sub_46EF3A43C970;
      a22 = &unk_46EF43E2E589;
      a23 = &unk_46EF43E2E210;
      a24 = sub_46EF3A4439E0;
      a25 = &unk_46EF43E2F3F2;
      a26 = &unk_46EF43E2E210;
      a27 = sub_46EF3A4499D0;
      a28 = &unk_46EF43E2E8F7;
      a29 = &unk_46EF43E2E570;
      a30 = sub_46EF3A454B40;
      a31 = &unk_46EF43E2EDD2;
      a32 = &unk_46EF43E2E210;
      a33 = sub_46EF3A459350;
      a34 = &unk_46EF43E3CC70;
      a35 = &unk_46EF43E3CC82;
      a36 = sub_46EF3A45A0F0;
      a37 = &unk_46EF43E2F7E8;
      a38 = &unk_46EF43E2E564;
      a39 = &unk_46EF3A45A430;
      a40 = &unk_46EF43E2E227;
      a41 = &unk_46EF43E2E229;
      a42 = &unk_46EF3A45A440;
      a43 = &unk_46EF43E2E227;
      a44 = &unk_46EF43E2EC80;
      a45 = sub_46EF3A45A450;
      a46 = &unk_46EF43E2E227;
      a47 = &unk_46EF43E2E591;
      a48 = sub_46EF3A45ABE0;
      a49 = &unk_46EF43E2E227;
      a50 = &unk_46EF43E2E597;
      a51 = sub_46EF3A45CEC0;
      a52 = &unk_46EF43E2E227;
      a53 = &unk_46EF43E2E5A0;
      a54 = sub_46EF3A45CF90;
      a55 = &unk_46EF43E2E227;
      a56 = &unk_46EF43E2E4C0;
      a57 = sub_46EF3A45DB90;
      a58 = &unk_46EF43E2E227;
      a59 = &unk_46EF43E2E238;
      a60 = sub_46EF3A45EE00;
      a61 = &unk_46EF43E2E227;
      a62 = &unk_46EF43E2E23E;
      a63 = sub_46EF3A45FCC0;
      a64 = &unk_46EF43E2E242;
      STACK[0x520] = (unsigned __int64)&unk_46EF43E2E250;
      STACK[0x528] = (unsigned __int64)sub_46EF3A4677A0;
      STACK[0x530] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x538] = (unsigned __int64)&unk_46EF43E2E270;
      STACK[0x540] = (unsigned __int64)sub_46EF3A467F80;
      STACK[0x548] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x550] = (unsigned __int64)&unk_46EF43E2E270;
      STACK[0x558] = (unsigned __int64)sub_46EF3A468400;
      STACK[0x560] = (unsigned __int64)&unk_46EF43E2E2C0;
      STACK[0x568] = (unsigned __int64)&unk_46EF43E2E2D0;
      STACK[0x570] = (unsigned __int64)sub_46EF3A4687E0;
      STACK[0x578] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x580] = (unsigned __int64)&unk_46EF43E2E2F0;
      STACK[0x588] = (unsigned __int64)sub_46EF3A46A7C0;
      STACK[0x590] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x598] = (unsigned __int64)&unk_46EF43E2E2F0;
      STACK[0x5A0] = (unsigned __int64)sub_46EF3A46AF40;
      STACK[0x5A8] = (unsigned __int64)&unk_46EF43E2E354;
      STACK[0x5B0] = (unsigned __int64)&unk_46EF43E2E360;
      STACK[0x5B8] = (unsigned __int64)sub_46EF3A46B3A0;
      STACK[0x5C0] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x5C8] = (unsigned __int64)&unk_46EF43E2E380;
      STACK[0x5D0] = (unsigned __int64)sub_46EF3A46E8C0;
      STACK[0x5D8] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x5E0] = (unsigned __int64)&unk_46EF43E2E420;
      STACK[0x5E8] = (unsigned __int64)sub_46EF3A4706E0;
      STACK[0x5F0] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x5F8] = (unsigned __int64)&unk_46EF43E2E4C0;
      STACK[0x600] = (unsigned __int64)sub_46EF3A470D60;
      STACK[0x608] = (unsigned __int64)&unk_46EF43E409C0;
      STACK[0x610] = (unsigned __int64)&unk_46EF43E2E23E;
      STACK[0x618] = (unsigned __int64)sub_46EF3A471F10;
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
